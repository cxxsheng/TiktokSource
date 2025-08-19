package com.bytedance.minigame.merge.appbase.service.protocol.file.entity;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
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

    public BaseResult(ResultType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
    }

    public final void setThrowable(Throwable th) {
        BdpLogger.e("FileService", th);
        this.throwable = th;
    }
}
