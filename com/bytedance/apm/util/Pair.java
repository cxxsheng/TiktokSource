package com.bytedance.apm.util;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class Pair<F, S> {
    public F first;
    public S second;

    public int hashCode() {
        int iHashCode;
        F f = this.first;
        int iHashCode2 = 0;
        if (f == null) {
            iHashCode = 0;
        } else {
            iHashCode = f.hashCode();
        }
        S s = this.second;
        if (s != null) {
            iHashCode2 = s.hashCode();
        }
        return iHashCode ^ iHashCode2;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Pair{");
        sb.append(String.valueOf(this.first));
        sb.append(" ");
        sb.append(this.second);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        F f = pair.first;
        F f2 = this.first;
        if (f != f2 && (f == null || !f.equals(f2))) {
            return false;
        }
        S s = pair.second;
        S s2 = this.second;
        if (s != s2 && (s == null || !s.equals(s2))) {
            return false;
        }
        return true;
    }

    public Pair(F f, S s) {
        this.first = f;
        this.second = s;
    }

    public static <A, B> Pair<A, B> create(A a, B b) {
        return new Pair<>(a, b);
    }
}
