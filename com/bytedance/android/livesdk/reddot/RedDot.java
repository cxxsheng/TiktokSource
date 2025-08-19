package com.bytedance.android.livesdk.reddot;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class RedDot implements Comparable<RedDot> {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public final int hashCode() {
        return (((this.a.hashCode() * 31) + this.b) * 31) + this.c;
    }

    @Override // java.lang.Comparable
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final int compareTo(RedDot other) {
        int i;
        Intrinsics.checkNotNullParameter(other, "other");
        if (Intrinsics.areEqual(this, other)) {
            return 0;
        }
        int i2 = other.e;
        int i3 = this.e;
        if (i2 == i3) {
            i = this.d - other.d;
        } else {
            i = i3 - i2;
        }
        if (i == 0) {
            return -1;
        }
        return i;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(RedDot.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdk.reddot.RedDot");
        RedDot redDot = (RedDot) obj;
        if (Intrinsics.areEqual(this.a, redDot.a) && this.b == redDot.b && this.c == redDot.c) {
            return true;
        }
        return false;
    }

    public RedDot(String name, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.a = name;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }
}
