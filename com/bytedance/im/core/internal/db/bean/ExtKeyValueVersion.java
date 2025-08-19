package com.bytedance.im.core.internal.db.bean;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ExtKeyValueVersion {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;

    public static final class Companion {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExtKeyValueVersion)) {
            return false;
        }
        ExtKeyValueVersion extKeyValueVersion = (ExtKeyValueVersion) obj;
        return Intrinsics.areEqual(this.LIZ, extKeyValueVersion.LIZ) && Intrinsics.areEqual(this.LIZIZ, extKeyValueVersion.LIZIZ) && this.LIZJ == extKeyValueVersion.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtKeyValueVersion(key=");
        sb.append(this.LIZ);
        sb.append(", value=");
        sb.append(this.LIZIZ);
        sb.append(", version=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        new Companion();
    }

    public ExtKeyValueVersion(String str, String value, long j) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = str;
        this.LIZIZ = value;
        this.LIZJ = j;
    }
}
