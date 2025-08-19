package com.bytedance.bdp.bdpbase.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes4.dex */
public class PackageUtil {
    public static String getApplicationName(Context context) {
        PackageManager packageManager;
        ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = null;
        try {
            packageManager = context.getApplicationContext().getPackageManager();
        } catch (PackageManager.NameNotFoundException e) {
            e = e;
            packageManager = null;
        }
        try {
            applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager, context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.pac1", "gapp2na", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            return (String) packageManager.getApplicationLabel(applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo);
        }
        return (String) packageManager.getApplicationLabel(applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo);
    }
}
