package com.tdsay.aichat.ai;

import com.tdsay.aichat.ai.guardrail.SafeInputGuardrail;
import com.tdsay.aichat.ai.tools.RegistrationsNumTool;
import dev.langchain4j.mcp.McpToolProvider;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.service.AiServices;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiChatServiceFactory {

    @Resource
    private ChatModel qwenChatModel;

    @Resource
    private ContentRetriever contentRetriever;

    @Resource
    private McpToolProvider mcpToolProvider;

    @Resource
    private StreamingChatModel qwenStreamingChatModel;

    @Bean
    public AiChatService aiChatService(){
        // 会话记忆，最大10条
        ChatMemory chatMemory = MessageWindowChatMemory.withMaxMessages(10);
        // 构造AI Service
        return AiServices.builder(AiChatService.class)
                .chatModel(qwenChatModel)
                .streamingChatModel(qwenStreamingChatModel)
                .chatMemory(chatMemory)
                .chatMemoryProvider(memoryId -> MessageWindowChatMemory.withMaxMessages(10)) // 会话记忆隔离
//                .contentRetriever(contentRetriever) // rag检索
                .tools(new RegistrationsNumTool()) // tool
//                .toolProvider(mcpToolProvider) // MCP工具调用
                .inputGuardrails(new SafeInputGuardrail()) // 输入护栏
                .build();
    }
}
