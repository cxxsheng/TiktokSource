package com.loc;

import android.text.TextUtils;
import com.loc.bp;
import java.net.Proxy;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public abstract class bu {
    public boolean a;
    public String d;
    public boolean e;
    public boolean f;
    public Proxy n;
    public bp.a o;
    public int l = 20000;

    /* renamed from: m, reason: collision with root package name */
    public int f8226m = 20000;
    public int b = 20000;
    public boolean c = true;
    public a g = a.NORMAL;
    public b h = b.FIRST_NONDEGRADE;

    public enum a {
        NORMAL(0),
        INTERRUPT_IO(1),
        NEVER(2),
        FIX(3),
        SINGLE(4);

        public int f;

        a(int i) {
            this.f = i;
        }
    }

    public enum b {
        FIRST_NONDEGRADE(0),
        NEVER_GRADE(1),
        DEGRADE_BYERROR(2),
        DEGRADE_ONLY(3),
        FIX_NONDEGRADE(4),
        FIX_DEGRADE_BYERROR(5),
        FIX_DEGRADE_ONLY(6);

        public int h;

        b(int i2) {
            this.h = i2;
        }

        public final int a() {
            return this.h;
        }

        public final boolean b() {
            int i2 = this.h;
            return i2 == FIRST_NONDEGRADE.h || i2 == NEVER_GRADE.h || i2 == FIX_NONDEGRADE.h;
        }

        public final boolean c() {
            int i2 = this.h;
            return i2 == DEGRADE_BYERROR.h || i2 == DEGRADE_ONLY.h || i2 == FIX_DEGRADE_BYERROR.h || i2 == FIX_DEGRADE_ONLY.h;
        }

        public final boolean d() {
            int i2 = this.h;
            return i2 == DEGRADE_BYERROR.h || i2 == FIX_DEGRADE_BYERROR.h;
        }

        public final boolean e() {
            return this.h == NEVER_GRADE.h;
        }
    }

    public enum c {
        HTTP(0),
        HTTPS(1);

        public int c;

        c(int i) {
            this.c = i;
        }
    }

    public static String a(Map<String, String> map) {
        String strC = null;
        if (map == null) {
            return null;
        }
        try {
            if (!map.containsKey("platinfo")) {
                return null;
            }
            strC = c(map.get("platinfo"));
            return strC;
        } catch (Throwable th) {
            at.a(th, "ht", "pnfh");
            return strC;
        }
    }

    private String b(String str) {
        byte[] bArrD = d();
        if (bArrD == null || bArrD.length == 0) {
            return str;
        }
        Map<String, String> mapE = e();
        HashMap<String, String> map = bp.e;
        if (map != null) {
            if (mapE != null) {
                mapE.putAll(map);
            } else {
                mapE = map;
            }
        } else if (mapE == null) {
            return str;
        }
        String strA = bs.a(mapE);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append("?");
        stringBuffer.append(strA);
        return stringBuffer.toString();
    }

    public static String c(String str) {
        String str2;
        String strTrim = "";
        try {
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = str.split("&");
                if (strArrSplit.length > 1) {
                    int length = strArrSplit.length;
                    int i = 0;
                    String str3 = "";
                    while (true) {
                        if (i >= length) {
                            str2 = "";
                            break;
                        }
                        str2 = strArrSplit[i];
                        if (str2.contains("sdkversion")) {
                            str3 = str2;
                        }
                        if (str2.contains("product")) {
                            break;
                        }
                        i++;
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        String[] strArrSplit2 = str2.split("=");
                        if (strArrSplit2.length > 1) {
                            strTrim = strArrSplit2[1].trim();
                            if (!TextUtils.isEmpty(str3) && TextUtils.isEmpty(ah.a(strTrim))) {
                                String[] strArrSplit3 = str3.split("=");
                                if (strArrSplit3.length > 1) {
                                    ah.a(strTrim, strArrSplit3[1].trim());
                                    return strTrim;
                                }
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            at.a(th, "ht", "pnfp");
        }
        return strTrim;
    }

    public abstract Map<String, String> a();

    public final void a(int i) {
        this.l = i;
    }

    public final void a(a aVar) {
        this.g = aVar;
    }

    public final void a(b bVar) {
        this.h = bVar;
    }

    public final void a(c cVar) {
        this.f = cVar == c.HTTPS;
    }

    public final void a(String str) {
        this.d = str;
    }

    public final void a(Proxy proxy) {
        this.n = proxy;
    }

    public final void a(boolean z) {
        this.e = z;
    }

    public abstract String b();

    public final void b(int i) {
        this.f8226m = i;
    }

    public String c() {
        return b();
    }

    public final void c(int i) {
        this.b = i;
    }

    public String c_() {
        return "";
    }

    public byte[] d() {
        return null;
    }

    public abstract Map<String, String> e();

    public String g() {
        return "";
    }

    public boolean h() {
        return this.c;
    }

    public final String l() {
        return b(b());
    }

    public final String m() {
        return b(c());
    }

    public final int n() {
        return this.l;
    }

    public final Proxy o() {
        return this.n;
    }

    public final a p() {
        return this.g;
    }

    public final boolean q() {
        return this.a;
    }

    public final void r() {
        this.a = true;
    }

    public final boolean s() {
        return this.f;
    }

    public final bp.a t() {
        return this.o;
    }

    public final b u() {
        return this.h;
    }

    public final int v() {
        return this.b;
    }

    public final void w() {
        this.c = false;
    }

    public final String x() {
        return this.d;
    }

    public final boolean y() {
        return this.e;
    }

    public final String z() {
        String strC_;
        try {
            strC_ = c_();
            try {
                if (TextUtils.isEmpty(strC_)) {
                    return this.a ? c(((bq) this).j()) : a(a());
                }
            } catch (Throwable th) {
                th = th;
                at.a(th, "ht", "pnfr");
                return strC_;
            }
        } catch (Throwable th2) {
            th = th2;
            strC_ = "";
        }
        return strC_;
    }
}
