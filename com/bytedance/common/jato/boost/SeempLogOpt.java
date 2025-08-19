package com.bytedance.common.jato.boost;

import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class SeempLogOpt {
    public static native boolean ignorePrintln(Method method);

    static {
        JatoNativeLoader.loadLibrary();
    }

    public static boolean ignorePrintln(boolean z) {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        try {
            if (z) {
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(ClassLoader.getSystemClassLoader(), "android.util.SeempLog");
            } else {
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.util.SeempLog");
            }
            Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("seemp_println_native", Integer.TYPE, String.class);
            if ((declaredMethod.getModifiers() & 256) == 0) {
                return false;
            }
            return ignorePrintln(declaredMethod);
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.boo3.SeempLogOpt", "ignorePrintln", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            return false;
        } catch (NoSuchMethodException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.com.jat5.boo3.SeempLogOpt", "ignorePrintln", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            return false;
        }
    }
}
