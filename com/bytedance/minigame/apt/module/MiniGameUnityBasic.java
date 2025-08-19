package com.bytedance.minigame.apt.module;

import X.C484420IsP;
import X.C484430IsQ;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.module.AppBaseCpApiModule;
import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.bdp.unitycontainer.game.impl.ScGamePkgSourceImpl;
import com.bytedance.minigame.bdp.unitycontainer.game.impl.UnityGameAbilityServiceImpl;
import com.bytedance.minigame.bdp.unitycontainer.launch.UnityGameLaunchServiceImpl;
import com.bytedance.minigame.bdp.unitycontainer.launch.UnityGameManagerServiceImpl;
import com.bytedance.minigame.mix.UnityMixService;
import com.bytedance.minigame.nativegame.handler.CheckBindAwemeApiHandler;
import com.bytedance.minigame.webglgame.jsapi.handler.impl.StarkFontApiHandler;
import com.bytedance.minigame.webglgame.jsapi.handler.impl.StarkPayApiHandler;
import com.bytedance.minigame.webglgame.jsapi.handler.impl.cloud.ScCloudHasRunCloudApiHandler;
import com.bytedance.minigame.webglgame.jsapi.handler.impl.cloud.ScCloudSendDataToCloudApiHandler;
import com.bytedance.minigame.webglgame.jsapi.handler.impl.cloud.ScCloudShowClientGame;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;

/* loaded from: classes4.dex */
public final class MiniGameUnityBasic extends AppBaseCpApiModule {
    public final Lazy mContextServiceFetcher$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS307S0000000_11.get$arr$(252));
    public final Lazy mApihandlerFetcher$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(251));

    @Override // com.bytedance.bdp.appbase.context.module.AppBaseCpApiModule
    public IApiHandlerFetcher getApiHandlerFetcher() {
        return getMApihandlerFetcher();
    }

    @Override // com.bytedance.bdp.appbase.context.module.AppBaseModule
    public AbsContextServiceFetcher getContextServiceFetcher() {
        return getMContextServiceFetcher();
    }

    private final C484430IsQ getMApihandlerFetcher() {
        return (C484430IsQ) this.mApihandlerFetcher$delegate.getValue();
    }

    private final C484420IsP getMContextServiceFetcher() {
        return (C484420IsP) this.mContextServiceFetcher$delegate.getValue();
    }

    @Override // com.bytedance.bdp.appbase.context.module.AppBaseModule
    public void preloadClass() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StarkPayApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StarkFontApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ScCloudHasRunCloudApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ScCloudSendDataToCloudApiHandler.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ScCloudShowClientGame.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(CheckBindAwemeApiHandler.class.getName());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.cp.apt.api.min56.fet.min79", "precla", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        int i = C484420IsP.LIZ;
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(ScGamePkgSourceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UnityGameAbilityServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UnityGameManagerServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UnityGameLaunchServiceImpl.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UnityMixService.class.getName());
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bd.app.con5.se.apt.min56.fet.min129", "precla", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
    }
}
