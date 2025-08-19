package com.ss.android.ugc.aweme.im.sdk.communicationmisc;

import X.C1750190vXK;
import X.C1754270vdu;
import X.C1867280yaB;
import X.C779700UbV;
import X.InterfaceC19388810mZ;
import X.InterfaceC2247141Cqb;
import Y.ACallableS28S0110000_36;
import Y.AConsumerS106S0100000_19;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.IMOnlySeeOnceExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMAbAIChatFoundationSetting;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.ImApi;
import com.ss.android.ugc.aweme.im.sdk.utils.ImApiDyeHelper;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ImCommunicationMisc implements InterfaceC2247141Cqb {
    public static final ImCommunicationMisc a = new ImCommunicationMisc();
    public static Disposable b;

    @Override // X.InterfaceC2247141Cqb
    public final void onAppEnterBackGround() {
    }

    @Override // X.InterfaceC2247141Cqb
    public final void onMainActivityResumed() {
    }

    @Override // X.InterfaceC2247141Cqb
    public final void onAppEnterForeground() {
        LIZIZ(CommunicationScene.HotLaunch, false);
    }

    public final void LIZJ() {
        LIZ(CommunicationScene.ColdLaunch, AFLambdaS334S0000000_36.get$arr$(516));
    }

    public static void LJ() {
        Disposable disposable;
        Disposable disposable2;
        if (IMAbAIChatFoundationSetting.LIZJ().LJI() && (((disposable = b) == null || !disposable.isDisposed()) && (disposable2 = b) != null)) {
            disposable2.dispose();
        }
        CommunicationScene communicationScene = CommunicationScene.ColdLaunch;
        new C1867280yaB(communicationScene);
        ((LinkedHashMap) C1867280yaB.LJ).clear();
        LIZ(communicationScene, AFLambdaS334S0000000_36.get$arr$(517));
    }

    public final void LIZLLL() {
        boolean z;
        IMLog2.LJIIJ(IMModuleTag.INIT, "ImCommunicationMisc onColdLaunch", null);
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        if (proxy != null) {
            proxy.registerAppStateCallback(this);
        }
        if (C779700UbV.LIZ) {
            IMKevaConfig.Companion.getClass();
            Boolean seeOnceProxyExp = C1750190vXK.LIZ().getSeeOnceProxyExp();
            if (IMOnlySeeOnceExperiment.LIZ() > 0) {
                z = true;
            } else {
                z = false;
            }
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(seeOnceProxyExp, bool) && z) {
                C1750190vXK.LIZ().setSeeOnceProxyExp(bool);
                Task.delay(5000L).continueWith((Continuation<Void, TContinuationResult>) new Continuation() { // from class: X.0y6Z
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        ImApi imApi = C1750380vXd.LIZ;
                        return C1750380vXd.LIZ.reportReadOnceExp(1, ImApiDyeHelper.LIZ(true)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS106S0100000_19((Function1) AFLambdaS394S0000000_36.get$arr$(88), 162), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(378), 162));
                    }
                }, Task.BACKGROUND_EXECUTOR);
            }
        }
    }

    public static void LIZIZ(CommunicationScene communicationScene, boolean z) {
        Task.call(new ACallableS28S0110000_36(communicationScene, z, 0), ThreadPoolHelper.getIOExecutor());
    }

    public static void LIZ(CommunicationScene communicationScene, final Function0 function0) {
        IMModuleTag iMModuleTag = IMModuleTag.INIT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchCommunicationWithLogin hasInitialized ");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        sb.append(platformAbility.getAccount().hasInitialized());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (platformAbility.getAccount().hasInitialized()) {
            function0.invoke();
        } else if (communicationScene == CommunicationScene.ColdLaunch) {
            platformAbility.getAccount().LJIILJJIL(new InterfaceC19388810mZ() { // from class: X.0vPc
                @Override // X.InterfaceC19388810mZ
                public final void onInitComplete() {
                    IMModuleTag iMModuleTag2 = IMModuleTag.INIT;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("fetchCommunicationWithLogin onInitComplete ");
                    PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
                    sb2.append(platformAbility2.getAccount().hasInitialized());
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                    platformAbility2.getAccount().LJIILL(this);
                    function0.invoke();
                }
            });
        }
    }
}
