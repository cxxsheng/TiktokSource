package com.bytedance.retrofit2;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes27.dex */
public class HttpException extends RuntimeException {
    public final int code;
    public final String message;
    public final transient SsResponse<?> response;

    public int code() {
        return this.code;
    }

    public String message() {
        return this.message;
    }

    public SsResponse<?> response() {
        return this.response;
    }

    public HttpException(SsResponse<?> ssResponse) {
        super(getMessage(ssResponse));
        this.code = ssResponse.code();
        this.message = ssResponse.message();
        this.response = ssResponse;
    }

    public static String getMessage(SsResponse<?> ssResponse) {
        Utils.checkNotNull(ssResponse, "response == null");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HTTP ");
        sb.append(ssResponse.code());
        sb.append(" ");
        sb.append(ssResponse.message());
        return StringBuilderCache.release(sb);
    }
}
