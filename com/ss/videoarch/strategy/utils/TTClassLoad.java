package com.ss.videoarch.strategy.utils;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes.dex */
public class TTClassLoad {
    public static ClassLoader mLoader = TTClassLoad.class.getClassLoader();

    public static Object getObjectLoader() {
        return mLoader;
    }

    public static void init() {
        if (mLoader == null) {
            try {
                mLoader = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.videoarch.strategy.utils.TTClassLoad").getClassLoader();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.ut.TTClassLoad", "in", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
