package com.loc;

import com.amap.api.location.AMapLocation;

@bb(a = "c")
/* loaded from: classes41.dex */
public class fm {

    @bc(a = "a2", b = 6)
    public String a;

    @bc(a = "a3", b = 5)
    public long b;

    @bc(a = "a4", b = 6)
    public String c;
    public AMapLocation d;

    public final AMapLocation a() {
        return this.d;
    }

    public final void a(long j) {
        this.b = j;
    }

    public final void a(AMapLocation aMapLocation) {
        this.d = aMapLocation;
    }

    public final void a(String str) {
        this.c = str;
    }

    public final String b() {
        return this.c;
    }

    public final void b(String str) {
        this.a = str;
    }

    public final String c() {
        return this.a;
    }

    public final long d() {
        return this.b;
    }
}
