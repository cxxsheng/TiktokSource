package com.bytedance.bdp.appbase.context.service.operate.sync;

/* loaded from: classes4.dex */
public enum ResultType {
    OK("operate success"),
    ERROR_NATIVE_EXCEPTION("occur native exception"),
    ERROR_INTERNAL_ERROR("occur internal error"),
    ERROR_APP_BACKGROUND("app in background"),
    ERROR_FEATURE_NOT_SUPPORTED("feature not supported"),
    ERROR_USER_AUTH_DENY("auth deny"),
    ERROR_SYSTEM_AUTH_DENY("system auth deny"),
    ERROR_USER_CANCEL("cancel"),
    ERROR_CUSTOM("customer error"),
    ERROR_NETWORK_DISABLED("network disabled"),
    ERROR_REQUEST_FAIL("request fail"),
    ERROR_PLATFORM_SERVER("platform server"),
    ERROR_HOST_NOT_LOGIN("not login"),
    ERROR_PLATFORM_NOT_LOGIN("platform not login"),
    ERROR_LOGIN_CANCEL("login canceled by user"),
    INVOKE_TOO_FREQUENTLY("invoke too frequently"),
    ERROR_UNKNOWN("unknown error"),
    ERROR_METHOD_DEPRECATED("method is deprecated"),
    ERROR_PRIVACY_SCOPE_BEYOND("api scope is not declared in the privacy agreement"),
    ERROR_PRIVACY_AUTH_DENY("privacy permission is not authorized");

    public final String desc;

    public final String getDesc() {
        return this.desc;
    }

    ResultType(String str) {
        this.desc = str;
    }
}
