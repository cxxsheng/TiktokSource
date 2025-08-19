package com.ss.bduploader.util;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class CustomVerify {
    public static Method getVerifyStatusMethod;
    public static boolean hasInited;
    public static Method verifyMethod;
    public static Class<?> verifyResultClass;

    static {
        try {
            verifyMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.bduploader.util.X509Util").getMethod("verifyServerCertificates", byte[][].class, String.class, String.class);
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.bduploader.util.AndroidCertVerifyResult");
            verifyResultClass = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
            getVerifyStatusMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getStatus", new Class[0]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.bdu.uti.CustomVerify", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        hasInited = true;
    }

    public static int doVerify(byte[][] bArr, String str, String str2) {
        Method method = verifyMethod;
        if (method != null && verifyResultClass != null && getVerifyStatusMethod != null) {
            try {
                return ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(getVerifyStatusMethod, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{bArr, str, str2}), new Object[0])).intValue();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.bdu.uti.CustomVerify", "doVerify", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return -99996;
            }
        }
        return -99995;
    }
}
