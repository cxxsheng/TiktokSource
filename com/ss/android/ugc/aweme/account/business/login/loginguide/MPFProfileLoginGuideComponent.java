package com.ss.android.ugc.aweme.account.business.login.loginguide;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0O4K;
import X.C0VW1;
import X.C0VWC;
import X.C0XZO;
import X.C11AQ;
import X.C1277010jE8;
import X.C19512111Fk;
import X.C2065907wM;
import X.C565630M0g;
import X.C788130Up6;
import X.C800620VMb;
import X.C818850VxY;
import X.InterfaceC854850XYq;
import Y.AObserverS242S0100000_12;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AwemeAccountStrategyService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotBusiness;
import com.ss.android.ugc.aweme.profile.experiment.ProfileDotFixSetting;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS203S1100000_27;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes14.dex */
public final class MPFProfileLoginGuideComponent extends BaseComponent<ViewModel> implements C11AQ {
    public static final /* synthetic */ Collection b;
    public C0XZO a;

    static {
        ArrayList arrayList = new ArrayList(4);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BEFORE_SUPER_ON_VIEW_CREATED, false, "beforeSuperOnViewCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_VIEW_CREATED, false, "onViewCreate"));
        arrayList.add(new C0O4K(103, 0, State.ON_DESTROY, false, "onDestroy"));
        arrayList.add(new C0O4K(104, 0, State.ON_RESUME, false, "onResume"));
    }

    @Override // X.C11AQ
    public final void KP0() {
        C0XZO.LJ = false;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFProfileLoginGuideComponent";
    }

    @Override // X.C11AQ
    public final boolean yU() {
        return C0XZO.LJ;
    }

    public final void LLFZ() {
        C0XZO c0xzo = this.a;
        if (c0xzo != null) {
            if (!AccountProxyService.userService().isLogin()) {
                if (c0xzo.LIZJ == null) {
                    c0xzo.LIZJ = C19512111Fk.LIZIZ.getIProfileDotManager().LJJIJIIJIL("my_tab", ProfileDotBusiness.PROFILE_LOGIN_GUIDE, c0xzo.LIZLLL);
                }
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ProfileLoginGuideManager$displayProfileLoginGuide$1(c0xzo, null), 2, null);
            } else {
                Keva keva = C0VWC.LIZ;
                AwemeAccountStrategyService.LIZ.getClass();
                C0VW1.LIZ().LJI(C0VWC.LIZIZ, "count_condition");
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [X.0XZQ] */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            Fragment fragment = getFragment();
            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.bytedance.ies.uikit.base.AbsFragment");
            this.a = new C0XZO((AbsFragment) fragment);
            return;
        }
        if (i == 102) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LIZ(C11AQ.class, this, activity);
            final C0XZO c0xzo = this.a;
            if (c0xzo != null) {
                C565630M0g c565630M0g = AbstractC21647719h2.w;
                Fragment fragment2 = getFragment();
                Intrinsics.checkNotNull(fragment2);
                FragmentActivity activity2 = fragment2.getActivity();
                Intrinsics.checkNotNull(activity2);
                c565630M0g.getClass();
                AbstractC21647719h2 stateManager = C565630M0g.LIZ(activity2);
                Intrinsics.checkNotNullParameter(stateManager, "stateManager");
                stateManager.ql1(c0xzo.LIZ, new AObserverS242S0100000_12(c0xzo, 0));
                AccountProxyService.get().addLoginOrLogoutListener(c0xzo.LIZIZ);
                c0xzo.LIZ.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0XYr
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        AccountProxyService.get().removeLoginOrLogoutListener(c0xzo.LIZIZ);
                        if (ProfileDotFixSetting.LIZIZ) {
                            C19512111Fk.LIZIZ.getIProfileDotManager().LJJII("my_tab", ProfileDotBusiness.PROFILE_LOGIN_GUIDE, c0xzo.LIZLLL);
                            c0xzo.LIZLLL = null;
                        }
                    }
                });
                c0xzo.LIZLLL = new InterfaceC854850XYq() { // from class: X.0XZQ
                    @Override // X.InterfaceC854850XYq
                    public final boolean LJ() {
                        return C0XZO.LJ;
                    }

                    @Override // X.InterfaceC854850XYq
                    public final void LIZJ(C0XTT result) {
                        IHomeBottomTabAbility bottomTabAbility;
                        InterfaceC2265571DfE bubbleManager;
                        C13EV c13evLIZ;
                        C13EV c13evLIZ2;
                        Intrinsics.checkNotNullParameter(result, "result");
                        int i2 = C853620XTx.LIZ[result.LIZ.ordinal()];
                        if (i2 != 1) {
                            if (i2 == 2) {
                                C0XZO c0xzo2 = c0xzo;
                                if (c0xzo2.LIZ.isViewValid() && (c13evLIZ2 = C854870XYs.LIZ()) != null) {
                                    c13evLIZ2.J10(false);
                                }
                                if (c0xzo2.LIZ.isViewValid() && (c13evLIZ = C854870XYs.LIZ()) != null) {
                                    c13evLIZ.qR0();
                                }
                                if (c0xzo2.LIZ.isViewValid() && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null && (bubbleManager = bottomTabAbility.getBubbleManager()) != null) {
                                    bubbleManager.LIZ();
                                }
                                C0XZO.LJ = false;
                                return;
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        C0XZO c0xzo3 = c0xzo;
                        c0xzo3.getClass();
                        Keva keva = C0VWC.LIZ;
                        AwemeAccountStrategyService.LIZ.getClass();
                        C0VW1.LIZ().LJ(C0VWC.LIZIZ);
                        if (c0xzo3.LIZ.isViewValid()) {
                            C13EV c13evLIZ3 = C854870XYs.LIZ();
                            if (c13evLIZ3 != null) {
                                c13evLIZ3.J10(true);
                            }
                            C0XZO.LJ = true;
                        }
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("show_type", "red_dot");
                        eventMapBuilderNewBuilder.appendParam("show_text", "");
                        eventMapBuilderNewBuilder.appendParam("params_for_special", "uc_login");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("mine_login_status_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.account.business.login.loginguide.ProfileLoginGuideManager", "com.ss.android.ugc.aweme.account.business.login.loginguide.ProfileLoginGuideManager", "mobGuideShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                    }
                };
                return;
            }
            return;
        }
        if (i == 103) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(C11AQ.class, this);
            return;
        }
        if (i == 104) {
            if (NunkiOptAB.LIZ()) {
                ALambdaS851S0100000_20 aLambdaS851S0100000_20 = new ALambdaS851S0100000_20(this, 254);
                Nunki nunki = C818850VxY.LIZ;
                if (nunki.LJIIIIZZ && nunki.LJII) {
                    if (!C800620VMb.LIZ()) {
                        aLambdaS851S0100000_20.invoke();
                        return;
                    } else {
                        C1277010jE8.LIZLLL(aLambdaS851S0100000_20, new ALambdaS203S1100000_27("enable_tab_redpoint_degrade", (String) aLambdaS851S0100000_20, 7));
                        return;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("nunki is not working!!!hasInit:");
                sb.append(nunki.LJII);
                NunkiLog.LIZIZ(StringBuilderCache.release(sb));
                aLambdaS851S0100000_20.invoke();
                return;
            }
            ALambdaS851S0100000_20 aLambdaS851S0100000_202 = new ALambdaS851S0100000_20(this, 255);
            long jLIZ = C2065907wM.LIZ("enable_tab_redpoint_degrade");
            if (jLIZ > 0) {
                BizDegradeStrategy.LIZIZ(jLIZ, "enable_tab_redpoint_degrade", aLambdaS851S0100000_202);
            } else {
                BizDegradeStrategy.LIZJ("enable_tab_redpoint_degrade", aLambdaS851S0100000_202);
            }
        }
    }
}
