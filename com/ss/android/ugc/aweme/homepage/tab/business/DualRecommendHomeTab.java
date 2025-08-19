package com.ss.android.ugc.aweme.homepage.tab.business;

import X.AbstractC21647719h2;
import X.C098S;
import X.C1BK9;
import X.C1BKF;
import X.C1BKW;
import X.C1BKX;
import X.C1BL6;
import X.C1BN0;
import X.C1BNM;
import X.C1BOT;
import X.C1BQV;
import X.C1BTA;
import X.C20293214Lv;
import X.C21626919dg;
import X.C565630M0g;
import X.C782180UfV;
import X.C782190UfW;
import X.C8404039z;
import X.InterfaceC1234520i7b;
import Y.AConsumerS133S0100000_46;
import Y.AObserverS402S0200000_46;
import android.os.Bundle;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.c2feed.helper.EnterMethod;
import com.ss.android.ugc.aweme.c2feed.helper.ExitMethod;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.c2recommend.FeedC2RecommendServiceImpl;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntryEasyQuitExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2FeedSwitchPreviewEntry;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendPreRenderAb;
import com.ss.android.ugc.aweme.c2recommend.landing.optimize.C2LandingOptimizeExp;
import com.ss.android.ugc.aweme.c2recommend.landing.optimize.C2LandingOptimizeStrategy;
import com.ss.android.ugc.aweme.c2recommend.landing.optimize.EffectiveConditionAction;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService;
import com.ss.android.ugc.aweme.feed.controller.FeedVolumeMocHelper;
import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import com.ss.android.ugc.aweme.homepage.tab.business.DualRecommendHomeTab;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.mute.mutebusiness.serviceimpl.MuteModeServiceImpl;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes42.dex */
public final class DualRecommendHomeTab extends C1BQV {
    public static int k = -1;
    public Disposable c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public long g;
    public String h;
    public C1BK9 i;
    public String j;

    public final C1BKF LJJLI() {
        ActivityResultCaller activityResultCaller;
        C1BKF c1bkf;
        Fragment fragment;
        WeakReference<Fragment> weakReference = this.a.LIZJ;
        if (weakReference != null) {
            activityResultCaller = (Fragment) weakReference.get();
        } else {
            activityResultCaller = null;
        }
        if (activityResultCaller instanceof C1BKF) {
            c1bkf = (C1BKF) activityResultCaller;
        } else {
            c1bkf = null;
        }
        WeakReference<Fragment> weakReference2 = this.a.LIZJ;
        if (weakReference2 == null || (fragment = weakReference2.get()) == null || !fragment.isAdded()) {
            return null;
        }
        return c1bkf;
    }

    @Override // X.C1BQV, X.C1BN7
    public final Fragment fragment() {
        Fragment fragmentCommonImpl = FeedC2RecommendServiceImpl.LIZ().getFragmentCommonImpl();
        Bundle arguments = fragmentCommonImpl.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        C1BNM c1bnm = this.a;
        String str = c1bnm.LJI;
        if (str == null && (str = c1bnm.LJ) == null) {
            str = "";
        }
        arguments.putString("com.ss.android.ugc.aweme.intent.extra.EVENT_TYPE", str);
        fragmentCommonImpl.setArguments(arguments);
        return fragmentCommonImpl;
    }

    public final void LJJLIIIJJI() {
        if (Intrinsics.areEqual(this.j, EnterMethod.MEMORY_LANDING.getMethod())) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.g;
            C2LandingOptimizeStrategy.LIZIZ();
            int i = 0;
            if (C2LandingOptimizeStrategy.LIZJ().getBoolean("enter_effective_status", false)) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (jCurrentTimeMillis < C2LandingOptimizeExp.LIZIZ().LJ() * 1000) {
                    int i2 = C2LandingOptimizeStrategy.LIZJ().getInt("consecutive_exit_time", 0) + 1;
                    if (i2 >= C2LandingOptimizeExp.LIZIZ().LIZ()) {
                        C2LandingOptimizeStrategy.LIZJ().storeLong("exit_protection_start_time", jCurrentTimeMillis2);
                        C2LandingOptimizeStrategy.LIZJ().storeBoolean("enter_effective_status", false);
                        C2LandingOptimizeStrategy.LIZLLL(false);
                    } else {
                        i = i2;
                    }
                    C2LandingOptimizeStrategy.LIZJ().storeInt("consecutive_exit_time", i);
                    return;
                }
                C2LandingOptimizeStrategy.LIZJ().storeInt("consecutive_exit_time", 0);
            }
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final boolean isDarkMode() {
        Boolean value;
        QLiveData<Boolean> qLiveData;
        C2AcViewModel c2AcViewModel = (C2AcViewModel) this.e.getValue();
        Boolean boolValueOf = null;
        if (c2AcViewModel != null && (qLiveData = c2AcViewModel.f8790m) != null) {
            value = qLiveData.getValue();
        } else {
            value = null;
        }
        if (C098S.LIZIZ(value)) {
            return true;
        }
        C2PreviewViewModel c2PreviewViewModel = (C2PreviewViewModel) this.f.getValue();
        if (c2PreviewViewModel != null) {
            boolValueOf = Boolean.valueOf(c2PreviewViewModel.al1());
        }
        if (C098S.LIZIZ(boolValueOf) && C2FeedSwitchPreviewEntry.LIZIZ()) {
            return true;
        }
        return TiktokSkinHelper.isNightMode();
    }

    @Override // X.C1BQV
    public final void LJJJLL(Bundle bundle) {
        C1BN0 mPFTabChangeAbility;
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        this.c = null;
        C1BK9 c1bk9 = this.i;
        if (c1bk9 != null && (mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null)) != null) {
            mPFTabChangeAbility.bH0(c1bk9);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DualRecommendHomeTab(C1BNM tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 779));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 777));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 778));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0i7b, X.1BK9] */
    @Override // X.C1BQV, X.C1BN7
    public final void LIZ(Bundle bundle) {
        C2RecommendPreRenderAb.LIZ.getClass();
        if (C2RecommendPreRenderAb.LIZ()) {
            FragmentActivity fragmentActivityLJJIJLIJ = LJJIJLIJ();
            if (fragmentActivityLJJIJLIJ != null) {
                AbstractC21647719h2.w.getClass();
                AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivityLJJIJLIJ);
                abstractC21647719h2LIZ.ul1(fragmentActivityLJJIJLIJ, new AObserverS402S0200000_46(this, abstractC21647719h2LIZ, 0));
            }
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != 0) {
                ?? r0 = new InterfaceC1234520i7b() { // from class: X.1BK9
                    @Override // X.InterfaceC1234520i7b
                    public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                        Intrinsics.checkNotNullParameter(tabId, "tabId");
                        Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                        DualRecommendHomeTab dualRecommendHomeTab = this.a;
                        InterfaceC2386531INs interfaceC2386531INs = C2386521INr.LIZ;
                        dualRecommendHomeTab.h = C2386521INr.LJIIL(tabId, otherTabChangeInfo.LIZLLL, otherTabChangeInfo.LJ);
                    }
                };
                this.i = r0;
                mPFTabChangeAbility.kf1(r0);
            }
            if (this.c == null) {
                this.c = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 481), 73), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 482), 73));
            }
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJIILL(Bundle bundle) {
        C2RecommendPreRenderAb.LIZ.getClass();
        if (!C2RecommendPreRenderAb.LJFF()) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0XXi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("enterType", "background");
                        bundle2.putString("route_cid", "DualRecommendHomeTab_onEnter_illegal");
                        topTabAbility.switchToTab("homepage_hot", bundle2);
                    }
                }
            });
        }
        C21626919dg c21626919dg = (C21626919dg) this.d.getValue();
        if (c21626919dg != null) {
            c21626919dg.Zk1("homepage_square");
        }
        IFeedC2RecommendService iFeedC2RecommendServiceLIZ = FeedC2RecommendServiceImpl.LIZ();
        if (iFeedC2RecommendServiceLIZ != null) {
            iFeedC2RecommendServiceLIZ.switchToC2(true);
        }
        if (!C2RecommendPreRenderAb.LJFF()) {
            Exception exc = new Exception("unexpected DualRecommendHomeTab onEnter");
            ALog.e("DualRecommendHomeTab", "unexpected enter dual rec tab.", exc);
            EnsureManager.ensureNotReachHere(exc, "unexpected enter dual rec tab.");
        }
        k = -1;
    }

    public final void LJJLIIIJILLIZJL(String str) {
        String method;
        if (Intrinsics.areEqual(str, "click_bottom_tab")) {
            str = "click_button_icon";
        }
        if (Intrinsics.areEqual(this.j, "click_button_icon")) {
            method = EnterMethod.C2_RECOMMEND_CLICK_HOMEPAGE_HOME.getMethod();
        } else if (Intrinsics.areEqual(this.j, "click_hot_tab")) {
            method = EnterMethod.CLICK_HOMEPAGE_HOT_CONTAINER.getMethod();
        } else {
            method = this.j;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        eventMapBuilderNewBuilder.appendParam("process_id", C2VariableStore.INSTANCE.getProcessId("homepage_square"));
        eventMapBuilderNewBuilder.appendParam("enter_method", method);
        eventMapBuilderNewBuilder.appendParam("exit_method", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_homepage_square", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.business.DualRecommendHomeTab", "com.ss.android.ugc.aweme.homepage.tab.business.DualRecommendHomeTab", "sendExitMob", "(Ljava/lang/String;)V", "0");
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJJ(Bundle bundle, String exitType) {
        Intrinsics.checkNotNullParameter(exitType, "exitType");
        LJJLIIIJ(exitType, C1BOT.LIZ(bundle));
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJI(Bundle bundle, String enterType) {
        String string;
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        String string2 = null;
        if (bundle != null) {
            string = bundle.getString("enter_from");
            string2 = bundle.getString("enter_method");
        } else {
            string = null;
        }
        LJJLIIIIJ(enterType, string, string2);
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJIILIIL(String exitType, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(exitType, "exitType");
        if (!C1BTA.LIZIZ.LJJIIJ(tabId())) {
            return;
        }
        LJJLIIIJ(exitType, params);
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LLLILZLLLI(String refreshType, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        C1BKX.LIZLLL(params, refreshType);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) params);
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_square");
        eventMapBuilderNewBuilder.appendParam("process_id", C2VariableStore.INSTANCE.getProcessId("homepage_square"));
        eventMapBuilderNewBuilder.appendParam("dual_scene_enter_method", C2VariableStore.LJIIJJI("homepage_square"));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_homepage_hot", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.business.DualRecommendHomeTab", "com.ss.android.ugc.aweme.homepage.tab.business.DualRecommendHomeTab", "onRefreshMob", "(Ljava/util/Map;Ljava/lang/String;)V", "0");
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LIZLLL(String enterType, Map params) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        C1BKX.LIZIZ(params, enterType);
        LJJLIIIIJ(enterType, (String) params.get("enter_from"), (String) params.get("enter_method"));
        if (Intrinsics.areEqual(enterType, "click_bottom_tab")) {
            enterType = "click_button_icon";
        }
        if (enterType.length() == 0) {
            enterType = (String) params.get("enter_from");
            if (enterType == null) {
                enterType = "";
            }
        } else if (Intrinsics.areEqual(enterType, "landing") && (str = (String) params.get("enter_from")) != null) {
            enterType = str;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C8404039z.LIZ(eventMapBuilderNewBuilder, LJJIJLIJ());
        eventMapBuilderNewBuilder.appendParam("process_id", C2VariableStore.INSTANCE.getProcessId("homepage_square"));
        eventMapBuilderNewBuilder.appendParam("enter_from", enterType);
        String str2 = (String) params.get("click_position");
        if (str2 != null) {
            eventMapBuilderNewBuilder.appendParam("click_position", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_homepage_square", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.business.DualRecommendHomeTab", "com.ss.android.ugc.aweme.homepage.tab.business.DualRecommendHomeTab", "onEnterMob", "(Ljava/util/Map;Ljava/lang/String;)V", "0");
    }

    public final void LJJLIIIJ(final String str, Map map) {
        String str2;
        C782180UfV c782180UfVLIZ = C782190UfW.LIZ(LJJIJLIJ());
        if (c782180UfVLIZ != null) {
            c782180UfVLIZ.b.setValue(Boolean.FALSE);
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DualRecommendHomeTab_exitExtraMob");
        transmitHandler.post(new Runnable() { // from class: X.1BK8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1BKF c1bkfLJJLI = this.a.LJJLI();
                if (c1bkfLJJLI != null) {
                    DualRecommendHomeTab dualRecommendHomeTab = this.a;
                    String method = str;
                    String str3 = dualRecommendHomeTab.h;
                    if (Intrinsics.areEqual(method, "switch_top_tab") && Intrinsics.areEqual(str3, "click")) {
                        method = ExitMethod.CLICK_TOP_TAB.getMethod();
                    } else if (Intrinsics.areEqual(method, "switch_top_tab") && Intrinsics.areEqual(str3, "slide")) {
                        method = ExitMethod.SLIDE_TOP_TAB.getMethod();
                    } else {
                        ExitMethod exitMethod = ExitMethod.MINI_CONTROL;
                        if (Intrinsics.areEqual(method, exitMethod.getMethod())) {
                            method = exitMethod.getMethod();
                        }
                    }
                    c1bkfLJJLI.bv(new C1230080i0R(method, 1));
                }
            }
        });
        if (str != null && str.length() != 0) {
            str2 = str;
        } else {
            str2 = (String) map.get("enter_from");
            if (str2 == null) {
                str2 = "";
            }
        }
        if (C2LandingOptimizeExp.LIZ()) {
            if (Intrinsics.areEqual(str, ExitMethod.REPEAT_CLICK_TOP_TAB.getMethod()) || Intrinsics.areEqual(str, ExitMethod.REPEAT_CLICK_BOTTOM_TAB.getMethod()) || Intrinsics.areEqual(str, ExitMethod.PINCH_ZOOM_IN.getMethod()) || Intrinsics.areEqual(str, ExitMethod.HOMEPAGE_CONTROL.getMethod()) || Intrinsics.areEqual(str, ExitMethod.CLICK_BUTTON.getMethod()) || Intrinsics.areEqual(str, ExitMethod.CLICK_BACK_KEY.getMethod())) {
                CoroutineScope coroutineScope = C2LandingOptimizeStrategy.LIZ;
                C2LandingOptimizeStrategy.LIZ(EffectiveConditionAction.EXIT_C2_IN_SPECIFIC_MODE);
            }
            LJJLIIIJJI();
        }
        LJJLIIIJILLIZJL(str2);
        this.j = null;
    }

    @Override // X.C1BQV, X.C1BN7
    public final Map<String, String> LJLL(MainPageMobEvent event, C1BKW publicMobParams) {
        Keva keva;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
        if (event == MainPageMobEvent.EVENT_ENTER_HOMEPAGE_TAB) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
            c2VariableStore.getClass();
            C20293214Lv c20293214LvLJIIIZ = C2VariableStore.LJIIIZ("homepage_square");
            String strLJII = C2VariableStore.LJII();
            Intrinsics.checkNotNullParameter(strLJII, "<set-?>");
            c20293214LvLJIIIZ.LIZLLL = strLJII;
            linkedHashMap.put("process_id", c2VariableStore.getProcessId("homepage_square"));
            int i = k;
            if (i > 0) {
                linkedHashMap.put("click_position", String.valueOf(i));
            }
            if (Intrinsics.areEqual(EnterMethod.CLICK_INTERACTED_BUTTON.getMethod(), publicMobParams.LIZIZ) && C2EntryEasyQuitExp.LIZ() && (keva = C1BL6.LIZJ.LIZ) != null && keva.getBoolean("c2_show_easy_close", false)) {
                linkedHashMap.put("if_newui_hide", ProfileManager.VERSION);
            }
            boolean zLIZIZ = MuteModeServiceImpl.LJJ().LIZIZ();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            String str = FeedVolumeMocHelper.LIZ;
            linkedHashMap2.put("volume_pct", String.valueOf(FeedVolumeMocHelper.LJFF(4)));
            linkedHashMap2.put("if_default_mute", String.valueOf(ObjectExtKt.toInt(zLIZIZ)));
            linkedHashMap.putAll(linkedHashMap2);
            return linkedHashMap;
        }
        return C1BKX.LIZ(event, publicMobParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIIJ(java.lang.String r5, final java.lang.String r6, java.lang.String r7) {
        /*
            r4 = this;
            androidx.fragment.app.FragmentActivity r0 = r4.LJJIJLIJ()
            X.0UfV r0 = X.C782190UfW.LIZ(r0)
            if (r0 == 0) goto L11
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.b
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
        L11:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.c2feed.helper.C2GlobalVariable.LIZ
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.keva.Keva r1 = (com.bytedance.keva.Keva) r1
            java.lang.String r0 = "has_enter"
            r3 = 1
            r1.storeBoolean(r0, r3)
            long r0 = java.lang.System.currentTimeMillis()
            r4.g = r0
            java.lang.String r1 = "switch_top_tab"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            if (r0 == 0) goto L86
            java.lang.String r0 = "click_hot_tab"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r0 != 0) goto L42
            java.lang.String r0 = "back_feed_click"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r0 == 0) goto L86
        L42:
            com.ss.android.ugc.aweme.c2feed.helper.EnterMethod r0 = com.ss.android.ugc.aweme.c2feed.helper.EnterMethod.CLICK_HOMEPAGE_HOT_CONTAINER
            java.lang.String r5 = r0.getMethod()
        L48:
            r4.j = r5
            com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore r0 = com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore.INSTANCE
            if (r5 != 0) goto L50
            java.lang.String r5 = ""
        L50:
            r0.getClass()
            java.lang.String r0 = "homepage_square"
            X.14Lv r0 = com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore.LJIIIZ(r0)
            r0.LJIJJLI = r5
            X.1BNM r0 = r4.a
            java.lang.ref.WeakReference<androidx.fragment.app.Fragment> r0 = r0.LIZJ
            if (r0 == 0) goto L85
            java.lang.Object r0 = r0.get()
            androidx.fragment.app.Fragment r0 = (androidx.fragment.app.Fragment) r0
            if (r0 == 0) goto L85
            boolean r0 = r0.isAdded()
            if (r0 != r3) goto L85
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            r1.<init>(r0)
            java.lang.String r0 = "DualRecommendHomeTab_enterExtraMob"
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r1, r0)
            X.1BK7 r0 = new X.1BK7
            r0.<init>()
            r1.post(r0)
        L85:
            return
        L86:
            java.lang.String r0 = "click_button_icon"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r0 == 0) goto L95
            com.ss.android.ugc.aweme.c2feed.helper.EnterMethod r0 = com.ss.android.ugc.aweme.c2feed.helper.EnterMethod.C2_RECOMMEND_CLICK_HOMEPAGE_HOME
            java.lang.String r5 = r0.getMethod()
            goto L48
        L95:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            if (r0 == 0) goto Laa
            java.lang.String r0 = "slide"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r0 == 0) goto Laa
            com.ss.android.ugc.aweme.c2feed.helper.EnterMethod r0 = com.ss.android.ugc.aweme.c2feed.helper.EnterMethod.C2_RECOMMEND_SLIDE
            java.lang.String r5 = r0.getMethod()
            goto L48
        Laa:
            com.ss.android.ugc.aweme.c2feed.helper.EnterMethod r1 = com.ss.android.ugc.aweme.c2feed.helper.EnterMethod.MINI_CONTROL
            java.lang.String r0 = r1.getMethod()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto Lbb
            java.lang.String r5 = r1.getMethod()
            goto L48
        Lbb:
            java.lang.String r2 = "landing"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r2)
            if (r0 == 0) goto Ld5
            com.ss.android.ugc.aweme.c2feed.helper.EnterMethod r1 = com.ss.android.ugc.aweme.c2feed.helper.EnterMethod.C2_RECOMMEND_DEFAULT_LANDING
            java.lang.String r0 = r1.getMethod()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r0 == 0) goto Ld5
            java.lang.String r5 = r1.getMethod()
            goto L48
        Ld5:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r2)
            if (r0 == 0) goto L48
            com.ss.android.ugc.aweme.c2feed.helper.EnterMethod r1 = com.ss.android.ugc.aweme.c2feed.helper.EnterMethod.MEMORY_LANDING
            java.lang.String r0 = r1.getMethod()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r0 == 0) goto L48
            java.lang.String r5 = r1.getMethod()
            goto L48
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.business.DualRecommendHomeTab.LJJLIIIIJ(java.lang.String, java.lang.String, java.lang.String):void");
    }
}
