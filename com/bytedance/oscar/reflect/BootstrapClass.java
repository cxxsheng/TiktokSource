package com.bytedance.oscar.reflect;

import X.C21713519re;
import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* loaded from: classes43.dex */
public final class BootstrapClass {
    public static final BootstrapClass LIZLLL = new BootstrapClass();
    public boolean LIZ;
    public Object LIZIZ;
    public Method LIZJ;

    public static native synchronized Object invoke(Object obj, String str, Object[] objArr);

    public final synchronized void LIZ(Context context) {
        if (this.LIZ) {
            return;
        }
        this.LIZ = true;
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            try {
                Class cls = (Class) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("forName", String.class), null, new Object[]{"dalvik.system.VMRuntime"});
                if (i >= 30) {
                    if (context != null) {
                        C21713519re c21713519re = new C21713519re();
                        c21713519re.LIZLLL = true;
                        c21713519re.LIZIZ(context, "reflect");
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("reflect");
                    }
                    this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke((Method) invoke(cls, "getRuntime", null), null, new Object[0]);
                    this.LIZJ = (Method) invoke(cls, "setHiddenApiExemptions", new Class[]{String[].class});
                } else {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
                    this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke((Method) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, cls, new Object[]{"getRuntime", null}), null, new Object[0]);
                    this.LIZJ = (Method) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, cls, new Object[]{"setHiddenApiExemptions", new Class[]{String[].class}});
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.os.ref24.BootstrapClass", "in", "java/lang/Throwable", ProfileManager.VERSION);
                LLog.LJIIIZ.getClass();
                LLog.LJFF("BootstrapClass", th, "reflect bootstrap failed:", new Object[0]);
            }
        }
    }
}
