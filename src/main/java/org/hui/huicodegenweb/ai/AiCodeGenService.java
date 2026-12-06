package org.hui.huicodegenweb.ai;

import dev.langchain4j.service.SystemMessage;
import org.hui.huicodegenweb.ai.model.HtmlCodeResult;
import org.hui.huicodegenweb.ai.model.MultiFileCodeResult;
import reactor.core.publisher.Flux;

public interface AiCodeGenService {

    @SystemMessage(fromResource = "prompt/codegen-html-system-prompt.txt")
    String generateHtmlCode(String userMessage);

    @SystemMessage(fromResource = "prompt/codegen-multi-file-system-prompt.txt")
    String generateMultiFileCode(String userMessage);

    @SystemMessage(fromResource = "prompt/codegen-html-system-prompt.txt")
    HtmlCodeResult generateHtmlCodeStructuredOutputs(String userMessage);

    @SystemMessage(fromResource = "prompt/codegen-multi-file-system-prompt.txt")
    MultiFileCodeResult generateMultiFileCodeStructuredOutputs(String userMessage);

    @SystemMessage(fromResource = "prompt/codegen-html-system-prompt.txt")
    Flux<String> generateHtmlCodeStreaming(String userMessage);

    @SystemMessage(fromResource = "prompt/codegen-multi-file-system-prompt.txt")
    Flux<String> generateMultiFileCodeStreaming(String userMessage);
}
