package com.bytedance.bdp.appbase.network.download;

import com.bytedance.bdp.appbase.network.BdpRequestType;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkMetric;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class BdpDownloadResponse {
    public final int code;
    public final long contentLength;
    public final String contentType;
    public final BdpNetHeaders headers;
    public final BdpRequestType libType;
    public final String message;
    public final BdpNetworkMetric metric;
    public final File targetFile;
    public final Throwable throwable;

    public final int getCode() {
        return this.code;
    }

    public final long getContentLength() {
        return this.contentLength;
    }

    public final String getContentType() {
        return this.contentType;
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

    public final File getTargetFile() {
        return this.targetFile;
    }

    public final Throwable getThrowable() {
        return this.throwable;
    }

    public final boolean isNetSuccessFul() {
        int i;
        if (this.throwable != null || 200 > (i = this.code) || i >= 300) {
            return false;
        }
        return true;
    }

    public final boolean isSuccessful() {
        File file;
        if (!isNetSuccessFul() || (file = this.targetFile) == null || !file.exists()) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdpDownloadResponse(code=");
        sb.append(this.code);
        sb.append(", message='");
        sb.append(this.message);
        sb.append("', targetFile=");
        sb.append(this.targetFile);
        sb.append(", headers=");
        sb.append(this.headers);
        sb.append(", contentType=");
        sb.append(this.contentType);
        sb.append(", contentLength=");
        sb.append(this.contentLength);
        sb.append(", throwable=");
        sb.append(this.throwable);
        sb.append(", libType=");
        sb.append(this.libType);
        sb.append(", metric=");
        sb.append(this.metric);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public BdpDownloadResponse(int i, String message, File file, BdpNetHeaders headers, String contentType, long j, Throwable th, BdpRequestType libType, BdpNetworkMetric metric) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(libType, "libType");
        Intrinsics.checkNotNullParameter(metric, "metric");
        this.code = i;
        this.message = message;
        this.targetFile = file;
        this.headers = headers;
        this.contentType = contentType;
        this.contentLength = j;
        this.throwable = th;
        this.libType = libType;
        this.metric = metric;
    }
}
