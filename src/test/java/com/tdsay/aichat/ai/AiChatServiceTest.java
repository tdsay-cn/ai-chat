package com.tdsay.aichat.ai;

import dev.langchain4j.service.Result;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class AiChatServiceTest {

    @Resource
    private AiChatService aiChatService;

    @Test
    void chatWithMsg() {
        String response = aiChatService.chatWithMsg("你好，我是土豆丝");
        System.out.println(response);
    }

    @Test
    void chatWithMemory() {
        String response = aiChatService.chatWithMsg(1,"你好，我是土豆丝");
        System.out.println(response);
        response = aiChatService.chatWithMsg(2,"你好，我是谁");
        System.out.println(response);
    }

    @Test
    void chatForPatient() {
        AiChatService.Patient patient = aiChatService.chatForPatient("你好，我是土豆丝，是一个8岁男孩，我有点头晕，请问哪些科室的号可以挂");
        System.out.println(patient);
    }

    @Test
    void chatWithRag() {
        Result<String> result = aiChatService.chatWithRag("# 前端开发与工程化实践的开发简介");
        System.out.println(result.sources());
        System.out.println(result.content());
    }

    @Test
    void chatWithTools() {
        String response = aiChatService.chatWithMsg("内科剩余挂号数量是多少");
        System.out.println(response);
    }

    @Test
    void chatWithMCP() {
        String response = aiChatService.chatWithMsg("kill ~");
        System.out.println(response);
    }
}