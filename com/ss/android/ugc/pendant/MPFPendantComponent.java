package com.ss.android.ugc.pendant;

import X.C039G;
import X.C0O4K;
import X.C1038003ux;
import X.C1102504Cu;
import X.C1104650ek8;
import X.C1105300elB;
import X.C1106910enm;
import X.C1106940enp;
import X.C1107480eoh;
import X.C1107730ep6;
import X.C1109840esV;
import X.C1277010jE8;
import X.C2065907wM;
import X.C800620VMb;
import X.C818850VxY;
import X.C997103oM;
import X.InterfaceC1107320eoR;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.campaign_api.api.ICampaignDependencyService;
import com.ss.android.ugc.aweme.campaign_impl.service.CampaignDependencyServiceDouyinImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.ug.CoinStrategyParamsServiceImpl;
import com.ss.android.ugc.aweme.ug.ICoinStrategyParamsService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.api.coin.ICoinGlobalManager;
import com.ss.android.ugc.campaign.coin.manager.CoinGlobalManager;
import com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS203S1100000_27;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes19.dex */
public final class MPFPendantComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection d;
    public long a;
    public volatile boolean b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Handler>() { // from class: com.ss.android.ugc.pendant.MPFPendantComponent$handler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "MPFPendantComponent$handler$2_invoke");
            return transmitHandler;
        }
    });

    static {
        ArrayList arrayList = new ArrayList(4);
        d = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(103, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(104, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return d;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFPendantComponent";
    }

    public final void LLFZ() {
        ICampaignDependencyService iCampaignDependencyServiceLIZ;
        if (this.b) {
            ALog.i("MPFPendantComponent", "no need initUGCoinPendant because hadInitCoin");
            return;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICampaignDependencyService.class, false);
        if (serviceFromMap != null) {
            iCampaignDependencyServiceLIZ = (ICampaignDependencyService) serviceFromMap;
        } else {
            iCampaignDependencyServiceLIZ = CampaignDependencyServiceDouyinImpl.LIZ();
        }
        iCampaignDependencyServiceLIZ.initDependency(getActivity());
        C1106910enm c1106910enm = C1106910enm.LIZ;
        FragmentActivity fragmentActivity = getActivity();
        c1106910enm.getClass();
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        try {
            C1106940enp.a.LIZIZ(fragmentActivity);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.ki.cam43", "in", "java/lang/Exception", ProfileManager.VERSION);
        }
        LLI();
        CoinShareManagerServiceImpl.LJJIJLIJ().LIZLLL();
        ((CopyOnWriteArrayList) C1105300elB.LIZ.LIZIZ).add(C1104650ek8.LIZ);
        this.b = true;
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [T, kotlin.Unit] */
    public final void LLI() {
        AbsFragment absFragment;
        LiveData<LifecycleOwner> viewLifecycleOwnerLiveData;
        LifecycleOwner value;
        View view;
        System.currentTimeMillis();
        if (getFragment() != null && !getActivity().isFinishing()) {
            Fragment fragment = getFragment();
            ViewGroup viewGroup = null;
            if (fragment instanceof AbsFragment) {
                absFragment = (AbsFragment) fragment;
            } else {
                absFragment = null;
            }
            if (absFragment != null && !absFragment.isViewValid()) {
                return;
            }
            if (!LuckyBirdServiceImpl.LIZ().LJIJJLI()) {
                ALog.i("MPFPendantComponent", "old pendant close");
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                CallResult callResult = callScope.getCallResult();
                LuckyBirdServiceImpl.LIZ().init(2);
                ?? r1 = Unit.INSTANCE;
                callResult.value = r1;
                callScope.setHasMatched(true);
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = r1;
                }
                callScope.getCallResult();
                return;
            }
            Fragment fragment2 = getFragment();
            if (fragment2 != null && (viewLifecycleOwnerLiveData = fragment2.getViewLifecycleOwnerLiveData()) != null && (value = viewLifecycleOwnerLiveData.getValue()) != null && CoinGlobalManager.LIZ() != null) {
                Fragment fragment3 = getFragment();
                if (fragment3 != null && (view = fragment3.getView()) != null) {
                    viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qd__res_0x7f0a6d04);
                }
                ICoinGlobalManager iCoinGlobalManagerLIZ = CoinGlobalManager.LIZ();
                Fragment fragment4 = getFragment();
                Intrinsics.checkNotNull(fragment4);
                InterfaceC1107320eoR interfaceC1107320eoRNewCoinPendantManager = iCoinGlobalManagerLIZ.newCoinPendantManager(value, fragment4);
                if (interfaceC1107320eoRNewCoinPendantManager != null && viewGroup != null) {
                    interfaceC1107320eoRNewCoinPendantManager.attachView(getActivity(), viewGroup);
                }
            }
            ALog.i("MPFPendantComponent", "MainFragment init");
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCoinCacheReceived(C1109840esV event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ALog.i("MPFPendantComponent", "onCoinCacheReceived");
    }

    @Subscribe
    public final void onAfterBootEvent(C1038003ux event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAfterBootEvent: ");
        sb.append(event);
        ALog.i("MPFPendantComponent", StringBuilderCache.release(sb));
    }

    @Subscribe
    public final void onCoinInitEvent(C1107480eoh event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCoinInitEvent: ");
        sb.append(event);
        ALog.i("MPFPendantComponent", StringBuilderCache.release(sb));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReBuildCoinManagerReceived(C1107730ep6 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ALog.i("MPFPendantComponent", "onReBuildCoinManagerReceived");
        Fragment fragment = getFragment();
        if (fragment != null) {
            CoinGlobalManager.LIZ().clearManagers(fragment, event.LIZ);
            LLI();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCoinFirstShowEventReceived(C1102504Cu event) {
        Intrinsics.checkNotNullParameter(event, "event");
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.a;
        long jUptimeMillis = SystemClock.uptimeMillis() - C997103oM.LIZ.LJJIFFI;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("showTime", jElapsedRealtime);
        eventMapBuilderNewBuilder.appendParam("showTimeFromCold", jUptimeMillis);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("coin_tech_first_show_from_create", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.pendant.MPFPendantComponent", "com.ss.android.ugc.pendant.MPFPendantComponent", "onCoinFirstShowEventReceived", "(Lcom/ss/android/ugc/campaign/api/coin/common/CoinFirstShowEvent;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        Fragment fragment;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            this.a = SystemClock.elapsedRealtime();
            return;
        }
        if (i == 102) {
            ALog.i("MPFPendantComponent", "onViewCreated");
            this.b = false;
            EventBusWrapper.register(this);
            final ICoinStrategyParamsService iCoinStrategyParamsServiceLIZ = CoinStrategyParamsServiceImpl.LIZ();
            if (iCoinStrategyParamsServiceLIZ.openSeparateActivityExp()) {
                ((Handler) this.c.getValue()).post(new Runnable() { // from class: X.0esS
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        iCoinStrategyParamsServiceLIZ.trySeparateSettingsRequest("in_attach_activity");
                    }
                });
                ((Handler) this.c.getValue()).postDelayed(new Runnable() { // from class: X.0esT
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        iCoinStrategyParamsServiceLIZ.trySeparateSettingsRequest("in_after_create_5_second");
                    }
                }, 5000L);
            }
            if (iCoinStrategyParamsServiceLIZ.ignoreNunkiDelay()) {
                ((Handler) this.c.getValue()).post(new Runnable() { // from class: X.0esR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LLFZ();
                    }
                });
            } else if (NunkiOptAB.LIZ()) {
                ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(this, 445);
                Nunki nunki = C818850VxY.LIZ;
                if (nunki.LJIIIIZZ && nunki.LJII) {
                    if (!C800620VMb.LIZ()) {
                        aLambdaS856S0100000_25.invoke();
                    } else {
                        C1277010jE8.LIZLLL(aLambdaS856S0100000_25, new ALambdaS203S1100000_27("enable_ug_festival", (String) aLambdaS856S0100000_25, 20));
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("nunki is not working!!!hasInit:");
                    sb.append(nunki.LJII);
                    NunkiLog.LIZIZ(StringBuilderCache.release(sb));
                    aLambdaS856S0100000_25.invoke();
                }
            } else {
                ALambdaS856S0100000_25 aLambdaS856S0100000_252 = new ALambdaS856S0100000_25(this, 446);
                long jLIZ = C2065907wM.LIZ("enable_ug_festival");
                if (jLIZ > 0) {
                    BizDegradeStrategy.LIZIZ(jLIZ, "enable_ug_festival", aLambdaS856S0100000_252);
                } else {
                    BizDegradeStrategy.LIZJ("enable_ug_festival", aLambdaS856S0100000_252);
                }
            }
            ITeenModeService.DefaultImpls.addTeenModeStatusListener$default(TeenModeServiceProxy.INSTANCE, new TeenModeStatusListener() { // from class: X.0eq0
                @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
                public final void onReceiveServerStatus(boolean z2) {
                }

                @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
                public final void onTeenModeStatusChange(boolean z2) {
                    if (!z2) {
                        ALog.i("MPFPendantComponent", "teenMode off");
                        ICoinGlobalManager iCoinGlobalManagerLIZ = CoinGlobalManager.LIZ();
                        if (iCoinGlobalManagerLIZ != null) {
                            iCoinGlobalManagerLIZ.setTeenModeTurnOffStatus(true);
                        }
                    }
                }
            }, false, 2, null);
            return;
        }
        if (i == 103) {
            ALog.i("MPFPendantComponent", "onDestroyView");
            EventBusWrapper.unregister(this);
        } else if (i == 104 && (fragment = getFragment()) != null) {
            CoinGlobalManager.LIZ().clearManagers(fragment, null);
        }
    }
}
