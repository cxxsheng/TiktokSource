package com.ss.android.ugc.aweme.homepage.tetris.social.mainpagefragment;

import X.AbstractC21647719h2;
import X.AbstractC2209641BTj;
import X.C039G;
import X.C0O4K;
import X.C0VSS;
import X.C0XU1;
import X.C1006580cBx;
import X.C1021890cae;
import X.C142S;
import X.C16EO;
import X.C1BQP;
import X.C1BSL;
import X.C21626919dg;
import X.C2209211BRs;
import X.C2209831BUc;
import X.C2397141Ilx;
import X.C565630M0g;
import X.C788130Up6;
import X.InterfaceC1147250fqq;
import X.InterfaceC1339640kr9;
import X.InterfaceC1671650tUe;
import X.InterfaceC1676770tcu;
import X.InterfaceC20236113zw;
import X.InterfaceC2209291BSa;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dot.FollowFlowerYellowDotDowngrade;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.main.auto_refresh.AutoRefreshType;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.page.manager.RouteManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MPFFeedFollowAbilityComponent extends BaseComponent<ViewModel> implements InterfaceC20236113zw {
    public static boolean d;
    public static final /* synthetic */ Collection e;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 813));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 300));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 812));

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return e;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFFeedFollowAbilityComponent";
    }

    public final AbstractC21647719h2 LLI() {
        return (AbstractC21647719h2) this.b.getValue();
    }

    @Override // X.InterfaceC20236113zw
    public final boolean TG0() {
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = getActivity();
        c565630M0g.getClass();
        return C565630M0g.LIZ(activity).isCurrentPager("page_feed");
    }

    public final String LLFZ() {
        if (LLI().Wl1()) {
            return "live";
        }
        if (LLI().Ul1()) {
            return "number_dot";
        }
        if (LLI().Vl1()) {
            return "yellow_dot";
        }
        return "";
    }

    static {
        ArrayList arrayList = new ArrayList(5);
        e = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.PAGE_SELECTED, false, "onPageSelected"));
        arrayList.add(new C0O4K(103, 0, State.ON_START, false, "onStart"));
        arrayList.add(new C0O4K(104, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(105, 0, State.BOTTOM_TAB_CLICK, false, "onBottomTabClick"));
        d = true;
    }

    public final void LLII() {
        if (C2397141Ilx.LIZIZ.LJIIL()) {
            String strLLFZ = LLFZ();
            String strLIZIZ = C16EO.LIZIZ(((C21626919dg) this.c.getValue()).i);
            String strLIZJ = C16EO.LIZJ(((C21626919dg) this.c.getValue()).i);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("notice_type", strLLFZ);
            eventMapBuilderNewBuilder.appendParam("author_id", strLIZIZ);
            eventMapBuilderNewBuilder.appendParam("group_id", strLIZJ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_homepage_followtab", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.follow.utils.FollowMobHelper", "com.ss.android.ugc.aweme.follow.utils.FollowMobHelper", "mobEnterFollowTab", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLIIII() {
        /*
            r11 = this;
            androidx.fragment.app.FragmentActivity r0 = r11.getActivity()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r0)
            java.lang.Class<X.0jmD> r0 = X.C1298140jmD.class
            androidx.lifecycle.ViewModel r0 = r1.get(r0)
            X.0jmD r0 = (X.C1298140jmD) r0
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r1 = r0.f
            java.lang.Object r0 = r1.getValue()
            if (r0 == 0) goto L4e
            java.lang.Object r0 = r1.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 <= 0) goto L4e
            java.lang.String r3 = "yellow_dot"
        L29:
            java.lang.String r4 = "enter_homepage_friends"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = new com.ss.android.ugc.aweme.app.event.EventMapBuilder
            r2.<init>()
            java.lang.String r1 = "enter_method"
            java.lang.String r0 = "click_bottom_icon"
            r2.appendParam(r1, r0)
            java.lang.String r0 = "notice_type"
            r2.appendParam(r0, r3)
            java.util.Map r5 = r2.builder()
            java.lang.String r6 = "com.ss.android.ugc.aweme.homepage.tetris.social.mainpagefragment.MPFFeedFollowAbilityComponent"
            java.lang.String r7 = "com.ss.android.ugc.aweme.homepage.tetris.social.mainpagefragment.MPFFeedFollowAbilityComponent"
            java.lang.String r8 = "mobEnterFriendsTab"
            java.lang.String r9 = "()V"
            java.lang.String r10 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)
            return
        L4e:
            java.lang.String r3 = ""
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tetris.social.mainpagefragment.MPFFeedFollowAbilityComponent.LLIIII():void");
    }

    @Override // X.InterfaceC20236113zw
    public final boolean isUnderMainTab(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return MainActivityTabServiceImpl.LJI().isUnderMainTab(activity);
    }

    @Override // X.InterfaceC20236113zw
    public final boolean x5(Activity activity) {
        IMFPageAbility iMFPageAbility;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Fragment fragmentYk1 = LLI().Yk1();
        if (fragmentYk1 != null && C2397141Ilx.LIZIZ.LJJJJ(fragmentYk1)) {
            return true;
        }
        if (!(fragmentYk1 instanceof InterfaceC2209291BSa) || (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) == null) {
            return false;
        }
        return iMFPageAbility.mM();
    }

    @Override // X.InterfaceC20236113zw
    public final void mS0(TabRouteConfig routeConfig) {
        Intrinsics.checkNotNullParameter(routeConfig, "routeConfig");
        if (x5(getActivity())) {
            return;
        }
        FollowFlowerYellowDotDowngrade.LIZIZ();
        C1006580cBx.LIZIZ(AutoRefreshType.TAB_FOLLOW);
        if (C2397141Ilx.LIZIZ.LJIL()) {
            routeConfig.d.putBoolean("checkShowing", true);
            C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
            if (iMPFPageAbility != null) {
                iMPFPageAbility.qC("FOLLOW", routeConfig);
                return;
            }
            return;
        }
        ((AbstractC2209641BTj) this.a.getValue()).GW("HOME", routeConfig);
        InterfaceC1671650tUe mPFBottomBarAbility = EzHomePage.INSTANCE.getMPFBottomBarAbility(LLI().dl1("page_feed"));
        if (mPFBottomBarAbility != null) {
            mPFBottomBarAbility.yv0("MPFFeedFollowAbilityComponent_goToFollowInMainTabByPush", false);
        }
        ActivityResultCaller curFragment = ((AbstractC2209641BTj) this.a.getValue()).getCurFragment();
        if (curFragment instanceof InterfaceC2209291BSa) {
            ((InterfaceC2209291BSa) curFragment).cr();
            EventBusWrapper.post(new C1021890cae());
            Bundle bundle = new Bundle();
            C1BQP.LJI(routeConfig, bundle);
            bundle.putBoolean("checkShowing", true);
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            InterfaceC1676770tcu interfaceC1676770tcu = (InterfaceC1676770tcu) C788130Up6.LJFF(InterfaceC1676770tcu.class, activity);
            if (interfaceC1676770tcu != null && interfaceC1676770tcu.isViewValid()) {
                RouteManager routeManager = C2209211BRs.LIZ(getActivity()).e;
                Object obj = ((HashMap) InterfaceC1147250fqq.LIZ).get(1);
                Intrinsics.checkNotNull(obj);
                routeManager.LIZ(bundle, (String) obj);
                return;
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(ActivityStack.getValidTopActivity(), "aweme://land_tab?tabid=homepage_follow");
            smartRouteBuildRoute.withParam("enter_from", routeConfig.a);
            smartRouteBuildRoute.withParam("enter_method", routeConfig.b);
            smartRouteBuildRoute.withParam("route_cid", routeConfig.c);
            smartRouteBuildRoute.open();
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        String enterFrom;
        final TabRouteConfig tabRouteConfigLIZ;
        InterfaceC1339640kr9 interfaceC1339640kr9;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LJ(InterfaceC20236113zw.class, this, activity);
            return;
        }
        String string = null;
        if (i == 102) {
            if (bundle != null) {
                string = bundle.getString("pageName");
            }
            if (TextUtils.equals(string, "page_feed")) {
                LLII();
                return;
            }
            return;
        }
        if (i == 103) {
            if (!d) {
                LLII();
                return;
            }
            return;
        }
        if (i == 104) {
            d = false;
            return;
        }
        if (i == 105) {
            String str = LLI().j;
            if (bundle != null) {
                string = bundle.getString("bottomTabName");
            }
            ActivityResultCaller fragment = getFragment();
            if (!(fragment instanceof InterfaceC1339640kr9) || (interfaceC1339640kr9 = (InterfaceC1339640kr9) fragment) == null || (enterFrom = interfaceC1339640kr9.getEnterFrom()) == null) {
                enterFrom = "";
            }
            if (TextUtils.equals(string, "FRIENDS") && !TextUtils.equals("FRIENDS", str)) {
                Fragment fragment2 = getFragment();
                if (bundle == null || (tabRouteConfigLIZ = (TabRouteConfig) bundle.getParcelable("hp_route_config")) == null) {
                    tabRouteConfigLIZ = C1BQP.LIZ();
                }
                tabRouteConfigLIZ.c.length();
                if (fragment2 instanceof InterfaceC1339640kr9) {
                    if (!AccountProxyService.userService().isLogin()) {
                        if (!NoDoubleClickUtils.isDoubleClick(C2209831BUc.LJII())) {
                            String str2 = C0XU1.LIZ(fragment2).b;
                            FragmentActivity activity2 = getActivity();
                            C0VSS c0vss = new C0VSS();
                            c0vss.LIZ.putString("login_title", "登录后即可发现好友");
                            AccountProxyService.showLogin(activity2, str2, "click", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.1BSZ
                                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                                public final /* synthetic */ void onResultCancelled(Bundle bundle2) {
                                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle2);
                                }

                                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                                public final void onResultOK() {
                                    this.a.LLIIII();
                                    C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
                                    if (iMPFPageAbility != null) {
                                        iMPFPageAbility.qC("FRIENDS", tabRouteConfigLIZ);
                                    }
                                }
                            });
                        }
                    } else {
                        LLIIII();
                        C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
                        if (iMPFPageAbility != null) {
                            iMPFPageAbility.qC("FRIENDS", tabRouteConfigLIZ);
                        }
                    }
                }
            }
            if (Intrinsics.areEqual("HOME", string)) {
                if (1 == LLI().il1(LLI().al1()) && !Intrinsics.areEqual("HOME", str)) {
                    String strLLFZ = LLFZ();
                    String strLIZIZ = C16EO.LIZIZ(((C21626919dg) this.c.getValue()).i);
                    String strLIZJ = C16EO.LIZJ(((C21626919dg) this.c.getValue()).i);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("previous_page", enterFrom);
                    eventMapBuilderNewBuilder.appendParam("enter_method", "click_bottom_tab");
                    eventMapBuilderNewBuilder.appendParam("notice_type", strLLFZ);
                    eventMapBuilderNewBuilder.appendParam("author_id", strLIZIZ);
                    eventMapBuilderNewBuilder.appendParam("group_id", strLIZJ);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_homepage_followtab", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.follow.utils.FollowMobHelper", "com.ss.android.ugc.aweme.follow.utils.FollowMobHelper", "mobEnterFollowTab", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual("FOLLOW", string)) {
                return;
            }
            C142S.LIZLLL();
        }
    }
}
