package com.ss.android.ugc.aweme.marketing.impl.listener;

import X.C1110230et8;
import X.C1110240et9;
import X.C1110250etA;
import X.C1110350etK;
import X.InterfaceC1110430etS;
import X.InterfaceC1111670evS;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.marketing.api.IMarketingPreloadService;
import com.ss.android.ugc.aweme.marketing.impl.preload.MarketingPreloadServiceImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class UGPopupListener implements InterfaceC1110430etS {
    public static final /* synthetic */ int g = 0;
    public final MarketingPreloadServiceImpl a;
    public final ConcurrentHashMap<String, InterfaceC1111670evS> b;
    public final ConcurrentHashMap<String, TimerTask> c;
    public final Lazy d;
    public final long e;
    public final Lazy f;

    public void LIZ() {
        throw null;
    }

    @Override // X.InterfaceC1110430etS
    public final void LJFF(C1110350etK sceneInfo, C1110250etA desktopAppGuideClickInfo) {
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(desktopAppGuideClickInfo, "desktopAppGuideClickInfo");
    }

    @Override // X.InterfaceC1110430etS
    public final void LJIILIIL(C1110350etK sceneInfo) {
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
    }

    @Override // X.InterfaceC1110430etS
    public final void LJIILJJIL(C1110350etK sceneInfo, C1110250etA desktopAppGuideClickInfo) {
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(desktopAppGuideClickInfo, "desktopAppGuideClickInfo");
    }

    @Override // X.InterfaceC1110430etS
    public final void LJIILLIIL(C1110350etK sceneInfo, C1110230et8 desktopAppStrategyInfo) {
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(desktopAppStrategyInfo, "desktopAppStrategyInfo");
    }

    @Override // X.InterfaceC1110430etS
    public final void LJIJI(C1110240et9 desktopAppStatusChangeInfo) {
        Intrinsics.checkNotNullParameter(desktopAppStatusChangeInfo, "desktopAppStatusChangeInfo");
    }

    public UGPopupListener() {
        IMarketingPreloadService iMarketingPreloadServiceLIZIZ;
        MarketingPreloadServiceImpl marketingPreloadServiceImpl;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMarketingPreloadService.class, false);
        if (serviceFromMap != null) {
            iMarketingPreloadServiceLIZIZ = (IMarketingPreloadService) serviceFromMap;
        } else {
            iMarketingPreloadServiceLIZIZ = MarketingPreloadServiceImpl.LIZIZ();
        }
        if (iMarketingPreloadServiceLIZIZ instanceof MarketingPreloadServiceImpl) {
            marketingPreloadServiceImpl = (MarketingPreloadServiceImpl) iMarketingPreloadServiceLIZIZ;
        } else {
            marketingPreloadServiceImpl = null;
        }
        this.a = marketingPreloadServiceImpl;
        this.b = new ConcurrentHashMap<>();
        this.c = new ConcurrentHashMap<>();
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(360));
        this.e = 5000L;
        this.f = LazyKt__LazyJVMKt.lazy((UGPopupListener$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.marketing.impl.listener.UGPopupListener$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "UGPopupListener$handler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public final void LIZLLL(final String callbackId) {
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            ((Handler) this.f.getValue()).post(new Runnable() { // from class: X.0evR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZLLL(callbackId);
                }
            });
            return;
        }
        InterfaceC1111670evS interfaceC1111670evS = this.b.get(callbackId);
        if (interfaceC1111670evS != null) {
            interfaceC1111670evS.onSuccess();
        }
        TimerTask timerTask = this.c.get(callbackId);
        if (timerTask != null) {
            timerTask.cancel();
        }
        this.b.remove(callbackId);
        this.c.remove(callbackId);
        ((Timer) this.d.getValue()).purge();
    }

    @Override // X.InterfaceC1110430etS
    public void LIZIZ(C1110350etK sceneInfo, String failType) {
        JSONObject jSONObject;
        String strOptString;
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(failType, "failType");
        JSONObject jSONObject2 = sceneInfo.LIZLLL.LJI;
        if (jSONObject2 != null && jSONObject2.has("callback_id") && (jSONObject = sceneInfo.LIZLLL.LJI) != null && (strOptString = jSONObject.optString("callback_id")) != null) {
            LIZJ(strOptString, failType);
        }
    }

    @Override // X.InterfaceC1110430etS
    public final void LJ(C1110350etK sceneInfo, C1110230et8 desktopAppStrategyInfo) {
        JSONObject jSONObject;
        String strOptString;
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(desktopAppStrategyInfo, "desktopAppStrategyInfo");
        LIZ();
        JSONObject jSONObject2 = sceneInfo.LIZLLL.LJI;
        if (jSONObject2 != null && jSONObject2.has("callback_id") && (jSONObject = sceneInfo.LIZLLL.LJI) != null && (strOptString = jSONObject.optString("callback_id")) != null) {
            LIZLLL(strOptString);
        }
    }

    @Override // X.InterfaceC1110430etS
    public void LJII(C1110350etK sceneInfo, C1110230et8 desktopAppStrategyInfo) {
        JSONObject jSONObject;
        String strOptString;
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(desktopAppStrategyInfo, "desktopAppStrategyInfo");
        LIZ();
        JSONObject jSONObject2 = sceneInfo.LIZLLL.LJI;
        if (jSONObject2 != null && jSONObject2.has("callback_id") && (jSONObject = sceneInfo.LIZLLL.LJI) != null && (strOptString = jSONObject.optString("callback_id")) != null) {
            LIZLLL(strOptString);
        }
    }

    public final void LIZJ(final String callbackId, String msg) {
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            ((Handler) this.f.getValue()).post(new Runnable() { // from class: X.0evO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZJ(callbackId, "");
                }
            });
            return;
        }
        InterfaceC1111670evS interfaceC1111670evS = this.b.get(callbackId);
        if (interfaceC1111670evS != null) {
            interfaceC1111670evS.onFailed(msg);
        }
        TimerTask timerTask = this.c.get(callbackId);
        if (timerTask != null) {
            timerTask.cancel();
        }
        this.b.remove(callbackId);
        this.c.remove(callbackId);
        ((Timer) this.d.getValue()).purge();
    }
}
