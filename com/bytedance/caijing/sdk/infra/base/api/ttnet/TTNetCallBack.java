package com.bytedance.caijing.sdk.infra.base.api.ttnet;

/* loaded from: classes35.dex */
public interface TTNetCallBack {
    void onFailure(Throwable th);

    void onResponse(TTNetResponse tTNetResponse);
}
