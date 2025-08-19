package com.bytedance.frameworks.baselib.network.http.exception;

import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.net.HttpURLConnection;
import java.net.URI;
import okhttp3.Request;

/* loaded from: classes41.dex */
public class HttpResponseException extends ClientProtocolException {
    public static final long serialVersionUID = -7186627969477257933L;
    public final String errorResponse;
    public final int statusCode;

    public String getErrorResponse() {
        return this.errorResponse;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public static String getPathFromUrlString(String str) {
        URI uriSafeCreateUri = UrlUtils.safeCreateUri(str);
        if (uriSafeCreateUri != null) {
            return uriSafeCreateUri.getPath();
        }
        return "";
    }

    public static String getPathFromHttpURLConnection(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null && httpURLConnection.getURL() != null && httpURLConnection.getURL().getPath() != null) {
            return httpURLConnection.getURL().getPath();
        }
        return "";
    }

    public static String getPathFromOk3Request(Request request) {
        if (request != null && request.url() != null) {
            return request.url().url().getPath();
        }
        return "";
    }

    public HttpResponseException(int i, String str) {
        super(str);
        this.statusCode = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HttpResponseException(int i, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str == null ? "" : str);
        sb.append(" ");
        sb.append(str2 == null ? "" : str2);
        super(StringBuilderCache.release(sb));
        this.statusCode = i;
        this.errorResponse = null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HttpResponseException(int i, String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str == null ? "" : str);
        sb.append(" ");
        sb.append(str2 == null ? "" : str2);
        super(StringBuilderCache.release(sb));
        this.statusCode = i;
        this.errorResponse = str3;
    }
}
