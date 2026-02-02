package com.tencent.supersonic.headless.api.pojo.enums;

public enum ChatWorkflowState {
    MAPPING, // 语义元素映射
    PARSING, // 语义解析
    S2SQL_CORRECTING, // S2SQL修正
    TRANSLATING, // 翻译成可执行SQL
    VALIDATING,
    SQL_CORRECTING,
    PROCESSING,
    PHYSICAL_SQL_CORRECTING, // 物理SQL修正
    FINISHED
}
