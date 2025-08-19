package com.ss.android.ugc.aweme.aliyun_verify_api;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.monitor.PluginMonitorEntrance;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class AliYunVerifyProxy {
    public static final AliYunVerifyProxy INSTANCE = new AliYunVerifyProxy();
    public static volatile IAliYunFacade facade;

    public final IAliYunFacade getFacade() {
        return facade;
    }

    public final void tryLoadAliYunVerifyPlugin() {
        if (facade == null) {
            synchronized (this) {
                if (facade == null) {
                    try {
                        Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.aliyun_verify.IAliYunFacadeImpl").newInstance();
                        Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.ss.android.ugc.aweme.aliyun_verify_api.IAliYunFacade");
                        facade = (IAliYunFacade) objNewInstance;
                        PluginMonitorEntrance.LIZ("com.ss.android.ugc.aweme.aliyun_verify");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ali12.ali13", "trloali1yunverplu", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            }
        }
    }

    public final void setFacade(IAliYunFacade iAliYunFacade) {
        facade = iAliYunFacade;
    }
}
