package com.bytedance.bdp.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class BaseResult {
    public Throwable LIZ;
    public final ResultType type;

    public final Throwable getThrowable() {
        return this.LIZ;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseResult(type=");
        sb.append(this.type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setThrowable(Throwable th) {
        this.LIZ = th;
    }

    public BaseResult(ResultType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
    }
}
