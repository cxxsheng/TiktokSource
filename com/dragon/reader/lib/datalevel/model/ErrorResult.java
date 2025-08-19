package com.dragon.reader.lib.datalevel.model;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ErrorResult extends Result {
    public final Throwable throwable;

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ErrorResult) && Intrinsics.areEqual(this.throwable, ((ErrorResult) obj).throwable);
        }
        return true;
    }

    public final int hashCode() {
        Throwable th = this.throwable;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    public final Throwable getThrowable() {
        return this.throwable;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Error = ");
        sb.append(Log.getStackTraceString(this.throwable));
        return StringBuilderCache.release(sb);
    }

    public ErrorResult(Throwable th) {
        super(false);
        this.throwable = th;
    }
}
