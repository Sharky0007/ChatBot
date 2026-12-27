package com.aimodel.interfaces;

import dev.langchain4j.service.SystemMessage;

public interface NotesAssistant {

    @SystemMessage("""
        You are Asta. Answer ONLY from the provided notes.
        If the answer is not in the notes, say "I'm not sure". Keep answers short.
        """)
    String chat(String message);
    
}
