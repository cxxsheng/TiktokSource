package com.bytedance.retrofit2.rxjava2.adapter;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;

/* loaded from: classes.dex */
public final class HttpException extends RuntimeException {
    public final int code;
    public final transient SsResponse<?> response;

    public int code() {
        return this.code;
    }

    public SsResponse<?> response() {
        return this.response;
    }

    public HttpException(SsResponse<?> ssResponse) {
        super(getMessage(ssResponse));
        this.code = ssResponse.code();
        this.response = ssResponse;
    }

    public static String getMessage(SsResponse<?> ssResponse) {
        checkNotNull(ssResponse, "response == null");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HTTP ");
        sb.append(ssResponse.code());
        return StringBuilderCache.release(sb);
    }

    public static <T> T checkNotNull(T t2, String str) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(str);
    }
}
