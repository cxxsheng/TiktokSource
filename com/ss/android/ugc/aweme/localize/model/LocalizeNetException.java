package com.ss.android.ugc.aweme.localize.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LocalizeNetException extends RuntimeException {
    public final int httpCode;
    public final String msg;

    public final int getHttpCode() {
        return this.httpCode;
    }

    public final String getMsg() {
        return this.msg;
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code:");
        sb.append(this.httpCode);
        sb.append(", msg:");
        sb.append(this.msg);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizeNetException(String msg, int i) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.msg = msg;
        this.httpCode = i;
    }
}
