package com.ss.android.ecom.pigeon.imcloudproxy;

/* loaded from: classes19.dex */
public interface IMProxyHttpResponseBuilder {
    IMProxyHttpResponse build();

    IMProxyHttpResponseBuilder code(int i);

    IMProxyHttpResponseBuilder data(byte[] bArr);

    IMProxyHttpResponseBuilder msg(String str);
}
