package com.bytedance.ug.sdk.luckydog.api.manager;

import X.InterfaceC204967152c;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.model.AppExtraConfig;
import com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogEventHelper;

/* loaded from: classes37.dex */
public class DependManager {
    public static ILuckyDogSDKApi LIZ;
    public static ILuckyDogTaskConfig LIZIZ;
    public static InterfaceC204967152c LIZJ;

    public static synchronized ILuckyDogSDKApi getLuckyDogSDKImpl() {
        ILuckyDogSDKApi iLuckyDogSDKApi = LIZ;
        if (iLuckyDogSDKApi != null) {
            return iLuckyDogSDKApi;
        }
        LuckyDogSDKApiManager.getInstance().getClass();
        if (!LuckyDogSDKApiManager.LIZ()) {
            return LIZ;
        }
        try {
            LIZ = (ILuckyDogSDKApi) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ug.sdk.luckydog.base.keep.LuckyDogSDKImpl").newInstance();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.man.DependManager", "getLuckyDogSDKImpl", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (LIZ != null) {
            LuckyDogEventHelper.sendLuckyDogPluginLoadedEvent("LuckyDogSDKImpl");
        }
        return LIZ;
    }

    public static synchronized InterfaceC204967152c LIZ() {
        LuckyDogApiConfigManager.INSTANCE.getClass();
        AppExtraConfig appExtraConfig = LuckyDogApiConfigManager.LJI;
        if (appExtraConfig != null && appExtraConfig.isForbidLink()) {
            LuckyDogLogger.i("DependManager", "getLuckyDogLinkImpl() 已经禁用长连接能力，返回");
            return null;
        }
        InterfaceC204967152c interfaceC204967152c = LIZJ;
        if (interfaceC204967152c != null) {
            return interfaceC204967152c;
        }
        try {
            LIZJ = (InterfaceC204967152c) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ug.sdk.luckydog.link.keep.LuckyDogLinkConfig").newInstance();
            LuckyDogLogger.i("DependManager", "getLuckyDogLinkImpl() 反射调用成功");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.man.DependManager", "getLuckyDogLinkImpl", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("DependManager", th.getLocalizedMessage(), th);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            try {
                String name = InterfaceC204967152c.class.getClassLoader().getClass().getName();
                String name2 = InterfaceC204967152c.class.getClassLoader().getClass().getName();
                LuckyDogLogger.i("DependManager", "implClassLoaderName: ".concat(name));
                LuckyDogLogger.i("DependManager", "apiClassLoaderName: ".concat(name2));
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc.api.man.DependManager", "getLuckyDogLinkImpl", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.e("DependManager", th2.getLocalizedMessage(), th2);
            }
        }
        return LIZJ;
    }

    public static synchronized ILuckyDogTaskConfig getLuckyDogTaskImpl() {
        LuckyDogApiConfigManager.INSTANCE.getClass();
        AppExtraConfig appExtraConfig = LuckyDogApiConfigManager.LJI;
        if (appExtraConfig != null && appExtraConfig.isForbidTask()) {
            return null;
        }
        ILuckyDogTaskConfig iLuckyDogTaskConfig = LIZIZ;
        if (iLuckyDogTaskConfig != null) {
            return iLuckyDogTaskConfig;
        }
        try {
            LIZIZ = (ILuckyDogTaskConfig) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ug.sdk.luckydog.task.keep.LuckyDogTaskConfig").newInstance();
            LuckyDogLogger.i("DependManager", "getLuckyDogWindowImpl() 反射调用成功");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.man.DependManager", "getLuckyDogTaskImpl", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("DependManager", th.getLocalizedMessage(), th);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            try {
                String name = ILuckyDogTaskConfig.class.getClassLoader().getClass().getName();
                String name2 = ILuckyDogTaskConfig.class.getClassLoader().getClass().getName();
                LuckyDogLogger.i("DependManager", "implClassLoaderName: ".concat(name));
                LuckyDogLogger.i("DependManager", "apiClassLoaderName: ".concat(name2));
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc.api.man.DependManager", "getLuckyDogTaskImpl", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.e("DependManager", th2.getLocalizedMessage(), th2);
            }
        }
        return LIZIZ;
    }
}
