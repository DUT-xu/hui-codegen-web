package org.hui.huicodegenweb.ai.model;

import jakarta.annotation.Resource;
import org.hui.huicodegenweb.ai.AiCodeGenService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Flux;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class AiCodeGenServiceTest {
    @Resource
    private AiCodeGenService aiCodeGenService;

    @Test
    void generateHtmlCode() {
        String result = aiCodeGenService.generateHtmlCode("做一个简单宠物网站,代码在30行以内");
        assertNotNull(result);
    }

    @Test
    void generateHtmlCodeStructuredOutputs() {
        HtmlCodeResult htmlCodeResult = aiCodeGenService.generateHtmlCodeStructuredOutputs("做一个简单宠物网站,代码在30行以内");
        assertNotNull(htmlCodeResult);
        System.out.println(htmlCodeResult);
    }

    @Test
    void generateHtmlCodeStreamingModel() {
        Flux<String> result = aiCodeGenService.generateHtmlCodeStreaming("做一个简单宠物网站,代码在30行以内");
        result.doOnNext(System.out::println).blockLast();
    }
}