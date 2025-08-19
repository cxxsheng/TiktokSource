package com.xiaomi.push;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class q {
    public static Context a;

    /* renamed from: a, reason: collision with other field name */
    public static String f952a;

    /* renamed from: a, reason: collision with other method in class */
    public static Context m1712a() {
        return a;
    }

    public static String b() {
        String strA = p.a("ro.build.version.emui", "");
        f952a = strA;
        return strA;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1714a() {
        return TextUtils.equals((String) av.a("android.os.SystemProperties", FetchV3Method.METHOD_GET, "sys.boot_completed"), ProfileManager.VERSION);
    }

    /* renamed from: b, reason: collision with other method in class */
    public static boolean m1716b() {
        try {
            return a(null, "miui.os.Build").getField("IS_GLOBAL_BUILD").getBoolean(Boolean.FALSE);
        } catch (ClassNotFoundException unused) {
            com.xiaomi.channel.commonutils.logger.b.d("miui.os.Build ClassNotFound");
            return false;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return false;
        }
    }

    public static int a() {
        try {
            Class<?> clsA = a(null, "miui.os.Build");
            if (clsA.getField("IS_STABLE_VERSION").getBoolean(null)) {
                return 3;
            }
            if (clsA.getField("IS_DEVELOPMENT_VERSION").getBoolean(null)) {
                return 2;
            }
            return 1;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String c() {
        String strA = p.a("ro.build.version.opporom", "");
        if (!TextUtils.isEmpty(strA) && !strA.startsWith("ColorOS_")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ColorOS_");
            sb.append(strA);
            f952a = StringBuilderCache.release(sb);
        }
        return f952a;
    }

    public static String d() {
        String strA = p.a("ro.vivo.os.version", "");
        if (!TextUtils.isEmpty(strA) && !strA.startsWith("FuntouchOS_")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FuntouchOS_");
            sb.append(strA);
            f952a = StringBuilderCache.release(sb);
        }
        return f952a;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0052 A[PHI: r1
      0x0052: PHI (r1v1 java.lang.String) = (r1v0 java.lang.String), (r1v2 java.lang.String), (r1v3 java.lang.String) binds: [B:11:0x0019, B:13:0x0023, B:15:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: a, reason: collision with other method in class */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized java.lang.String m1713a() {
        /*
            java.lang.Class<com.xiaomi.push.q> r4 = com.xiaomi.push.q.class
            monitor-enter(r4)
            java.lang.String r0 = com.xiaomi.push.q.f952a     // Catch: java.lang.Throwable -> L56
            if (r0 == 0) goto L9
            monitor-exit(r4)
            return r0
        L9:
            java.lang.String r3 = android.os.Build.VERSION.INCREMENTAL     // Catch: java.lang.Throwable -> L56
            int r0 = a()     // Catch: java.lang.Throwable -> L56
            if (r0 > 0) goto L4f
            java.lang.String r1 = b()     // Catch: java.lang.Throwable -> L56
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L56
            if (r0 == 0) goto L52
            java.lang.String r1 = c()     // Catch: java.lang.Throwable -> L56
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L56
            if (r0 == 0) goto L52
            java.lang.String r1 = d()     // Catch: java.lang.Throwable -> L56
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L56
            if (r0 == 0) goto L52
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L56
            java.lang.String r1 = "ro.product.brand"
            java.lang.String r0 = "Android"
            java.lang.String r0 = com.xiaomi.push.p.a(r1, r0)     // Catch: java.lang.Throwable -> L56
            r2.append(r0)     // Catch: java.lang.Throwable -> L56
            java.lang.String r0 = "_"
            r2.append(r0)     // Catch: java.lang.Throwable -> L56
            r2.append(r3)     // Catch: java.lang.Throwable -> L56
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)     // Catch: java.lang.Throwable -> L56
            java.lang.String r3 = java.lang.String.valueOf(r0)     // Catch: java.lang.Throwable -> L56
        L4f:
            com.xiaomi.push.q.f952a = r3     // Catch: java.lang.Throwable -> L56
            goto L54
        L52:
            r3 = r1
            goto L4f
        L54:
            monitor-exit(r4)
            return r3
        L56:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.q.m1713a():java.lang.String");
    }

    public static void a(Context context) {
        a = context.getApplicationContext();
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1715a(Context context) {
        try {
            if ((context.getApplicationInfo().flags & 2) == 0) {
                return false;
            }
            return true;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return false;
        }
    }

    public static Class<?> a(Context context, String str) throws ClassNotFoundException {
        boolean z;
        if (str != null && str.trim().length() != 0) {
            if (context != null) {
                z = true;
            } else {
                z = false;
            }
            if (z && Build.VERSION.SDK_INT >= 29) {
                try {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(context.getClassLoader(), str);
                } catch (Throwable unused) {
                }
            }
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.m1119a(String.format("loadClass fail hasContext= %s, errMsg = %s", Boolean.valueOf(z), th.getLocalizedMessage()));
                throw new ClassNotFoundException("loadClass fail ", th);
            }
        }
        throw new ClassNotFoundException("class is empty");
    }
}
