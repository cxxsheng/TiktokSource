package com.ss.android.ugc.aweme.sticker.dispatcher.inteceptor;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class InterceptResult {
    public final boolean LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterceptResult)) {
            return false;
        }
        InterceptResult interceptResult = (InterceptResult) obj;
        return this.LIZ == interceptResult.LIZ && Intrinsics.areEqual(this.LIZIZ, interceptResult.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InterceptResult(intercept=");
        sb.append(this.LIZ);
        sb.append(", reason=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getIntercept() {
        return this.LIZ;
    }

    public final String getReason() {
        return this.LIZIZ;
    }

    public InterceptResult(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
