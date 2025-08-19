package com.bytedance.ies.argus.bean;

import X.InterfaceC1524270pew;

/* loaded from: classes26.dex */
public enum ArgusCommonVerifyReason implements InterfaceC1524270pew {
    REWRITE_BY_EXTERN_SERVICE(-3, "rewrite by extern service"),
    BLOCK_BY_EXTERN_SERVICE(-2, "block by extern service"),
    BLOCK_BY_SEC_LINK_HANDLE(-1, "block handle by secLink strategy"),
    UN_SET(0, "unset"),
    ASYNC_PASS_FIRST(1, "async pass first"),
    PASS_STRATEGY_CALCULATE(2, "pass calculate"),
    PASS_BY_SEC_LINK_HANDLE(3, "pass by secLink handle"),
    SEC_LINK_STRATEGY_IS_NULL(4, "secLink strategy is null"),
    TTM_IS_NOT_ENABLED(1001, "ttm is not enabled"),
    TTM_RULE_NAME_IS_NULL(1002, "ttm rule name is null"),
    TTM_RULE_VERSION_IS_NULL(1003, "ttm rule version is null"),
    TTM_RULE_INFO_IS_NULL(1004, "ttm rule info is null"),
    TTM_RULE_ADDRESS_IS_NULL(1005, "ttm rule address is null"),
    RUN_TTM_ERROR(1006, "run ttm error"),
    MISMATCH_PARAMS_TYPE(1007, "mismatch param type"),
    TRY_CATCH_ERROR(1008, "try catch error"),
    STRATEGY_RULE_NAME_IS_NULL(1009, "strategy rule name is null"),
    ASPECT_CONFIG_IS_NULL(1010, "aspect config is null"),
    CLIENT_STRATEGY_PROVIDER_NOT_FOUND(1011, "client strategy provider not found"),
    STRATEGY_RULE_LIST_IS_EMPTY(1012, "strategy rule list is empty"),
    ASPECT_IS_REPORT_ONLY(1013, "aspect switch is report only"),
    ASPECT_IS_OFF(1014, "aspect switch is off"),
    DISABLE_BY_RECOVERY(1015, "disable by recovery"),
    TTM_STRATEGY_PROVIDER_NOT_FOUND(1016, "ttm strategy provider not found");

    public final int code;
    public final String strValue;

    @Override // X.InterfaceC1524270pew
    public int getCode() {
        return this.code;
    }

    @Override // X.InterfaceC1524270pew
    public String getStrValue() {
        return this.strValue;
    }

    ArgusCommonVerifyReason(int i, String str) {
        this.code = i;
        this.strValue = str;
    }
}
