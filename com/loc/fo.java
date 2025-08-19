package com.loc;

import O.O;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import java.net.URL;
import java.util.ArrayList;
import org.json.JSONArray;

/* loaded from: classes41.dex */
public final class fo {
    public static int a = 1;
    public static int b = 2;
    public static fo e;
    public long c;
    public boolean d;
    public Context j;
    public String k;
    public ArrayList<String> f = new ArrayList<>();
    public ev g = new ev();
    public ev h = new ev();
    public long i = 120000;
    public boolean l = false;

    public fo(Context context) {
        this.j = context;
    }

    public static synchronized fo a(Context context) {
        if (e == null) {
            e = new fo(context);
        }
        return e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ev b(int i) {
        return i == b ? this.h : this.g;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0017 A[Catch: all -> 0x008d, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0009, B:10:0x000f, B:12:0x0017, B:20:0x0031, B:22:0x004b, B:23:0x007f), top: B:29:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004b A[Catch: all -> 0x008d, LOOP:0: B:21:0x0049->B:22:0x004b, LOOP_END, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0009, B:10:0x000f, B:12:0x0017, B:20:0x0031, B:22:0x004b, B:23:0x007f), top: B:29:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized void b(boolean r10, final int r11) {
        /*
            r9 = this;
            monitor-enter(r9)
            if (r10 != 0) goto Lf
            boolean r0 = com.loc.fu.p()     // Catch: java.lang.Throwable -> L8d
            if (r0 != 0) goto Lf
            boolean r0 = r9.l     // Catch: java.lang.Throwable -> L8d
            if (r0 == 0) goto Lf
            monitor-exit(r9)
            return
        Lf:
            long r3 = r9.c     // Catch: java.lang.Throwable -> L8d
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L31
            long r7 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L8d
            long r5 = r9.c     // Catch: java.lang.Throwable -> L8d
            long r3 = r7 - r5
            long r1 = r9.i     // Catch: java.lang.Throwable -> L8d
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L27
            monitor-exit(r9)
            return
        L27:
            long r7 = r7 - r5
            r1 = 60000(0xea60, double:2.9644E-319)
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 >= 0) goto L31
            monitor-exit(r9)
            return
        L31:
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L8d
            r9.c = r0     // Catch: java.lang.Throwable -> L8d
            r0 = 1
            r9.l = r0     // Catch: java.lang.Throwable -> L8d
            java.lang.Thread r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.currentThread()     // Catch: java.lang.Throwable -> L8d
            java.lang.StackTraceElement[] r6 = r0.getStackTrace()     // Catch: java.lang.Throwable -> L8d
            java.lang.StringBuffer r5 = new java.lang.StringBuffer     // Catch: java.lang.Throwable -> L8d
            r5.<init>()     // Catch: java.lang.Throwable -> L8d
            int r4 = r6.length     // Catch: java.lang.Throwable -> L8d
            r3 = 0
        L49:
            if (r3 >= r4) goto L7f
            r2 = r6[r3]     // Catch: java.lang.Throwable -> L8d
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L8d
            java.lang.String r0 = r2.getClassName()     // Catch: java.lang.Throwable -> L8d
            r1.append(r0)     // Catch: java.lang.Throwable -> L8d
            java.lang.String r0 = "("
            r1.append(r0)     // Catch: java.lang.Throwable -> L8d
            java.lang.String r0 = r2.getMethodName()     // Catch: java.lang.Throwable -> L8d
            r1.append(r0)     // Catch: java.lang.Throwable -> L8d
            java.lang.String r0 = ":"
            r1.append(r0)     // Catch: java.lang.Throwable -> L8d
            int r0 = r2.getLineNumber()     // Catch: java.lang.Throwable -> L8d
            r1.append(r0)     // Catch: java.lang.Throwable -> L8d
            java.lang.String r0 = "),"
            r1.append(r0)     // Catch: java.lang.Throwable -> L8d
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L8d
            r5.append(r0)     // Catch: java.lang.Throwable -> L8d
            int r3 = r3 + 1
            goto L49
        L7f:
            com.loc.ct r1 = com.loc.ct.a()     // Catch: java.lang.Throwable -> L8d
            com.loc.fo$1 r0 = new com.loc.fo$1     // Catch: java.lang.Throwable -> L8d
            r0.<init>()     // Catch: java.lang.Throwable -> L8d
            r1.b(r0)     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r9)
            return
        L8d:
            r0 = move-exception
            monitor-exit(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.fo.b(boolean, int):void");
    }

    public static boolean b(String[] strArr, String[] strArr2) {
        if (strArr == null || strArr.length == 0 || strArr2 == null || strArr2.length == 0 || strArr.length != strArr2.length) {
            return false;
        }
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (!strArr[i].equals(strArr2[i])) {
                return false;
            }
        }
        return true;
    }

    public static String[] b(JSONArray jSONArray, int i) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return new String[0];
        }
        int length = jSONArray.length();
        String[] strArr = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            String string = JSONArrayProtectorUtils.getString(jSONArray, i2);
            if (!TextUtils.isEmpty(string)) {
                if (i == b) {
                    string = O.C("[", string, "]");
                }
                strArr[i2] = string;
            }
        }
        return strArr;
    }

    public static String c(int i) {
        return i == b ? "last_ip_6" : "last_ip_4";
    }

    private void d(int i) {
        if (b(i).d()) {
            SharedPreferences.Editor editorA = gc.a(this.j, "cbG9jaXA");
            gc.a(editorA, c(i));
            gc.a(editorA);
            b(i).a(false);
        }
    }

    private String e(int i) {
        String str;
        int i2 = 0;
        b(false, i);
        String[] strArrA = b(i).a();
        if (strArrA == null || strArrA.length <= 0) {
            g(i);
            return b(i).b();
        }
        int length = strArrA.length;
        while (true) {
            if (i2 >= length) {
                str = null;
                break;
            }
            str = strArrA[i2];
            if (!this.f.contains(str)) {
                break;
            }
            i2++;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        b(i).a(str);
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(int i) {
        if (b(i).a() == null || b(i).a().length <= 0) {
            return;
        }
        String str = b(i).a()[0];
        if (str.equals(this.k) || this.f.contains(str)) {
            return;
        }
        this.k = str;
        SharedPreferences.Editor editorA = gc.a(this.j, "cbG9jaXA");
        gc.a(editorA, c(i), str);
        gc.a(editorA);
    }

    private void g(int i) {
        String strA = gc.a(this.j, "cbG9jaXA", c(i), (String) null);
        if (TextUtils.isEmpty(strA) || this.f.contains(strA)) {
            return;
        }
        b(i).a(strA);
        b(i).b(strA);
        b(i).a(true);
    }

    public final String a(fr frVar, int i) {
        try {
            if (fu.q() && frVar != null) {
                String strB = frVar.b();
                String host = new URL(strB).getHost();
                if (!"http://abroad.apilocate.amap.com/mobile/binary".equals(strB) && !"abroad.apilocate.amap.com".equals(host)) {
                    String str = "apilocate.amap.com".equalsIgnoreCase(host) ? "httpdns.apilocate.amap.com" : host;
                    if (!n.g(str)) {
                        return null;
                    }
                    String strE = e(i);
                    if (!TextUtils.isEmpty(strE)) {
                        frVar.d(strB.replace(host, strE));
                        frVar.a().put("host", str);
                        frVar.e(str);
                        frVar.a(i == b);
                        return strE;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public final void a(int i) {
        if (b(i).e()) {
            d(i);
            return;
        }
        this.f.add(b(i).b());
        d(i);
        b(true, i);
    }

    public final void a(boolean z, int i) {
        b(i).b(z);
        if (z) {
            String strC = b(i).c();
            String strB = b(i).b();
            if (TextUtils.isEmpty(strB) || strB.equals(strC)) {
                return;
            }
            SharedPreferences.Editor editorA = gc.a(this.j, "cbG9jaXA");
            gc.a(editorA, c(i), strB);
            gc.a(editorA);
        }
    }
}
