package com.bytedance.locallife.model.response.exceptions;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes17.dex */
public class ApiException extends RuntimeException {
    public final int mErrorCode;

    public int getErrorCode() {
        return this.mErrorCode;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ApiException(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error_code = ");
        sb.append(i);
        super(StringBuilderCache.release(sb));
        this.mErrorCode = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ApiException(int i, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error_code = ");
        sb.append(i);
        super(StringBuilderCache.release(sb), th);
        this.mErrorCode = i;
    }
}
