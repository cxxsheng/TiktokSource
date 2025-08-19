package com.loc;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes41.dex */
public final class fc {
    public int a;
    public int b;
    public int c;
    public int d;
    public long e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public short f8247m;
    public boolean n;

    /* renamed from: t, reason: collision with root package name */
    public long f8248t;
    public int k = -113;
    public int o = 32767;
    public int p = UserPublishActiveness.INVALID_VALUE;
    public int q = UserPublishActiveness.INVALID_VALUE;
    public boolean r = true;
    public int s = 99;

    public fc(int i, boolean z) {
        this.l = i;
        this.n = z;
    }

    private String e() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.l);
        sb.append("#");
        sb.append(this.a);
        sb.append("#");
        sb.append(this.b);
        sb.append("#");
        sb.append(0L);
        sb.append("#");
        sb.append(a());
        return StringBuilderCache.release(sb);
    }

    private String f() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.l);
        sb.append("#");
        sb.append(this.h);
        sb.append("#");
        sb.append(this.i);
        sb.append("#");
        sb.append(this.j);
        return StringBuilderCache.release(sb);
    }

    public final long a() {
        return this.l == 5 ? this.e : this.d;
    }

    public final String b() {
        int i = this.l;
        if (i != 1) {
            if (i == 2) {
                return f();
            }
            if (i != 3 && i != 4 && i != 5) {
                return null;
            }
        }
        return e();
    }

    public final String c() {
        String strB = b();
        if (strB == null || strB.length() <= 0) {
            return "";
        }
        boolean z = this.r;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(z ? 1 : 0);
        sb.append("#");
        sb.append(strB);
        return StringBuilderCache.release(sb);
    }

    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final fc clone() {
        fc fcVar = new fc(this.l, this.n);
        fcVar.a = this.a;
        fcVar.b = this.b;
        fcVar.c = this.c;
        fcVar.d = this.d;
        fcVar.e = this.e;
        fcVar.f = this.f;
        fcVar.g = this.g;
        fcVar.h = this.h;
        fcVar.i = this.i;
        fcVar.j = this.j;
        fcVar.k = this.k;
        fcVar.f8247m = this.f8247m;
        fcVar.o = this.o;
        fcVar.p = this.p;
        fcVar.q = this.q;
        fcVar.r = this.r;
        fcVar.s = this.s;
        fcVar.f8248t = this.f8248t;
        return fcVar;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof fc)) {
            fc fcVar = (fc) obj;
            int i = fcVar.l;
            if (i != 1) {
                return i != 2 ? i != 3 ? i != 4 ? i == 5 && this.l == 5 && fcVar.c == this.c && fcVar.e == this.e && fcVar.q == this.q : this.l == 4 && fcVar.c == this.c && fcVar.d == this.d && fcVar.b == this.b : this.l == 3 && fcVar.c == this.c && fcVar.d == this.d && fcVar.b == this.b : this.l == 2 && fcVar.j == this.j && fcVar.i == this.i && fcVar.h == this.h;
            }
            if (this.l == 1 && fcVar.c == this.c && fcVar.d == this.d && fcVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode;
        int i;
        int iHashCode2 = String.valueOf(this.l).hashCode();
        if (this.l == 2) {
            iHashCode = String.valueOf(this.j).hashCode() + String.valueOf(this.i).hashCode();
            i = this.h;
        } else {
            iHashCode = String.valueOf(this.c).hashCode() + String.valueOf(this.d).hashCode();
            i = this.b;
        }
        return iHashCode2 + iHashCode + String.valueOf(i).hashCode();
    }
}
