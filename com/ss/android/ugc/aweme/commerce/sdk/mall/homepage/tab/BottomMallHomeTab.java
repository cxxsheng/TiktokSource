package com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab;

import X.C0M1D;
import X.C0N6T;
import X.C0NE6;
import X.C0NF8;
import X.C0NIQ;
import X.C1027220cjF;
import X.C1271720j5b;
import X.C1351600lAR;
import X.C1BKP;
import X.C1BKW;
import X.C1BNM;
import X.C1BNO;
import X.C1BSB;
import X.C1BTA;
import X.C1BUP;
import X.C2178941A9h;
import X.C2209831BUc;
import X.C2254671D6o;
import X.C232600oL;
import X.C3187015i;
import X.C585360Mqp;
import X.C593520N9n;
import X.C615020NxZ;
import X.C616680O0p;
import X.C788130Up6;
import X.C853280XSp;
import X.C853490XTk;
import X.C858800Xfn;
import X.InterfaceC1340580ksf;
import X.InterfaceC2200951AyI;
import X.InterfaceC2210001BUt;
import X.InterfaceC583640Mo3;
import X.InterfaceC583650Mo4;
import X.RunnableC2254571D6e;
import X.RunnableC2254691D6q;
import X.ViewOnTouchListenerC2209041BRb;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.Window;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.IEnterTabPredict;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commerce.sdk.bubble.MallBubbleManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabAbility;
import com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.ability.BottomMallRefreshHandler;
import com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.BottomMallHomeTab;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.coinfeed.ECMallMultiTabCoinFeedFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.view.ECMallMultiTabFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallPreloadUtil;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.commerce.service.mall.IECMallOpenService;
import com.ss.android.ugc.aweme.commerce.service.models.IconConfig;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.BottomTabClickDelayFixExp;
import com.ss.android.ugc.aweme.experiment.ColdBootOptV3;
import com.ss.android.ugc.aweme.homepage.ILegouMessageServiceDefaultImpl;
import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import com.ss.android.ugc.aweme.homepage.tab.defaultimpl.HomePageDiffAbilityDefaultImpl;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.experiment.BootFinishDelayTimeExperiment;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.logger.WarmBootLogger;
import com.ss.android.ugc.aweme.main.experiment.BottomTabStatusBarFix;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class BottomMallHomeTab extends C1BUP implements InterfaceC2200951AyI, IEnterTabPredict, C0NE6 {
    public final /* synthetic */ BottomMallRefreshHandler c;
    public final Lazy d;
    public final Lazy e;
    public long f;
    public long g;
    public String h;
    public String i;
    public String j;
    public IconConfig k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9102m;
    public final RunnableC2254691D6q n;
    public boolean o;
    public boolean p;
    public DialogShowingManager q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final RunnableC2254571D6e f9103t;
    public final C1271720j5b u;
    public final C2254671D6o v;

    @Override // X.C0NE6
    public final void Ft0() {
        this.c.Ft0();
    }

    @Override // X.C0NE6
    public final void Kp() {
        this.c.Kp();
    }

    @Override // X.C1BUP, X.C1BN7
    public final boolean LJ() {
        return false;
    }

    @Override // X.C1BUP, X.C1BN7
    public final int LJJIJ() {
        return 1;
    }

    @Override // X.C0NE6
    public final void NR0() {
        this.c.NR0();
    }

    @Override // X.C0NE6
    public final void vK0(int i) {
        this.c.vK0(i);
    }

    @Override // X.C1BUP
    public final void LJIILJJIL() {
        super.LJIILJJIL();
        this.j = "click";
    }

    @Override // X.C0NE6
    public final boolean yd1() {
        return this.c.a;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IEnterTabPredict
    public final IEnterTabPredict.SCENE[] LJJIIJ() {
        return new IEnterTabPredict.SCENE[]{IEnterTabPredict.SCENE.SCENE_KEY_DOWN};
    }

    @Override // X.C1BUP
    public final void LJJJJIZL() {
        this.s = false;
        MixedMallPreloadUtil.LIZ.getClass();
        MixedMallPreloadUtil.LJIILL("homepage_bottom_tab");
    }

    public final Handler LJJJLL() {
        return (Handler) this.d.getValue();
    }

    @Override // X.InterfaceC2200951AyI
    public final Fragment getFragment() {
        WeakReference<Fragment> weakReference = this.a.LIZJ;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // X.C1BUP, X.C1BN7
    public final String title() {
        return C1027220cjF.LIZIZ().getHomepageTopMallTitle();
    }

    @Override // X.C1BUP, X.C1BN7
    public final void LJIIZILJ() {
        if (!LJJJLIIL()) {
            C1027220cjF.LIZIZ().preloadMultiTabMallLayout(this.a.LIZIZ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    public static boolean LJJJLIIL() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    @Override // X.C1BUP, X.C1BN7
    public final boolean isDarkMode() {
        Fragment currentFragment;
        ECMallMultiTabFragment eCMallMultiTabFragment;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        Fragment fragment = null;
        if (bottomTabAbility != null) {
            currentFragment = bottomTabAbility.getCurrentFragment();
        } else {
            currentFragment = null;
        }
        if ((currentFragment instanceof ECMallMultiTabFragment) && (eCMallMultiTabFragment = (ECMallMultiTabFragment) currentFragment) != null) {
            fragment = eCMallMultiTabFragment.getFragment();
        }
        if (fragment instanceof ECMallMultiTabCoinFeedFragment) {
            return true;
        }
        return C1027220cjF.LIZIZ().isTabMallBottomBarTheme();
    }

    @Override // X.InterfaceC2200951AyI
    public final void si1() {
        Integer numValueOf;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (numValueOf = Integer.valueOf(bottomTabAbility.getBadgeStyle(tabId()))) != null && numValueOf.intValue() == 3) {
            return;
        }
        LJJJLZIJ(2);
    }

    @Override // X.InterfaceC2200951AyI
    public final void Jr0() {
        String strCurrentShowTab;
        if (!C1BTA.LIZIZ.LJIJJ("homepage_mall")) {
            return;
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (Intrinsics.areEqual(strCurrentShowTab, this.a.LJ)) {
            return;
        }
        IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility2 != null && bottomTabAbility2.getBadgeStyle(tabId()) == 3) {
            return;
        }
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.1D6m
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MallTabAbility.LIZJ(new C2306751FAw(null, null, "mall_order_update_dot", null, "order_message", null, null, null, null, 1992));
            }
        });
        this.f = System.currentTimeMillis();
        String str = this.a.LJI;
        if (str == null) {
            str = "";
        }
        this.h = str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.h);
        eventMapBuilderNewBuilder.appendParam("previous_page", C1027220cjF.LIZIZ().getPreviousPage());
        eventMapBuilderNewBuilder.appendParam("action_type", "show");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_ecom_notice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.BottomMallHomeTab", "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.BottomMallHomeTab", "showOrderRedPoint", "()V", "0");
    }

    public final void LJJLI() {
        Long startTime;
        Long endTime;
        String lottieId;
        IconConfig iconConfig = this.k;
        Long endTime2 = null;
        if (iconConfig != null && (lottieId = iconConfig.getLottieId()) != null) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                bottomTabAbility.showAnimation(tabId(), lottieId, (C853280XSp) null);
            }
            this.f9102m = true;
        }
        if (this.o) {
            QmiHandler.removeCallbacks2(LJJJLL(), this.f9103t);
        }
        long jLIZLLL = C616680O0p.LIZLLL();
        IconConfig iconConfig2 = this.k;
        if (iconConfig2 != null && (endTime = iconConfig2.getEndTime()) != null) {
            LJJJLL().postDelayed(this.f9103t, endTime.longValue() - jLIZLLL);
            this.o = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("icon startTime: ");
        IconConfig iconConfig3 = this.k;
        if (iconConfig3 != null) {
            startTime = iconConfig3.getStartTime();
        } else {
            startTime = null;
        }
        sb.append(startTime);
        sb.append(", endTime: ");
        IconConfig iconConfig4 = this.k;
        if (iconConfig4 != null) {
            endTime2 = iconConfig4.getEndTime();
        }
        sb.append(endTime2);
        sb.append(", serverTime: ");
        sb.append(jLIZLLL);
        ALog.i("BottomMallHomeTabTag", StringBuilderCache.release(sb));
    }

    @Override // X.C1BUP
    public final void LJJJIL(int i) {
        super.LJJJIL(i);
        this.r = false;
    }

    @Override // X.C1BUP
    public final void LJJIZ(int i) {
        super.LJJIZ(i);
        Context context = this.a.LIZIZ;
        if (context != null) {
            LJJJZ(context);
        }
    }

    @Override // X.C1BUP, X.C1BN7
    public final void LJIJ(Bundle bundle) {
        super.LJIJ(bundle);
        this.p = false;
        C1027220cjF.LIZIZ().setReplaceToBottomMallTab(false);
        MallBubbleManager.LIZ.getClass();
        MallBubbleManager.LJFF();
    }

    public final void LJJJZ(final Context context) {
        if (this.r) {
            return;
        }
        this.r = true;
        C1BSB c1bsb = new C1BSB(this) { // from class: X.1BKN
            public final C1BKP LIZ;

            @Override // X.C1BSB
            public final /* synthetic */ boolean LIZIZ() {
                return false;
            }

            @Override // X.C1BSB
            public final void LIZ() {
                C1BKP c1bkp = this.LIZ;
                if (c1bkp != null) {
                    c1bkp.LJ(context);
                }
            }

            @Override // X.C1BSB
            public final void LIZLLL() {
                C1BKP c1bkp = this.LIZ;
                if (c1bkp != null) {
                    c1bkp.LIZ(context);
                }
            }

            @Override // X.C1BSB
            public final void onLongPress() {
                C1BKP c1bkp = this.LIZ;
                if (c1bkp != null) {
                    c1bkp.LIZIZ(context);
                }
            }

            @Override // X.C1BSB
            public final boolean LIZJ() {
                if (((Boolean) BottomTabClickDelayFixExp.LIZ.getValue()).booleanValue()) {
                    return true;
                }
                return false;
            }

            {
                this.LIZ = C858800Xfn.LIZ(this.tabId());
            }
        };
        C1BNO c1bno = new C1BNO() { // from class: X.1BNX
            @Override // X.C1BNO
            public final boolean onIntercept() {
                if (!Intrinsics.areEqual(this.LIZ.a.LJ, "homepage_mall")) {
                    return false;
                }
                return true;
            }
        };
        InterfaceC1340580ksf interfaceC1340580ksf = C2209831BUc.LIZ;
        C2209831BUc.LJIILL(tabId(), new ViewOnTouchListenerC2209041BRb(context, c1bsb, c1bno));
    }

    public final void onMobEnterFromEvent(C1351600lAR enterFromEvent) {
        boolean z;
        Intrinsics.checkNotNullParameter(enterFromEvent, "enterFromEvent");
        if (this.i.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Intrinsics.checkNotNullExpressionValue(enterFromEvent.LIZ, "getEventType(...)");
        }
        String str = enterFromEvent.LIZ;
        Intrinsics.checkNotNullExpressionValue(str, "getEventType(...)");
        this.i = str;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IEnterTabPredict
    public final void LJJII(IEnterTabPredict.SCENE predictScene) {
        Context context;
        Intrinsics.checkNotNullParameter(predictScene, "predictScene");
        if (C2178941A9h.LIZ[predictScene.ordinal()] == 1 && ABManager.getInstance().getIntValue(true, "ec_mall_bottom_tab_preload_opt", 31744, 0) > 0 && !this.s) {
            this.s = true;
            ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin = CommerceService.createICommerceServicebyMonsterPlugin(false);
            if (iCommerceServiceCreateICommerceServicebyMonsterPlugin != null) {
                iCommerceServiceCreateICommerceServicebyMonsterPlugin.prefetchMallApis("homepage_bottom_tab");
            }
            ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin2 = CommerceService.createICommerceServicebyMonsterPlugin(false);
            if (iCommerceServiceCreateICommerceServicebyMonsterPlugin2 != null) {
                iCommerceServiceCreateICommerceServicebyMonsterPlugin2.onClickToMall();
            }
            if (C232600oL.LIZ() && (context = this.a.LIZIZ) != null) {
                C1027220cjF.LIZIZ().preloadLayout(context, CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(R.layout.__res_0x7f0d343d)), true);
            }
        }
    }

    @Override // X.C1BUP
    public final void LJJJJL(Bundle bundle) {
        EventBusWrapper.unregister(this);
        QmiHandler.removeCallbacksAndMessages2(LJJJLL(), null);
        C1BKP c1bkpLIZ = C858800Xfn.LIZ(tabId());
        if (c1bkpLIZ != null) {
            c1bkpLIZ.LIZLLL();
        }
        if (bundle != null && Intrinsics.areEqual(bundle.get("key_tab_change_from"), (Object) 1006)) {
            C1027220cjF.LIZIZ().unRegisterMallPitaya();
        }
        this.q = null;
        C1027220cjF.LIZIZ().setReplaceToBottomMallTab(false);
        C1027220cjF.LIZIZ().releaseMallDataEngine(false);
        this.p = false;
        IECMallOpenService iECMallOpenService = (IECMallOpenService) this.e.getValue();
        if (iECMallOpenService != null) {
            iECMallOpenService.LJFF(this.v);
        }
        this.s = false;
        MixedMallPreloadUtil.LIZ.getClass();
        MixedMallPreloadUtil.LJIILL("homepage_bottom_tab");
    }

    public final void LJJJLZIJ(final int i) {
        Integer numValueOf;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (numValueOf = Integer.valueOf(bottomTabAbility.getBadgeStyle(tabId()))) == null || numValueOf.intValue() == 0 || numValueOf.intValue() == 2) {
            return;
        }
        this.g = System.currentTimeMillis();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.h);
        eventMapBuilderNewBuilder.appendParam("previous_page", C1027220cjF.LIZIZ().getPreviousPage());
        eventMapBuilderNewBuilder.appendParam("action_type", "click");
        eventMapBuilderNewBuilder.appendParam("show_click_interval_ms", this.g - this.f);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_ecom_notice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.BottomMallHomeTab", "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.BottomMallHomeTab", "hideMallTabDot", "(I)V", "0");
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.1D6s
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MallTabAbility.LIZIZ(i);
            }
        });
        C1027220cjF.LIZIZ().markOrderLogisticsMessagRead(4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.1D6q] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.1D6e] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0j5b] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0Mo4, X.1D6o] */
    public BottomMallHomeTab(C1BNM tabContext) {
        Context context;
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
        this.c = new BottomMallRefreshHandler();
        this.d = LazyKt__LazyJVMKt.lazy((BottomMallHomeTab$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.BottomMallHomeTab$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "BottomMallHomeTab$handler$2_invoke");
                return transmitHandler;
            }
        });
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(81));
        this.e = lazy;
        this.h = "";
        this.i = "";
        this.j = "slide";
        this.n = new Runnable() { // from class: X.1D6q
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJLI();
            }
        };
        this.f9103t = new Runnable() { // from class: X.1D6e
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:11:0x0072  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r7 = this;
                    com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.BottomMallHomeTab r0 = r7.a
                    r4 = 0
                    r0.o = r4
                    com.ss.android.ugc.aweme.commerce.service.models.IconConfig r6 = X.C616680O0p.LIZ()
                    if (r6 == 0) goto Lb4
                    com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.BottomMallHomeTab r0 = r7.a
                    r0.k = r6
                    long r2 = X.C616680O0p.LIZLLL()
                    com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.BottomMallHomeTab r0 = r7.a
                    com.ss.android.ugc.aweme.commerce.service.models.IconConfig r0 = r0.k
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    java.lang.Long r0 = r0.getStartTime()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    long r4 = r0.longValue()
                    int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
                    if (r0 > 0) goto L72
                    com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.BottomMallHomeTab r0 = r7.a
                    com.ss.android.ugc.aweme.commerce.service.models.IconConfig r0 = r0.k
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    java.lang.Long r0 = r0.getEndTime()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    long r4 = r0.longValue()
                    int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                    if (r0 >= 0) goto L72
                    com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.BottomMallHomeTab r0 = r7.a
                    r0.LJJLI()
                L44:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "icon startTime: "
                    r1.append(r0)
                    java.lang.Long r0 = r6.getStartTime()
                    r1.append(r0)
                    java.lang.String r0 = ", endTime: "
                    r1.append(r0)
                    java.lang.Long r0 = r6.getEndTime()
                    r1.append(r0)
                    java.lang.String r0 = ", serverTime: "
                    r1.append(r0)
                    r1.append(r2)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "BottomMallHomeTabTag"
                    com.ss.android.agilelogger.ALog.i(r0, r1)
                    return
                L72:
                    com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.BottomMallHomeTab r0 = r7.a
                    com.ss.android.ugc.aweme.commerce.service.models.IconConfig r0 = r0.k
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    java.lang.Long r0 = r0.getStartTime()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    long r4 = r0.longValue()
                    int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                    if (r0 >= 0) goto L44
                    com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.BottomMallHomeTab r0 = r7.a
                    android.os.Handler r1 = r0.LJJJLL()
                    com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.BottomMallHomeTab r0 = r7.a
                    X.1D6q r0 = r0.n
                    com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r1, r0)
                    com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.BottomMallHomeTab r0 = r7.a
                    android.os.Handler r5 = r0.LJJJLL()
                    com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.BottomMallHomeTab r0 = r7.a
                    X.1D6q r4 = r0.n
                    com.ss.android.ugc.aweme.commerce.service.models.IconConfig r0 = r0.k
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    java.lang.Long r0 = r0.getStartTime()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    long r0 = r0.longValue()
                    long r0 = r0 - r2
                    r5.postDelayed(r4, r0)
                    goto L44
                Lb4:
                    com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r3 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
                    if (r3 == 0) goto Lcd
                    com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.BottomMallHomeTab r0 = r7.a
                    java.lang.String r2 = r0.tabId()
                    com.ss.android.ugc.aweme.commerce.service.ICommerceService r0 = X.C1027220cjF.LIZIZ()
                    java.lang.String r1 = r0.getHomepageTopMallTitle()
                    java.lang.Boolean r0 = java.lang.Boolean.FALSE
                    r3.updateTitle(r2, r1, r0, r4)
                Lcd:
                    com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.BottomMallHomeTab r0 = r7.a
                    r0.f9102m = r4
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2254571D6e.run():void");
            }
        };
        this.u = new InterfaceC583640Mo3() { // from class: X.0j5b
            /* JADX WARN: Type inference failed for: r0v14, types: [T, kotlin.Unit] */
            /* JADX WARN: Type inference failed for: r0v30, types: [T, kotlin.Unit] */
            @Override // X.InterfaceC583640Mo3
            public final void LIZIZ(Map extraInfo, boolean z) throws Throwable {
                Unit unit;
                Fragment currentFragment;
                FragmentActivity activity;
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                if (!z) {
                    this.LIZ.getClass();
                    if (!C1259950imc.LJJIIZI) {
                        C1259950imc c1259950imc = C997103oM.LIZ;
                        c1259950imc.LJI("feed_total", true);
                        if (C697202h5.LIZ > 0) {
                            Task.callInBackground(new CallableC697102h4());
                        }
                        if (ColdBootOptV3.LIZ(2)) {
                            c1259950imc.LJJIII = false;
                        }
                        c1259950imc.LJIILIIL();
                        C1259950imc.LJJIIZI = true;
                    }
                    this.LIZ.getClass();
                    if (WarmBootLogger.LIZ) {
                        WarmBootLogger.LIZJ();
                    }
                    this.LIZ.LJJJLL().postDelayed(new Runnable() { // from class: X.0iCp
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Lego.INSTANCE.firstRenderWithTimeout();
                        }
                    }, 2500L);
                    this.LIZ.LJJJLL().postDelayed(new Runnable() { // from class: X.0iCq
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Lego.INSTANCE.bootFinish();
                        }
                    }, BootFinishDelayTimeExperiment.getDelayTime());
                    final BottomMallHomeTab bottomMallHomeTab = this.LIZ;
                    bottomMallHomeTab.LJJJLL().post(new Runnable() { // from class: X.0j5c
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            IECMallOpenService iECMallOpenService = (IECMallOpenService) bottomMallHomeTab.e.getValue();
                            if (iECMallOpenService != null) {
                                iECMallOpenService.LIZLLL(bottomMallHomeTab.u);
                            }
                        }
                    });
                    try {
                        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                        if (bottomTabAbility != null && (currentFragment = bottomTabAbility.getCurrentFragment()) != null && (activity = currentFragment.getActivity()) != null) {
                            ILegouMessageServiceDefaultImpl.LJIJ().LJJIIJZLJL();
                            HomePageDiffAbilityDefaultImpl.LJJIJIIJIL().LJIIJ(activity);
                            LegouBizServiceDefault.LJJIJLIJ().LJIILJJIL();
                            LegouBizServiceDefault.LJJIJLIJ().LJIILLIIL();
                            LegouBizServiceDefault.LJJIJLIJ().LJIIZILJ();
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.ho.tab.BottomMallHomeTab$ecMallBootRenderListener$1", "onRenderFinished", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    CallScope callScope2 = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope2.getHasMatched()) {
                        callScope2.getCallResult().value = Unit.INSTANCE;
                    }
                    callScope2.getCallResult();
                }
            }
        };
        ?? r4 = new InterfaceC583650Mo4() { // from class: X.1D6o
            @Override // X.InterfaceC583650Mo4
            public final void LIZ(String flag) {
                Intrinsics.checkNotNullParameter(flag, "flag");
                C1BTA.LIZIZ.LJFF("homepage_mall", Intrinsics.areEqual(flag, "cache"), true);
            }
        };
        this.v = r4;
        if (LJJJLIIL()) {
            if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "BottomMallHomeTab_<init>");
                transmitHandler.postDelayed(new Runnable() { // from class: X.1D6u
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ToastUtil.centerToast("开启底Tab延迟构建", 1);
                    }
                }, PageSessionHandleDelay.DEFAULT);
            }
            IECMallOpenService iECMallOpenService = (IECMallOpenService) lazy.getValue();
            if (iECMallOpenService != 0) {
                iECMallOpenService.LJ(r4);
            }
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            Object obj = tabContext.LIZIZ;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            c788130Up6.getClass();
            C788130Up6.LIZ(InterfaceC2200951AyI.class, this, (LifecycleOwner) obj);
            Object obj2 = tabContext.LIZIZ;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            c788130Up6.getClass();
            C788130Up6.LIZ(C0NE6.class, this, (LifecycleOwner) obj2);
            EventBusWrapper.register(this);
            if (C593520N9n.LIZ() && (context = tabContext.LIZIZ) != null) {
                Iterator<String> it = C0NF8.LIZIZ.iterator();
                while (it.hasNext()) {
                    C0NF8.LIZIZ(context, it.next());
                }
            }
            IECMallOpenService iECMallOpenService2 = (IECMallOpenService) this.e.getValue();
            if (iECMallOpenService2 != null) {
                iECMallOpenService2.LIZJ(this.u);
            }
            C1027220cjF.LIZIZ().preloadMultiTabMallLayout(tabContext.LIZIZ);
        }
    }

    /* JADX WARN: Type inference failed for: r0v28, types: [T, kotlin.Unit] */
    @Override // X.C1BUP, X.C1BN7
    public final void LJIILL(Bundle bundle) {
        boolean zLIZIZ;
        Fragment fragment;
        C0N6T c0n6t;
        super.LJIILL(bundle);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        this.p = true;
        if (((Number) BottomTabStatusBarFix.LIZ.getValue()).intValue() == 1) {
            Activity mainActivity = ActivityStack.getMainActivity();
            Window window = null;
            if (C593520N9n.LIZ()) {
                zLIZIZ = C1027220cjF.LIZIZ().getTabMallTheme();
            } else if (C3187015i.LIZ() && (fragment = C585360Mqp.LIZ) != null && (c0n6t = (C0N6T) C615020NxZ.LIZIZ(C0N6T.class, fragment)) != null) {
                zLIZIZ = c0n6t.xI(null);
            } else {
                C0NIQ.LIZ.getClass();
                zLIZIZ = C0NIQ.LIZIZ();
            }
            if (mainActivity != null) {
                window = mainActivity.getWindow();
            }
            C853490XTk.LIZIZ(mainActivity, window, !zLIZIZ);
        }
        LJJJLZIJ(1);
        if (this.f9102m) {
            String str = this.j;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
            eventMapBuilderNewBuilder.appendParam("action_type", str);
            eventMapBuilderNewBuilder.appendParam("show_click_interval_ms", System.currentTimeMillis() - this.l);
            eventMapBuilderNewBuilder.appendParam("previous_page", C1027220cjF.LIZIZ().getPreviousPage());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_ecom_icon", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.BottomMallHomeTab", "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.BottomMallHomeTab", "logIconClickEvent", "(Ljava/lang/String;)V", "0");
            this.j = "slide";
        }
        C1027220cjF.LIZIZ().clearMallRedPointData();
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0180  */
    @Override // X.C1BUP, X.C1BN7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.os.Bundle r9) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.BottomMallHomeTab.LIZ(android.os.Bundle):void");
    }

    @Override // X.C1BUP, X.C1BN7
    public final Map<String, String> LJLL(MainPageMobEvent event, C1BKW publicMobParams) {
        FragmentActivity fragmentActivity;
        InterfaceC2210001BUt interfaceC2210001BUt;
        Map<String, String> mapLJLL;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("tab_id", "homepage_mall");
        Activity mainActivity = ActivityStack.getMainActivity();
        if ((mainActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivity) != null) {
            ActivityResultCaller activityResultCallerCQ0 = C0M1D.LIZ(fragmentActivity).cQ0("MALL");
            if ((activityResultCallerCQ0 instanceof InterfaceC2210001BUt) && (interfaceC2210001BUt = (InterfaceC2210001BUt) activityResultCallerCQ0) != null && (mapLJLL = interfaceC2210001BUt.LJLL(event, publicMobParams)) != null) {
                linkedHashMap.putAll(mapLJLL);
            }
        }
        return linkedHashMap;
    }

    @Override // X.C1BUP, X.InterfaceC2308071FFy
    public final void LJIIIZ(int i, Throwable th, String str, boolean z) {
        this.l = System.currentTimeMillis();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        eventMapBuilderNewBuilder.appendParam("enter_from", this.i);
        eventMapBuilderNewBuilder.appendParam("action_type", "show");
        eventMapBuilderNewBuilder.appendParam("previous_page", C1027220cjF.LIZIZ().getPreviousPage());
        eventMapBuilderNewBuilder.appendParam("status", Boolean.valueOf(z));
        eventMapBuilderNewBuilder.appendParam("type", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_ecom_icon", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.BottomMallHomeTab", "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.BottomMallHomeTab", "onMaterialLoadFinished", "(IZLjava/lang/String;Ljava/lang/Throwable;)V", "0");
    }
}
