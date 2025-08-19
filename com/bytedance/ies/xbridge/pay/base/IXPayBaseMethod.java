package com.bytedance.ies.xbridge.pay.base;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* loaded from: classes26.dex */
public abstract class IXPayBaseMethod extends XCoreBridgeMethod {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final Map<String, Class<? extends XBridgeMethod>> getAllMethods() {
        return Companion.getAllMethods();
    }

    @JvmStatic
    public static final void registerAllMethods() {
        Companion.registerAllMethods();
    }

    public static final class Companion {
        @JvmStatic
        public final void registerAllMethods() {
            reflectCJPay("registerCJPayXbridge");
        }

        @JvmStatic
        public final Map<String, Class<? extends XBridgeMethod>> getAllMethods() {
            Object objReflectCJPay = reflectCJPay("getCJPayXBridgeMethods");
            if (objReflectCJPay instanceof Map) {
                return (Map) objReflectCJPay;
            }
            return null;
        }

        private final Object reflectCJPay(String str) {
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils");
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod(str, new Class[0]), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("getInstance", new Class[0]), null, new Object[0]), new Object[0]);
                return objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xb.pay1.ba.IXPayBaseMethod$Companion", "reflectCJPay", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            }
        }
    }
}
