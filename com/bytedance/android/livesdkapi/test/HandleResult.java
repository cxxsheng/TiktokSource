package com.bytedance.android.livesdkapi.test;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class HandleResult {
    public static final Companion Companion = new Companion();
    public final boolean LIZ;
    public final String LIZIZ;
    public final Throwable LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HandleResult)) {
            return false;
        }
        HandleResult handleResult = (HandleResult) obj;
        return this.LIZ == handleResult.LIZ && Intrinsics.areEqual(this.LIZIZ, handleResult.LIZIZ) && Intrinsics.areEqual(this.LIZJ, handleResult.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Throwable th = this.LIZJ;
        return iHashCode + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HandleResult(success=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(", error=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getMessage() {
        return this.LIZIZ;
    }

    public final boolean getSuccess() {
        return this.LIZ;
    }

    public static final class Companion {
        @JvmStatic
        public final HandleResult error(Throwable th) {
            return new HandleResult(false, null, th);
        }

        @JvmStatic
        public final HandleResult success(String str) {
            return new HandleResult(true, str, null);
        }

        @JvmStatic
        public final HandleResult error(String str, Throwable th) {
            return new HandleResult(false, str, th);
        }
    }

    public HandleResult(boolean z, String str, Throwable th) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = th;
    }
}
