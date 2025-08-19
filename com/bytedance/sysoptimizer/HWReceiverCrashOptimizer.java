package com.bytedance.sysoptimizer;

import android.content.ContextWrapper;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;

/* loaded from: classes3.dex */
public class HWReceiverCrashOptimizer {
    public static volatile boolean sHasFix;

    public static void fix(ContextWrapper contextWrapper) {
        if (Build.VERSION.SDK_INT == 23) {
            synchronized (HWReceiverCrashOptimizer.class) {
                if (sHasFix) {
                    return;
                }
                sHasFix = true;
                try {
                    Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ContextImpl").getDeclaredField("mPackageInfo");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(contextWrapper.getBaseContext());
                    Field declaredField2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.LoadedApk").getDeclaredField("mReceiverResource");
                    declaredField2.setAccessible(true);
                    declaredField2.set(obj, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.sys2.HWReceiverCrashOptimizer", "fix", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }
}
