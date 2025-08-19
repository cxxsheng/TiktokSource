package com.ss.ttffmpeg;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class CustomVerify {
    public static final Method LIZ;
    public static final Class<?> LIZIZ;
    public static final Method LIZJ;

    public static final native void _init();

    public static void LIZ() {
        _init();
    }

    static {
        try {
            LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ttnet.org.chromium.net.X509Util").getMethod("verifyServerCertificates", byte[][].class, String.class, String.class);
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ttnet.org.chromium.net.AndroidCertVerifyResult");
            LIZIZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
            LIZJ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getStatus", new Class[0]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.ttffmpeg.CustomVerify", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static int doVerify(byte[][] bArr, String str, String str2) {
        Method method;
        Method method2 = LIZ;
        if (method2 != null && LIZIZ != null && (method = LIZJ) != null) {
            try {
                return ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, null, new Object[]{bArr, str, str2}), new Object[0])).intValue();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.ttffmpeg.CustomVerify", "doVerify", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return -99996;
            }
        }
        return -99995;
    }
}
