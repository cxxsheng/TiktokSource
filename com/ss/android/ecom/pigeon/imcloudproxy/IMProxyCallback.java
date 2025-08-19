package com.ss.android.ecom.pigeon.imcloudproxy;

/* loaded from: classes37.dex */
public interface IMProxyCallback<T> {
    void onFailure(IMProxyError iMProxyError);

    void onSuccess(T t2);
}
