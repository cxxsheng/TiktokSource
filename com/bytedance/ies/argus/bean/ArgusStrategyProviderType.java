package com.bytedance.ies.argus.bean;

/* loaded from: classes26.dex */
public enum ArgusStrategyProviderType {
    WebUrlListVerify("web_url_list_verify"),
    JSBAuth("jsb_auth"),
    CSRF_PROTECT("csrf_protect"),
    LynxSignVerify("lynx_sign_verify"),
    PrefetchWhiteList("prefetch_url_list_verify"),
    TTMACHINE("ttm"),
    LynxLoadWhiteList("lynx_load_white_list"),
    MotionVerify("motion_verify"),
    HttpsDomain("force_https"),
    LynxSSRUrlVerify("lynx_ssr_url_verify"),
    FallbackWebMainFrameIntercept("fallback_web_main_frame_intercept"),
    WebMainFrameScriptInject("web_main_frame_script_inject");

    public final String strategyName;

    public final String getStrategyName() {
        return this.strategyName;
    }

    ArgusStrategyProviderType(String str) {
        this.strategyName = str;
    }
}
