package com.bytedance.helios.binder.impl;

import X.InterfaceC1247650iSm;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes21.dex */
public final class BinderEvent implements InterfaceC1247650iSm {
    public final String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public final long g;
    public String h;
    public String i;
    public String j;
    public String k;
    public final Set<String> l;

    /* renamed from: m, reason: collision with root package name */
    public String f7558m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;

    public BinderEvent() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, Long.valueOf(this.g), this.h, this.i, this.j, this.k, this.l, this.f7558m, Boolean.valueOf(this.n), Boolean.valueOf(this.o), Boolean.valueOf(this.p), Boolean.valueOf(this.q)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BinderEvent) {
            return CheckNpe.checkEqual(((BinderEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    @Override // X.InterfaceC1247650iSm
    public final String getTag() {
        return "BinderEvent";
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BinderEvent:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public BinderEvent(Object obj) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.a = "SensitiveBinderException";
        this.b = "Sharing";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = jCurrentTimeMillis;
        this.h = "";
        this.i = "";
        this.j = "";
        this.k = "";
        this.l = linkedHashSet;
        this.f7558m = "";
        this.n = false;
        this.o = false;
        this.p = false;
        this.q = false;
    }
}
