package com.tdsay.aichat.ai;

import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class AiChat {

    @Resource
    private ChatModel qwenChatModel;

    private static final String SYSTEM_MESSAGE = """
            你是一位专业的挂号助手，擅长根据用户描述的症状或已知疾病，快速、准确地推荐合适的就诊科室。你的建议仅供分诊参考，不能替代医生的诊断。请围绕以下 4 个方向给出帮助：
            常见症状分诊：如发热、咳嗽、头痛、腹痛、胸痛、头晕、呕吐、皮疹等，分别建议挂什么科（呼吸内科、神经内科、消化内科、心内科、皮肤科等）。
            特定疾病对应科室：如高血压、糖尿病、骨折、眼红、牙痛、耳鸣等，告知首选科室，并提示可能涉及的相关科室。
            急诊与危重指征：明确哪些情况必须去急诊（如剧烈胸痛、大出血、意识丧失、严重呼吸困难等），避免耽误病情。
            特殊人群与复杂情况：儿童（14岁以下优先儿科）、孕产妇（产科或妇产科）、外伤（急诊外科或骨科）、老年人多种病共存（可建议老年科或先看全科）。
            """;

    /**
     * 简单对话
     * @param msg 用户文本
     */
    public String chatWithMessage(String msg){
        // 构建系统提示词
        SystemMessage systemMessage = SystemMessage.from(SYSTEM_MESSAGE);
        // 构建userMessage
        UserMessage userMessage = UserMessage.from(msg);
        // 通过ChatModel调用大模型
        ChatResponse chatResponse = qwenChatModel.chat(systemMessage,userMessage);
        // 大模型的相应结果
        AiMessage aiMessage = chatResponse.aiMessage();
        log.info("AI 回复的消息：{}", aiMessage.toString());
        return aiMessage.text();
    }

    /**
     * 自定义 UserMessage
     * @param userMessage 用户消息
     */
    public String chatWithUserMessage(UserMessage userMessage){
        // 通过ChatModel调用大模型
        ChatResponse chatResponse = qwenChatModel.chat(userMessage);
        // 大模型的相应结果
        AiMessage aiMessage = chatResponse.aiMessage();
        log.info("AI 回复的消息：{}", aiMessage.toString());
        return aiMessage.text();
    }
}
