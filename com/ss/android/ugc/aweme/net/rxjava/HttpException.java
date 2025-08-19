package com.ss.android.ugc.aweme.net.rxjava;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;

/* loaded from: classes.dex */
public final class HttpException extends RuntimeException {
    public final transient SsResponse<?> a;
    public final int code;

    public int code() {
        return this.code;
    }

    public SsResponse<?> response() {
        return this.a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HttpException(SsResponse<?> ssResponse) {
        if (ssResponse != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HTTP ");
            sb.append(ssResponse.code());
            super(StringBuilderCache.release(sb));
            this.code = ssResponse.code();
            this.a = ssResponse;
            return;
        }
        throw new NullPointerException("response == null");
    }
}
