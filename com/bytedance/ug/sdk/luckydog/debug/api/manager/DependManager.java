package com.bytedance.ug.sdk.luckydog.debug.api.manager;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.debug.api.ILuckyDogSDKDebugApi;

/* loaded from: classes19.dex */
public class DependManager {
    public static ILuckyDogSDKDebugApi LIZ;
    public static boolean LIZIZ;

    public static ILuckyDogSDKDebugApi getLuckyDogDebugImpl() {
        ILuckyDogSDKDebugApi iLuckyDogSDKDebugApi = LIZ;
        if (iLuckyDogSDKDebugApi != null) {
            return iLuckyDogSDKDebugApi;
        }
        if (LIZIZ) {
            return null;
        }
        LIZIZ = true;
        try {
            LIZ = (ILuckyDogSDKDebugApi) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ug.sdk.luckydog.debug.keep.LuckyDogDebugImpl").newInstance();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.deb.api.man.DependManager", "getLuckyDogDebugImpl", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return LIZ;
    }
}
