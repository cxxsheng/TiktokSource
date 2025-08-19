package com.huawei.updatesdk.service.d.a;

import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public final class a {
    public static final String a = "a";
    public static String b = null;

    public static String a() {
        String str = b;
        if (str != null) {
            return str;
        }
        try {
            String packageName = com.huawei.updatesdk.a.b.a.a.a().b().getPackageName();
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(com.huawei.updatesdk.a.b.a.a.a().b().getPackageManager(), com.huawei.updatesdk.a.b.a.a.a().b().getPackageName(), 0);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(packageName);
                sb.append(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName);
                packageName = StringBuilderCache.release(sb);
            }
            String str2 = Build.BRAND;
            if (TextUtils.isEmpty(str2)) {
                str2 = "other";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(packageName);
            sb2.append("_");
            sb2.append(str2);
            a(StringBuilderCache.release(sb2));
            return b;
        } catch (Exception e) {
            String str3 = a;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getUserAgent() ");
            sb3.append(e.toString());
            com.huawei.updatesdk.a.a.b.a.a.a.d(str3, StringBuilderCache.release(sb3));
            return null;
        }
    }

    public static void a(String str) {
        b = str;
    }
}
