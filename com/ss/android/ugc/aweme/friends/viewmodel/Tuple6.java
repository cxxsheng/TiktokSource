package com.ss.android.ugc.aweme.friends.viewmodel;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class Tuple6<A, B, C, D, E, F> implements Serializable {
    public final E fifth;
    public final A first;
    public final D fourth;
    public final B second;
    public final F sixth;
    public final C third;

    public final Tuple6<A, B, C, D, E, F> copy(A a, B b, C c, D d, E e, F f) {
        return new Tuple6<>(a, b, c, d, e, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Tuple6)) {
            return false;
        }
        Tuple6 tuple6 = (Tuple6) obj;
        return Intrinsics.areEqual(this.first, tuple6.first) && Intrinsics.areEqual(this.second, tuple6.second) && Intrinsics.areEqual(this.third, tuple6.third) && Intrinsics.areEqual(this.fourth, tuple6.fourth) && Intrinsics.areEqual(this.fifth, tuple6.fifth) && Intrinsics.areEqual(this.sixth, tuple6.sixth);
    }

    public int hashCode() {
        A a = this.first;
        int iHashCode = (a == null ? 0 : a.hashCode()) * 31;
        B b = this.second;
        int iHashCode2 = (iHashCode + (b == null ? 0 : b.hashCode())) * 31;
        C c = this.third;
        int iHashCode3 = (iHashCode2 + (c == null ? 0 : c.hashCode())) * 31;
        D d = this.fourth;
        int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        E e = this.fifth;
        int iHashCode5 = (iHashCode4 + (e == null ? 0 : e.hashCode())) * 31;
        F f = this.sixth;
        return iHashCode5 + (f != null ? f.hashCode() : 0);
    }

    public final E getFifth() {
        return this.fifth;
    }

    public final A getFirst() {
        return this.first;
    }

    public final D getFourth() {
        return this.fourth;
    }

    public final B getSecond() {
        return this.second;
    }

    public final F getSixth() {
        return this.sixth;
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
        sb.append(this.fourth);
        sb.append(", ");
        sb.append(this.fifth);
        sb.append(", ");
        sb.append(this.sixth);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public Tuple6(A a, B b, C c, D d, E e, F f) {
        this.first = a;
        this.second = b;
        this.third = c;
        this.fourth = d;
        this.fifth = e;
        this.sixth = f;
    }
}
