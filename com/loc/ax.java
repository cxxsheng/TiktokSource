package com.loc;

import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes41.dex */
public class ax {
    public static WeakReference<bx> a = null;
    public static boolean b = true;
    public static WeakReference<cq> c;
    public static WeakReference<cq> d;
    public static String[] e = new String[10];
    public static int f;
    public static boolean g;
    public static int h;
    public static x i;

    public static x a(String str) {
        List<x> listA = au.a();
        if (listA == null) {
            listA = new ArrayList();
        }
        if (str != null && !"".equals(str)) {
            for (x xVar : listA) {
                if (au.a(xVar.f(), str)) {
                    return xVar;
                }
            }
            if (str.contains("com.amap.api.col")) {
                try {
                    return y.a();
                } catch (l e2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
            if (str.contains("com.amap.co") || str.contains("com.amap.opensdk.co") || str.contains("com.amap.location")) {
                try {
                    x xVarB = y.b();
                    xVarB.a(true);
                    return xVarB;
                } catch (l e3) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ff A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x00f3 -> B:94:0x00f6). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(java.util.List<com.loc.x> r11) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.ax.a(java.util.List):java.lang.String");
    }

    public static void a(Context context) {
        String strA;
        List<x> listA = au.a();
        if (listA == null || listA.size() == 0 || (strA = a(listA)) == null || "".equals(strA) || i == null) {
            return;
        }
        a(context, i, 2, "ANR", strA);
    }

    public static void a(final Context context, final cq cqVar, final String str) {
        ct.a().b(new cu() { // from class: com.loc.ax.1
            public CallbackRunnable _d_p;

            @Override // com.loc.cu
            public final void a() {
                try {
                    synchronized (ax.class) {
                        bx bxVarA = cd.a(ax.a);
                        cd.a(context, bxVarA, str, 1000, 4096000, ProfileManager.VERSION);
                        bxVarA.f = cqVar;
                        if (bxVarA.g == null) {
                            bxVarA.g = new ch(new cg(context, new cl(), new bh(new bj(new bk())), "QImtleSI6IiVzIiwicGxhdGZvcm0iOiJhbmRyb2lkIiwiZGl1IjoiJXMiLCJhZGl1IjoiJXMiLCJwa2ciOiIlcyIsIm1vZGVsIjoiJXMiLCJhcHBuYW1lIjoiJXMiLCJhcHB2ZXJzaW9uIjoiJXMiLCJzeXN2ZXJzaW9uIjoiJXMi", m.f(context), p.k(), p.p(context), m.c(context), Build.MODEL, m.b(context), m.d(context), Build.VERSION.RELEASE));
                        }
                        bxVarA.h = 3600000;
                        by.a(bxVarA);
                    }
                } catch (Throwable th) {
                    aw.b(th, "lg", "pul");
                }
            }
        });
    }

    public static void a(Context context, x xVar, int i2, String str, String str2) {
        String str3;
        String strA = cd.a();
        String strA2 = cd.a(context, xVar);
        m.a(context);
        String strA3 = cd.a(strA2, strA, i2, str, str2);
        if (strA3 == null || "".equals(strA3)) {
            return;
        }
        String strB = t.b(str2);
        if (i2 == 1) {
            str3 = au.b;
        } else if (i2 == 2) {
            str3 = au.d;
        } else if (i2 != 0) {
            return;
        } else {
            str3 = au.c;
        }
        bx bxVarA = cd.a(a);
        cd.a(context, bxVarA, str3, 1000, 4096000, ProfileManager.VERSION);
        if (bxVarA.e == null) {
            bxVarA.e = new bg(new bh(new bj(new bk())));
        }
        try {
            by.a(strB, y.a(strA3.replaceAll("\n", "<br/>")), bxVarA);
        } catch (Throwable unused) {
        }
    }

    public static void a(Context context, Throwable th, int i2, String str, String str2) {
        String strA = y.a(th);
        x xVarA = a(strA);
        if (a(xVarA)) {
            String strReplaceAll = strA.replaceAll("\n", "<br/>");
            String string = th.toString();
            if (string == null || "".equals(string)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            if (str != null) {
                sb.append("class:");
                sb.append(str);
            }
            if (str2 != null) {
                sb.append(" method:");
                sb.append(str2);
                sb.append("$<br/>");
            }
            sb.append(strReplaceAll);
            a(context, xVarA, i2, string, sb.toString());
        }
    }

    public static void a(x xVar, Context context, String str, String str2) {
        if (!a(xVar) || str == null || "".equals(str)) {
            return;
        }
        a(context, xVar, 1, str, str2);
    }

    public static boolean a(x xVar) {
        return xVar != null && xVar.e();
    }

    public static String b() {
        StringBuilder sb = new StringBuilder();
        try {
            for (int i2 = f; i2 < 10; i2++) {
                sb.append(e[i2]);
            }
            for (int i3 = 0; i3 < f; i3++) {
                sb.append(e[i3]);
            }
        } catch (Throwable th) {
            aw.b(th, "alg", "gLI");
        }
        return sb.toString();
    }

    public static void b(Context context) {
        co coVar = new co(b);
        b = false;
        a(context, coVar, au.c);
    }

    public static void c(Context context) {
        WeakReference<cq> weakReference = c;
        if (weakReference == null || weakReference.get() == null) {
            c = new WeakReference<>(new cp(context, 3600000, "hKey", new cr(context)));
        }
        a(context, c.get(), au.d);
    }

    public static void d(Context context) {
        WeakReference<cq> weakReference = d;
        if (weakReference == null || weakReference.get() == null) {
            d = new WeakReference<>(new cp(context, 3600000, "gKey", new cr(context)));
        }
        a(context, d.get(), au.b);
    }
}
