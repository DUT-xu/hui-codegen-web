package org.hui.huicodegenweb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy(exposeProxy = true)
public class HuiCodegenWebApplication {

    public static void main(String[] args) {
        SpringApplication.run(HuiCodegenWebApplication.class, args);
    }

}
