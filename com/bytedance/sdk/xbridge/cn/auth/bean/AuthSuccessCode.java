package com.bytedance.sdk.xbridge.cn.auth.bean;

/* loaded from: classes26.dex */
public enum AuthSuccessCode {
    UN_SET(0, null),
    LEGACY_PUBLIC_METHOD(1, null),
    LEGACY_PRIVATE_DOMAINS(2, null),
    METHOD_NOT_FOUND(3, null),
    DISABLE_AUTH(9, "XBridge disable auth"),
    MATCH_RECOVERY_CONFIG(10, "recovery over auth"),
    REQUEST_CHECK_PASSED(17, "success_request_parameters_check_passed"),
    NO_TOKEN_WHEN_FORCE_USE_TOKEN_PUBLIC_METHOD(18, "call public method, no token when force use token"),
    NO_AUTH_PACKAGE(101, "all permission config not found"),
    LOGIC_ERROR(102, "unexpected error"),
    REQUEST_CHECK_WARNING(103, "success_request_parameters_warn");

    public final int code;
    public final String msg;

    public final int getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    AuthSuccessCode(int i, String str) {
        this.code = i;
        this.msg = str;
    }
}
