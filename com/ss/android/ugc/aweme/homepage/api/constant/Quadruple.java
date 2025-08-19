package com.ss.android.ugc.aweme.homepage.api.constant;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class Quadruple<A, B, C, D> implements Serializable {
    public final A first;
    public final D forth;
    public final B second;
    public final C third;

    public final Quadruple<A, B, C, D> copy(A a, B b, C c, D d) {
        return new Quadruple<>(a, b, c, d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Quadruple)) {
            return false;
        }
        Quadruple quadruple = (Quadruple) obj;
        return Intrinsics.areEqual(this.first, quadruple.first) && Intrinsics.areEqual(this.second, quadruple.second) && Intrinsics.areEqual(this.third, quadruple.third) && Intrinsics.areEqual(this.forth, quadruple.forth);
    }

    public int hashCode() {
        A a = this.first;
        int iHashCode = (a == null ? 0 : a.hashCode()) * 31;
        B b = this.second;
        int iHashCode2 = (iHashCode + (b == null ? 0 : b.hashCode())) * 31;
        C c = this.third;
        int iHashCode3 = (iHashCode2 + (c == null ? 0 : c.hashCode())) * 31;
        D d = this.forth;
        return iHashCode3 + (d != null ? d.hashCode() : 0);
    }

    public final A getFirst() {
        return this.first;
    }

    public final D getForth() {
        return this.forth;
    }

    public final B getSecond() {
        return this.second;
    }

    public final C getThird() {
        return this.third;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(this.first);
        sb.append(", ");
        sb.append(this.second);
        sb.append(", ");
        sb.append(this.third);
        sb.append(", ");
        sb.append(this.forth);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public Quadruple(A a, B b, C c, D d) {
        this.first = a;
        this.second = b;
        this.third = c;
        this.forth = d;
    }
}
