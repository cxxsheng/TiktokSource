package com.bytedance.bdp.commonbase.serv.network.http;

import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class Request {
    public long connectTimeOut;
    public byte[] data;
    public final long defaultTimeout;
    public final LinkedHashMap<String, String> headers;
    public boolean isNeedAddCommonParam;
    public final String method;
    public long readTimeOut;
    public final String url;
    public long writeTimeOut;

    public final long getConnectTimeOut() {
        return this.connectTimeOut;
    }

    public final byte[] getData() {
        return this.data;
    }

    public final long getDefaultTimeout() {
        return this.defaultTimeout;
    }

    public final LinkedHashMap<String, String> getHeaders() {
        return this.headers;
    }

    public final String getMethod() {
        return this.method;
    }

    public final long getReadTimeOut() {
        return this.readTimeOut;
    }

    public final String getUrl() {
        return this.url;
    }

    public final long getWriteTimeOut() {
        return this.writeTimeOut;
    }

    public final boolean isNeedAddCommonParam() {
        return this.isNeedAddCommonParam;
    }

    public final void setConnectTimeOut(long j) {
        this.connectTimeOut = j;
    }

    public final void setData(byte[] bArr) {
        this.data = bArr;
    }

    public final void setNeedAddCommonParam(boolean z) {
        this.isNeedAddCommonParam = z;
    }

    public final void setReadTimeOut(long j) {
        this.readTimeOut = j;
    }

    public final void setWriteTimeOut(long j) {
        this.writeTimeOut = j;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Request(BdpRequest bdpRequest) {
        Intrinsics.checkNotNullParameter(bdpRequest, "bdpRequest");
        String method = bdpRequest.getMethod();
        Intrinsics.checkNotNullExpressionValue(method, "bdpRequest.method");
        String url = bdpRequest.getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "bdpRequest.url");
        this(method, url);
        this.headers.clear();
        this.headers.putAll(bdpRequest.getHeaders());
        this.isNeedAddCommonParam = bdpRequest.isNeedAddCommonParam();
        this.connectTimeOut = bdpRequest.getConnectTimeOut();
        this.readTimeOut = bdpRequest.getReadTimeOut();
        this.writeTimeOut = bdpRequest.getWriteTimeOut();
        this.data = bdpRequest.getData();
    }

    public Request(String method, String url) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(url, "url");
        this.method = method;
        this.url = url;
        this.defaultTimeout = 30000L;
        this.headers = new LinkedHashMap<>();
        this.connectTimeOut = 30000L;
        this.readTimeOut = 30000L;
        this.writeTimeOut = 30000L;
    }
}
