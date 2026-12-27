package com.aimodel;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import java.util.List;

public class RAGTool {
List<Document> documents = FileSystemDocumentLoader.loadDocuments("/Users/shouvikrakshit/Desktop/Projects/chatbot/Docs");
InMemoryEmbeddingStore<TextSegment> embeddingStore = new InMemoryEmbeddingStore<>();
public InMemoryEmbeddingStore<TextSegment> readFromDoc(){
EmbeddingStoreIngestor.ingest(documents, embeddingStore);
return embeddingStore;
}
}
