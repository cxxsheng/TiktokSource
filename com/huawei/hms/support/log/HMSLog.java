package com.huawei.hms.support.log;

import O.O;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.base.log.a;
import com.huawei.hms.base.log.d;

/* loaded from: classes3.dex */
public class HMSLog {
    public static final a a = new a();

    public static boolean isErrorEnable() {
        return a.a(6);
    }

    public static boolean isInfoEnable() {
        return a.a(4);
    }

    public static boolean isWarnEnable() {
        return a.a(5);
    }

    public static String a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, context.getPackageName(), 16384);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("HMS-");
                sb.append(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName);
                sb.append("(");
                sb.append(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode);
                sb.append(")");
                return StringBuilderCache.release(sb);
            } catch (PackageManager.NameNotFoundException | RuntimeException unused) {
            }
        }
        return "HMS-[unknown-version]";
    }

    public static void d(String str, String str2) {
        a.a(3, str, str2);
    }

    public static void e(String str, String str2) {
        a.a(6, str, str2);
    }

    public static void i(String str, String str2) {
        a.a(4, str, str2);
    }

    public static void w(String str, String str2) {
        a.a(5, str, str2);
    }

    public static void setExtLogger(HMSExtLogger hMSExtLogger, boolean z) {
        if (hMSExtLogger != null) {
            d dVar = new d(hMSExtLogger);
            if (z) {
                a.a(dVar);
                return;
            } else {
                a.a().a(dVar);
                return;
            }
        }
        throw new IllegalArgumentException("extLogger is not able to be null");
    }

    public static void e(String str, String str2, Throwable th) {
        a.b(6, str, str2, th);
    }

    public static void init(Context context, int i, String str) {
        a aVar = a;
        aVar.a(context, i, str);
        aVar.a(str, O.C("============================================================================\n====== ", a(context), "\n============================================================================"));
    }

    public static void e(String str, long j, String str2) {
        a aVar = a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append(j);
        sb.append("] ");
        sb.append(str2);
        aVar.a(6, str, StringBuilderCache.release(sb));
    }

    public static void e(String str, long j, String str2, Throwable th) {
        a aVar = a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append(j);
        sb.append("] ");
        sb.append(str2);
        aVar.b(6, str, StringBuilderCache.release(sb), th);
    }
}
