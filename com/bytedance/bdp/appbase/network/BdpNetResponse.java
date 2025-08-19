package com.bytedance.bdp.appbase.network;

import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkMetric;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class BdpNetResponse {
    public final BdpResponseBody body;
    public final int code;
    public final Map<String, Object> extraInfo;
    public final BdpNetHeaders headers;
    public final BdpRequestType libType;
    public final String message;
    public final BdpNetworkMetric metric;
    public final Throwable throwable;
    public final String url;

    public final BdpResponseBody getBody() {
        return this.body;
    }

    public final int getCode() {
        return this.code;
    }

    public final Map<String, Object> getExtraInfo() {
        return this.extraInfo;
    }

    public final BdpNetHeaders getHeaders() {
        return this.headers;
    }

    public final BdpRequestType getLibType() {
        return this.libType;
    }

    public final String getMessage() {
        return this.message;
    }

    public final BdpNetworkMetric getMetric() {
        return this.metric;
    }

    public final Throwable getThrowable() {
        return this.throwable;
    }

    public final String getUrl() {
        return this.url;
    }

    public final byte[] bytes() {
        BdpResponseBody bdpResponseBody = this.body;
        if (bdpResponseBody != null) {
            return bdpResponseBody.bytes();
        }
        return null;
    }

    public final String contentType() {
        BdpResponseBody bdpResponseBody = this.body;
        if (bdpResponseBody != null) {
            return bdpResponseBody.contentType();
        }
        return null;
    }

    public final JSONObject jsonBody() {
        BdpResponseBody bdpResponseBody = this.body;
        if (bdpResponseBody != null) {
            return bdpResponseBody.jsonBody();
        }
        return null;
    }

    public final String stringBody() {
        String strStringBody;
        BdpResponseBody bdpResponseBody = this.body;
        if (bdpResponseBody == null || (strStringBody = bdpResponseBody.stringBody()) == null) {
            return "";
        }
        return strStringBody;
    }

    public final long contentLength() {
        BdpResponseBody bdpResponseBody;
        Long contentLength = this.headers.getContentLength();
        if (contentLength != null || ((bdpResponseBody = this.body) != null && (contentLength = Long.valueOf(bdpResponseBody.contentLength())) != null)) {
            return contentLength.longValue();
        }
        return 0L;
    }

    public final boolean isSuccessful() {
        int i;
        if (this.throwable != null || 200 > (i = this.code) || i >= 300) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdpResponse(code=");
        sb.append(this.code);
        sb.append(", message='");
        sb.append(this.message);
        sb.append("', headers=");
        sb.append(this.headers);
        sb.append(", body=");
        sb.append(this.body);
        sb.append(", throwable=");
        sb.append(this.throwable);
        sb.append(", libType=");
        sb.append(this.libType);
        sb.append(", metric=");
        sb.append(this.metric);
        sb.append(", extraInfo=");
        sb.append(this.extraInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public BdpNetResponse(int i, String message, String url, BdpNetHeaders headers, BdpResponseBody bdpResponseBody, Throwable th, BdpRequestType libType, BdpNetworkMetric metric, Map<String, ? extends Object> extraInfo) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(libType, "libType");
        Intrinsics.checkNotNullParameter(metric, "metric");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        this.code = i;
        this.message = message;
        this.url = url;
        this.headers = headers;
        this.body = bdpResponseBody;
        this.throwable = th;
        this.libType = libType;
        this.metric = metric;
        this.extraInfo = extraInfo;
    }
}
