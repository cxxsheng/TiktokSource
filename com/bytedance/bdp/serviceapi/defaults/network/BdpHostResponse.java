package com.bytedance.bdp.serviceapi.defaults.network;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class BdpHostResponse {
    public final BdpResponseBody body;
    public final int code;
    public boolean fromCache;
    public final BdpNetHeaders headers;
    public final String message;
    public final Throwable throwable;
    public final String url;

    public final BdpResponseBody getBody() {
        return this.body;
    }

    public final int getCode() {
        return this.code;
    }

    public final boolean getFromCache() {
        return this.fromCache;
    }

    public final BdpNetHeaders getHeaders() {
        return this.headers;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Throwable getThrowable() {
        return this.throwable;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean isSuccessful() {
        int i = this.code;
        if (200 > i || i >= 300) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdpHostResponse(code=");
        sb.append(this.code);
        sb.append(", message='");
        sb.append(this.message);
        sb.append("', headers=");
        sb.append(this.headers);
        sb.append(",body=");
        sb.append(this.body);
        sb.append(", throwable=");
        sb.append(this.throwable);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setFromCache(boolean z) {
        this.fromCache = z;
    }

    public BdpHostResponse(int i, String message, String url, BdpNetHeaders headers, BdpResponseBody bdpResponseBody, Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.code = i;
        this.message = message;
        this.url = url;
        this.headers = headers;
        this.body = bdpResponseBody;
        this.throwable = th;
    }
}
