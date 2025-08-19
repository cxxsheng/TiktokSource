package com.bytedance.caijing.sdk.infra.base.api.okhttp;

/* loaded from: classes43.dex */
public interface OKHttpCallBack {
    void onFailure();

    void onResponse(String str, OKHttpResponse oKHttpResponse);
}
