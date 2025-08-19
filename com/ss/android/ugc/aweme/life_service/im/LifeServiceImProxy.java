package com.ss.android.ugc.aweme.life_service.im;

import X.C2219421Bmz;
import X.C2219431Bn0;
import X.C789140Uqj;
import X.InterfaceC789150Uqk;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.monitor.PluginMonitorEntrance;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LifeServiceImProxy {
    public static ILifeServiceImService LIZ;
    public static final LifeServiceImProxy INSTANCE = new LifeServiceImProxy();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(703));

    public final void clearRealService() {
        LIZ = null;
    }

    public final ILifeServiceImService getRealService() {
        return LIZ;
    }

    public static ILifeServiceImService LIZJ() {
        Object obj;
        if (LIZ == null) {
            try {
                Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.life_service.im.LifeServiceImServiceImpl").newInstance();
                Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.ss.android.ugc.aweme.life_service.im.ILifeServiceImService");
                ILifeServiceImService iLifeServiceImService = (ILifeServiceImService) objNewInstance;
                iLifeServiceImService.init(AppContextManager.INSTANCE.getApplicationContext());
                Result.m1866constructorimpl(iLifeServiceImService);
                obj = iLifeServiceImService;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lif64.i.lif65", "obtserandin", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
            Object obj2 = obj;
            if (zM1872isFailureimpl) {
                obj2 = null;
            }
            LIZ = (ILifeServiceImService) obj2;
        }
        ILifeServiceImService iLifeServiceImService2 = LIZ;
        if (iLifeServiceImService2 == null) {
            return null;
        }
        PluginMonitorEntrance.LIZ("com.ss.android.ugc.aweme.life_service.im");
        return iLifeServiceImService2;
    }

    public final ILifeServiceImService getRealServiceSync(boolean z) {
        ILifeServiceImService iLifeServiceImService = LIZ;
        if (iLifeServiceImService != null) {
            return iLifeServiceImService;
        }
        IPluginService iPluginService = (IPluginService) LIZIZ.getValue();
        if (iPluginService != null && iPluginService.checkPluginInstalled("com.ss.android.ugc.aweme.life_service.im")) {
            return LIZJ();
        }
        if (z) {
            LIZ(AFLambdaS345S0000000_47.get$arr$(103), AFLambdaS345S0000000_47.get$arr$(104), true);
            return null;
        }
        return null;
    }

    public static void LIZ(final Function0 function0, final Function0 function02, boolean z) {
        IPluginService iPluginService = (IPluginService) LIZIZ.getValue();
        if (iPluginService != null) {
            C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
            c2219431Bn0.LIZ = AppContextManager.INSTANCE.getApplicationContext();
            c2219431Bn0.LIZIZ = "com.ss.android.ugc.aweme.life_service.im";
            c2219431Bn0.LJIIIIZZ = new InterfaceC789150Uqk() { // from class: com.ss.android.ugc.aweme.life_service.im.LifeServiceImProxy$forceInstall$3
                @Override // X.InterfaceC789150Uqk
                public final /* synthetic */ void onFailed(String str, boolean z2, int i) {
                }

                @Override // X.InterfaceC789150Uqk
                public final /* synthetic */ void onFailedInMainThread(String str, boolean z2, int i) {
                    C789140Uqj.LIZ(this, str, z2, i);
                }

                @Override // X.InterfaceC789150Uqk
                public final /* synthetic */ void onSuccessInMainThread(String str, boolean z2) {
                    C789140Uqj.LIZIZ(this, str, z2);
                }

                @Override // X.InterfaceC789150Uqk
                public final void onFailed(String str, boolean z2) {
                    if (Intrinsics.areEqual(str, "com.ss.android.ugc.aweme.life_service.im")) {
                        function02.invoke();
                    }
                }

                @Override // X.InterfaceC789150Uqk
                public final void onSuccess(String str, boolean z2) {
                    if (Intrinsics.areEqual(str, "com.ss.android.ugc.aweme.life_service.im")) {
                        function0.invoke();
                    }
                }
            };
            c2219431Bn0.LIZJ = z;
            iPluginService.install(new C2219421Bmz(c2219431Bn0));
        }
    }

    public static void LIZIZ(LifeServiceImProxy lifeServiceImProxy, Function1 onSuccess, Function0 onFail) {
        lifeServiceImProxy.getClass();
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        ILifeServiceImService iLifeServiceImService = LIZ;
        if (iLifeServiceImService != null) {
            Intrinsics.checkNotNull(iLifeServiceImService);
            onSuccess.invoke(iLifeServiceImService);
            return;
        }
        IPluginService iPluginService = (IPluginService) LIZIZ.getValue();
        if (iPluginService != null && iPluginService.checkPluginInstalled("com.ss.android.ugc.aweme.life_service.im")) {
            ILifeServiceImService iLifeServiceImServiceLIZJ = LIZJ();
            if (iLifeServiceImServiceLIZJ == null) {
                onFail.invoke();
                return;
            } else {
                onSuccess.invoke(iLifeServiceImServiceLIZJ);
                return;
            }
        }
        LIZ(new ALambdaS556S0200000_31(onFail, (Function0<Unit>) onSuccess, (Function1<? super ILifeServiceImService, Unit>) 65), onFail, false);
    }
}
