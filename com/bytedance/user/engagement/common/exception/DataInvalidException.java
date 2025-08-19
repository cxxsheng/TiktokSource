package com.bytedance.user.engagement.common.exception;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class DataInvalidException extends Exception {
    public final String fieldName;
    public final String msg;

    public final String getMsg() {
        return this.msg;
    }

    public final String toErrorReason() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.fieldName);
        sb.append('-');
        sb.append(this.msg);
        return StringBuilderCache.release(sb);
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[DataInvalidException]fieldName is ");
        sb.append(this.fieldName);
        sb.append(", invalid reason:");
        sb.append(this.msg);
        return StringBuilderCache.release(sb);
    }

    public DataInvalidException(String fieldName, String msg) {
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.fieldName = fieldName;
        this.msg = msg;
    }
}
