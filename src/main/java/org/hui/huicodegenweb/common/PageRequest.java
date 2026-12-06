package org.hui.huicodegenweb.common;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PageRequest {
    /**
     * id
     */
    private Long id;

    /**
     * 当前页号
     */
    private int pageNum = 1;

    /**
     * 页面大小
     */
    private int pageSize = 10;

    /**
     * 排序字段
     */
    private String sortField;

    /**
     * 排序顺序（默认降序）
     */
    private String sortOrder = "descend";

    private static final long serialVersionUID = 1L;
}
