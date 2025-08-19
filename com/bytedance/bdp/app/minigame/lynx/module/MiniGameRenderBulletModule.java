package com.bytedance.bdp.app.minigame.lynx.module;

import X.C2225791BxG;
import X.C2226181Bxt;
import X.C2226321By7;
import X.C2226911Bz4;
import X.C2226971BzA;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.minigame.lynx.handler.UpdateGameContainerFrameApiHandler;
import com.bytedance.bdp.app.minigame.lynx.service.BulletContextService;
import com.bytedance.bdp.appbase.context.module.AppBaseCpApiModule;
import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiHandlerFetcher;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;

/* loaded from: classes43.dex */
public final class MiniGameRenderBulletModule extends AppBaseCpApiModule {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS345S0000000_47.get$arr$(29));

    @Override // com.bytedance.bdp.appbase.context.module.AppBaseModule
    public final AbsContextServiceFetcher getContextServiceFetcher() {
        return new AbsContextServiceFetcher() { // from class: X.1Bz3
            @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
            public final HashMap getContextServiceImplClassMap() {
                HashMap map = new HashMap();
                map.put(BulletContextService.class, BulletContextService.class);
                return map;
            }

            @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
            public final Class getContextServiceImplClass(String str) {
                str.getClass();
                if (!str.equals("com.bytedance.bdp.app.minigame.lynx.service.BulletContextService")) {
                    return null;
                }
                return BulletContextService.class;
            }
        };
    }

    @Override // com.bytedance.bdp.appbase.context.module.AppBaseCpApiModule
    public final IApiHandlerFetcher getApiHandlerFetcher() {
        return (C2226911Bz4) this.LIZ.getValue();
    }

    @Override // com.bytedance.bdp.appbase.context.module.AppBaseModule
    public final void preloadClass() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2226181Bxt.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2226321By7.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2225791BxG.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2226971BzA.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(UpdateGameContainerFrameApiHandler.class.getName());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.cp.apt.api.minigameRenderBullet.fet.MinigameRenderBulletApiHandlerFetcher", "precla", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
