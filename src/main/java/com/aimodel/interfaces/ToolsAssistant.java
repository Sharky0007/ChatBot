package com.aimodel.interfaces;

import dev.langchain4j.service.SystemMessage;

public interface ToolsAssistant {
    
    @SystemMessage("""
        You answer questions about dates and numbers with some formal messages.
        Always use the tools. Dates must be in yyyy-MM-dd format.
        """)
    String chat(String message);
}
