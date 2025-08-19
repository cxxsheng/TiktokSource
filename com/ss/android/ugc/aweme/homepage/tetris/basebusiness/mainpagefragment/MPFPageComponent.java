package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0M4G;
import X.C0O4K;
import X.C1006580cBx;
import X.C1318760kJT;
import X.C1690660tzJ;
import X.C1690690tzM;
import X.C19346410fj;
import X.C1B2O;
import X.C1BQH;
import X.C1BQP;
import X.C1BSE;
import X.C1BSH;
import X.C1BSL;
import X.C1BSU;
import X.C1BSW;
import X.C1BSX;
import X.C1BTA;
import X.C1BTH;
import X.C1BTI;
import X.C1BTK;
import X.C20191713sm;
import X.C20199513u2;
import X.C2207811BMi;
import X.C2208691BPs;
import X.C2208711BPu;
import X.C2209211BRs;
import X.C2209371BSi;
import X.C2401111IsM;
import X.C565630M0g;
import X.C700290RSe;
import X.C782350Ufm;
import X.C788130Up6;
import X.C994460bsP;
import X.InterfaceC1146810fq8;
import X.InterfaceC1147250fqq;
import X.InterfaceC1339640kr9;
import X.InterfaceC1671650tUe;
import X.InterfaceC1676770tcu;
import X.InterfaceC2209291BSa;
import X.InterfaceC2209351BSg;
import X.InterfaceC829820Wa9;
import android.R;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.activitytab.ActivityTopicTabServiceImpl;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.util.DeeplinkVendorHelper;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.homepage.config.HomePageLeftEntranceList;
import com.ss.android.ugc.aweme.homepage.experiment.HpBugFixColdLandingHotContainerSubTab;
import com.ss.android.ugc.aweme.homepage.landing.listen.HomePageTabsOnSelectManager;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.main.auto_refresh.AutoRefreshType;
import com.ss.android.ugc.aweme.main.landing.push.IPushLandingService;
import com.ss.android.ugc.aweme.main.landing.push.PushLandingServiceImpl;
import com.ss.android.ugc.aweme.service.PublishLandingHomeService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.TetrisExecutor;
import com.ss.android.ugc.aweme.tetris.page.manager.RouteManager;
import com.ss.android.ugc.aweme.tools.external.api.publish.ToolsPublishService;
import com.ss.android.ugc.aweme.tools.external.publish.ToolsPublishServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes42.dex */
public final class MPFPageComponent extends BaseComponent<ViewModel> implements C1BSL {
    public static final /* synthetic */ Collection i;
    public C1318760kJT f;
    public boolean g;
    public final INearbyService a = NearbyServiceImpl.LIZIZ();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 290));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 296));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 291));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 288));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 289));

    static {
        ArrayList arrayList = new ArrayList(3);
        i = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_STOP, false, "onStop"));
        arrayList.add(new C0O4K(103, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return i;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFPageComponent";
    }

    public final AbsFragment LLI() {
        return (AbsFragment) this.b.getValue();
    }

    public final AbstractC21647719h2 LLII() {
        return (AbstractC21647719h2) this.c.getValue();
    }

    public final C1BQH LLIIII() {
        return (C1BQH) this.d.getValue();
    }

    @Override // X.C1BSL
    public final boolean Qd() {
        Fragment fragmentYk1 = LLII().Yk1();
        if (BaseMainPageExperimentHelper.LIZJ()) {
            IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
            if (!(fragmentYk1 instanceof InterfaceC2209291BSa) || iMFPageAbility == null || !iMFPageAbility.z70()) {
                return false;
            }
            return true;
        }
        if (!BaseMainPageExperimentHelper.LIZLLL()) {
            return false;
        }
        return C2401111IsM.LIZIZ.LLJJ(fragmentYk1);
    }

    public final InterfaceC1676770tcu LLFZ() {
        if (getActivity() != null) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            InterfaceC1676770tcu interfaceC1676770tcu = (InterfaceC1676770tcu) C788130Up6.LJFF(InterfaceC1676770tcu.class, activity);
            if (interfaceC1676770tcu == null && !this.g) {
                ActivityResultCaller activityResultCallerYk1 = LLII().Yk1();
                if (activityResultCallerYk1 instanceof InterfaceC1676770tcu) {
                    FragmentActivity activity2 = getActivity();
                    c788130Up6.getClass();
                    C788130Up6.LIZ(InterfaceC1676770tcu.class, (IAbility) activityResultCallerYk1, activity2);
                    this.g = true;
                }
                FragmentActivity activity3 = getActivity();
                c788130Up6.getClass();
                return (InterfaceC1676770tcu) C788130Up6.LJFF(InterfaceC1676770tcu.class, activity3);
            }
            return interfaceC1676770tcu;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1BSL
    public final void Qc0() {
        C2207811BMi.LIZIZ.LIZLLL("MPFPageComponent", "handleMainPageStop");
        Fragment fragmentYk1 = LLII().Yk1();
        if (fragmentYk1 != 0 && (fragmentYk1 instanceof InterfaceC2209291BSa)) {
            EzHomePage ezHomePage = EzHomePage.INSTANCE;
            C1BSW iMainFragmentPageStateAbility = ezHomePage.getIMainFragmentPageStateAbility();
            if (iMainFragmentPageStateAbility != null) {
                iMainFragmentPageStateAbility.handlePageStop(true);
            }
            C1BSW iMainFragmentPageStateAbility2 = ezHomePage.getIMainFragmentPageStateAbility();
            if (iMainFragmentPageStateAbility2 != null) {
                iMainFragmentPageStateAbility2.W0(4);
                return;
            }
            return;
        }
        if (fragmentYk1 instanceof C1BSX) {
            ((C1BSX) fragmentYk1).handlePageStop();
            return;
        }
        if (FamiliarTabService.INSTANCE.baseService().LLIILII(fragmentYk1) || !(fragmentYk1 instanceof C1BSU)) {
            return;
        }
        C1BSU c1bsu = (C1BSU) fragmentYk1;
        if (c1bsu != null) {
            c1bsu.handlePageStop();
        }
        C1BSU c1bsu2 = (C1BSU) fragmentYk1;
        if (c1bsu2 == null) {
            return;
        }
        c1bsu2.LIZJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1BSL
    public final void R61() {
        Fragment fragmentYk1 = LLII().Yk1();
        if (fragmentYk1 != 0 && (fragmentYk1 instanceof InterfaceC2209291BSa)) {
            ((InterfaceC2209291BSa) fragmentYk1).handlePageResume(true);
            C1BSW iMainFragmentPageStateAbility = EzHomePage.INSTANCE.getIMainFragmentPageStateAbility();
            if (iMainFragmentPageStateAbility != null) {
                iMainFragmentPageStateAbility.T7(4);
                return;
            }
            return;
        }
        if (fragmentYk1 instanceof C1BSX) {
            ((C1BSX) fragmentYk1).handlePageResume();
            return;
        }
        if (FamiliarTabService.INSTANCE.baseService().LLILZ(fragmentYk1) || !(fragmentYk1 instanceof C1BSU)) {
            return;
        }
        C1BSU c1bsu = (C1BSU) fragmentYk1;
        if (c1bsu != null) {
            c1bsu.handlePageResume();
        }
        C1BSU c1bsu2 = (C1BSU) fragmentYk1;
        if (c1bsu2 == null) {
            return;
        }
        c1bsu2.LIZIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1BSL
    public final void Y50() {
        Fragment fragmentYk1 = LLII().Yk1();
        if (fragmentYk1 != 0 && (fragmentYk1 instanceof InterfaceC2209291BSa)) {
            EzHomePage ezHomePage = EzHomePage.INSTANCE;
            C1BSW iMainFragmentPageStateAbility = ezHomePage.getIMainFragmentPageStateAbility();
            if (iMainFragmentPageStateAbility != null) {
                iMainFragmentPageStateAbility.handlePageStop(true);
            }
            C1BSW iMainFragmentPageStateAbility2 = ezHomePage.getIMainFragmentPageStateAbility();
            if (iMainFragmentPageStateAbility2 != null) {
                iMainFragmentPageStateAbility2.W0(4);
                return;
            }
            return;
        }
        if (fragmentYk1 instanceof C1BSX) {
            ((C1BSX) fragmentYk1).handlePageStop();
            return;
        }
        if (FamiliarTabService.INSTANCE.baseService().LLIILII(fragmentYk1)) {
            return;
        }
        if (fragmentYk1 instanceof C1BSU) {
            C1BSU c1bsu = (C1BSU) fragmentYk1;
            if (c1bsu != null) {
                c1bsu.handlePageStop();
            }
            C1BSU c1bsu2 = (C1BSU) fragmentYk1;
            if (c1bsu2 == null) {
                return;
            }
            c1bsu2.LIZJ();
            return;
        }
        if (!(fragmentYk1 instanceof C1B2O)) {
            return;
        }
        C1B2O c1b2o = (C1B2O) fragmentYk1;
        if (c1b2o != null) {
            c1b2o.handlePageStop(true);
        }
        C1B2O c1b2o2 = (C1B2O) fragmentYk1;
        if (c1b2o2 == null) {
            return;
        }
        C1690660tzJ c1690660tzJ = new C1690660tzJ(4, 2, 0);
        boolean zPush = SceneContextTracker.push(c1b2o2, "handlePauseP", "fragment");
        c1b2o2.handlePauseP(c1690660tzJ);
        SceneContextTracker.pop(zPush);
    }

    @Override // X.C1BSL
    public final Fragment hb0(String str) {
        return LLIIII().cQ0(str);
    }

    @Override // X.C1BSL
    public final void kM(final String pushTab) {
        Intrinsics.checkNotNullParameter(pushTab, "pushTab");
        EventBusWrapper.post(new Object(pushTab) { // from class: X.0b30
            public final String LIZ;
            public final String LIZIZ;

            public final Object[] LIZ() {
                return new Object[]{this.LIZ, this.LIZIZ};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C962590b30) {
                    return CheckNpe.checkEqual(((C962590b30) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("TryRefreshTabWithPushEnter:%s,%s", LIZ());
            }

            {
                Intrinsics.checkNotNullParameter(pushTab, "pushTab");
                this.LIZ = pushTab;
                this.LIZIZ = "MPFPageComponent";
            }
        });
    }

    @Override // X.C1BSL
    public final void Uw(String str) {
        FragmentActivity activity = getActivity();
        DeeplinkVendorHelper deeplinkVendorHelper = DeeplinkVendorHelper.LIZ;
        if (activity != null && (activity instanceof AmeActivity)) {
            ((AmeActivity) activity).tryRemoveDeeplinkBackView();
        }
        ((C19346410fj) this.e.getValue()).b.setValue(str);
        if (TextUtils.equals(str, "page_feed")) {
            IMProxy.get().getInnerPushService().LJIIJ();
        }
    }

    @Override // X.C1BSL
    public final void jV0(TabRouteConfig routeConfig) {
        String strRL0;
        Intrinsics.checkNotNullParameter(routeConfig, "routeConfig");
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        IMFPageAbility iMFPageAbility = ezHomePage.getIMFPageAbility();
        if (iMFPageAbility != null && iMFPageAbility.onFeedPage()) {
            return;
        }
        C1006580cBx.LIZIZ(AutoRefreshType.TAB_RECOMMEND);
        LLIIII().GW("HOME", routeConfig);
        InterfaceC1671650tUe mPFBottomBarAbility = ezHomePage.getMPFBottomBarAbility(LLI());
        if (mPFBottomBarAbility != null) {
            mPFBottomBarAbility.yv0("MPFPageComponent_goToRecommendFeed", false);
        }
        Fragment curFragment = LLIIII().getCurFragment();
        if ((curFragment instanceof InterfaceC2209291BSa) && curFragment != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("checkShowing", true);
            C1BQP.LJI(routeConfig, bundle);
            if (iMFPageAbility == null || (strRL0 = iMFPageAbility.rL0()) == null) {
                Object obj = ((HashMap) InterfaceC1147250fqq.LIZ).get(0);
                Intrinsics.checkNotNull(obj);
                strRL0 = (String) obj;
            }
            C2209211BRs.LIZ(getActivity()).e.LIZ(bundle, strRL0);
        }
    }

    @Override // X.C1BSL
    public final void s31(TabRouteConfig routeConfig) {
        InterfaceC2209291BSa interfaceC2209291BSa;
        String strRL0;
        Intrinsics.checkNotNullParameter(routeConfig, "routeConfig");
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        IMFPageAbility iMFPageAbility = ezHomePage.getIMFPageAbility();
        if (iMFPageAbility != null && iMFPageAbility.onFeedPage() && Intrinsics.areEqual(LLIIII().sc(), "HOME")) {
            return;
        }
        C1006580cBx.LIZIZ(AutoRefreshType.TAB_RECOMMEND);
        LLIIII().GW("HOME", routeConfig);
        InterfaceC1671650tUe mPFBottomBarAbility = ezHomePage.getMPFBottomBarAbility(LLI());
        if (mPFBottomBarAbility != null) {
            mPFBottomBarAbility.yv0("MPFPageComponent_goToRecommendInMainTabByPush", false);
        }
        ActivityResultCaller curFragment = LLIIII().getCurFragment();
        if ((curFragment instanceof InterfaceC2209291BSa) && (interfaceC2209291BSa = (InterfaceC2209291BSa) curFragment) != null) {
            interfaceC2209291BSa.cr();
            Bundle bundle = new Bundle();
            bundle.putBoolean("checkShowing", true);
            C1BQP.LJI(routeConfig, bundle);
            if (iMFPageAbility == null || (strRL0 = iMFPageAbility.rL0()) == null) {
                Object obj = ((HashMap) InterfaceC1147250fqq.LIZ).get(0);
                Intrinsics.checkNotNull(obj);
                strRL0 = (String) obj;
            }
            C2209211BRs.LIZ(getActivity()).e.LIZ(bundle, strRL0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x007e, code lost:
    
        return new X.C1BTK(r8);
     */
    @Override // X.C1BSL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C20199513u2 zi0(final java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r0 = "tabId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            r3 = 0
            if (r0 == 0) goto Ld
            return r3
        Ld:
            com.ss.android.ugc.aweme.homepage.config.HomePageLeftEntranceList[] r6 = com.ss.android.ugc.aweme.homepage.config.HomePageLeftEntranceList.values()
            int r4 = r6.length
            r5 = 0
            r1 = 0
        L14:
            if (r1 >= r4) goto L2f
            r2 = r6[r1]
            java.lang.String r0 = r2.getId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)
            if (r0 == 0) goto L2c
            X.1BTH r1 = new X.1BTH
            java.lang.String r0 = r2.getId()
            r1.<init>(r0)
            return r1
        L2c:
            int r1 = r1 + 1
            goto L14
        L2f:
            com.ss.android.ugc.aweme.homepage.config.HomePageRightEntranceList[] r4 = com.ss.android.ugc.aweme.homepage.config.HomePageRightEntranceList.values()
            int r1 = r4.length
        L34:
            if (r5 >= r1) goto L4f
            r2 = r4[r5]
            java.lang.String r0 = r2.getId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)
            if (r0 == 0) goto L4c
            X.1BTJ r1 = new X.1BTJ
            java.lang.String r0 = r2.getId()
            r1.<init>(r0)
            return r1
        L4c:
            int r5 = r5 + 1
            goto L34
        L4f:
            X.1BTA r0 = X.C1BTA.LIZIZ
            java.lang.String r2 = r0.LJIJJLI(r8)
            int r1 = r2.hashCode()
            r0 = -1385390180(0xffffffffad6c9f9c, float:-1.3450487E-11)
            if (r1 == r0) goto L7f
            r0 = -1188378498(0xffffffffb92ac87e, float:-1.6287153E-4)
            if (r1 == r0) goto L71
            r0 = 910467728(0x3644a290, float:2.93009E-6)
            if (r1 != r0) goto L70
            java.lang.String r0 = "homepage_home"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L79
        L70:
            return r3
        L71:
            java.lang.String r0 = "homepage_hot_container"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L70
        L79:
            X.1BTK r3 = new X.1BTK
            r3.<init>(r8)
            return r3
        L7f:
            java.lang.String r0 = "homepage_bottom"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L70
            X.1BTI r3 = new X.1BTI
            r3.<init>(r8)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFPageComponent.zi0(java.lang.String):X.13u2");
    }

    @Override // X.C1BSL
    public final void V90(Object data, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        C1318760kJT c1318760kJT = this.f;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(data, key);
        }
    }

    public final void LLIIIZ(String str, TabRouteConfig tabRouteConfig) {
        RouteManager routeManager = C2209211BRs.LIZ(getActivity()).e;
        Bundle bundle = new Bundle();
        bundle.putBoolean("smoothScroll", false);
        bundle.putBoolean("checkParentShowing", true);
        C1BQP.LJI(tabRouteConfig, bundle);
        routeManager.LIZ(bundle, str);
    }

    @Override // X.C1BSL
    public final boolean gQ(Intent intent, TabRouteConfig routeConfig) {
        Intrinsics.checkNotNullParameter(routeConfig, "routeConfig");
        String stringExtra = intent.getStringExtra("channel");
        if (TextUtils.isEmpty(stringExtra)) {
            return false;
        }
        if (!Intrinsics.areEqual("nearby", stringExtra) && !Intrinsics.areEqual("learn", stringExtra)) {
            if (!Intrinsics.areEqual("baike", stringExtra)) {
                return false;
            }
            return LLIIIL(stringExtra, routeConfig);
        }
        Intrinsics.checkNotNull(stringExtra);
        return LLIIIL(stringExtra, routeConfig);
    }

    public final boolean LLIIIL(String str, TabRouteConfig tabRouteConfig) {
        AbsFragment absFragment;
        Fragment fragmentYk1 = LLII().Yk1();
        IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
        if ((fragmentYk1 instanceof InterfaceC2209291BSa) && iMFPageAbility != null) {
            if (LLFZ() == null) {
                return false;
            }
            if ((fragmentYk1 instanceof AbsFragment) && (absFragment = (AbsFragment) fragmentYk1) != null && absFragment.isViewValid()) {
                iMFPageAbility.Vq0(str, tabRouteConfig);
            } else {
                iMFPageAbility.Vq0(str, tabRouteConfig);
                C1318760kJT c1318760kJT = this.f;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(str, "jump_to_xtab_channel");
                }
                return false;
            }
        } else if (LLIIII().cQ0("HOME") instanceof InterfaceC2209291BSa) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                bottomTabAbility.ga0("HOME", tabRouteConfig);
            }
            if (LLFZ() == null) {
                return false;
            }
            if (iMFPageAbility != null) {
                iMFPageAbility.Vq0(str, tabRouteConfig);
            }
        }
        C1318760kJT c1318760kJT2 = this.f;
        if (c1318760kJT2 != null) {
            c1318760kJT2.bl1(str, "jump_to_xtab_channel");
        }
        return true;
    }

    @Override // X.C1BSL
    public final void Sj0(String tabId, TabRouteConfig routeConfig) {
        String strCurrentShowTab;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(routeConfig, "routeConfig");
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (!Intrinsics.areEqual(strCurrentShowTab, tabId)) {
            C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
            if (iMPFPageAbility != null) {
                iMPFPageAbility.Qc0();
            }
            boolean zXO = LLIIII().Yk1().xO();
            LLIIII().GW(C2208711BPu.LIZLLL(tabId), routeConfig);
            if (zXO) {
                C0M4G.LIZ(getActivity()).v.postValue(Boolean.TRUE);
            }
        }
    }

    @Override // X.C1BSL
    public final void qC(String targetTabName, TabRouteConfig routeConfig) {
        Intrinsics.checkNotNullParameter(targetTabName, "targetTabName");
        Intrinsics.checkNotNullParameter(routeConfig, "routeConfig");
        Qc0();
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toTargetTab, targetTabName:");
        sb.append(targetTabName);
        c2207811BMi.LIZLLL("MPFPageComponent", StringBuilderCache.release(sb));
        LLIIII().GW(targetTabName, routeConfig);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("changeTab by toTargetTab, targetTabName = ");
        sb2.append(targetTabName);
        AbsFragment absFragment = null;
        C700290RSe.LIZ(StringBuilderCache.release(sb2), null);
        AbsFragment absFragmentLLI = LLI();
        if (absFragmentLLI instanceof InterfaceC1339640kr9) {
            absFragment = absFragmentLLI;
        }
        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
        ToolsPublishService toolsPublishServiceLIZIZ = ToolsPublishServiceImpl.LIZIZ();
        if (Intrinsics.areEqual("FAMILIAR", targetTabName) && !toolsPublishServiceLIZIZ.needHidePublishViewOnFamiliarTab(LLI().getActivity())) {
            if (absFragment != null) {
                toolsPublishServiceLIZIZ.tryShowPublishViewIfNeed(LLI().getActivity());
            }
        } else if (absFragment != null) {
            PublishLandingHomeService.LIZ.getClass();
            PublishLandingHomeService.Companion.LIZ().LIZJ();
            toolsPublishServiceLIZIZ.hidePublishView(LLI().getActivity());
        }
        InterfaceC1671650tUe mPFBottomBarAbility = EzHomePage.INSTANCE.getMPFBottomBarAbility(LLI());
        if (mPFBottomBarAbility != null) {
            mPFBottomBarAbility.yv0("MPFPageComponent_toTargetTab", true);
        }
    }

    @Override // X.C1BSL
    public final boolean w11(C20199513u2 tabLocation, TabRouteConfig routeConfig) {
        String strCurrentShowTab;
        final String string;
        Bundle routeParams;
        String string2;
        Bundle routeParams2;
        Bundle routeParams3;
        FragmentActivity fragmentActivity;
        FragmentActivity fragmentActivity2;
        InterfaceC829820Wa9 homeSideBarAbility;
        Intrinsics.checkNotNullParameter(tabLocation, "tabLocation");
        Intrinsics.checkNotNullParameter(routeConfig, "routeConfig");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("routeToTab id:");
        sb.append(tabLocation.LIZ);
        C1BSE.LIZ("MPFPageComponent", StringBuilderCache.release(sb));
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        IMFPageAbility iMFPageAbility = ezHomePage.getIMFPageAbility();
        final String string3 = null;
        if (iMFPageAbility != null) {
            if (Intrinsics.areEqual(tabLocation.LIZ, "homepage_left_sidebar") && (homeSideBarAbility = ezHomePage.getHomeSideBarAbility()) != null && homeSideBarAbility.LJIILIIL()) {
                C1BSE.LIZ("MPFPageComponent", "routeToTab sidebar, but sidebar is already opened");
            } else {
                LifecycleOwner mainActivityLifecycleOwner = ezHomePage.getMainActivityLifecycleOwner();
                if ((mainActivityLifecycleOwner instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) mainActivityLifecycleOwner) != null) {
                    AbstractC21647719h2.w.getClass();
                    AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity2);
                    if (!abstractC21647719h2LIZ.isCurrentPager("page_feed")) {
                        abstractC21647719h2LIZ.Il1("page_feed", routeConfig);
                    }
                }
            }
        }
        if (tabLocation instanceof C1BTK) {
            String tabId = tabLocation.LIZ;
            C1BTA c1bta = C1BTA.LIZIZ;
            String strLJIJJLI = c1bta.LJIJJLI(tabId);
            if (!Intrinsics.areEqual(strLJIJJLI, "homepage_home")) {
                if (!(LLIIII().getCurFragment() instanceof InterfaceC2209291BSa)) {
                    boolean zXO = LLIIII().Yk1().xO();
                    C1BSH c1bsh = C1BSH.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("containerId: ");
                    sb2.append(strLJIJJLI);
                    sb2.append(" hasChanged:");
                    sb2.append(zXO);
                    c1bsh.LIZLLL("MPFPageComponent", StringBuilderCache.release(sb2));
                    C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
                    if (iMPFPageAbility != null) {
                        iMPFPageAbility.Qc0();
                    }
                    LLIIII().GW("HOME", routeConfig);
                    if (zXO) {
                        C0M4G.LIZ(getActivity()).v.postValue(Boolean.TRUE);
                    }
                }
                String strLJIJJLI2 = c1bta.LJIJJLI(tabId);
                if (!Intrinsics.areEqual(strLJIJJLI2, "homepage_home") && !Intrinsics.areEqual(strLJIJJLI2, "homepage_bottom")) {
                    C2209371BSi c2209371BSi = C2209211BRs.LIZ(getActivity()).f;
                    C2208691BPs.LIZ.getClass();
                    if (c2209371BSi.LIZIZ(C2208691BPs.LJ(tabId))) {
                        LLIIIZ(C2208691BPs.LJ(tabId), routeConfig);
                    } else {
                        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                        if (bottomTabAbility != null) {
                            C782350Ufm viewModel = bottomTabAbility.getViewModel();
                            viewModel.getClass();
                            Intrinsics.checkNotNullParameter(tabId, "routeTabId");
                            viewModel.d.setValue(tabId);
                        }
                        if (((Boolean) HpBugFixColdLandingHotContainerSubTab.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(strLJIJJLI2, "homepage_hot_container")) {
                            if (C2209211BRs.LIZ(getActivity()).f.LIZIZ(C2208691BPs.LJ(strLJIJJLI))) {
                                LLIIIZ(C2208691BPs.LJ(strLJIJJLI), routeConfig);
                                return true;
                            }
                            getActivity().getIntent().putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", C2208691BPs.LJ(strLJIJJLI));
                            getActivity().getIntent().putExtra("hp_route_config", routeConfig);
                            if (!(LLIIII().getCurFragment() instanceof InterfaceC2209291BSa)) {
                                LLIIII().GW("HOME", routeConfig);
                                return true;
                            }
                        } else {
                            LLIIIZ(C2208691BPs.LJ(strLJIJJLI), routeConfig);
                            return true;
                        }
                    }
                    return true;
                }
                C2208691BPs.LIZ.getClass();
                LLIIIZ(C2208691BPs.LJ(tabId), routeConfig);
                return true;
            }
            if (getActivity() == null) {
                return false;
            }
            if (iMFPageAbility == null) {
                Intent intent = getActivity().getIntent();
                C2208691BPs.LIZ.getClass();
                intent.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", C2208691BPs.LJ(tabId));
                getActivity().getIntent().putExtra("hp_route_config", routeConfig);
                if (!(LLIIII().getCurFragment() instanceof InterfaceC2209291BSa)) {
                    LLIIII().GW("HOME", routeConfig);
                }
            } else if (c1bta.LJIILLIIL(tabId)) {
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                if (LLFZ() != null && ActivityTopicTabServiceImpl.LJJIII().LIZLLL(tabId)) {
                    Fragment fragmentYk1 = LLII().Yk1();
                    IMFPageAbility iMFPageAbility2 = ezHomePage.getIMFPageAbility();
                    if ((fragmentYk1 instanceof InterfaceC2209291BSa) && iMFPageAbility2 != null) {
                        if (!((AbsFragment) fragmentYk1).isViewValid()) {
                            iMFPageAbility2.Wa0(tabId, routeConfig);
                            return true;
                        }
                        iMFPageAbility2.Wa0(tabId, routeConfig);
                        return true;
                    }
                    if (LLIIII().cQ0("HOME") instanceof InterfaceC2209291BSa) {
                        IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                        if (bottomTabAbility2 != null) {
                            bottomTabAbility2.ga0("HOME", routeConfig);
                        }
                        if (iMFPageAbility2 != null) {
                            iMFPageAbility2.Wa0(tabId, routeConfig);
                            return true;
                        }
                    }
                }
            } else {
                if (!(LLIIII().getCurFragment() instanceof InterfaceC2209291BSa)) {
                    Sj0("homepage_home", routeConfig);
                }
                C2208691BPs.LIZ.getClass();
                iMFPageAbility.Xx(routeConfig, C2208691BPs.LJ(tabId));
                return true;
            }
        } else {
            if (tabLocation instanceof C1BTI) {
                Sj0(tabLocation.LIZ, routeConfig);
                return true;
            }
            if ((tabLocation instanceof C1BTH) && Intrinsics.areEqual(tabLocation.LIZ, HomePageLeftEntranceList.HOMEPAGE_LEFT_SIDEBAR.getId())) {
                IHomeBottomTabAbility bottomTabAbility3 = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility3 != null) {
                    strCurrentShowTab = bottomTabAbility3.currentShowTab();
                } else {
                    strCurrentShowTab = null;
                }
                if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
                    LifecycleOwner mainActivityLifecycleOwner2 = ezHomePage.getMainActivityLifecycleOwner();
                    if ((mainActivityLifecycleOwner2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivityLifecycleOwner2) != null) {
                        AbstractC21647719h2.w.getClass();
                        AbstractC21647719h2 abstractC21647719h2LIZ2 = C565630M0g.LIZ(fragmentActivity);
                        if (!abstractC21647719h2LIZ2.isCurrentPager("page_feed")) {
                            abstractC21647719h2LIZ2.Kl1(routeConfig);
                        }
                    }
                }
                Sj0("homepage_home", routeConfig);
                InterfaceC1146810fq8 homeRouteAbility = ezHomePage.getHomeRouteAbility();
                if (homeRouteAbility != null && (routeParams3 = homeRouteAbility.getRouteParams()) != null) {
                    string = routeParams3.getString("track_default_info");
                } else {
                    string = null;
                }
                InterfaceC1146810fq8 homeRouteAbility2 = ezHomePage.getHomeRouteAbility();
                if (homeRouteAbility2 != null && (routeParams2 = homeRouteAbility2.getRouteParams()) != null) {
                    string3 = routeParams2.getString("enter_from", "unknown");
                }
                InterfaceC1146810fq8 homeRouteAbility3 = ezHomePage.getHomeRouteAbility();
                final String str = "";
                if (homeRouteAbility3 != null && (routeParams = homeRouteAbility3.getRouteParams()) != null && (string2 = routeParams.getString("business_id", "")) != null) {
                    str = string2;
                }
                InterfaceC829820Wa9 homeSideBarAbility2 = ezHomePage.getHomeSideBarAbility();
                if (homeSideBarAbility2 != null) {
                    homeSideBarAbility2.x1(str);
                    homeSideBarAbility2.LJJLIIIJ(string3, str, Intrinsics.areEqual(string, ProfileManager.VERSION));
                    return true;
                }
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0XKn
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC829820Wa9 homeSideBarAbility3 = EzHomePage.INSTANCE.getHomeSideBarAbility();
                        if (homeSideBarAbility3 != null) {
                            String str2 = str;
                            String str3 = string3;
                            String str4 = string;
                            homeSideBarAbility3.x1(str2);
                            homeSideBarAbility3.LJJLIIIJ(str3, str2, Intrinsics.areEqual(str4, ProfileManager.VERSION));
                        }
                    }
                });
                return true;
            }
        }
        return true;
    }

    @Override // X.C1BSL
    public final String MY(Bundle bundle, Intent intent, TabRouteConfig routeConfig) {
        IPushLandingService iPushLandingServiceLIZLLL;
        Intent intent2 = intent;
        Intrinsics.checkNotNullParameter(routeConfig, "routeConfig");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPushLandingService.class, false);
        if (serviceFromMap != null) {
            iPushLandingServiceLIZLLL = (IPushLandingService) serviceFromMap;
        } else {
            iPushLandingServiceLIZLLL = PushLandingServiceImpl.LIZLLL();
        }
        if (intent2 == null) {
            intent2 = new Intent();
        }
        return iPushLandingServiceLIZLLL.LIZJ(bundle, intent2, routeConfig, getActivity(), LLIIII());
    }

    @Override // X.C1BSL
    public final boolean Vz(boolean z, boolean z2, boolean z3) {
        Fragment fragment;
        if ((z && ActivityStack.getTopActivity() != getActivity()) || getActivity().isFinishing() || getActivity().isDestroyed() || (fragment = getFragment()) == null || !fragment.getUserVisibleHint()) {
            return false;
        }
        if (z2) {
            ViewGroup viewGroup = (ViewGroup) getActivity().findViewById(R.id.content);
            int childCount = viewGroup.getChildCount();
            View viewFindViewById = getActivity().findViewById(com.ss.android.ugc.aweme.R.id.j23);
            int i2 = -1;
            for (int i3 = 0; i3 < childCount; i3++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i3);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == viewFindViewById) {
                    i2 = i3;
                }
                if (i2 >= 0 && i3 > i2 && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0 && (!z3 || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.isClickable())) {
                    return false;
                }
            }
        }
        Fragment fragment2 = getFragment();
        if (fragment2 == null || !fragment2.getUserVisibleHint()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0073 A[ADDED_TO_REGION] */
    @Override // X.C1BSL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean F01(com.ss.android.ugc.aweme.gateway.TabRouteConfig r10, java.lang.String r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFPageComponent.F01(com.ss.android.ugc.aweme.gateway.TabRouteConfig, java.lang.String, boolean):boolean");
    }

    @Override // X.C1BSL
    public final void Yg1(String str, String str2, Integer num, TabRouteConfig routeConfig) {
        C1318760kJT c1318760kJT;
        Intrinsics.checkNotNullParameter(routeConfig, "routeConfig");
        this.a.LLLJ(str);
        if (TextUtils.isEmpty(str)) {
            AsyncService.Companion.from(IExternalService.class).execute(AFLambdaS405S0000000_46.get$arr$(164));
        }
        if (!Qd()) {
            if (!TextUtils.isEmpty(str) && (c1318760kJT = this.f) != null) {
                c1318760kJT.bl1(num, "poi_type");
            }
            F01(routeConfig, str2, !TextUtils.isEmpty(str));
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        EventBusWrapper.post(new C994460bsP(true, null, null, 60));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i2, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i2, state, bundle, c039g, z);
        if (i2 == 101) {
            EventBusWrapper.register(this);
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LIZ(C1BSL.class, this, activity);
            HomePageTabsOnSelectManager homePageTabsOnSelectManager = (HomePageTabsOnSelectManager) this.h.getValue();
            if (homePageTabsOnSelectManager != null) {
                homePageTabsOnSelectManager.LIZIZ(null, null, new InterfaceC2209351BSg() { // from class: com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFPageComponent$registerHomePageTabsChangeListener$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC2209351BSg
                    public final void LIZ(String str) {
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        objectRef.element = str;
                        if (str == 0) {
                            return;
                        }
                        TetrisExecutor tetrisExecutor = TetrisExecutor.LIZ;
                        ALambdaS832S0100000_1 aLambdaS832S0100000_1 = new ALambdaS832S0100000_1(objectRef, (Ref.ObjectRef<String>) 295);
                        tetrisExecutor.getClass();
                        TetrisExecutor.LIZLLL(aLambdaS832S0100000_1, false);
                        String str2 = C20191713sm.LIZIZ;
                        if (str2 != null && !Intrinsics.areEqual(str2, objectRef.element)) {
                            C20191713sm.LIZ = null;
                            C20191713sm.LIZJ = "";
                        }
                    }
                });
            }
            this.f = C1318760kJT.Yk1(ViewModelProviders.of(getActivity()), getFragment());
            return;
        }
        if (i2 != 102 && i2 == 103) {
            C1BSE.LIZ("MPFPageComponent", "releaseHomePageTabsChangeListener");
            HomePageTabsOnSelectManager homePageTabsOnSelectManager2 = (HomePageTabsOnSelectManager) this.h.getValue();
            if (homePageTabsOnSelectManager2 != null) {
                homePageTabsOnSelectManager2.LIZ();
            }
        }
    }
}
