package org.hui.huicodegenweb.ai.model;

import jdk.jfr.Description;
import lombok.Data;

@Data
@Description("生成多文件代码的结果")
public class MultiFileCodeResult {
    @Description("生成的HTML代码")
    private String htmlCode;
    @Description("生成的CSS代码")
    private String cssCode;
    @Description("生成的JavaScript代码")
    private String jsCode;
    @Description("代码描述")
    private String description;
}
