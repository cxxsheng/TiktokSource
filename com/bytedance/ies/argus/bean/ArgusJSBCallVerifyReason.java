package com.bytedance.ies.argus.bean;

import X.InterfaceC1524270pew;

/* loaded from: classes26.dex */
public enum ArgusJSBCallVerifyReason implements InterfaceC1524270pew {
    NO_FE_ID_CONFIG(-1, "app id is not legal"),
    NOT_IN_SAFE_URl(-2, "not in safe url"),
    IN_EXCLUDE_METHODS(-3, "method in exclude methods"),
    SECURE_NOT_INCLUDE(-4, "method is secure, but not in include method"),
    RULE_DENY_NOT_INCLUDE(-5, "method < rule"),
    NOT_IN_SAFE_URL(-6, "auth url is not in method secure url"),
    OVER_CALL_FREQ(-7, "jsb call over call freq limit"),
    OVER_CALL_TIMES(-8, "jsb call over call times limit"),
    UN_KNOWN(-9, "unknown reason"),
    URL_EMPTY(-11, "auth url is empty"),
    REQUEST_CHECK_DENY(-12, "failed_request_parameters_check_deny"),
    IN_INCLUDE_METHODS(2, "method in included methods"),
    PASS_GROUP_COMPARE(3, "pass group compare"),
    GLOBAL_DISABLE_LYNX_AUTH(1001, "global disable lynx jsb auth"),
    LYNX_INVALID_FE_ID(1002, "lynx invalid fe id"),
    LYNX_AUTH_CONFIG_IS_NULL(1003, "lynx auth config is null"),
    AUTH_URL_IS_NULL(1004, "auth url is null"),
    DEBUG_DISABLE_LYNX_JSB_AUTH(1005, "disable lynx jsb auth in debug env"),
    RECOVERY_DISABLE_LYNX_JSB_AUTH(1006, "recovery disable lynx jsb auth");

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

    ArgusJSBCallVerifyReason(int i, String str) {
        this.code = i;
        this.strValue = str;
    }
}
