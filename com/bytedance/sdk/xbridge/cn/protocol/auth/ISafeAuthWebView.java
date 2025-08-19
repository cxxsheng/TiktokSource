package com.bytedance.sdk.xbridge.cn.protocol.auth;

/* loaded from: classes26.dex */
public interface ISafeAuthWebView {
    AuthUrlSourceType getAuthUrlSourceType();

    String getXSafeUrl();

    boolean isEnableSafeAuth();
}
