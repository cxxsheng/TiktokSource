package com.bytedance.open.common.cpapi;

import X.C1802070wt0;
import X.C2227011BzE;
import X.C2227021BzF;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.module.AppBaseCpApiModule;
import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.open.common.cpapi.device.UserCaptureScreenApiHandler;
import com.bytedance.open.common.cpapi.innerability.InnerLoadOfflineScriptServiceImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;

/* loaded from: classes43.dex */
public final class CommonApiModule extends AppBaseCpApiModule {
    public final Lazy LIZ;
    public final Lazy LIZIZ;

    @Override // com.bytedance.bdp.appbase.context.module.AppBaseCpApiModule
    public final IApiHandlerFetcher getApiHandlerFetcher() {
        return (C2227021BzF) this.LIZIZ.getValue();
    }

    @Override // com.bytedance.bdp.appbase.context.module.AppBaseModule
    public final AbsContextServiceFetcher getContextServiceFetcher() {
        return (AbsContextServiceFetcher) this.LIZ.getValue();
    }

    public CommonApiModule() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.LIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS345S0000000_47.get$arr$(56));
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS345S0000000_47.get$arr$(55));
    }

    @Override // com.bytedance.bdp.appbase.context.module.AppBaseModule
    public final void preloadClass() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UserCaptureScreenApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UserCaptureScreenApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C1802070wt0.class.getName());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.cp.apt.api.com126.fet.com201", "precla", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        int i = C2227011BzE.LIZ;
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InnerLoadOfflineScriptServiceImpl.class.getName());
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bd.app.con5.se.apt.com126.fet.com242", "precla", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
    }
}
