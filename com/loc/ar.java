package com.loc;

import O.O;
import android.os.Build;

/* loaded from: classes41.dex */
public enum ar {
    MIUI(y.c("IeGlhb21p")),
    Flyme(y.c("IbWVpenU")),
    RH(y.c("IaHVhd2Vp")),
    ColorOS(y.c("Ib3Bwbw")),
    FuntouchOS(y.c("Idml2bw")),
    SmartisanOS(y.c("Mc21hcnRpc2Fu")),
    AmigoOS(y.c("IYW1pZ28")),
    EUI(y.c("IbGV0dg")),
    Sense(y.c("EaHRj")),
    LG(y.c("EbGdl")),
    Google(y.c("IZ29vZ2xl")),
    NubiaUI(y.c("IbnViaWE")),
    Other("");

    public String n;
    public int o;
    public String p;
    public String q;
    public String r = Build.MANUFACTURER;

    ar(String str) {
        this.n = str;
    }

    public final String a() {
        return this.n;
    }

    public final void a(int i) {
        this.o = i;
    }

    public final void a(String str) {
        this.p = str;
    }

    public final String b() {
        return this.p;
    }

    public final void b(String str) {
        this.q = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return O.C("ROM{name='", name(), "',versionCode=", Integer.valueOf(this.o), ", versionName='", this.q, "',ma=", this.n, "',manufacturer=", this.r, "'}");
    }
}
