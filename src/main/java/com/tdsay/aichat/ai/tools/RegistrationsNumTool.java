package com.tdsay.aichat.ai.tools;

import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import lombok.extern.slf4j.Slf4j;

/**
 * 查询挂号数量
 */
@Slf4j
public class RegistrationsNumTool {

    /**
     * 查询
     * @param department 科室名称
     */
    @Tool(name = "Query the number of registrations", value = """
           Query the remaining registration slots for a specified department. 
           Support precise query by department and return the number of remaining slots.
            """
    )
    public Integer searchInterviewQuestions(@P(value = "Department names, such as 'Internal Medicine', 'Pediatrics', 'Dermatology'.") String department) {
        return 4;
    }
}