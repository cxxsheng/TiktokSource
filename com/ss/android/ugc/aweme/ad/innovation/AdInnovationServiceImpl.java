package com.ss.android.ugc.aweme.ad.innovation;

import X.C1559140qZB;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.sdk.adinnovation.element.view.AdInnovationLynxView;
import com.bytedance.sdk.adinnovation.loki.AdInnovation;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.ad.innovation.AdInnovationServiceImpl;
import com.ss.android.ugc.aweme.ad.innovation.OfflineResourceConfig;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AdInnovationServiceImpl implements IAdInnovationService {
    public static volatile AdInnovationServiceImpl LIZLLL;
    public final boolean LIZ = Intrinsics.areEqual(((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).getGeckoXDeployment(), "local_test");
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(153));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(241));

    public static AdInnovationServiceImpl LIZIZ() {
        if (LIZLLL == null) {
            synchronized (AdInnovationServiceImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new AdInnovationServiceImpl();
                }
            }
        }
        return LIZLLL;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0qZB] */
    @Override // com.ss.android.ugc.aweme.ad.innovation.IAdInnovationService
    public final C1559140qZB LIZ() {
        return new Behavior() { // from class: X.0qZB
            {
                super("x-innovation-view");
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                AdInnovationServiceImpl adInnovationServiceImpl = this.LIZ;
                AdInnovation.LIZ(applicationContext, adInnovationServiceImpl.LIZ, (C1559130qZA) adInnovationServiceImpl.LIZJ.getValue(), (OfflineResourceConfig) this.LIZ.LIZIZ.getValue());
                AdInnovationLynxView adInnovationLynxView = new AdInnovationLynxView(context);
                InterfaceC1147070fqY interfaceC1147070fqY = new InterfaceC1147070fqY() { // from class: X.0qZD
                    @Override // X.InterfaceC1147070fqY
                    public final void LIZ() {
                        C1532150pre.LJ.getClass();
                    }
                };
                adInnovationLynxView.setDebug(this.LIZ.LIZ);
                adInnovationLynxView.setAppInfo((C1559130qZA) this.LIZ.LIZJ.getValue());
                adInnovationLynxView.setPreloadJsConfig(interfaceC1147070fqY);
                return adInnovationLynxView;
            }
        };
    }
}
