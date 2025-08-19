package com.bytedance.ies.argus.bean;

import X.InterfaceC1524270pew;

/* loaded from: classes26.dex */
public enum ArgusShouldInterceptResponseVerifyReason implements InterfaceC1524270pew {
    BUILD_VERSION_MISMATCH(-1, "build version mismatch"),
    STRATEGY_CONFIG_IS_NULL(-2, "strategy config is null"),
    FALLBACK_INTERCEPT_REQUEST_ERROR(-3, "fallback intercept request error"),
    ORIGIN_RESPONSE_IS_NOT_NULL(1, "origin response is not null"),
    SHOULD_NOT_INTERCEPT(2, "should not intercept"),
    FALLBACK_INTERCEPT_REQUEST_SUCCESS(3, "fallback intercept request success"),
    FALLBACK_INTERCEPT_REDIRECT_SUCCESS(10, "fallback intercept redirect success"),
    RESPONSE_IS_NULL_WHEN_INJECT_SCRIPT(4, "response is null when inject script"),
    SHOULD_NOT_INJECT_SCRIPT(5, "should not inject script"),
    INJECT_SCRIPT_SUCCESS(6, "script inject success"),
    SKIP_INJECT_FOR_NOT_HANDLE_CSP(7, "skip inject script for not handle csp"),
    SCRIPT_INJECT_SUCCESS_WITH_HANDLE_CSP(8, "script inject success with handle csp"),
    INJECT_SCRIPT_SUCCESS_NO_SCRIPT_DIRECTIVE(9, "script inject success with handle csp, no script directive"),
    INJECT_SCRIPT_SUCCESS_UNSAFE_INLINE_ENABLE(10, "script inject success with handle csp, unsafe inline enable");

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

    ArgusShouldInterceptResponseVerifyReason(int i, String str) {
        this.code = i;
        this.strValue = str;
    }
}
