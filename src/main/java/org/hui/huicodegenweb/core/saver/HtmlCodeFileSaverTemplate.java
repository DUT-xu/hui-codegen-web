package org.hui.huicodegenweb.core.saver;

import cn.hutool.core.util.StrUtil;
import org.hui.huicodegenweb.ai.model.HtmlCodeResult;
import org.hui.huicodegenweb.exception.BusinessException;
import org.hui.huicodegenweb.exception.ErrorCode;
import org.hui.huicodegenweb.model.CodeGenTypeEnum;

public class HtmlCodeFileSaverTemplate extends CodeFileSaverTemplate<HtmlCodeResult>{

    @Override
    protected CodeGenTypeEnum getCodeType() {
        return CodeGenTypeEnum.HTML;
    }

    @Override
    protected void saveFiles(HtmlCodeResult result, String baseDirPath) {
        writeToFile(baseDirPath, "index.html", result.getHtmlCode());
    }

    protected void validateInput(HtmlCodeResult result) {
        super.validateInput(result);
        // HTML代码不能为空
        if (StrUtil.isBlank(result.getHtmlCode())) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "HTML代码不能为空");
        }
    }
}
