package com.ss.android.ugc.aweme.cert_api;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.monitor.PluginMonitorEntrance;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class AwemeCertProxy {
    public static final AwemeCertProxy INSTANCE = new AwemeCertProxy();
    public static volatile IAwemeCert cert;

    public final IAwemeCert getCert() {
        return cert;
    }

    public final void tryLoadCertPlugin() {
        if (cert == null) {
            synchronized (this) {
                if (cert == null) {
                    try {
                        Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.cert_plugin.AwemeCertImpl").newInstance();
                        Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.ss.android.ugc.aweme.cert_api.IAwemeCert");
                        cert = (IAwemeCert) objNewInstance;
                        PluginMonitorEntrance.LIZ("com.ss.android.ugc.aweme.cert_plugin");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cer5.awe81", "trlocerplu", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            }
        }
    }

    public final void setCert(IAwemeCert iAwemeCert) {
        cert = iAwemeCert;
    }
}
