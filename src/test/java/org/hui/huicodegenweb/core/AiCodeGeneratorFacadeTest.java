package org.hui.huicodegenweb.core;

import jakarta.annotation.Resource;
import org.hui.huicodegenweb.model.CodeGenTypeEnum;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Flux;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class AiCodeGeneratorFacadeTest {
    @Resource
    private AiCodeGeneratorFacade aiCodeGeneratorFacade;

    @Test
    void generateAndSaveCode() {
        String prompt = "做个纪念日倒计时网站，不超过 20 行";
        File file = aiCodeGeneratorFacade.generateAndSaveCode(prompt, CodeGenTypeEnum.HTML);
        assertNotNull(file);
    }

    @Test
    void generateAndSaveCodeStream() {
        String prompt = "做个纪念日倒计时网站，不超过 20 行";
        // Flux 是惰性的，必须订阅/阻塞到结束，doOnComplete 里的保存逻辑才会执行
        aiCodeGeneratorFacade.generateAndSaveCodeStream(prompt, CodeGenTypeEnum.MULTI_FILE)
                .blockLast();
    }
}