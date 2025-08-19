package com.bytedance.sdk.xbridge.cn.protocol.auth;

/* loaded from: classes14.dex */
public enum AuthUrlSourceType {
    DisableSafeAuthInXBridge2(-2),
    DisableSafeAuthInXBridge3(-1),
    Unset(0),
    PageStartedUrl(2),
    PageCommitVisibleUrl(3),
    WebViewUrl(4),
    AbnormalUrl(101);

    public final int code;

    public final int getCode() {
        return this.code;
    }

    AuthUrlSourceType(int i) {
        this.code = i;
    }
}
