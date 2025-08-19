package com.bytedance.bdp.appbase.request.contextservice.entity.http;

/* loaded from: classes43.dex */
public interface HttpRequestCallback {
    void onRequestAbort(HttpRequestTask httpRequestTask);

    void onRequestFinish(HttpRequestResult httpRequestResult);
}
