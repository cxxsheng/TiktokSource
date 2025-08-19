package com.bytedance.jedi.arch;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class Tuple2<A, B> {
    public final A LIZ;
    public final B LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Tuple2)) {
            return false;
        }
        Tuple2 tuple2 = (Tuple2) obj;
        return Intrinsics.areEqual(this.LIZ, tuple2.LIZ) && Intrinsics.areEqual(this.LIZIZ, tuple2.LIZIZ);
    }

    public final int hashCode() {
        A a = this.LIZ;
        int iHashCode = (a == null ? 0 : a.hashCode()) * 31;
        B b = this.LIZIZ;
        return iHashCode + (b != null ? b.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Tuple2(a=");
        sb.append(this.LIZ);
        sb.append(", b=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public Tuple2(A a, B b) {
        this.LIZ = a;
        this.LIZIZ = b;
    }
}
