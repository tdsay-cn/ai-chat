package com.tdsay.aichat.ai;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.Result;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import reactor.core.publisher.Flux;

import java.util.List;

//@AiService
public interface AiChatService {

    @SystemMessage(fromResource = "system-prompt.txt")
    String chatWithMsg(String msg);

    @SystemMessage(fromResource = "system-prompt.txt")
    String chatWithMsg(@MemoryId int memoryId, @UserMessage String msg);

    @SystemMessage(fromResource = "system-prompt.txt")
    Patient chatForPatient(String msg);

    Result<String> chatWithRag(String msg);

    // 流式输出
    @SystemMessage(fromResource = "system-prompt.txt")
    Flux<String> chatStream(@MemoryId int memoryId, @UserMessage String msg);

    /**
     * 患者对象
     * @param name 姓名
     * @param symptom 症状
     * @param suggestionList 科室建议
     */
    record Patient(String name, String symptom, List<String> suggestionList){}
}
