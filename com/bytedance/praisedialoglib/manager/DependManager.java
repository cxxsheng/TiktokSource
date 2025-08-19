package com.bytedance.praisedialoglib.manager;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.praisedialoglib.googleplay.IGooglePlayDepend;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes3.dex */
public class DependManager {
    public static IGooglePlayDepend getGooglePlayDepend() {
        try {
            return (IGooglePlayDepend) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.praisedialoglib.googleplay.GooglePlayPraiseDepend").newInstance();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.praisedialoglib.man.DependManager", "getGooglePlayDepend", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
