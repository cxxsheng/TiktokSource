package com.bytedance.bdp.serviceapi.defaults.network;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public class BdpHostRequest {
    public static final Companion Companion = new Companion();
    public IOkHttpRequestClientBuilderHook _okHttpRequestClientBuilderHook;
    public final boolean addHostCommonParams;
    public final boolean addHostMd5Stub;
    public final long connectTimeOut;
    public final BdpNetHeaders headers;
    public final String method;
    public final String priority;
    public final long readTimeOut;
    public final BdpRequestBody requestBody;
    public final boolean responseStreaming;
    public Uri uriCache;
    public final String url;
    public final boolean withRequestEncrypt;
    public final long writeTimeOut;

    public static final class Companion {
    }

    public interface IOkHttpRequestClientBuilderHook {
        void addBuilderConfig(Object obj);
    }

    public final boolean getAddHostCommonParams() {
        return this.addHostCommonParams;
    }

    public final boolean getAddHostMd5Stub() {
        return this.addHostMd5Stub;
    }

    public final long getConnectTimeOut() {
        return this.connectTimeOut;
    }

    public final BdpNetHeaders getHeaders() {
        return this.headers;
    }

    public final String getMethod() {
        return this.method;
    }

    public final IOkHttpRequestClientBuilderHook getOkHttpRequestClientBuilderHook() {
        return this._okHttpRequestClientBuilderHook;
    }

    public final String getPriority() {
        return this.priority;
    }

    public final long getReadTimeOut() {
        return this.readTimeOut;
    }

    public final BdpRequestBody getRequestBody() {
        return this.requestBody;
    }

    public final boolean getResponseStreaming() {
        return this.responseStreaming;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean getWithRequestEncrypt() {
        return this.withRequestEncrypt;
    }

    public final long getWriteTimeOut() {
        return this.writeTimeOut;
    }

    public final Uri getUri() {
        Uri uri = this.uriCache;
        if (uri == null) {
            Uri uri2 = Uri.parse(this.url);
            this.uriCache = uri2;
            Intrinsics.checkNotNullExpressionValue(uri2, "parse(url).also { uriCache = it }");
            return uri2;
        }
        return uri;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdpHostRequest(url='");
        sb.append(this.url);
        sb.append("', method='");
        sb.append(this.method);
        sb.append("', responseStreaming=");
        sb.append(this.responseStreaming);
        sb.append(", addHostCommonParams=");
        sb.append(this.addHostCommonParams);
        sb.append(", addHostMd5Stub=");
        sb.append(this.addHostMd5Stub);
        sb.append(", headers=");
        sb.append(this.headers);
        sb.append(", requestBody=");
        sb.append(this.requestBody);
        sb.append(", connectTimeOut=");
        sb.append(this.connectTimeOut);
        sb.append(", readTimeOut=");
        sb.append(this.readTimeOut);
        sb.append(", writeTimeOut=");
        sb.append(this.writeTimeOut);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setOkHttpRequestClientBuilderHook(IOkHttpRequestClientBuilderHook iOkHttpRequestClientBuilderHook) {
        this._okHttpRequestClientBuilderHook = iOkHttpRequestClientBuilderHook;
    }

    public final void setUri(Uri uri) {
        this.uriCache = uri;
    }

    public BdpHostRequest(String url, String method, String str, boolean z, boolean z2, boolean z3, boolean z4, BdpNetHeaders headers, BdpRequestBody bdpRequestBody, long j, long j2, long j3) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.url = url;
        this.method = method;
        this.priority = str;
        this.responseStreaming = z;
        this.addHostCommonParams = z2;
        this.addHostMd5Stub = z3;
        this.withRequestEncrypt = z4;
        this.headers = headers;
        this.requestBody = bdpRequestBody;
        this.connectTimeOut = j;
        this.readTimeOut = j2;
        this.writeTimeOut = j3;
    }
}
