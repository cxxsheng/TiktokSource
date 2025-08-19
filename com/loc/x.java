package com.loc;

import android.text.TextUtils;
import com.GlobalProxyLancet;

@bb(a = "a")
/* loaded from: classes41.dex */
public final class x {

    @bc(a = "a1", b = 6)
    public String a;

    @bc(a = "a2", b = 6)
    public String b;

    @bc(a = "a6", b = 2)
    public int c;

    @bc(a = "a3", b = 6)
    public String d;

    @bc(a = "a4", b = 6)
    public String e;

    @bc(a = "a5", b = 6)
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String[] l;

    public static class a {
        public String a;
        public String b;
        public String c;
        public String d;
        public boolean e = true;
        public String f = "standard";
        public String[] g;

        public a(String str, String str2, String str3) {
            this.a = str2;
            this.b = str2;
            this.d = str3;
            this.c = str;
        }

        public final a a(String str) {
            this.b = str;
            return this;
        }

        public final a a(String[] strArr) {
            if (strArr != null) {
                this.g = (String[]) strArr.clone();
            }
            return this;
        }

        public final x a() throws l {
            if (this.g != null) {
                return new x(this, (byte) 0);
            }
            throw new l("sdk packages is null");
        }
    }

    public x() {
        this.c = 1;
    }

    public x(a aVar) {
        this.c = 1;
        this.g = aVar.a;
        this.h = aVar.b;
        this.j = aVar.c;
        this.i = aVar.d;
        this.c = aVar.e ? 1 : 0;
        this.k = aVar.f;
        this.l = aVar.g;
        this.b = y.b(this.h);
        this.a = y.b(this.j);
        this.d = y.b(this.i);
        this.e = y.b(a(this.l));
        this.f = y.b(this.k);
    }

    public /* synthetic */ x(a aVar, byte b) {
        this(aVar);
    }

    public static String a(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            for (String str : strArr) {
                sb.append(str);
                sb.append(";");
            }
            return sb.toString();
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static String[] a(String str) {
        try {
            return str.split(";");
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public final String a() {
        if (TextUtils.isEmpty(this.j) && !TextUtils.isEmpty(this.a)) {
            this.j = y.c(this.a);
        }
        return this.j;
    }

    public final void a(boolean z) {
        this.c = z ? 1 : 0;
    }

    public final String b() {
        return this.g;
    }

    public final String c() {
        if (TextUtils.isEmpty(this.h) && !TextUtils.isEmpty(this.b)) {
            this.h = y.c(this.b);
        }
        return this.h;
    }

    public final String d() {
        if (TextUtils.isEmpty(this.k) && !TextUtils.isEmpty(this.f)) {
            this.k = y.c(this.f);
        }
        if (TextUtils.isEmpty(this.k)) {
            this.k = "standard";
        }
        return this.k;
    }

    public final boolean e() {
        return this.c == 1;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (x.class != obj.getClass()) {
            return false;
        }
        try {
            if (this.j.equals(((x) obj).j) && this.g.equals(((x) obj).g)) {
                if (this.h.equals(((x) obj).h)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public final String[] f() {
        String[] strArr = this.l;
        if ((strArr == null || strArr.length == 0) && !TextUtils.isEmpty(this.e)) {
            this.l = a(y.c(this.e));
        }
        return (String[]) this.l.clone();
    }
}
