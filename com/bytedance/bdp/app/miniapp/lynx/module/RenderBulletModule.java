package com.bytedance.bdp.app.miniapp.lynx.module;

import X.C2226231Bxy;
import X.C2226261By1;
import X.C2226291By4;
import X.C2226851Byy;
import X.C2226861Byz;
import X.C2226871Bz0;
import X.C2226931Bz6;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.lynx.handler.OpenBulletContainer;
import com.bytedance.bdp.app.miniapp.lynx.service.BulletContextService;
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
public final class RenderBulletModule extends AppBaseCpApiModule {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS345S0000000_47.get$arr$(23));

    @Override // com.bytedance.bdp.appbase.context.module.AppBaseModule
    public final AbsContextServiceFetcher getContextServiceFetcher() {
        return new AbsContextServiceFetcher() { // from class: X.1Bz2
            @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
            public final HashMap getContextServiceImplClassMap() {
                HashMap map = new HashMap();
                map.put(BulletContextService.class, BulletContextService.class);
                return map;
            }

            @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
            public final Class getContextServiceImplClass(String str) {
                str.getClass();
                if (!str.equals("com.bytedance.bdp.app.miniapp.lynx.service.BulletContextService")) {
                    return null;
                }
                return BulletContextService.class;
            }
        };
    }

    @Override // com.bytedance.bdp.appbase.context.module.AppBaseCpApiModule
    public final IApiHandlerFetcher getApiHandlerFetcher() {
        return (C2226871Bz0) this.LIZ.getValue();
    }

    @Override // com.bytedance.bdp.appbase.context.module.AppBaseModule
    public final void preloadClass() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(OpenBulletContainer.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2226261By1.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2226291By4.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2226931Bz6.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2226861Byz.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2226851Byy.class.getName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C2226231Bxy.class.getName());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.cp.apt.api.ren3.fet.ren9", "precla", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
