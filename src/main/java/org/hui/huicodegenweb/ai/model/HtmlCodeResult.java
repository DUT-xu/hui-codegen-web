package org.hui.huicodegenweb.ai.model;

import jdk.jfr.Description;
import lombok.Data;

@Data
@Description("生成html代码文件的结果")
public class HtmlCodeResult {
    @Description("生成的HTML代码")
    private String htmlCode;
    @Description("代码描述")
    private String description;
}
