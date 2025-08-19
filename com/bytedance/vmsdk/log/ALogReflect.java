package com.bytedance.vmsdk.log;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes.dex */
public class ALogReflect {
    public static long getALogNativeAddress() {
        try {
            return ((Long) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.agilelogger.ALog").getMethod("getALogSimpleWriteFuncAddr", new Class[0]), null, new Object[0])).longValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.vms.log.ALogReflect", "getALogNativeAddress", "java/lang/Exception", ProfileManager.VERSION);
            return 0L;
        }
    }
}
