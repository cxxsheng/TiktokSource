package com.bytedance.bdp.app.miniapp.pkg.base;

import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ReaderException extends Exception {
    public final ErrorCode errorCode;

    public final ErrorCode getErrorCode() {
        return this.errorCode;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ReaderException(ErrorCode errorCode, String msg) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ErrorCode: ");
        sb.append(errorCode.getCode());
        sb.append(',');
        sb.append(msg);
        super(StringBuilderCache.release(sb));
        this.errorCode = errorCode;
    }
}
