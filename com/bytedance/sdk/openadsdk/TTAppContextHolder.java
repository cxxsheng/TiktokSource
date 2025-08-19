package com.bytedance.sdk.openadsdk;

import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.openadsdk.api.fo;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class TTAppContextHolder {
    public static volatile Context yv;

    public static class yv {
        public static volatile Application yv;

        public static Application yv() {
            return yv;
        }

        static {
            try {
                Object objFo = fo();
                yv = (Application) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(objFo.getClass().getMethod("getApplication", new Class[0]), objFo, new Object[0]);
                fo.b("MyApplication", "application get success");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.TTAppContextHolder$yv", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
                fo.fo("MyApplication", "application get failed", th);
            }
        }

        public static Object fo() {
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
            try {
                Method method = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]);
                method.setAccessible(true);
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[0]);
                return objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.TTAppContextHolder$yv", "fo", "java/lang/Throwable", ProfileManager.VERSION);
                fo.fo("MyApplication", "ActivityThread get error, maybe api level <= 4.2.2", th);
                return objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            }
        }
    }

    public static Context getContext() {
        if (yv == null) {
            setContext(null);
        }
        return yv;
    }

    public static synchronized void setContext(Context context) {
        if (yv == null) {
            if (context != null) {
                yv = context.getApplicationContext();
            } else if (yv.yv() != null) {
                try {
                    yv = yv.yv();
                    if (yv != null) {
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sd.openadsdk.TTAppContextHolder", "setContext", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }
}
