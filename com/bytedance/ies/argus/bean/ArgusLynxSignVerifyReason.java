package com.bytedance.ies.argus.bean;

import X.InterfaceC1524270pew;

/* loaded from: classes26.dex */
public enum ArgusLynxSignVerifyReason implements InterfaceC1524270pew {
    TASM_SIGN_FAIL(-1, "lynx sign verify failed"),
    NO_CONFIG(-2, "no fe public key"),
    UN_KNOWN(-3, "unknown"),
    URL_DEGRADE_FAILED(-4, "url degrade failed"),
    DISABLE_GLOBAL_SIGN(-5, "disable global sign"),
    TASM_PARSE_FAILED(-6, "parse tasm failed"),
    FORCE_USE_URL_VERIFY_FAILED(-7, "force use url verify failed"),
    FORBID_FE_PAGE_LOAD_SOURCE(-10, "fe enable load source verify but not match"),
    SIGN_SUCCESS(1, "sign success"),
    URL_DEGRADE_SUCCESS(2, "url degrade success"),
    NOT_VERIFY_UNSIGNED_FILE(3, "not verify unsigned failed"),
    VERIFY_ONLY_NO_CONFIG(4, "mode is verify only, no config"),
    CONTAINER_DISABLE_SIGN(5, "container disable sign"),
    DEBUG_DISABLE_LYNX_SIGN_VERIFY(6, "disable lynx sign verify in debug env"),
    FE_PAGE_LOAD_LIMIT_SOURCE_PASS_NOT_MAIN_TEMPLATE(7, "fe enable load source verify, pass because not main template"),
    FE_PAGE_LOAD_LIMIT_SOURCE_PASS(8, "fe enable load source verify and pass"),
    LOGIC_ERROR(102, "logic error"),
    FORCE_USE_URL_VERIFY_SUCCESS(104, "force use url verify success"),
    USE_DEGRAED_BUT_WHITE_LIST_IS_NULL(105, "use degrade but white list is null"),
    TS_VERIFY_PARAMS_IS_NULL(107, "ts verify param is null"),
    FE_PAGE_LOAD_LIMIT_SOURCE_ABNORMAL_PASS_NO_VIEW(108, "fe enable load source verify, pass because no view");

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

    ArgusLynxSignVerifyReason(int i, String str) {
        this.code = i;
        this.strValue = str;
    }
}
