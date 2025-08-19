package com.bytedance.bdp.app.interactgame.core;

import X.C485020ItN;
import X.C485150Ita;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.interactgame.biz.auth.InteractAuthServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.control.InteractControlServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.debug.InteractPerformanceService;
import com.bytedance.bdp.app.interactgame.biz.debug.InteractVConsoleService;
import com.bytedance.bdp.app.interactgame.biz.device.InteractDeviceInfoServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.externalaccess.ExternalAccessServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.forebackground.InteractForeBackgroundServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.hostmethod.InteractHostMethodServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.ime.ImeServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.ime.InteractShareServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.jsruntime.GameJsCoreService;
import com.bytedance.bdp.app.interactgame.biz.jsruntime.InteractJsRuntimeService;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchAppServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.lifecycle.LifeCycleServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.pay.PayDiamondsServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.render.InteractViewServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.render.sonic.SonicRenderServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.setting.InteractSettingServiceImpl;
import com.bytedance.bdp.app.interactgame.biz.ui.InteractGameBasicUiService;
import com.bytedance.bdp.app.interactgame.biz.ui.button.NativeViewManager;
import com.bytedance.bdp.app.interactgame.biz.ui.container.menu.InteractMenuService;
import com.bytedance.bdp.app.interactgame.event.InteractEventService;
import com.bytedance.bdp.app.interactgame.inner.InteractInnerService;
import com.bytedance.bdp.app.interactgame.pkg.InteractPkgSourceImpl;
import com.bytedance.bdp.app.interactgame.webview.WebViewManager;
import com.bytedance.bdp.appbase.context.module.AppBaseCpApiModule;
import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;

/* loaded from: classes4.dex */
public final class InteractGameModule extends AppBaseCpApiModule {
    public final Lazy LIZ;
    public final Lazy LIZIZ;

    @Override // com.bytedance.bdp.appbase.context.module.AppBaseCpApiModule
    public final IApiHandlerFetcher getApiHandlerFetcher() {
        return (C485150Ita) this.LIZIZ.getValue();
    }

    @Override // com.bytedance.bdp.appbase.context.module.AppBaseModule
    public final AbsContextServiceFetcher getContextServiceFetcher() {
        return (AbsContextServiceFetcher) this.LIZ.getValue();
    }

    public InteractGameModule() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.LIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS307S0000000_11.get$arr$(24));
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS307S0000000_11.get$arr$(23));
    }

    @Override // com.bytedance.bdp.appbase.context.module.AppBaseModule
    public final void preloadClass() {
        int i = C485020ItN.LIZ;
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InteractAuthServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InteractControlServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InteractPerformanceService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InteractVConsoleService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InteractDeviceInfoServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ExternalAccessServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InteractForeBackgroundServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InteractHostMethodServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ImeServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InteractShareServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(GameJsCoreService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InteractJsRuntimeService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InteractLaunchAppServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InteractLaunchSchedulerServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(LifeCycleServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(PayDiamondsServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InteractViewServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(SonicRenderServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InteractSettingServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InteractGameBasicUiService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(NativeViewManager.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InteractMenuService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InteractEventService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InteractInnerService.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(InteractPkgSourceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(WebViewManager.class.getName());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.app.con5.se.apt.int4.fet.InteractgameContextServiceFetcher", "precla", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
