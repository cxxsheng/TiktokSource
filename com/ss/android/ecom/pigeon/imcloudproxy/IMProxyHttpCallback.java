package com.ss.android.ecom.pigeon.imcloudproxy;

/* loaded from: classes19.dex */
public interface IMProxyHttpCallback {
    void onFailure(Exception exc, String str, String str2, int i);

    void onResponse(IMProxyHttpResponse iMProxyHttpResponse, String str, String str2, int i);
}
