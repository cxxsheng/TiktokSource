package com.bytedance.bdp.appbase.meta.impl.pkgloader.ttapkgdecoder.utils;

import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes4.dex */
public class DecodeException extends Exception {
    public ErrorCode mErrorCode;

    public ErrorCode getErrorCode() {
        return this.mErrorCode;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DecodeException(ErrorCode errorCode, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ErrorCode: ");
        sb.append(errorCode);
        sb.append(", ");
        sb.append(th.getMessage());
        super(StringBuilderCache.release(sb), th);
        this.mErrorCode = errorCode;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DecodeException(ErrorCode errorCode, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ErrorCode: ");
        sb.append(errorCode.getCode());
        sb.append(", ");
        sb.append(str);
        super(StringBuilderCache.release(sb));
        this.mErrorCode = errorCode;
    }
}
