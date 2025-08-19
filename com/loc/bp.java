package com.loc;

import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.loc.bu;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;

/* loaded from: classes41.dex */
public final class bp {
    public static int a = 0;
    public static String b = "";
    public static HashMap<String, String> c;
    public static HashMap<String, String> d;
    public static HashMap<String, String> e;
    public static bp f;

    public interface a {
        URLConnection a();
    }

    public bp() {
        n.e();
    }

    public static int a(bu buVar, long j) {
        try {
            d(buVar);
            long jElapsedRealtime = j != 0 ? SystemClock.elapsedRealtime() - j : 0L;
            int iN = buVar.n();
            if (buVar.p() == bu.a.FIX || buVar.p() == bu.a.SINGLE) {
                return iN;
            }
            long j2 = iN;
            if (jElapsedRealtime < j2) {
                long j3 = j2 - jElapsedRealtime;
                if (j3 >= 1000) {
                    return (int) j3;
                }
            }
            return Math.min(1000, buVar.n());
        } catch (Throwable unused) {
            return 5000;
        }
    }

    public static bp a() {
        if (f == null) {
            f = new bp();
        }
        return f;
    }

    public static bv a(bu buVar) {
        return a(buVar, buVar.s());
    }

    public static bv a(bu buVar, bu.b bVar, int i) throws l {
        try {
            d(buVar);
            buVar.a(bVar);
            buVar.c(i);
            return new bs().a(buVar);
        } catch (l e2) {
            throw e2;
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            throw new l("未知的错误");
        }
    }

    public static bv a(bu buVar, boolean z) throws l {
        byte[] bArr;
        d(buVar);
        buVar.a(z ? bu.c.HTTPS : bu.c.HTTP);
        long jElapsedRealtime = 0;
        boolean z2 = false;
        if (b(buVar)) {
            boolean zC = c(buVar);
            try {
                jElapsedRealtime = SystemClock.elapsedRealtime();
                bv bvVarA = a(buVar, b(buVar, zC), d(buVar, zC));
                if (bvVarA != null && (bArr = bvVarA.a) != null && bArr.length > 0) {
                    return bvVarA;
                }
            } catch (l e2) {
                if ((e2.f() == 21 && buVar.p() == bu.a.INTERRUPT_IO) || !zC) {
                    throw e2;
                }
                z2 = true;
            }
        }
        try {
            return a(buVar, c(buVar, z2), a(buVar, jElapsedRealtime));
        } catch (l e3) {
            throw e3;
        }
    }

    public static bu.b b(bu buVar, boolean z) {
        if (buVar.p() == bu.a.FIX) {
            return bu.b.FIX_NONDEGRADE;
        }
        if (buVar.p() != bu.a.SINGLE && z) {
            return bu.b.FIRST_NONDEGRADE;
        }
        return bu.b.NEVER_GRADE;
    }

    public static boolean b(bu buVar) throws l {
        d(buVar);
        try {
            String strC = buVar.c();
            if (TextUtils.isEmpty(strC)) {
                return false;
            }
            String host = new URL(strC).getHost();
            if (!TextUtils.isEmpty(buVar.g())) {
                host = buVar.g();
            }
            return n.g(host);
        } catch (Throwable unused) {
            return true;
        }
    }

    public static bu.b c(bu buVar, boolean z) {
        return buVar.p() == bu.a.FIX ? z ? bu.b.FIX_DEGRADE_BYERROR : bu.b.FIX_DEGRADE_ONLY : z ? bu.b.DEGRADE_BYERROR : bu.b.DEGRADE_ONLY;
    }

    public static boolean c(bu buVar) throws l {
        d(buVar);
        if (!b(buVar)) {
            return true;
        }
        if (buVar.b().equals(buVar.c()) || buVar.p() == bu.a.SINGLE) {
            return false;
        }
        return n.h;
    }

    public static int d(bu buVar, boolean z) {
        try {
            d(buVar);
            int iN = buVar.n();
            int i = n.e;
            if (buVar.p() != bu.a.FIX) {
                if (buVar.p() != bu.a.SINGLE && iN >= i && z) {
                    return i;
                }
            }
            return iN;
        } catch (Throwable unused) {
            return 5000;
        }
    }

    public static void d(bu buVar) throws l {
        if (buVar == null) {
            throw new l("requeust is null");
        }
        if (buVar.b() == null || "".equals(buVar.b())) {
            throw new l("request url is empty");
        }
    }
}
