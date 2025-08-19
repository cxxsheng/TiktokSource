package com.bytedance.minigame.merge.appbase.service.protocol.hostRelated.entity;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class BaseResult {
    public Throwable throwable;
    public final ResultType type;

    public final Throwable getThrowable() {
        return this.throwable;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseResult(type=");
        sb.append(this.type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setThrowable(Throwable th) {
        this.throwable = th;
    }

    public BaseResult(ResultType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
    }
}
