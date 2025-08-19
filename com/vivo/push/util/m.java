package com.vivo.push.util;

import O.O;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Method;
import java.util.regex.Matcher;

/* loaded from: classes37.dex */
public final class m {
    public static Method f;
    public static final boolean a = ag.b("ro.vivo.product.overseas", "no").equals("yes");
    public static final boolean b = b("rom_1.0");
    public static final boolean c = b("rom_2.0");
    public static final boolean d = b("rom_2.5");
    public static final boolean e = b("rom_3.0");
    public static String g = null;
    public static String h = null;

    public static boolean b() {
        String str = Build.MANUFACTURER;
        if (TextUtils.isEmpty(str)) {
            t.d("Device", "Build.MANUFACTURER is null");
            return false;
        }
        t.d("Device", O.C("Build.MANUFACTURER is ", str));
        if (!str.toLowerCase().contains("bbk") && !str.toLowerCase().startsWith("vivo")) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0077 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0079 A[Catch: all -> 0x0089, TRY_ENTER, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0008, B:8:0x000c, B:9:0x0053, B:10:0x005a, B:14:0x0079), top: B:23:0x0003, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized java.lang.String a() {
        /*
            java.lang.Class<com.vivo.push.util.m> r8 = com.vivo.push.util.m.class
            monitor-enter(r8)
            java.lang.String r0 = com.vivo.push.util.m.g     // Catch: java.lang.Throwable -> L89
            r5 = 0
            if (r0 != 0) goto L5a
            java.lang.String r0 = com.vivo.push.util.m.h     // Catch: java.lang.Throwable -> L89
            if (r0 != 0) goto L5a
            java.lang.String r0 = "android.os.SystemProperties"
            java.lang.Class r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L89
            java.lang.String r2 = "get"
            r6 = 2
            java.lang.Class[] r1 = new java.lang.Class[r6]     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L89
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            r4 = 0
            r1[r4] = r0     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L89
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            r3 = 1
            r1[r3] = r0     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L89
            java.lang.reflect.Method r0 = r7.getDeclaredMethod(r2, r1)     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L89
            com.vivo.push.util.m.f = r0     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L89
            r0.setAccessible(r3)     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L89
            java.lang.reflect.Method r2 = com.vivo.push.util.m.f     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L89
            java.lang.Object[] r1 = new java.lang.Object[r6]     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L89
            java.lang.String r0 = "ro.vivo.rom"
            r1[r4] = r0     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L89
            java.lang.String r0 = "@><@"
            r1[r3] = r0     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L89
            java.lang.Object r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r5, r1)     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L89
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L89
            com.vivo.push.util.m.g = r0     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L89
            java.lang.reflect.Method r2 = com.vivo.push.util.m.f     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L89
            java.lang.Object[] r1 = new java.lang.Object[r6]     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L89
            java.lang.String r0 = "ro.vivo.rom.version"
            r1[r4] = r0     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L89
            java.lang.String r0 = "@><@"
            r1[r3] = r0     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L89
            java.lang.Object r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r5, r1)     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L89
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L89
            com.vivo.push.util.m.h = r0     // Catch: java.lang.Exception -> L53 java.lang.Throwable -> L89
            goto L5a
        L53:
            java.lang.String r1 = "Device"
            java.lang.String r0 = "getRomCode error"
            com.vivo.push.util.t.b(r1, r0)     // Catch: java.lang.Throwable -> L89
        L5a:
            java.lang.String r4 = "Device"
            java.lang.String r3 = "sRomProperty1 : "
            java.lang.String r2 = com.vivo.push.util.m.g     // Catch: java.lang.Throwable -> L89
            java.lang.String r1 = " ; sRomProperty2 : "
            java.lang.String r0 = com.vivo.push.util.m.h     // Catch: java.lang.Throwable -> L89
            java.lang.String r0 = O.O.C(r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L89
            com.vivo.push.util.t.d(r4, r0)     // Catch: java.lang.Throwable -> L89
            java.lang.String r0 = com.vivo.push.util.m.g     // Catch: java.lang.Throwable -> L89
            java.lang.String r1 = a(r0)     // Catch: java.lang.Throwable -> L89
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L89
            if (r0 != 0) goto L79
            monitor-exit(r8)
            return r1
        L79:
            java.lang.String r0 = com.vivo.push.util.m.h     // Catch: java.lang.Throwable -> L89
            java.lang.String r1 = a(r0)     // Catch: java.lang.Throwable -> L89
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L89
            if (r0 != 0) goto L87
            monitor-exit(r8)
            return r1
        L87:
            monitor-exit(r8)
            return r5
        L89:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.push.util.m.a():java.lang.String");
    }

    public static boolean b(String str) {
        String strB = ag.b("ro.vivo.rom", "");
        String strB2 = ag.b("ro.vivo.rom.version", "");
        t.d("Device", O.C("ro.vivo.rom = ", strB, " ; ro.vivo.rom.version = ", strB2));
        if (strB == null || !strB.contains(str)) {
            if (strB2 != null && strB2.contains(str)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static String a(String str) {
        String strSubstring;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("rom_([\\d]*).?([\\d]*)", 2).matcher(str);
        if (!matcher.find()) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(matcher.group(1));
        if (TextUtils.isEmpty(matcher.group(2))) {
            strSubstring = "0";
        } else {
            strSubstring = matcher.group(2).substring(0, 1);
        }
        sb.append(strSubstring);
        return StringBuilderCache.release(sb);
    }

    public static String a(String str, String str2) {
        String str3;
        try {
            str3 = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").getMethod(FetchV3Method.METHOD_GET, String.class), null, new Object[]{str});
        } catch (Exception e2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            str3 = str2;
        }
        if (str3 != null && str3.length() != 0) {
            return str3;
        }
        return str2;
    }
}
