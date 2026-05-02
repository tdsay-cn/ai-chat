package com.tdsay.aichat;

import com.tdsay.aichat.ai.AiChat;
import dev.langchain4j.data.message.ImageContent;
import dev.langchain4j.data.message.TextContent;
import dev.langchain4j.data.message.UserMessage;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AiChatApplicationTests {

    @Resource
    private AiChat aiChat;

    @Test
    void chatWithMessage() {
        aiChat.chatWithMessage("你好，我是土豆丝");
    }

    @Test
    void chatWithUserMessage() {
        UserMessage userMessage = UserMessage.from(
                TextContent.from("描述下这张图片"),
                ImageContent.from("https://www.baidu.com/favicon.ico")
        );
        aiChat.chatWithUserMessage(userMessage);
    }
}
