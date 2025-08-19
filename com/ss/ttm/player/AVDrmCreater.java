package com.ss.ttm.player;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes.dex */
public class AVDrmCreater {
    public static synchronized long createDrm(int i) {
        long j = 0;
        if (i != 1) {
            return 0L;
        }
        try {
            j = Long.parseLong(String.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.ttm.drm.intertrust.IntertrustDrm").getMethod("createDrm", new Class[0]), null, new Object[0])));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AVDrmCreater", "createDrm", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return j;
    }
}
