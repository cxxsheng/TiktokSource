package com.ss.android.ugc.aweme.homepage.tab.top;

import X.AbstractC21647719h2;
import X.C039G;
import X.C03H2;
import X.C0O4K;
import X.C1005530cAG;
import X.C1100704Cc;
import X.C11IR;
import X.C1360120lOB;
import X.C1758680vl1;
import X.C1790480waJ;
import X.C1790880wax;
import X.C1791600wc7;
import X.C1BKW;
import X.C1BL7;
import X.C1BN0;
import X.C1BN7;
import X.C1BN8;
import X.C1BN9;
import X.C1BNK;
import X.C1BNM;
import X.C1BNU;
import X.C1BOT;
import X.C1BPZ;
import X.C1BQV;
import X.C1BRB;
import X.C1BRE;
import X.C1BRW;
import X.C1BTA;
import X.C1BTG;
import X.C1BUJ;
import X.C1BV0;
import X.C1BV4;
import X.C1BV7;
import X.C1BVM;
import X.C1BVN;
import X.C1BVS;
import X.C1BVT;
import X.C1BVU;
import X.C1BVV;
import X.C1BVW;
import X.C1BVY;
import X.C1BW3;
import X.C1BW8;
import X.C1BWG;
import X.C1BWK;
import X.C1BWY;
import X.C1BXE;
import X.C1BXL;
import X.C1BXW;
import X.C1BXY;
import X.C2207821BMj;
import X.C2207831BMk;
import X.C2207911BMs;
import X.C2208231BNy;
import X.C2208251BOa;
import X.C2208361BOl;
import X.C2208461BOv;
import X.C2209181BRp;
import X.C2209671BTm;
import X.C2210061BUz;
import X.C2210071BVa;
import X.C2210161BVj;
import X.C2210191BVm;
import X.C2210231BVq;
import X.C2210511BWs;
import X.C2210701BXl;
import X.C2210801BXv;
import X.C2216981Bj3;
import X.C2305501F6b;
import X.C2307581FEb;
import X.C2307681FEl;
import X.C2307701FEn;
import X.C2332108yC;
import X.C565630M0g;
import X.C773700UGn;
import X.C776602tt;
import X.C781740Uen;
import X.C788130Up6;
import X.C790430Uso;
import X.C790580Ut3;
import X.C853280XSp;
import X.C853420XTd;
import X.C853480XTj;
import X.C891703Ts;
import X.C972920bJf;
import X.C973350bKM;
import X.C981080bWp;
import X.InterfaceC1288750jX4;
import X.InterfaceC1790950wb4;
import X.InterfaceC21636219fB;
import X.InterfaceC21636619fF;
import X.InterfaceC2208311BOg;
import X.InterfaceC2208661BPp;
import X.InterfaceC2208671BPq;
import X.InterfaceC2208901BQn;
import X.InterfaceC2209201BRr;
import X.InterfaceC2210131BVg;
import X.InterfaceC2210331BWa;
import X.InterfaceC2210481BWp;
import X.InterfaceC2210491BWq;
import X.InterfaceC2210501BWr;
import X.InterfaceC2210681BXj;
import X.InterfaceC2210711BXm;
import X.InterfaceC2210841BXz;
import X.InterfaceC2265571DfE;
import X.InterfaceC2306861FBh;
import X.InterfaceC2308021FFt;
import X.InterfaceC790410Usm;
import X.InterfaceC790530Usy;
import X.InterfaceC790590Ut4;
import X.InterfaceC853440XTf;
import X.InterfaceC972880bJb;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS182S0100000_46;
import Y.ATListenerS650S0100000_46;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.JsonElement;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.activitytab.ActivityTopicTabServiceImpl;
import com.ss.android.ugc.aweme.api.tab.IEnterTabPredict;
import com.ss.android.ugc.aweme.api.tab.ITabSwitcher;
import com.ss.android.ugc.aweme.api.tab.ability.HomePageTopTabIndicatorType;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.experiment.HpVpBottomTabColorOpt;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import com.ss.android.ugc.aweme.homepage.api.constant.TabConstant$ShowBadgeResult;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGuideDefaultCidReport;
import com.ss.android.ugc.aweme.homepage.experiment.HomeTabLegoTaskOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomepageTabFpsMonitorExp;
import com.ss.android.ugc.aweme.homepage.experiment.HpBugFixTopTabShowWhenColdLaunchExp;
import com.ss.android.ugc.aweme.homepage.experiment.HpDragEndAdsorbToRightExp;
import com.ss.android.ugc.aweme.homepage.experiment.HpTopTabChangeShadowColorExp;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageRouteServiceImpl;
import com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent;
import com.ss.android.ugc.aweme.homepage.tab.ab.LimitVisibleTabShowBadgeExp;
import com.ss.android.ugc.aweme.homepage.tab.ab.TabFragmentCleanAddCallBackExp;
import com.ss.android.ugc.aweme.homepage.tab.bottom.TabComponentReqHolder;
import com.ss.android.ugc.aweme.homepage.tab.mob.HomepageGuideComponentMobHelper;
import com.ss.android.ugc.aweme.homepage.tab.mob.HomepageTabMobHelper;
import com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IBusinessEnterEventConsumer;
import com.ss.android.ugc.aweme.homepage.tab.pztask.BadgeTask;
import com.ss.android.ugc.aweme.homepage.tab.settings.LimitVisibleTabShowBadgeSetting;
import com.ss.android.ugc.aweme.homepage.tab.slomonitor.HomeTabLottieMobHelper;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent;
import com.ss.android.ugc.aweme.homepage.tab.top.shadow.TopShadowViewProxy;
import com.ss.android.ugc.aweme.homepage.tab.ui.HomeTopTabContainerCreator;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.main.experiment.HomeRejectDefaultDotComponentAB;
import com.ss.android.ugc.aweme.main.experiment.ScreenInBurnStrategyV6Experiment;
import com.ss.android.ugc.aweme.message.model.SimpleUser;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.ViewBaseComponent;
import com.ss.android.ugc.aweme.tetris.page.manager.RouteManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.utils.StatusBarColorCaller;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS0S3420000_46;
import kotlin.jvm.internal.ALambdaS156S0110000_46;
import kotlin.jvm.internal.ALambdaS163S0400000_46;
import kotlin.jvm.internal.ALambdaS170S1200000_46;
import kotlin.jvm.internal.ALambdaS1S1100001_46;
import kotlin.jvm.internal.ALambdaS1S4500000_46;
import kotlin.jvm.internal.ALambdaS220S1100000_46;
import kotlin.jvm.internal.ALambdaS221S1100000_47;
import kotlin.jvm.internal.ALambdaS22S2300000_25;
import kotlin.jvm.internal.ALambdaS24S1210000_46;
import kotlin.jvm.internal.ALambdaS323S0300000_50;
import kotlin.jvm.internal.ALambdaS34S1110000_46;
import kotlin.jvm.internal.ALambdaS3S3600000_46;
import kotlin.jvm.internal.ALambdaS42S1101000_46;
import kotlin.jvm.internal.ALambdaS42S2200000_25;
import kotlin.jvm.internal.ALambdaS4S1103000_46;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS5S3300000_46;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.ALambdaS99S0201000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.JobKt__JobKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class MFTopTabComponent extends ViewBaseComponent<C2209671BTm> implements ITopTabAbility, InterfaceC2208901BQn, InterfaceC2210481BWp, InterfaceC2210331BWa, InterfaceC972880bJb {
    public static boolean K;
    public static final /* synthetic */ Collection L;
    public C853420XTd A;
    public C2332108yC B;
    public TopTabShadowColorManager C;
    public TabComponentReqHolder D;
    public boolean E;
    public boolean F;
    public boolean G;
    public FlippableViewPager e;
    public C1BV4 f;
    public C1BVV g;
    public C1BV0 h;
    public C1BWG i;
    public C1BRB j;
    public InterfaceC790530Usy k;
    public C1BVN l;

    /* renamed from: m, reason: collision with root package name */
    public C2210161BVj f10379m;
    public InterfaceC2210131BVg n;
    public TopTabClickManager o;
    public View p;
    public boolean q;
    public boolean r;
    public TransmitHandler s;

    /* renamed from: t, reason: collision with root package name */
    public int f10380t;
    public boolean u;
    public C1BXW w;
    public C2210801BXv x;
    public C2307581FEb y;
    public boolean z;
    public final C2207911BMs d = new C1BN9().LIZ;
    public final AtomicBoolean v = new AtomicBoolean(false);
    public final C2209181BRp H = new ITabSwitcher() { // from class: X.1BRp
        @Override // com.ss.android.ugc.aweme.api.tab.ITabSwitcher
        public final boolean switchToTab(int i, TabRouteConfig tabRouteConfig) {
            return C1BL7.LIZ(this, i, tabRouteConfig);
        }

        @Override // com.ss.android.ugc.aweme.api.tab.ITabSwitcher
        public final boolean switchToTab(String str, TabRouteConfig tabRouteConfig) {
            return C1BL7.LIZIZ(this, str, tabRouteConfig);
        }

        @Override // com.ss.android.ugc.aweme.api.tab.ITabSwitcher
        public final boolean switchToTab(int i, Bundle args) {
            Intrinsics.checkNotNullParameter(args, "args");
            switchToTab(((C2207911BMs) ((ArrayList) this.a.d.LIZJ).get(i)).LIZ, args);
            return true;
        }

        @Override // com.ss.android.ugc.aweme.api.tab.ITabSwitcher
        public final boolean switchToTab(String tabId, Bundle args) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(args, "args");
            C2209221BRt c2209221BRtLIZ = C2209211BRs.LIZ(this.a.getActivity());
            RouteManager routeManager = c2209221BRtLIZ.e;
            C2208691BPs.LIZ.getClass();
            routeManager.LIZ(args, C2208691BPs.LJ(tabId));
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("switchToTab tetrisPage:");
            sb.append(c2209221BRtLIZ.hashCode());
            sb.append(" activity:");
            sb.append(this.a.getActivity().hashCode());
            c1btg.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb));
            return true;
        }
    };
    public final MFTopTabComponent$pageChangeListener$1 I = new MFTopTabComponent$pageChangeListener$1(this);

    /* renamed from: J, reason: collision with root package name */
    public final C2210061BUz f10378J = new InterfaceC21636219fB() { // from class: X.1BUz
        public boolean LIZ;

        @Override // X.InterfaceC21636219fB
        public final void LIZ(float f, int i) {
            String str;
            InterfaceC790530Usy interfaceC790530Usy;
            if (f == 0.0f) {
                this.LIZ = false;
                return;
            }
            if (this.LIZ) {
                return;
            }
            FlippableViewPager flippableViewPager = this.LIZIZ.e;
            if (flippableViewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                flippableViewPager = null;
            }
            if (flippableViewPager.getCurrentItem() == i) {
                i++;
            }
            C2207911BMs c2207911BMsLIZIZ = this.LIZIZ.d.LIZIZ(i);
            if (c2207911BMsLIZIZ != null && (str = c2207911BMsLIZIZ.LIZ) != null && f > 0.0f && (interfaceC790530Usy = this.LIZIZ.k) != null) {
                interfaceC790530Usy.LIZ(3, str);
            }
            this.LIZ = true;
        }
    };

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return C1100704Cc.LIZ(super.getComponentMessages(), L);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final int getTabType() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final boolean isAnimShowing(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final boolean isCurrentTabLottieTipsShow(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFTopTabComponent";
    }

    @Override // X.InterfaceC2210331BWa
    public final C1BVT LJIIIZ() {
        return this.l;
    }

    @Override // X.InterfaceC2210331BWa
    public final C1BV7 LJLJL() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final View getContainerView() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final boolean isTabScrolling() {
        return this.u;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC1005090c9Y
    public final C2209671BTm getViewModel() {
        return (C2209671BTm) getViewModel();
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final boolean canShowShadowBackground() {
        if (LLIILII(this) == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final String currentShowTab() {
        String str;
        C2207911BMs c2207911BMs = this.d.LIZLLL;
        if (c2207911BMs == null || (str = c2207911BMs.LIZ) == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final int[] getContainerRootViewPosition() {
        InterfaceC2210131BVg interfaceC2210131BVg = this.n;
        if (interfaceC2210131BVg != null) {
            return interfaceC2210131BVg.LJIIIIZZ();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final int getTabCount() {
        return ((ArrayList) this.d.LIZJ).size();
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final Map<String, Float> getTabVisiblePercentage() {
        C853420XTd c853420XTd = this.A;
        if (c853420XTd != null) {
            return c853420XTd.getTabVisiblePercentage();
        }
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void onHide() {
        LLIIJI("onHide", new ALambdaS877S0100000_46(this, 794));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void onShow() {
        LLIIJI("onShow", new ALambdaS877S0100000_46(this, 795));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void refreshTabContainer() {
        LLIIJI("refreshTabContainer", new ALambdaS877S0100000_46(this, 799));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void updateContentDescription() {
        LLIIJI("updateContentDescription", new ALambdaS877S0100000_46(this, 801));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void updateTabSpace() {
        LLIIJI("updateTabSpace", new ALambdaS877S0100000_46(this, 802));
    }

    @Override // com.ss.android.ugc.aweme.tetris.ViewBaseComponent
    public final void LLI() {
        if (this.c == -1) {
            LLILII();
            BootHomeStyleService.LIZ.getClass();
            BootHomeStyleService.Companion.LIZ().LJIILIIL(new Runnable() { // from class: X.1BVD
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    MFTopTabComponent mFTopTabComponent = this.a;
                    if (mFTopTabComponent.G) {
                        C1BTG.LIZIZ.LJIIIIZZ("MFTopTabComponent", "init top tab call when onDestroyViewCalled");
                        return;
                    }
                    mFTopTabComponent.LLIIII(0);
                    MFTopTabComponent mFTopTabComponent2 = this.a;
                    ((C2209671BTm) mFTopTabComponent2.getViewModel()).b.observe(mFTopTabComponent2.getActivity(), new C03H2(new ALambdaS930S0100000_46(mFTopTabComponent2, 486)));
                    TabComponentReqHolder tabComponentReqHolder = this.a.D;
                    if (tabComponentReqHolder != null) {
                        tabComponentReqHolder.LIZLLL();
                    }
                }
            }, "top_tab");
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.ViewBaseComponent
    public final int LLII() {
        BootHomeStyleService.LIZ.getClass();
        if (BootHomeStyleService.Companion.LIZ().LIZLLL("top_tab")) {
            return -1;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final int currentTabPosition() {
        FlippableViewPager flippableViewPager = this.e;
        if (flippableViewPager != null) {
            return flippableViewPager.getCurrentItem();
        }
        C2207911BMs c2207911BMs = this.d.LIZLLL;
        if (c2207911BMs != null) {
            return c2207911BMs.LJ;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final InterfaceC2265571DfE getBubbleManager() {
        if (this.i == null) {
            this.i = new C1BWG();
        }
        C1BWG c1bwg = this.i;
        Intrinsics.checkNotNull(c1bwg);
        return c1bwg;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final int getTabEnterMethod() {
        Integer value = getViewModel().g.getValue();
        if (value != null) {
            return value.intValue();
        }
        return 1;
    }

    @Override // X.InterfaceC2208901BQn
    public final Map<String, Fragment> KE() {
        C1BQV c1bqv;
        C1BNM c1bnm;
        WeakReference<Fragment> weakReference;
        Fragment fragment;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (C2207911BMs c2207911BMs : this.d.LIZJ) {
            C1BN7 c1bn7 = c2207911BMs.LJI;
            if ((c1bn7 instanceof C1BQV) && (c1bqv = (C1BQV) c1bn7) != null && (c1bnm = c1bqv.a) != null && (weakReference = c1bnm.LIZJ) != null && (fragment = weakReference.get()) != null) {
                linkedHashMap.put(c2207911BMs.LIZ, fragment);
            }
        }
        return linkedHashMap;
    }

    public final boolean LLIIZ() {
        IHomePageRouteService iHomePageRouteServiceLJIIIIZZ = HomePageRouteServiceImpl.LJIIIIZZ();
        if (!iHomePageRouteServiceLJIIIIZZ.LIZJ()) {
            return false;
        }
        int i = this.f10380t + 1;
        this.f10380t = i;
        if (i >= 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isLandingToTargetTab: ignoreEnterMobCount >= 10!,routeParams: ");
            sb.append(iHomePageRouteServiceLJIIIIZZ.getRouteParams());
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
            iHomePageRouteServiceLJIIIIZZ.LJI(false);
        }
        return true;
    }

    public final void LLILII() {
        if (!this.F) {
            LLIIIL(null);
            try {
                if (HomeTabLegoTaskOpt.LIZ()) {
                    C11IR.LIZIZ = true;
                }
                Map<String, C1BQV> map = C11IR.LIZ;
                if (!map.isEmpty()) {
                    ((LinkedHashMap) map).clear();
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.uti.hom26", "clearAfterBuildTabs", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            this.F = true;
        }
    }

    public final void LLILIL() {
        FragmentManager childFragmentManager;
        if (this.k == null && !this.G) {
            final FragmentActivity activity = getActivity();
            InterfaceC790410Usm interfaceC790410Usm = new InterfaceC790410Usm(activity) { // from class: X.02HB
                public final LifecycleOwner LIZ;
                public final Map<Integer, String> LIZIZ;

                {
                    Intrinsics.checkNotNullParameter(activity, "lifecycleOwner");
                    this.LIZ = activity;
                    this.LIZIZ = new LinkedHashMap();
                }

                @Override // X.InterfaceC790410Usm
                public final String LIZ(Fragment fragment) {
                    Map<String, Fragment> mapKE;
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    String str = (String) ((LinkedHashMap) this.LIZIZ).get(Integer.valueOf(fragment.hashCode()));
                    if (str != null && !TextUtils.isEmpty(str)) {
                        return str;
                    }
                    C788130Up6 c788130Up6 = C788130Up6.LIZ;
                    LifecycleOwner lifecycleOwner = this.LIZ;
                    c788130Up6.getClass();
                    InterfaceC2208901BQn interfaceC2208901BQn = (InterfaceC2208901BQn) C788130Up6.LJFF(InterfaceC2208901BQn.class, lifecycleOwner);
                    if (interfaceC2208901BQn != null && (mapKE = interfaceC2208901BQn.KE()) != null) {
                        for (Map.Entry<String, Fragment> entry : mapKE.entrySet()) {
                            if (Intrinsics.areEqual(entry.getValue(), fragment)) {
                                String key = entry.getKey();
                                this.LIZIZ.put(Integer.valueOf(fragment.hashCode()), key);
                                return key;
                            }
                        }
                        return "";
                    }
                    return "";
                }
            };
            InterfaceC790530Usy.LIZ.getClass();
            InterfaceC790530Usy interfaceC790530UsyLIZ = C790430Uso.LIZ(interfaceC790410Usm);
            this.k = interfaceC790530UsyLIZ;
            Intrinsics.checkNotNull(interfaceC790530UsyLIZ);
            Fragment fragment = getFragment();
            Intrinsics.checkNotNull(fragment);
            interfaceC790530UsyLIZ.init(fragment);
            Fragment fragment2 = getFragment();
            if (fragment2 != null && (childFragmentManager = fragment2.getChildFragmentManager()) != null) {
                C790580Ut3.LIZ(childFragmentManager, interfaceC790410Usm);
            }
        }
    }

    public final boolean LLILL() {
        List<MultiTabChangeEvent> list = C2208361BOl.LIZ;
        if (((ArrayList) this.d.LIZJ).size() > 3) {
            return false;
        }
        if ((IPadCommonServiceDelegate.INSTANCE.isPad() || IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) && IPadMultiScreenDelegate.INSTANCE.isMultiSplitScreenOpen(getActivity())) {
            return false;
        }
        return true;
    }

    static {
        ArrayList arrayList = new ArrayList(5);
        L = arrayList;
        arrayList.add(new C0O4K(201, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(202, 0, State.ON_START, false, "onStart"));
        arrayList.add(new C0O4K(203, 0, State.ON_STOP, false, "onStop"));
        arrayList.add(new C0O4K(204, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(205, 0, State.ON_DESTROY, false, "onDestroy"));
        K = true;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final Map<String, Pair<String, List<String>>> getCurrentShowTabNameMapId() {
        String strLJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        Iterator<T> it = C2208461BOv.LIZIZ().LJIIJ().iterator();
        while (it.hasNext()) {
            String strLIZ = ((C2208251BOa) it.next()).LIZ();
            if (strLIZ != null) {
                if (C2207911BMs.LIZLLL(this.d, strLIZ) != null) {
                    linkedHashMap.put(strLIZ, new Pair(getTitle(strLIZ), new ArrayList()));
                } else {
                    C2208461BOv c2208461BOv2 = C2208461BOv.LIZ;
                    C2208231BNy c2208231BNyLJIIJJI = C2208461BOv.LIZIZ().LJIIJJI(strLIZ);
                    if (c2208231BNyLJIIJJI != null) {
                        if (CollectionsKt___CollectionsKt.contains(C776602tt.LIZ, c2208231BNyLJIIJJI.LJFF())) {
                            strLJ = ActivityTopicTabServiceImpl.LJJIII().LJIILL(strLIZ);
                        } else {
                            strLJ = c2208231BNyLJIIJJI.LJ();
                        }
                        if (strLJ == null) {
                            strLJ = "";
                        }
                        linkedHashMap.put(strLIZ, new Pair(strLJ, new ArrayList()));
                    }
                }
            }
        }
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void enableViewPagerPaging(boolean z) {
        FlippableViewPager flippableViewPager = this.e;
        if (flippableViewPager != null) {
            flippableViewPager.LJJJJI(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final C853280XSp getBadgeGuideComponentParams(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final String getTabId(int i) {
        return getTabId(i, true);
    }

    @Subscribe
    public final void onHomeBubbleShow(C773700UGn c773700UGn) {
        getBubbleManager().LIZ();
    }

    public final C1BVU LLIILZL(String str) {
        C1BVV c1bvv = this.g;
        if (c1bvv != null) {
            return c1bvv.LJJLIIIJLLLLLLLZ(str);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final int getBadgeCountForAppIcon(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return getBadgeCount(tabId);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final SimpleUser getCurrentUser(String str) {
        C1BVU c1bvuLLIILZL = LLIILZL(str);
        if (c1bvuLLIILZL != null) {
            return c1bvuLLIILZL.getCurrentUser();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final View getRightIcon(String str) {
        C1BVU c1bvuLLIILZL = LLIILZL(str);
        if (c1bvuLLIILZL != null) {
            return c1bvuLLIILZL.s4();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final View getTabContentView(String str) {
        C1BVU c1bvuLLIILZL = LLIILZL(str);
        if (c1bvuLLIILZL != null) {
            return c1bvuLLIILZL.getContentView();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final View getTabView(String str) {
        C1BVU c1bvuLLIILZL = LLIILZL(str);
        if (c1bvuLLIILZL != null) {
            return c1bvuLLIILZL.getView();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final boolean isAvatarAnimShowing(String str) {
        C1BVU c1bvuLLIILZL = LLIILZL(str);
        if (c1bvuLLIILZL != null) {
            return c1bvuLLIILZL.LJFF();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final boolean isAvatarShowing(String str) {
        C1BVU c1bvuLLIILZL = LLIILZL(str);
        if (c1bvuLLIILZL != null) {
            return c1bvuLLIILZL.LJIIJJI();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final boolean isTabVisibleByPercentage(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C853420XTd c853420XTd = this.A;
        if (c853420XTd != null) {
            return c853420XTd.LIZIZ(tabId);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void removeAllBadgeStateListener(final String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        ThreadUtils.LIZIZ(new Runnable() { // from class: com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent.removeAllBadgeStateListener.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MFTopTabComponent mFTopTabComponent = MFTopTabComponent.this;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("removeAllBadgeStateListener-");
                sb.append(tabId);
                mFTopTabComponent.LLIIJI(StringBuilderCache.release(sb), new ALambdaS220S1100000_46(MFTopTabComponent.this, tabId, 4));
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void scrollToShowTabWhenItHide(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C90(tabId, false);
    }

    @Override // X.InterfaceC2208901BQn
    public final void vr0(boolean z) {
        LLIIJI("updateIndicatorVisible", new ALambdaS156S0110000_46(this, z, 2));
    }

    public static C2207911BMs LLIIJLIL(C2207911BMs c2207911BMs) {
        if (c2207911BMs == null) {
            return null;
        }
        C2207911BMs c2207911BMs2 = c2207911BMs.LIZLLL;
        if (c2207911BMs2 != null && !Intrinsics.areEqual(c2207911BMs2, c2207911BMs)) {
            return LLIIJLIL(c2207911BMs.LIZLLL);
        }
        return c2207911BMs;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final String currentShowTab(boolean z) {
        String str;
        String str2;
        if (z) {
            C2207911BMs c2207911BMsLLIIJLIL = LLIIJLIL(this.d.LIZLLL);
            if (c2207911BMsLLIIJLIL == null || (str2 = c2207911BMsLLIIJLIL.LIZ) == null) {
                return "";
            }
            return str2;
        }
        C2207911BMs c2207911BMs = this.d.LIZLLL;
        if (c2207911BMs == null || (str = c2207911BMs.LIZ) == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void focusAccessibility(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("focusAccessibility-");
        sb.append(tabId);
        LLIIJI(StringBuilderCache.release(sb), new ALambdaS221S1100000_47(this, tabId, 16));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final Integer getBadgeBackgroundStyle(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C1BVU c1bvuLLIILZL = LLIILZL(tabId);
        if (c1bvuLLIILZL != null) {
            return c1bvuLLIILZL.t4();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final int getBadgeCount(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        try {
            return Integer.parseInt(getBadgeText(tabId));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tab.top5.mft", "gbadcou", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final int getBadgeStyle(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C1BVU c1bvuLLIILZL = LLIILZL(tabId);
        if (c1bvuLLIILZL != null) {
            return c1bvuLLIILZL.getBadgeStyle();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final String getBadgeText(String tabId) {
        String badgeText;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C1BVU c1bvuLLIILZL = LLIILZL(tabId);
        if (c1bvuLLIILZL == null || (badgeText = c1bvuLLIILZL.getBadgeText()) == null) {
            return "";
        }
        return badgeText;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final String getComponentId(String tabId) {
        BadgeTask badgeTaskLJI;
        String str;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C1BXW c1bxw = this.w;
        if (c1bxw == null || (badgeTaskLJI = c1bxw.LJI(tabId, "")) == null || (str = badgeTaskLJI.LIZIZ) == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final C2307701FEn getCurShowingLottieInfo(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C1BVU c1bvuLLIILZL = LLIILZL(tabId);
        if (c1bvuLLIILZL != null) {
            return c1bvuLLIILZL.LJIIIZ();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final int getStyle(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C1BVU c1bvuLLIILZL = LLIILZL(tabId);
        if (c1bvuLLIILZL != null) {
            return c1bvuLLIILZL.getStyle();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final <T extends IAbility> T getTabAbility(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        return (T) C788130Up6.LJFF(clazz, activity);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final JsonElement getTabDataExtra(String tabId) {
        C1BNU c1bnuLJIILIIL;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        C2208231BNy c2208231BNyLJIIJJI = C2208461BOv.LIZIZ().LJIIJJI(tabId);
        if (c2208231BNyLJIIJJI != null && (c1bnuLJIILIIL = c2208231BNyLJIIJJI.LJIILIIL()) != null) {
            return c1bnuLJIILIIL.LIZIZ();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final HomePageTopTabIndicatorType getTabIndicatorType(int i) {
        C1BN7 c1bn7;
        C1BQV c1bqv;
        C2207911BMs c2207911BMsLIZIZ = this.d.LIZIZ(i);
        if (c2207911BMsLIZIZ != null) {
            c1bn7 = c2207911BMsLIZIZ.LJI;
        } else {
            c1bn7 = null;
        }
        if (!(c1bn7 instanceof C1BQV) || (c1bqv = (C1BQV) c1bn7) == null) {
            return null;
        }
        return c1bqv.LJJIZ();
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final boolean isBottomDarkMode(int i) {
        C2207911BMs c2207911BMsLIZIZ;
        C1BN7 c1bn7;
        if (i < 0 || i >= ((ArrayList) this.d.LIZJ).size() || (c2207911BMsLIZIZ = this.d.LIZIZ(i)) == null || (c1bn7 = c2207911BMsLIZIZ.LJI) == null) {
            return true;
        }
        return c1bn7.l3();
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final boolean isDarkMode(int i) {
        C2207911BMs c2207911BMsLIZIZ;
        C1BN7 c1bn7;
        if (i < 0 || i >= ((ArrayList) this.d.LIZJ).size() || (c2207911BMsLIZIZ = this.d.LIZIZ(i)) == null || (c1bn7 = c2207911BMsLIZIZ.LJI) == null) {
            return true;
        }
        return c1bn7.isDarkMode();
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final boolean isShowOnLast(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (getTabCount() - 1 == getTabPosition(tabId)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final boolean onInterceptMob(String tabId) {
        C1BQV c1bqv;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C2207911BMs c2207911BMsLIZLLL = C2207911BMs.LIZLLL(this.d, tabId);
        C1BN7 c1bn7 = null;
        if (c2207911BMsLIZLLL != null) {
            c1bn7 = c2207911BMsLIZLLL.LJI;
        }
        if ((c1bn7 instanceof C1BQV) && (c1bqv = (C1BQV) c1bn7) != null) {
            return c1bqv.LJJJJLI();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void refreshTheme(Boolean bool) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshTheme-");
        sb.append(bool);
        LLIIJI(StringBuilderCache.release(sb), new ALambdaS571S0200000_46(this, bool, 67));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void resetTab(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetTab-");
        sb.append(str);
        LLIIJI(StringBuilderCache.release(sb), new ALambdaS220S1100000_46(this, str, 5));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void setOnTopTabChangedListener(InterfaceC2208671BPq interfaceC2208671BPq) {
        Intrinsics.checkNotNullParameter(null, "listener");
        LLIIJI("setOnTopTabChangedListener", new ALambdaS571S0200000_46(this, (InterfaceC2208671BPq) null, 68));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void updateIndicator(Integer num) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateIndicator-");
        sb.append(num);
        LLIIJI(StringBuilderCache.release(sb), new ALambdaS571S0200000_46(this, num, 69));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void updateIndicatorPosition(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateIndicatorPosition-");
        sb.append(z);
        LLIIJI(StringBuilderCache.release(sb), new ALambdaS156S0110000_46(z, this, 1));
    }

    public static int LLIILII(MFTopTabComponent mFTopTabComponent) {
        Integer numValueOf;
        C1BN7 c1bn7;
        C2207911BMs c2207911BMs = mFTopTabComponent.d.LIZLLL;
        if (c2207911BMs != null && (c1bn7 = c2207911BMs.LJI) != null) {
            numValueOf = Integer.valueOf(c1bn7.LJJIJ());
            if (numValueOf != null && numValueOf.intValue() == 1) {
                return 8;
            }
        } else {
            numValueOf = null;
        }
        if ((numValueOf == null || numValueOf.intValue() != 2) && !mFTopTabComponent.isCurrentDarkMode(false)) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final String currentSelectTab(boolean z) {
        String str;
        String str2;
        FlippableViewPager flippableViewPager = this.e;
        if (flippableViewPager == null) {
            return "";
        }
        if (z) {
            C2207911BMs c2207911BMsLLIIJLIL = LLIIJLIL(this.d.LIZIZ(flippableViewPager.getCurrentItem()));
            if (c2207911BMsLLIIJLIL == null || (str2 = c2207911BMsLLIIJLIL.LIZ) == null) {
                return "";
            }
            return str2;
        }
        C2207911BMs c2207911BMsLIZIZ = this.d.LIZIZ(flippableViewPager.getCurrentItem());
        if (c2207911BMsLIZIZ == null || (str = c2207911BMsLIZIZ.LIZ) == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final String getEnterFromByType(String str) {
        String strLIZ;
        C2207911BMs c2207911BMs = this.d;
        c2207911BMs.getClass();
        C2207911BMs c2207911BMsLLIIJLIL = LLIIJLIL(C2207911BMs.LIZJ(c2207911BMs, str, true));
        if (c2207911BMsLLIIJLIL != null) {
            Object obj = c2207911BMsLLIIJLIL.LJFF;
            if (obj == null) {
                obj = null;
            }
            C1BNK c1bnk = (C1BNK) obj;
            if (c1bnk == null || (strLIZ = c1bnk.LIZ()) == null) {
                return c2207911BMsLLIIJLIL.LIZ;
            }
            return strLIZ;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final String getEnterMethodByType(String str) {
        String strLIZIZ;
        C2207911BMs c2207911BMs = this.d;
        c2207911BMs.getClass();
        C2207911BMs c2207911BMsLLIIJLIL = LLIIJLIL(C2207911BMs.LIZJ(c2207911BMs, str, true));
        if (c2207911BMsLLIIJLIL != null) {
            Object obj = c2207911BMsLLIIJLIL.LJFF;
            if (obj == null) {
                obj = null;
            }
            C1BNK c1bnk = (C1BNK) obj;
            if (c1bnk == null || (strLIZIZ = c1bnk.LIZIZ()) == null) {
                return c2207911BMsLLIIJLIL.LIZ;
            }
            return strLIZIZ;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final String getTitle(String str) {
        String text;
        C1BQV c1bqv;
        C1BNM c1bnm;
        String str2;
        if (!this.E) {
            C2207911BMs c2207911BMsLIZLLL = C2207911BMs.LIZLLL(this.d, str);
            C1BN7 c1bn7 = null;
            if (c2207911BMsLIZLLL != null) {
                c1bn7 = c2207911BMsLIZLLL.LJI;
            }
            if (!(c1bn7 instanceof C1BQV) || (c1bqv = (C1BQV) c1bn7) == null || (c1bnm = c1bqv.a) == null || (str2 = c1bnm.LJFF) == null) {
                return "";
            }
            return str2;
        }
        C1BVU c1bvuLLIILZL = LLIILZL(str);
        if (c1bvuLLIILZL == null || (text = c1bvuLLIILZL.getText()) == null) {
            return "";
        }
        return text;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final boolean isCurrentBottomDarkMode(boolean z) {
        C1BN7 c1bn7;
        Boolean boolValueOf;
        FlippableViewPager flippableViewPager;
        C1BN7 c1bn72;
        if (z && (flippableViewPager = this.e) != null) {
            C2207911BMs c2207911BMsLIZIZ = this.d.LIZIZ(flippableViewPager.getCurrentItem());
            if (c2207911BMsLIZIZ != null && (c1bn72 = c2207911BMsLIZIZ.LJI) != null) {
                boolValueOf = Boolean.valueOf(c1bn72.l3());
            } else {
                return true;
            }
        } else {
            C2207911BMs c2207911BMs = this.d.LIZLLL;
            if (c2207911BMs != null && (c1bn7 = c2207911BMs.LJI) != null) {
                boolValueOf = Boolean.valueOf(c1bn7.l3());
            } else {
                return true;
            }
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final boolean isCurrentDarkMode(boolean z) {
        C1BN7 c1bn7;
        Boolean boolValueOf;
        FlippableViewPager flippableViewPager;
        C1BN7 c1bn72;
        if (z && (flippableViewPager = this.e) != null) {
            C2207911BMs c2207911BMsLIZIZ = this.d.LIZIZ(flippableViewPager.getCurrentItem());
            if (c2207911BMsLIZIZ != null && (c1bn72 = c2207911BMsLIZIZ.LJI) != null) {
                boolValueOf = Boolean.valueOf(c1bn72.isDarkMode());
            } else {
                return true;
            }
        } else {
            C2207911BMs c2207911BMs = this.d.LIZLLL;
            if (c2207911BMs != null && (c1bn7 = c2207911BMs.LJI) != null) {
                boolValueOf = Boolean.valueOf(c1bn7.isDarkMode());
            } else {
                return true;
            }
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return true;
    }

    @Subscribe
    public final void onTabScrollEvent(C1360120lOB event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1BTG.LIZIZ.LIZLLL("MFTopTabComponent", "onTabScrollEvent");
        if (HpDragEndAdsorbToRightExp.LIZ()) {
            return;
        }
        HomepageTabMobHelper.LIZJ("slide_top_tab", null, C1BVW.LIZ(getActivity(), this.g, this.n, "slide_top_tab"));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final boolean tabViewCompletedShow(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (!C1BTA.LIZIZ.LJIIJ(tabId, "homepage_home")) {
            return false;
        }
        InterfaceC2210131BVg interfaceC2210131BVg = this.n;
        if (!(interfaceC2210131BVg instanceof C2210071BVa) || this.e == null) {
            return false;
        }
        Intrinsics.checkNotNull(interfaceC2210131BVg, "null cannot be cast to non-null type com.ss.android.ugc.aweme.homepage.tab.top.MultiTabsContainer");
        C2210071BVa c2210071BVa = (C2210071BVa) interfaceC2210131BVg;
        c2210071BVa.getClass();
        C1BVY c1bvy = c2210071BVa.LJIILL;
        if (c1bvy == null || c1bvy.LIZIZ(tabId) <= 0 || c1bvy.LIZ(tabId) <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2208901BQn
    public final void uA(String slideType) {
        Intrinsics.checkNotNullParameter(slideType, "slideType");
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportOnTabScrollEndEvent: ");
        sb.append(slideType);
        c1btg.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("hp_slide_type", slideType);
        HomepageTabMobHelper.LIZJ("slide_top_tab", new C781740Uen(null, linkedHashMap, 1), C1BVW.LIZ(getActivity(), this.g, this.n, "slide_top_tab"));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final int getTabPosition(String tabId) {
        Object objCreateFailure;
        C2207911BMs next;
        int i;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        try {
            Iterator<C2207911BMs> it = this.d.LIZJ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.LIZ, tabId)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C2207911BMs c2207911BMs = next;
            if (c2207911BMs != null) {
                i = c2207911BMs.LJ;
            } else {
                i = -1;
            }
            objCreateFailure = Integer.valueOf(i);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.top5.mft", "gtabpos", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1BTG.LIZIZ.LIZIZ("MFTopTabComponent", "getTabPosition error.", thM1869exceptionOrNullimpl);
            return -1;
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = -1;
        }
        return ((Number) objCreateFailure).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC977603lD
    public final void init(Object fragmentOrActivity) {
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
        super.init(fragmentOrActivity);
        if (getActivity() != null) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LIZ(ITopTabAbility.class, this, activity);
            FragmentActivity activity2 = getActivity();
            c788130Up6.getClass();
            C788130Up6.LIZ(InterfaceC2208901BQn.class, this, activity2);
        }
        BootHomeStyleService.LIZ.getClass();
        if (BootHomeStyleService.Companion.LIZ().LIZLLL("top_tab")) {
            this.D = new TabComponentReqHolder("top_tab");
        } else {
            ((C2209671BTm) getViewModel()).b.observe(getActivity(), new C03H2(new ALambdaS930S0100000_46(this, 486)));
        }
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void setViewPager(FlippableViewPager viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        FlippableViewPager flippableViewPager = null;
        ViewCompat.setAccessibilityDelegate(viewPager, null);
        this.e = viewPager;
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.fF(viewPager);
        }
        FlippableViewPager flippableViewPager2 = this.e;
        if (flippableViewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            flippableViewPager2 = null;
        }
        flippableViewPager2.LIZJ(this.I);
        FlippableViewPager flippableViewPager3 = this.e;
        if (flippableViewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        } else {
            flippableViewPager = flippableViewPager3;
        }
        flippableViewPager.setOnPageScrollRealStartListener(this.f10378J);
        LLIIJI("bindViewpager", new ALambdaS877S0100000_46(this, 800));
        FpsMonitorFactory.Companion.create("main_tab_slide").LJFF(viewPager, new InterfaceC1288750jX4() { // from class: X.1BRq
            @Override // X.InterfaceC1288750jX4
            public final String LIZ(int i) {
                String strLIZ;
                if (i >= 0 && i < ((ArrayList) this.LIZ.d.LIZJ).size()) {
                    Object obj = ((C2207911BMs) ((ArrayList) this.LIZ.d.LIZJ).get(i)).LJFF;
                    if (obj == null) {
                        obj = null;
                    }
                    C1BNK c1bnk = (C1BNK) obj;
                    if (c1bnk != null && (strLIZ = c1bnk.LIZ()) != null) {
                        return strLIZ;
                    }
                }
                return "";
            }
        });
        if (LLILL()) {
            try {
                viewPager.setScroller(new C2216981Bj3(getActivity()));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.vie25", "invpag1scr1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LLILZIL(boolean z) {
        String strCurrentShowTab;
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshStatusBar, isDarkMode: ");
        sb.append(z);
        c1btg.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb));
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = getActivity();
        c565630M0g.getClass();
        if (Intrinsics.areEqual(C565630M0g.LIZ(activity).getCurrentPagerName(), "page_feed")) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("refreshStatusBar: ");
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity2 = getActivity();
            c788130Up6.getClass();
            IHomeTabAbilityCommon iHomeTabAbilityCommon = (IHomeTabAbilityCommon) C788130Up6.LJFF(IHomeBottomTabAbility.class, activity2);
            String strCurrentShowTab2 = null;
            if (iHomeTabAbilityCommon != null) {
                strCurrentShowTab = iHomeTabAbilityCommon.currentShowTab();
            } else {
                strCurrentShowTab = null;
            }
            sb2.append(strCurrentShowTab);
            c1btg.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb2));
            IHomeTabAbilityCommon iHomeTabAbilityCommon2 = (IHomeTabAbilityCommon) C788130Up6.LJFF(IHomeBottomTabAbility.class, getActivity());
            if (iHomeTabAbilityCommon2 != null) {
                strCurrentShowTab2 = iHomeTabAbilityCommon2.currentShowTab();
            }
            if (Intrinsics.areEqual(strCurrentShowTab2, "homepage_home")) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("refreshStatusBar trySetStatusBar useDarkMode: ");
                boolean z2 = !z;
                sb3.append(z2);
                c1btg.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb3));
                C853480XTj.LIZJ(getActivity(), z2, StatusBarColorCaller.TOP_TAB_REFRESH_BAR);
            }
        }
    }

    @Override // X.InterfaceC2208901BQn
    public final Pair<Boolean, Boolean> jE(String tabId) {
        String str;
        InterfaceC2209201BRr interfaceC2209201BRr;
        Pair<Boolean, Boolean> pairGd;
        C1BN7 c1bn7;
        C1BQV c1bqv;
        InterfaceC2209201BRr interfaceC2209201BRr2;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C2207911BMs c2207911BMs = this.d.LIZLLL;
        if (c2207911BMs != null) {
            String str2 = c2207911BMs.LIZ;
            boolean z = false;
            if (str2 != null && str2.length() != 0 && tabId.length() > 0) {
                C2207911BMs c2207911BMs2 = this.d.LIZLLL;
                if (c2207911BMs2 != null) {
                    str = c2207911BMs2.LIZ;
                } else {
                    str = null;
                }
                if (!Intrinsics.areEqual(str, tabId)) {
                    if (((Number) TabFragmentCleanAddCallBackExp.LIZ.getValue()).intValue() > 0) {
                        z = true;
                    }
                    if (z) {
                        C2207911BMs c2207911BMsLIZLLL = C2207911BMs.LIZLLL(this.d, tabId);
                        if (c2207911BMsLIZLLL != null) {
                            c1bn7 = c2207911BMsLIZLLL.LJI;
                        } else {
                            c1bn7 = null;
                        }
                        if ((c1bn7 instanceof C1BQV) && (c1bqv = (C1BQV) c1bn7) != null) {
                            FlippableViewPager flippableViewPager = this.e;
                            if (flippableViewPager == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                                flippableViewPager = null;
                            }
                            Object adapter = flippableViewPager.getAdapter();
                            if (!(adapter instanceof InterfaceC2209201BRr) || (interfaceC2209201BRr2 = (InterfaceC2209201BRr) adapter) == null || (pairGd = interfaceC2209201BRr2.Gd(tabId)) == null) {
                                Boolean bool = Boolean.FALSE;
                                pairGd = TuplesKt.to(bool, bool);
                            }
                            c1bqv.LJJJLIIL();
                        } else {
                            C1BTG c1btg = C1BTG.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("realDestroyFragmentByTabId tabId： ");
                            sb.append(tabId);
                            sb.append(", getITab return null");
                            c1btg.LIZ("MFTopTabComponent", StringBuilderCache.release(sb));
                            Boolean bool2 = Boolean.FALSE;
                            return TuplesKt.to(bool2, bool2);
                        }
                    } else {
                        FlippableViewPager flippableViewPager2 = this.e;
                        if (flippableViewPager2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                            flippableViewPager2 = null;
                        }
                        Object adapter2 = flippableViewPager2.getAdapter();
                        if (!(adapter2 instanceof InterfaceC2209201BRr) || (interfaceC2209201BRr = (InterfaceC2209201BRr) adapter2) == null || (pairGd = interfaceC2209201BRr.Gd(tabId)) == null) {
                            Boolean bool3 = Boolean.FALSE;
                            return TuplesKt.to(bool3, bool3);
                        }
                    }
                    return pairGd;
                }
            }
        }
        return TuplesKt.to(Boolean.TRUE, Boolean.FALSE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.1BPn] */
    @Override // com.ss.android.ugc.aweme.tetris.ViewBaseComponent, X.InterfaceC202376140l
    public final View LJJJIL(ViewGroup parent) {
        C1BW8 c1bw8;
        C1BRB c1brb;
        InterfaceC853440XTf interfaceC853440XTf;
        Intrinsics.checkNotNullParameter(parent, "parent");
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createComponentView ");
        sb.append(this);
        c1btg.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb));
        this.E = true;
        Lazy lazy = HomeTopTabContainerCreator.LIZ;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1BW3 c1bw3 = (C1BW3) HomeTopTabContainerCreator.LIZ.getValue();
        if (c1bw3 != null && (c1bw8 = c1bw3.a) != null) {
            if ((context instanceof Activity) && !(c1bw8.getContext() instanceof Activity)) {
                Field field = C2305501F6b.LIZ;
                C2305501F6b.LIZLLL((Activity) context, c1bw8);
            }
            c1bw3.a = null;
        } else {
            c1bw8 = new C1BW8(context);
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1bw8, R.id.wd0);
        C2207911BMs c2207911BMs = this.d;
        Intrinsics.checkNotNull(viewGroup);
        C1BVV c1bvv = new C1BVV(c2207911BMs, viewGroup, c1bw8);
        this.g = c1bvv;
        Intrinsics.checkNotNull(c1bvv);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1bw8, R.id._4ss_res_0x7f0ac79e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = new C1BV4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, c1bvv);
        C2207911BMs c2207911BMs2 = this.d;
        C1BVV c1bvv2 = this.g;
        Intrinsics.checkNotNull(c1bvv2);
        C1BV4 c1bv4 = this.f;
        Intrinsics.checkNotNull(c1bv4);
        final FragmentActivity activity = getActivity();
        this.h = new C1BV0(c2207911BMs2, c1bvv2, c1bv4, new InterfaceC2208661BPp(activity) { // from class: X.1BPn
            public final ITopTabAbility LIZ;

            {
                Intrinsics.checkNotNullParameter(activity, "activity");
                this.LIZ = EzHomePage.getTopTabAbility();
            }

            @Override // X.InterfaceC2208661BPp
            public final void LIZ(float f, int i, int i2, boolean z, boolean z2) {
                boolean z3;
                boolean z4;
                float f2;
                ITopTabAbility iTopTabAbility = this.LIZ;
                if (iTopTabAbility != null && iTopTabAbility.currentTabPosition() == i2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!((Boolean) HpVpBottomTabColorOpt.LIZ.getValue()).booleanValue() && z3) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (i > i2) {
                    f2 = 1 - f;
                } else {
                    f2 = f;
                }
                if (z3) {
                    f2 = 1.0f;
                }
                boolean zLIZIZ = C2208621BPl.LIZIZ(i);
                boolean zLIZIZ2 = C2208621BPl.LIZIZ(i2);
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility != null) {
                    bottomTabAbility.nJ0(f2, z, z2, zLIZIZ, zLIZIZ2, z4);
                }
            }
        });
        C2210511BWs c2210511BWs = InterfaceC2210501BWr.LIZ;
        FragmentActivity activity2 = getActivity();
        c2210511BWs.getClass();
        Intrinsics.checkNotNullParameter(activity2, "activity");
        if (HomepageTabFpsMonitorExp.LIZ()) {
            c1brb = new C1BRB(activity2);
        } else {
            c1brb = null;
        }
        this.j = c1brb;
        LLILIL();
        this.l = new C1BVN(this.d);
        C1BVV c1bvv3 = this.g;
        Intrinsics.checkNotNull(c1bvv3);
        this.f10379m = new C2210161BVj(c1bvv3);
        this.o = new TopTabClickManager(getActivity());
        LLILII();
        C1BVV c1bvv4 = this.g;
        Intrinsics.checkNotNull(c1bvv4);
        c1bvv4.LIZIZ(this.d, new ATListenerS650S0100000_46(this, 9), new ACListenerS40S0100000_2(this, 2327), null);
        InterfaceC2210131BVg topTabContainer = c1bw8.getTopTabContainer();
        this.n = topTabContainer;
        Intrinsics.checkNotNull(topTabContainer);
        C1BVV c1bvv5 = this.g;
        Intrinsics.checkNotNull(c1bvv5);
        topTabContainer.LJFF(c1bvv5);
        InterfaceC2210131BVg interfaceC2210131BVg = this.n;
        Intrinsics.checkNotNull(interfaceC2210131BVg);
        interfaceC2210131BVg.LJ(this);
        InterfaceC2210131BVg interfaceC2210131BVg2 = this.n;
        Intrinsics.checkNotNull(interfaceC2210131BVg2);
        TopTabClickManager topTabClickManager = this.o;
        Intrinsics.checkNotNull(topTabClickManager);
        interfaceC2210131BVg2.LJIIIZ(topTabClickManager);
        C1BVV c1bvv6 = this.g;
        InterfaceC2210131BVg interfaceC2210131BVg3 = this.n;
        if (interfaceC2210131BVg3 instanceof InterfaceC853440XTf) {
            interfaceC853440XTf = (InterfaceC853440XTf) interfaceC2210131BVg3;
        } else {
            interfaceC853440XTf = null;
        }
        this.A = new C853420XTd(c1bvv6, interfaceC853440XTf, getActivity());
        InterfaceC2210131BVg interfaceC2210131BVg4 = this.n;
        Intrinsics.checkNotNull(interfaceC2210131BVg4);
        C853420XTd c853420XTd = this.A;
        Intrinsics.checkNotNull(c853420XTd);
        interfaceC2210131BVg4.LJII(c853420XTd);
        if (HpTopTabChangeShadowColorExp.LIZ()) {
            this.C = new TopTabShadowColorManager((TopShadowViewProxy) getActivity().findViewById(R.id._0qb_res_0x7f0aadf7));
        }
        ((C2209671BTm) getViewModel()).d.observe(getActivity(), new C03H2(new ALambdaS930S0100000_46(this, 484)));
        final C1BVV c1bvv7 = this.g;
        final C1BVN c1bvn = this.l;
        C1BXW c1bxw = new C1BXW("homepage_home", new InterfaceC2210681BXj(c1bvv7, c1bvn) { // from class: X.1BVG
            public final C1BV7 LIZ;
            public final C1BVT LIZIZ;

            @Override // X.InterfaceC2210681BXj
            public final void LIZJ(String tabId) {
                C1BVU c1bvuLJJLIIIJLLLLLLLZ;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                C1BV7 c1bv7 = this.LIZ;
                if (c1bv7 != null && (c1bvuLJJLIIIJLLLLLLLZ = c1bv7.LJJLIIIJLLLLLLLZ(tabId)) != null) {
                    c1bvuLJJLIIIJLLLLLLLZ.i4();
                }
                C1BVT c1bvt = this.LIZIZ;
                if (c1bvt != null) {
                    c1bvt.LJIIJ(tabId);
                }
            }

            @Override // X.InterfaceC2210681BXj
            public final boolean LIZ(String tabId) {
                C1BVU c1bvuLJJLIIIJLLLLLLLZ;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                C1BV7 c1bv7 = this.LIZ;
                if (c1bv7 != null) {
                    c1bvuLJJLIIIJLLLLLLLZ = c1bv7.LJJLIIIJLLLLLLLZ(tabId);
                } else {
                    c1bvuLJJLIIIJLLLLLLLZ = null;
                }
                if (c1bvuLJJLIIIJLLLLLLLZ != null) {
                    int badgeStyle = c1bvuLJJLIIIJLLLLLLLZ.getBadgeStyle();
                    C1BUJ c1buj = C1BUJ.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("degradeTabDotDirectly, tabId:");
                    sb2.append(tabId);
                    sb2.append(" badgeStyle ");
                    sb2.append(badgeStyle);
                    c1buj.LIZLLL("PzTopTabBadgesHandler", StringBuilderCache.release(sb2));
                    if (badgeStyle == 2 || badgeStyle == 3) {
                        c1bvuLJJLIIIJLLLLLLLZ.p4(0, null);
                        return true;
                    }
                }
                return false;
            }

            {
                this.LIZ = c1bvv7;
                this.LIZIZ = c1bvn;
            }

            @Override // X.InterfaceC2210681BXj
            public final void LIZIZ(String tabId, String bizId, Integer num, String componentId, String dotText, String dotNumber, C853280XSp extraMobParams, int i) {
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(bizId, "bizId");
                Intrinsics.checkNotNullParameter(componentId, "componentId");
                Intrinsics.checkNotNullParameter(dotText, "dotText");
                Intrinsics.checkNotNullParameter(dotNumber, "dotNumber");
                Intrinsics.checkNotNullParameter(extraMobParams, "extraMobParams");
                C1BVT c1bvt = this.LIZIZ;
                if (c1bvt != null) {
                    c1bvt.LIZ(tabId, bizId, num, componentId, dotText, dotNumber, extraMobParams, i, true, null);
                }
            }
        });
        this.w = c1bxw;
        C1BVN c1bvn2 = this.l;
        if ((c1bvn2 instanceof C1BVN) && c1bvn2 != null) {
            c1bvn2.LJII = c1bxw;
            c1bvn2.LJIIIIZZ = this.A;
        }
        C2332108yC c2332108yC = new C2332108yC();
        BuildersKt__Builders_commonKt.launch$default(c2332108yC.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new TopTabAntiBurnManager$tryReportTabColorInfo$1(c2332108yC, null), 2, null);
        this.B = c2332108yC;
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1BOk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getClass();
                String curUserId = AccountProxyService.userService().getCurUserId();
                if (curUserId == null) {
                    curUserId = "0";
                }
                if (C2208331BOi.LJFF(curUserId)) {
                    C2208301BOf c2208301BOfLIZIZ = C2208281BOd.LIZIZ(curUserId);
                    Long lLJ = c2208301BOfLIZIZ.LJ();
                    Boolean boolLJI = c2208301BOfLIZIZ.LJI();
                    Boolean boolLJFF = c2208301BOfLIZIZ.LJFF();
                    List<C1BOY> listLIZIZ = c2208301BOfLIZIZ.LIZIZ();
                    List<C1BOY> list = c2208301BOfLIZIZ.LJFF;
                    List<C1BOY> list2 = c2208301BOfLIZIZ.LJI;
                    List<C1BOY> listLIZJ = c2208301BOfLIZIZ.LIZJ();
                    if (listLIZJ == null) {
                        listLIZJ = CollectionsKt__CollectionsKt.emptyList();
                    }
                    C1BPH.LIZJ.LJIIIIZZ(new C21293218El("sync_local_data", lLJ, boolLJI, boolLJFF, listLIZIZ, list, list2, listLIZJ, c2208301BOfLIZIZ.LIZ(), c2208301BOfLIZIZ.LIZLLL(), 14));
                }
                this.a.LLIZ(null, null);
            }
        });
        if (ScreenInBurnStrategyV6Experiment.LIZ()) {
            ((C2209671BTm) getViewModel()).j.observe(getActivity(), new C03H2(new ALambdaS930S0100000_46(this, 485)));
        }
        return c1bw8;
    }

    public final void LLIIIL(Bundle bundle) {
        C2207821BMj c2207821BMj;
        C1BQV c1bqv;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.d.LIZJ);
        this.d.LJ("MFTopTabComponent_before_bindTabNode");
        C2207911BMs c2207911BMs = this.d;
        C2209181BRp tabSwitcher = this.H;
        c2207911BMs.getClass();
        Intrinsics.checkNotNullParameter(tabSwitcher, "tabSwitcher");
        c2207911BMs.LJII = new WeakReference<>(tabSwitcher);
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindTabNode tabSwitcher:");
        sb.append(hashCode());
        sb.append(" activity:");
        sb.append(getActivity().hashCode());
        c1btg.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb));
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        InterfaceC2208311BOg interfaceC2208311BOgLIZIZ = C2208461BOv.LIZIZ();
        for (String str : interfaceC2208311BOgLIZIZ.LIZLLL()) {
            C2208231BNy c2208231BNyLJIIJJI = interfaceC2208311BOgLIZIZ.LJIIJJI(str);
            if (c2208231BNyLJIIJJI != null) {
                C2207911BMs c2207911BMsLIZ = C2207831BMk.LIZ(str, arrayList);
                if (c2207911BMsLIZ != null) {
                    C2207911BMs.LIZ(this.d, c2207911BMsLIZ);
                } else {
                    C1BN8.LIZ(this.d, getActivity(), c2208231BNyLJIIJJI);
                }
            } else {
                C1BTG c1btg2 = C1BTG.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(" getTabItem null.");
                c1btg2.LIZ("MFTopTabComponent", StringBuilderCache.release(sb2));
            }
        }
        Iterator it = CollectionsKt___CollectionsKt.subtract(arrayList, this.d.LIZJ).iterator();
        while (it.hasNext()) {
            C1BN7 c1bn7 = ((C2207911BMs) it.next()).LJI;
            if ((c1bn7 instanceof C1BQV) && (c1bqv = (C1BQV) c1bn7) != null) {
                c1bqv.b.LJI(bundle);
                C1BVV c1bvv = this.g;
                if (c1bvv != null) {
                    c1bvv.LJI(c1bqv.tabId());
                }
                C1BXW c1bxw = this.w;
                if (c1bxw != null) {
                    c1bxw.LJIIJJI(c1bqv.tabId());
                }
                C2210801BXv c2210801BXv = this.x;
                if (c2210801BXv != null) {
                    c2210801BXv.LIZLLL(c1bqv.tabId());
                }
                C2307581FEb c2307581FEb = this.y;
                if (c2307581FEb != null) {
                    String tabId = c1bqv.tabId();
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    c2307581FEb.LIZJ(tabId, "cur_tab_destroy");
                    c2307581FEb.LJ(7, tabId, false);
                }
                C1BXY homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility();
                if (homeTabPzAbility != null) {
                    homeTabPzAbility.dN0(c1bqv.tabId());
                }
                C2332108yC c2332108yC = this.B;
                if (c2332108yC != null) {
                    JobKt__JobKt.cancelChildren$default(c2332108yC.LIZIZ.getCoroutineContext(), (CancellationException) null, 1, (Object) null);
                }
            }
        }
        arrayList.clear();
        Iterator it2 = ((ArrayList) this.d.LIZJ).iterator();
        while (it2.hasNext()) {
            C1BN7 c1bn72 = ((C2207911BMs) it2.next()).LJI;
            if ((c1bn72 instanceof C2207821BMj) && (c2207821BMj = (C2207821BMj) c1bn72) != null) {
                c2207821BMj.LJJLI(bundle);
            }
        }
        C2210701BXl c2210701BXl = C2210701BXl.LIZJ;
        List<C2207911BMs> list = this.d.LIZJ;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it3 = ((ArrayList) list).iterator();
        while (it3.hasNext()) {
            arrayList2.add(((C2207911BMs) it3.next()).LIZ);
        }
        c2210701BXl.LIZJ(arrayList2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0087 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLILLIZIL(android.view.View r26) {
        /*
            Method dump skipped, instructions count: 687
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent.LLILLIZIL(android.view.View):void");
    }

    @Override // X.InterfaceC2208901BQn
    public final C2207911BMs aQ0(String tabId, boolean z) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C2207911BMs c2207911BMs = this.d;
        c2207911BMs.getClass();
        return C2207911BMs.LIZJ(c2207911BMs, tabId, z);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void setTabEnterMethod(int i, int i2) {
        getViewModel().g.setValue(Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ITabSwitcher
    public final boolean switchToTab(String tabId, TabRouteConfig config) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(config, "config");
        return C1BL7.LIZIZ(this, tabId, config);
    }

    @Override // X.InterfaceC2208901BQn
    public final void C90(String tabId, boolean z) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scrollToShowTabWhenItHide-");
        sb.append(tabId);
        LLIIJI(StringBuilderCache.release(sb), new ALambdaS34S1110000_46(tabId, this, z, 5));
    }

    public final void LLIIJI(String str, Function0<Unit> function0) {
        TabComponentReqHolder tabComponentReqHolder;
        if (!this.E && (tabComponentReqHolder = this.D) != null) {
            tabComponentReqHolder.LIZ(str, function0, false);
        } else {
            function0.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void addBadgeDowngradeListener(final String tabId, final C1BXL listener) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.1BWP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1BXW c1bxw = this.a.w;
                if (c1bxw != null) {
                    c1bxw.LIZ(tabId, listener);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void checkBadgeColorFilter(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        LLIIJI("checkBadgeColorFilter", new ALambdaS99S0201000_4(this, i, view, 0));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void degradeTabDot(String tabId, boolean z) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("degradeTabDot-");
        sb.append(tabId);
        LLIIJI(StringBuilderCache.release(sb), new ALambdaS34S1110000_46(tabId, z, this, 3));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final String getTabId(int i, boolean z) {
        if (z) {
            C2207911BMs c2207911BMsLLIIJLIL = LLIIJLIL(this.d.LIZIZ(i));
            if (c2207911BMsLLIIJLIL == null) {
                return null;
            }
            return c2207911BMsLLIIJLIL.LIZ;
        }
        C2207911BMs c2207911BMsLIZIZ = this.d.LIZIZ(i);
        if (c2207911BMsLIZIZ == null) {
            return null;
        }
        return c2207911BMsLIZIZ.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void hideLottieTask(String tabId, int i) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideLottieTask-");
        sb.append(tabId);
        LLIIJI(StringBuilderCache.release(sb), new ALambdaS42S1101000_46(this, tabId, i, 11));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void hideRightIcon(String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideRightIcon-");
        sb.append(str);
        LLIIJI(StringBuilderCache.release(sb), new ALambdaS34S1110000_46(this, str, z, 4));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void observeBadgeStateChange(final String tabId, final InterfaceC2210711BXm listener) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ThreadUtils.LIZIZ(new Runnable() { // from class: com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent.observeBadgeStateChange.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MFTopTabComponent mFTopTabComponent = MFTopTabComponent.this;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("observeBadgeStateChange-");
                sb.append(tabId);
                mFTopTabComponent.LLIIJI(StringBuilderCache.release(sb), new ALambdaS170S1200000_46(MFTopTabComponent.this, tabId, listener, 13));
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void preInflate(String str, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preInflate-");
        sb.append(str);
        LLIIJI(StringBuilderCache.release(sb), new ALambdaS42S1101000_46(this, str, i, 12));
    }

    @Override // X.InterfaceC2208901BQn
    public final void qV(int i, boolean z) {
        IHomeBottomTabAbility bottomTabAbility;
        String tabId = getTabId(i, false);
        if (tabId == null) {
            return;
        }
        if (!z && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null) {
            bottomTabAbility.e31();
        }
        InterfaceC790530Usy interfaceC790530Usy = this.k;
        if (interfaceC790530Usy != null) {
            interfaceC790530Usy.LIZ(30, tabId);
        }
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void removeBadgeDowngradeListener(final String tabId, final C1BXL listener) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.1BVw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1BXW c1bxw = this.a.w;
                if (c1bxw != null) {
                    String tabId2 = tabId;
                    C1BXL listener2 = listener;
                    Intrinsics.checkNotNullParameter(tabId2, "tabId");
                    Intrinsics.checkNotNullParameter(listener2, "listener");
                    List list = (List) ((LinkedHashMap) c1bxw.LJFF).get(tabId2);
                    if (list != null) {
                        list.remove(listener2);
                    }
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void removeBadgeStateListener(final String tabId, final InterfaceC2210711BXm listener) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ThreadUtils.LIZIZ(new Runnable() { // from class: com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent.removeBadgeStateListener.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MFTopTabComponent mFTopTabComponent = MFTopTabComponent.this;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("removeBadgeStateListener-");
                sb.append(tabId);
                mFTopTabComponent.LLIIJI(StringBuilderCache.release(sb), new ALambdaS170S1200000_46(MFTopTabComponent.this, tabId, listener, 16));
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void showRightIcon(String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showRightIcon-");
        sb.append(str);
        LLIIJI(StringBuilderCache.release(sb), new ALambdaS34S1110000_46(this, str, z, 6));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ITabSwitcher
    public final boolean switchToTab(String tabName, Bundle args) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(args, "args");
        return this.d.LJI(args, tabName);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void updateStyle(String str, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateStyle-");
        sb.append(str);
        LLIIJI(StringBuilderCache.release(sb), new ALambdaS42S1101000_46(this, str, i, 13));
    }

    public final void LLIZ(final MultiTabChangeEvent.Reason reason, final C781740Uen c781740Uen) {
        TransmitHandler transmitHandler = this.s;
        if (transmitHandler == null) {
            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler2, "MFTopTabComponent_getReportHandler");
            transmitHandler = transmitHandler2;
            this.s = transmitHandler;
        }
        QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        transmitHandler.post(new Runnable() { // from class: X.1BVC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final ViewTreeObserver viewTreeObserver;
                final MFTopTabComponent mFTopTabComponent = this.a;
                final MultiTabChangeEvent.Reason reason2 = reason;
                final C781740Uen c781740Uen2 = c781740Uen;
                View view = mFTopTabComponent.b;
                if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1BVB
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() {
                            String str;
                            InterfaceC853440XTf interfaceC853440XTf;
                            if (viewTreeObserver.isAlive()) {
                                if (((Number) HpBugFixTopTabShowWhenColdLaunchExp.LIZ.getValue()).intValue() == 1) {
                                    InterfaceC2210131BVg interfaceC2210131BVg = mFTopTabComponent.n;
                                    if (!(interfaceC2210131BVg instanceof InterfaceC853440XTf) || (interfaceC853440XTf = (InterfaceC853440XTf) interfaceC2210131BVg) == null || interfaceC853440XTf.getContentWidth() <= 0) {
                                        return;
                                    }
                                }
                                MultiTabChangeEvent.Reason reason3 = reason2;
                                if (reason3 == null || reason3 == MultiTabChangeEvent.Reason.DATA_PROCESS_FINISH || reason3 == MultiTabChangeEvent.Reason.HOT_SWITCH || reason3 == MultiTabChangeEvent.Reason.USER_LOGIN) {
                                    C1BPH.LIZJ.LJI(reason3);
                                }
                                String str2 = HomepageTabMobHelper.LIZ;
                                MultiTabChangeEvent.Reason reason4 = reason2;
                                C781740Uen c781740Uen3 = c781740Uen2;
                                if (C1BOT.LIZLLL(reason4)) {
                                    if (c781740Uen3 == null || (str = c781740Uen3.LIZ) == null) {
                                        str = "other";
                                    }
                                } else if (reason4 == MultiTabChangeEvent.Reason.HOT_SWITCH) {
                                    str = "hot_change";
                                } else if (reason4 == MultiTabChangeEvent.Reason.USER_LOGIN) {
                                    str = "log_in";
                                } else if (reason4 == MultiTabChangeEvent.Reason.DATA_PROCESS_FINISH) {
                                    str = "data_process_finish";
                                } else {
                                    String curUserId = AccountProxyService.userService().getCurUserId();
                                    if (curUserId == null) {
                                        curUserId = "0";
                                    }
                                    if (!Intrinsics.areEqual(HomepageTabMobHelper.LIZ, "") && !Intrinsics.areEqual(HomepageTabMobHelper.LIZ, curUserId)) {
                                        if (Intrinsics.areEqual(curUserId, "0")) {
                                            str = "log_out";
                                        } else {
                                            str = "change_id";
                                        }
                                    } else {
                                        str = "cold_launch";
                                    }
                                    HomepageTabMobHelper.LIZ = curUserId;
                                }
                                C781740Uen c781740Uen4 = c781740Uen2;
                                FragmentActivity activity = mFTopTabComponent.getActivity();
                                MFTopTabComponent mFTopTabComponent2 = mFTopTabComponent;
                                HomepageTabMobHelper.LIZJ(str, c781740Uen4, C1BVW.LIZ(activity, mFTopTabComponent2.g, mFTopTabComponent2.n, str));
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this);
                            }
                        }
                    });
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void announceAccessibility(final String tabId, final String text) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(text, "text");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("announceAccessibility-");
        sb.append(tabId);
        sb.append('-');
        sb.append(text);
        LLIIJI(StringBuilderCache.release(sb), new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent.announceAccessibility.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                View tabView;
                C1BVV c1bvv = MFTopTabComponent.this.g;
                if (c1bvv != null && (tabView = c1bvv.getTabView(tabId)) != null) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        tabView.setAccessibilityPaneTitle(text);
                    } else {
                        tabView.announceForAccessibility(text);
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getComponentId(java.lang.String r4, int r5) {
        /*
            r3 = this;
            java.lang.String r0 = "tabId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r0 = 1
            r2 = 0
            if (r5 == r0) goto L26
            r0 = 2
            if (r5 != r0) goto L22
            X.1D5G r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getMPFHomeTabBubbleAbility()
            if (r0 == 0) goto L23
            X.0cbU r1 = r0.Ux()
            if (r1 == 0) goto L24
            java.lang.String r0 = r1.LIZ
        L1a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L22
            java.lang.String r2 = r1.LIZIZ
        L22:
            return r2
        L23:
            r1 = r2
        L24:
            r0 = r2
            goto L1a
        L26:
            X.1BXW r1 = r3.w
            if (r1 == 0) goto L22
            java.lang.String r0 = ""
            com.ss.android.ugc.aweme.homepage.tab.pztask.BadgeTask r0 = r1.LJI(r4, r0)
            if (r0 == 0) goto L22
            java.lang.String r2 = r0.LIZIZ
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent.getComponentId(java.lang.String, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Long getComponentShowTimestamp(java.lang.String r4, int r5) {
        /*
            r3 = this;
            java.lang.String r0 = "tabId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r0 = 1
            r2 = 0
            if (r5 == r0) goto L26
            r0 = 2
            if (r5 != r0) goto L22
            X.1D5G r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getMPFHomeTabBubbleAbility()
            if (r0 == 0) goto L23
            X.0cbU r1 = r0.Ux()
            if (r1 == 0) goto L24
            java.lang.String r0 = r1.LIZ
        L1a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L22
            java.lang.Long r2 = r1.LJIL
        L22:
            return r2
        L23:
            r1 = r2
        L24:
            r0 = r2
            goto L1a
        L26:
            X.1BXW r1 = r3.w
            if (r1 == 0) goto L22
            java.lang.String r0 = ""
            com.ss.android.ugc.aweme.homepage.tab.pztask.BadgeTask r0 = r1.LJI(r4, r0)
            if (r0 == 0) goto L22
            long r0 = r0.LJIIJJI
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent.getComponentShowTimestamp(java.lang.String, int):java.lang.Long");
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final Map<String, String> getExtraWhenTabStayTimeMob(String tabId, C1BKW publicMobParams) {
        C1BN7 c1bn7;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
        C2207911BMs c2207911BMs = this.d;
        c2207911BMs.getClass();
        C2207911BMs c2207911BMsLIZJ = C2207911BMs.LIZJ(c2207911BMs, tabId, true);
        if (c2207911BMsLIZJ != null && (c1bn7 = c2207911BMsLIZJ.LJI) != null) {
            return c1bn7.LJJIJIIJI(publicMobParams);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void setCurrentItem(int i, boolean z) {
        if (i < 0) {
            return;
        }
        setTabEnterMethod(1, i);
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = getActivity();
        c565630M0g.getClass();
        C565630M0g.LIZ(activity).Jl1(i, z, new TabRouteConfig("top_tab_click_manager", "click", "TopTabClickManager_setCurrentItem", 0));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ITabSwitcher
    public final boolean switchToTab(int i, Bundle args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return this.d.LJFF(i, args);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void updateRightIcon(String str, float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRightIcon-");
        sb.append(str);
        LLIIJI(StringBuilderCache.release(sb), new ALambdaS1S1100001_46(this, str, f, 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLJ(Boolean bool, Integer num) {
        Boolean bool2;
        C1BV4 c1bv4 = this.f;
        if (c1bv4 != null) {
            if (num == null) {
                if (bool != null) {
                    C1BVV c1bvv = this.g;
                    if (c1bvv != null) {
                        bool2 = c1bvv.LJIIIIZZ;
                    } else {
                        bool2 = null;
                    }
                    Boolean bool3 = c1bv4.LJII;
                    if (!Intrinsics.areEqual(bool, ((C2209671BTm) getViewModel()).b.getValue()) || ((bool2 != null && !Intrinsics.areEqual(bool2, bool)) || ((bool3 != null && !Intrinsics.areEqual(bool3, bool)) || c1bv4.LJ()))) {
                        c1bv4.LIZ(isCurrentDarkMode(false), true);
                        return;
                    }
                    return;
                }
                c1bv4.LIZ(isCurrentDarkMode(false), true);
                return;
            }
            c1bv4.LJII(num.intValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ITabSwitcher
    public final boolean switchToTab(int i, TabRouteConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return C1BL7.LIZ(this, i, config);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003d A[PHI: r1
      0x003d: PHI (r1v6 java.lang.String) = (r1v2 java.lang.String), (r1v7 java.lang.String), (r1v9 java.lang.String) binds: [B:38:0x007e, B:17:0x003b, B:22:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0043 A[RETURN] */
    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getEnterFrom(java.lang.String r5, boolean r6) {
        /*
            r4 = this;
            java.lang.String r0 = "tabId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r3 = ""
            r0 = 0
            r1 = 0
            if (r6 == 0) goto L4f
            X.1BMs r0 = r4.d
            X.1BMs r0 = X.C2207911BMs.LIZLLL(r0, r5)
            X.1BMs r0 = LLIIJLIL(r0)
            if (r0 == 0) goto L85
            java.lang.Object r2 = r0.LJFF
            if (r2 != 0) goto L1c
            r2 = r1
        L1c:
            X.1BNK r2 = (X.C1BNK) r2
            if (r2 == 0) goto L85
            X.1BTA r1 = X.C1BTA.LIZIZ
            java.lang.String r0 = r2.LIZLLL()
            boolean r0 = r1.LJIILLIIL(r0)
            if (r0 == 0) goto L44
            com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService r1 = com.ss.android.ugc.aweme.activitytab.ActivityTopicTabServiceImpl.LJJIII()
            java.lang.String r0 = r2.LIZLLL()
            if (r0 == 0) goto L37
            r3 = r0
        L37:
            java.lang.String r1 = r1.LJJIFFI(r3)
        L3b:
            if (r1 == 0) goto L85
        L3d:
            int r0 = r1.length()
            if (r0 == 0) goto L85
            return r1
        L44:
            java.lang.String r1 = r2.LIZ()
            if (r1 != 0) goto L3d
            java.lang.String r1 = r2.LIZLLL()
            goto L3b
        L4f:
            X.1BMs r0 = r4.aQ0(r5, r0)
            if (r0 == 0) goto L85
            java.lang.Object r2 = r0.LJFF
            if (r2 != 0) goto L5a
            r2 = r1
        L5a:
            X.1BNK r2 = (X.C1BNK) r2
            if (r2 == 0) goto L85
            X.1BTA r1 = X.C1BTA.LIZIZ
            java.lang.String r0 = r2.LIZLLL()
            boolean r0 = r1.LJIILLIIL(r0)
            if (r0 == 0) goto L7a
            com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService r1 = com.ss.android.ugc.aweme.activitytab.ActivityTopicTabServiceImpl.LJJIII()
            java.lang.String r0 = r2.LIZLLL()
            if (r0 == 0) goto L75
            r3 = r0
        L75:
            java.lang.String r1 = r1.LJJIFFI(r3)
            goto L3b
        L7a:
            java.lang.String r1 = r2.LIZ()
            if (r1 != 0) goto L3d
            java.lang.String r1 = r2.LIZLLL()
            goto L3b
        L85:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent.getEnterFrom(java.lang.String, boolean):java.lang.String");
    }

    @Override // X.InterfaceC2210481BWp
    public final void LJLLLL(MultiTabChangeEvent.Reason reason, C781740Uen params) {
        C1BQV c1bqv;
        C1BQV c1bqv2;
        boolean z;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(params, "params");
        C1BWG c1bwg = this.i;
        if (c1bwg != null) {
            c1bwg.LIZ();
        }
        C1BVN c1bvn = this.l;
        if (c1bvn != null) {
            c1bvn.LJIIL();
        }
        int iLIZIZ = C1BOT.LIZIZ(reason);
        String strLJ = null;
        if (reason == MultiTabChangeEvent.Reason.HOT_SWITCH || reason == MultiTabChangeEvent.Reason.USER_LOGIN || reason == MultiTabChangeEvent.Reason.DATA_PROCESS_FINISH) {
            for (int size = ((ArrayList) this.d.LIZJ).size() - 1; -1 < size; size--) {
                C1BN7 c1bn7 = ((C2207911BMs) ((ArrayList) this.d.LIZJ).get(size)).LJI;
                if ((c1bn7 instanceof C1BQV) && (c1bqv = (C1BQV) c1bn7) != null) {
                    c1bqv.LJJJJL(iLIZIZ);
                }
            }
        }
        Bundle bundle = new Bundle();
        FragmentBundleDataDelegateKt.put(bundle, "key_tab_change_from", Integer.valueOf(C1BOT.LIZIZ(reason)));
        LLIIIL(bundle);
        C2207911BMs c2207911BMs = this.d;
        FlippableViewPager flippableViewPager = this.e;
        if (flippableViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            flippableViewPager = null;
        }
        c2207911BMs.LIZLLL = c2207911BMs.LIZIZ(flippableViewPager.getCurrentItem());
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTabRebuild, reason = ");
        sb.append(reason);
        sb.append(", currentItem=");
        FlippableViewPager flippableViewPager2 = this.e;
        if (flippableViewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            flippableViewPager2 = null;
        }
        sb.append(flippableViewPager2.getCurrentItem());
        sb.append(", page=");
        C2207911BMs c2207911BMs2 = this.d.LIZLLL;
        if (c2207911BMs2 != null) {
            Object obj = c2207911BMs2.LJFF;
            if (obj == null) {
                obj = null;
            }
            C1BNK c1bnk = (C1BNK) obj;
            if (c1bnk != null) {
                strLJ = c1bnk.LJ();
            }
        }
        sb.append(strLJ);
        String strRelease = StringBuilderCache.release(sb);
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c1btg.getClass();
            PLog.LJFF("MFTopTabComponent", strRelease);
        }
        C1BVV c1bvv = this.g;
        if (c1bvv != null) {
            c1bvv.LIZIZ(this.d, new ATListenerS650S0100000_46(this, 10), new ACListenerS40S0100000_2(this, 2328), bundle);
        }
        C1BV4 c1bv4 = this.f;
        if (c1bv4 != null) {
            if (((ArrayList) this.d.LIZJ).size() > 1) {
                z = true;
            } else {
                z = false;
            }
            c1bv4.LIZLLL(z);
        }
        MultiTabChangeEvent.Reason reason2 = MultiTabChangeEvent.Reason.HOT_SWITCH;
        if (reason == reason2 || reason == MultiTabChangeEvent.Reason.DATA_PROCESS_FINISH || C1BOT.LIZLLL(reason) || reason == MultiTabChangeEvent.Reason.USER_LOGIN) {
            LLIZ(reason, params);
        }
        if (reason == reason2 || reason == MultiTabChangeEvent.Reason.USER_LOGIN || reason == MultiTabChangeEvent.Reason.DATA_PROCESS_FINISH) {
            for (int size2 = ((ArrayList) this.d.LIZJ).size() - 1; -1 < size2; size2--) {
                C1BN7 c1bn72 = ((C2207911BMs) ((ArrayList) this.d.LIZJ).get(size2)).LJI;
                if ((c1bn72 instanceof C1BQV) && (c1bqv2 = (C1BQV) c1bn72) != null) {
                    c1bqv2.LJJJJJ(iLIZIZ);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LLILLJJLI(View view, MotionEvent motionEvent) throws JSONException {
        Integer numValueOf;
        LifecycleOwner viewLifecycleOwner;
        C1BN7 c1bn7;
        C1BQV c1bqv;
        String str;
        Integer numValueOf2;
        C1BN7 c1bn72 = null;
        LifecycleOwner viewLifecycleOwner2 = null;
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                if (this.e == null) {
                    C1BTG.LIZIZ.LIZ("MFTopTabComponent", "onTouch viewpager not init yet, abort onTouch.");
                    return false;
                }
                if (view instanceof C1BWY) {
                    C1BWY c1bwy = (C1BWY) view;
                    if (c1bwy.getCurrentTabId().length() != 0) {
                        String currentTabId = c1bwy.getCurrentTabId();
                        int tabPosition = getTabPosition(currentTabId);
                        C1BTG c1btg = C1BTG.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onTouch ");
                        sb.append(view);
                        sb.append(", tabId: ");
                        sb.append(currentTabId);
                        c1btg.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb));
                        C2207911BMs c2207911BMsLIZLLL = C2207911BMs.LIZLLL(this.d, currentTabId);
                        if (c2207911BMsLIZLLL != null) {
                            c1bn7 = c2207911BMsLIZLLL.LJI;
                        } else {
                            c1bn7 = null;
                        }
                        if ((c1bn7 instanceof C1BQV) && (c1bqv = (C1BQV) c1bn7) != null) {
                            InterfaceC790530Usy interfaceC790530Usy = this.k;
                            if (interfaceC790530Usy != null) {
                                interfaceC790530Usy.LIZ(1, currentTabId);
                            }
                            c1bwy.setLastTouchDownTime(SystemClock.uptimeMillis());
                            C2210701BXl c2210701BXl = C2210701BXl.LIZJ;
                            String tabid = c2207911BMsLIZLLL.LIZ;
                            C2207911BMs c2207911BMs = c2207911BMsLIZLLL.LIZIZ;
                            if (c2207911BMs != null) {
                                str = c2207911BMs.LIZ;
                                numValueOf2 = Integer.valueOf(c2207911BMs.LJ);
                            } else {
                                str = null;
                                numValueOf2 = null;
                            }
                            c2210701BXl.getClass();
                            Intrinsics.checkNotNullParameter(tabid, "tabid");
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("tabid", tabid);
                            jSONObject.put("position", tabPosition);
                            jSONObject.put("parent_position", numValueOf2);
                            jSONObject.put("parent_id", str);
                            c2210701BXl.LIZIZ(0, "touch_down", jSONObject);
                            InterfaceC21636619fF.LIZ.getClass();
                            C1BN7 c1bn73 = c2207911BMsLIZLLL.LJI;
                            IEnterTabPredict.SCENE scene = IEnterTabPredict.SCENE.SCENE_KEY_DOWN;
                            Fragment fragment = getFragment();
                            if (fragment != null) {
                                viewLifecycleOwner2 = fragment.getViewLifecycleOwner();
                            }
                            if (!C1BRW.LIZ(c1bn73, scene, viewLifecycleOwner2)) {
                                c1bqv.LJJJLZIJ();
                                return false;
                            }
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onTouch, not found targetTab: ");
                            sb2.append(currentTabId);
                            c1btg.LIZ("MFTopTabComponent", StringBuilderCache.release(sb2));
                            return false;
                        }
                    }
                }
                C1BTG.LIZIZ.LIZ("MFTopTabComponent", "tabView isn't Delegate, or tab id is null.");
                return false;
            }
            if ((numValueOf.intValue() == 1 || numValueOf.intValue() == 3) && (view instanceof C1BWY)) {
                C1BWY c1bwy2 = (C1BWY) view;
                if (c1bwy2.getCurrentTabId().length() > 0) {
                    String currentTabId2 = c1bwy2.getCurrentTabId();
                    InterfaceC790530Usy interfaceC790530Usy2 = this.k;
                    if (interfaceC790530Usy2 != null) {
                        interfaceC790530Usy2.LIZ(2, currentTabId2);
                    }
                    IBusinessEnterEventConsumer.Companion companion = IBusinessEnterEventConsumer.j1;
                    Fragment fragment2 = getFragment();
                    if (fragment2 != null) {
                        viewLifecycleOwner = fragment2.getViewLifecycleOwner();
                    } else {
                        viewLifecycleOwner = null;
                    }
                    companion.getClass();
                    IBusinessEnterEventConsumer iBusinessEnterEventConsumerLIZ = IBusinessEnterEventConsumer.Companion.LIZ(viewLifecycleOwner);
                    C2207911BMs c2207911BMsLIZLLL2 = C2207911BMs.LIZLLL(this.d, currentTabId2);
                    if (c2207911BMsLIZLLL2 != null) {
                        c1bn72 = c2207911BMsLIZLLL2.LJI;
                    }
                    iBusinessEnterEventConsumerLIZ.onMotionEvent(c1bn72, motionEvent);
                    return false;
                }
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    @Deprecated(message = "")
    public final void showAnimation(C2307681FEl params, C853280XSp c853280XSp) {
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showAnimation=");
        sb.append(params.LIZ);
        LLIIJI(StringBuilderCache.release(sb), new ALambdaS323S0300000_50(params, this, c853280XSp, 12));
    }

    @Override // X.InterfaceC2208901BQn
    public final void Rb(String tabId, boolean z, boolean z2) {
        int i;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (z) {
            i = 33;
        } else if (z2) {
            i = 36;
        } else {
            i = 40;
        }
        InterfaceC790530Usy interfaceC790530Usy = this.k;
        if (interfaceC790530Usy != null) {
            interfaceC790530Usy.LIZ(i, tabId);
        }
    }

    @Override // X.InterfaceC2208901BQn
    public final void hq0(C1BRE c1bre, String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateTabLoadingStatus-");
        sb.append(str);
        LLIIJI(StringBuilderCache.release(sb), new ALambdaS24S1210000_46(this, str, z, c1bre, 2));
    }

    public final boolean LLJI(String str, String str2, C2307681FEl c2307681FEl) {
        if (c2307681FEl == null) {
            HomeTabLottieMobHelper.LIZ(str2, "harm", str, "top_tab", HomeTabLottieMobHelper.LottieError.NO_OPERATION_CONFIG);
            return false;
        }
        if (!Intrinsics.areEqual(str, c2307681FEl.LIZ)) {
            HomeTabLottieMobHelper.LIZ(str2, "harm", str, "top_tab", HomeTabLottieMobHelper.LottieError.TAB_ID_UNMATCHED);
            return false;
        }
        List<String> list = c2307681FEl.LJIIIZ;
        if (list != null && list.contains("top_tab")) {
            return true;
        }
        HomeTabLottieMobHelper.LIZ(str2, "harm", str, "top_tab", HomeTabLottieMobHelper.LottieError.TAB_POSITION_UNMATCHED);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final Map<String, String> getExtraMobParams(String tabId, MainPageMobEvent event, C1BKW publicMobParams) {
        C1BN7 c1bn7;
        Map<String, String> mapLJLL;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
        C2207911BMs c2207911BMs = this.d;
        c2207911BMs.getClass();
        C2207911BMs c2207911BMsLIZJ = C2207911BMs.LIZJ(c2207911BMs, tabId, true);
        if (c2207911BMsLIZJ == null || (c1bn7 = c2207911BMsLIZJ.LJI) == null || (mapLJLL = c1bn7.LJLL(event, publicMobParams)) == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return mapLJLL;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void hideRedPointOrBadge(String tabId, Integer num, boolean z) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideRedPointOrBadge-");
        sb.append(tabId);
        sb.append('-');
        sb.append(num);
        LLIIJI(StringBuilderCache.release(sb), new ALambdaS24S1210000_46(this, tabId, num, z, 1));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void onRefreshMob(String tabId, Map<String, String> map, String refreshType) {
        C1BN7 c1bn7;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        if (map == null) {
            return;
        }
        C2207911BMs c2207911BMs = this.d;
        c2207911BMs.getClass();
        C2207911BMs c2207911BMsLIZJ = C2207911BMs.LIZJ(c2207911BMs, tabId, true);
        if (c2207911BMsLIZJ != null && (c1bn7 = c2207911BMsLIZJ.LJI) != null) {
            c1bn7.LLLILZLLLI(refreshType, map);
        }
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void onEnter(String tabId, Bundle bundle, String enterType) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEnter, tabId: ");
        sb.append(tabId);
        sb.append(", enterType: ");
        sb.append(enterType);
        sb.append(", ");
        sb.append(bundle);
        c1btg.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb));
        if (LLIIZ() || bundle == null) {
            return;
        }
        this.f10380t = 0;
        C2207911BMs c2207911BMs = this.d;
        c2207911BMs.getClass();
        C2207911BMs c2207911BMsLIZJ = C2207911BMs.LIZJ(c2207911BMs, tabId, true);
        if (c2207911BMsLIZJ != null) {
            FlippableViewPager flippableViewPager = this.e;
            if (flippableViewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                flippableViewPager = null;
            }
            Object adapter = flippableViewPager.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.main.IMainTabPagerAdapter");
            ((InterfaceC2209201BRr) adapter).Dd(tabId, new ALambdaS170S1200000_46(c2207911BMsLIZJ, bundle, enterType, 14));
        }
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void onEnterMob(String tabId, Map<String, String> map, String enterType) {
        C1BN7 c1bn7;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEnterMob, tabId: ");
        sb.append(tabId);
        sb.append(", enterType: ");
        sb.append(enterType);
        sb.append(", ");
        sb.append(map);
        c1btg.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb));
        if (LLIIZ() || map == null) {
            return;
        }
        this.f10380t = 0;
        C2207911BMs c2207911BMs = this.d;
        c2207911BMs.getClass();
        C2207911BMs c2207911BMsLIZJ = C2207911BMs.LIZJ(c2207911BMs, tabId, true);
        if (c2207911BMsLIZJ != null && (c1bn7 = c2207911BMsLIZJ.LJI) != null) {
            c1bn7.LIZLLL(enterType, map);
        }
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void onExitMob(String tabId, Map<String, String> map, String exitType) {
        C2207911BMs c2207911BMsLIZLLL;
        C1BN7 c1bn7;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(exitType, "exitType");
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onExitMob, tabId: ");
        sb.append(tabId);
        sb.append(", enterType: ");
        sb.append(exitType);
        sb.append(", ");
        sb.append(map);
        c1btg.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb));
        if (map != null && (c2207911BMsLIZLLL = C2207911BMs.LIZLLL(this.d, tabId)) != null && (c1bn7 = c2207911BMsLIZLLL.LJI) != null) {
            c1bn7.LJIILIIL(exitType, map);
        }
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void onLeave(String tabId, Bundle bundle, String exitType) {
        C2207911BMs c2207911BMsLIZLLL;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(exitType, "exitType");
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLeave, tabId: ");
        sb.append(tabId);
        sb.append(", enterType: ");
        sb.append(exitType);
        sb.append(", ");
        sb.append(bundle);
        c1btg.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb));
        if (bundle != null && (c2207911BMsLIZLLL = C2207911BMs.LIZLLL(this.d, tabId)) != null) {
            FlippableViewPager flippableViewPager = this.e;
            if (flippableViewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                flippableViewPager = null;
            }
            Object adapter = flippableViewPager.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.main.IMainTabPagerAdapter");
            ((InterfaceC2209201BRr) adapter).Dd(tabId, new ALambdaS170S1200000_46(c2207911BMsLIZLLL, bundle, exitType, 15));
        }
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void playViewAnimation(String tabId, int i, Animation animation) {
        TextView textViewLJJLIIIJLJLI;
        C1BV4 c1bv4;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (LLIILZL(tabId) == null) {
            return;
        }
        if (i != 1) {
            if (i == 2 && (c1bv4 = this.f) != null) {
                if (c1bv4.LJ.getAlpha() > 0.0f) {
                    c1bv4.LJ.startAnimation(animation);
                    return;
                } else {
                    if (c1bv4.LJFF.getAlpha() <= 0.0f) {
                        return;
                    }
                    c1bv4.LJFF.startAnimation(animation);
                    return;
                }
            }
            return;
        }
        C1BVV c1bvv = this.g;
        if (c1bvv == null || (textViewLJJLIIIJLJLI = c1bvv.LJJLIIIJLJLI(tabId)) == null) {
            return;
        }
        textViewLJJLIIIJLJLI.startAnimation(animation);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void showAnimation(String tabId, String bizId, C853280XSp c853280XSp) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showAnimation-");
        sb.append(tabId);
        LLIIJI(StringBuilderCache.release(sb), new ALambdaS42S2200000_25(this, tabId, bizId, c853280XSp, 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007f A[PHI: r1
      0x007f: PHI (r1v3 X.1BMs) = (r1v2 X.1BMs), (r1v10 X.1BMs) binds: [B:8:0x0035, B:28:0x00a9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.fragment.app.Fragment getFragment(android.content.Context r6, java.lang.String r7, java.lang.String r8) {
        /*
            r5 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "tabId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5.LLILIL()
            X.0Usy r3 = r5.k
            X.1BMs r4 = r5.d
            java.lang.String r0 = "rootNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.util.List<X.1BMs> r0 = r4.LIZJ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r2 = r0.iterator()
        L1e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lc8
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.1BMs r0 = (X.C2207911BMs) r0
            java.lang.String r0 = r0.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto L1e
        L33:
            X.1BMs r1 = (X.C2207911BMs) r1
            if (r1 != 0) goto L7f
            X.1BOv r0 = X.C2208461BOv.LIZ
            X.1BOg r0 = X.C2208461BOv.LIZIZ()
            X.1BNy r0 = r0.LJIIJJI(r7)
            if (r0 != 0) goto La5
            androidx.fragment.app.Fragment r2 = new androidx.fragment.app.Fragment
            r2.<init>()
        L48:
            android.os.Bundle r0 = r2.getArguments()
            if (r0 != 0) goto L56
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r2.setArguments(r0)
        L56:
            android.os.Bundle r1 = r2.getArguments()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r0 = "extra_tab_id"
            r1.putString(r0, r7)
            android.os.Bundle r3 = r2.getArguments()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            java.lang.String r1 = "com.ss.android.ugc.aweme.intent.extra.FEED_TYPE"
            int r0 = X.C1BNR.LIZ(r7)
            r3.putInt(r1, r0)
            android.os.Bundle r1 = r2.getArguments()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r0 = "com.ss.android.ugc.aweme.intent.extra.EVENT_TYPE"
            r1.putString(r0, r8)
            return r2
        L7f:
            X.1BN7 r1 = r1.LJI
            if (r1 == 0) goto Lc2
            if (r3 == 0) goto L8a
            r0 = 15
            r3.LIZ(r0, r7)
        L8a:
            androidx.fragment.app.Fragment r2 = r1.fragment()
            if (r3 == 0) goto L95
            r0 = 16
            r3.LIZ(r0, r7)
        L95:
            boolean r0 = r1 instanceof X.C1BQV
            if (r0 == 0) goto L48
            X.1BQV r1 = (X.C1BQV) r1
            X.1BNM r1 = r1.a
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r2)
            r1.LIZJ = r0
            goto L48
        La5:
            X.1BMs r1 = X.C1BN8.LIZ(r4, r6, r0)
            if (r1 != 0) goto L7f
            X.1BTG r2 = X.C1BTG.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r7)
            java.lang.String r0 = " getFragment bindTab null."
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "TopNodeManager"
            r2.LIZ(r0, r1)
        Lc2:
            androidx.fragment.app.Fragment r2 = new androidx.fragment.app.Fragment
            r2.<init>()
            goto L48
        Lc8:
            r1 = 0
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent.getFragment(android.content.Context, java.lang.String, java.lang.String):androidx.fragment.app.Fragment");
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    @Deprecated(message = "")
    public final void showAnimation(C2307681FEl params, C853280XSp c853280XSp, InterfaceC2210841BXz interfaceC2210841BXz) {
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showAnimation-");
        sb.append(params.LIZ);
        LLIIJI(StringBuilderCache.release(sb), new ALambdaS163S0400000_46(params, this, c853280XSp, interfaceC2210841BXz, 9));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final void updateRightIcon(String str, int i, int i2, int i3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRightIcon-");
        sb.append(str);
        LLIIJI(StringBuilderCache.release(sb), new ALambdaS4S1103000_46(this, str, i, i2, i3, 1));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility
    public final boolean setRightIconSize(String str, int i, int i2, int i3) {
        if (!this.E) {
            TabComponentReqHolder tabComponentReqHolder = this.D;
            if (tabComponentReqHolder != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setRightIconSize-");
                sb.append(str);
                String tag = StringBuilderCache.release(sb);
                ALambdaS4S1103000_46 aLambdaS4S1103000_46 = new ALambdaS4S1103000_46(this, str, i, i2, i3, 0);
                Intrinsics.checkNotNullParameter(tag, "tag");
                tabComponentReqHolder.LIZ(tag, aLambdaS4S1103000_46, false);
                return true;
            }
            return true;
        }
        C2210161BVj c2210161BVj = this.f10379m;
        if (c2210161BVj == null) {
            return false;
        }
        return c2210161BVj.LIZ(str, i, i2, i3);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void showAnimation(String tabId, String bizId, C853280XSp c853280XSp, InterfaceC2210841BXz interfaceC2210841BXz) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showAnimation=");
        sb.append(tabId);
        LLIIJI(StringBuilderCache.release(sb), new ALambdaS22S2300000_25(this, tabId, bizId, c853280XSp, interfaceC2210841BXz, 1));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void updateTitle(final String str, final String str2, Boolean bool, final boolean z) {
        if (str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateTitle-");
            sb.append(str);
            sb.append('-');
            sb.append(str2);
            LLIIJI(StringBuilderCache.release(sb), new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent.updateTitle.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    if (!z) {
                        C2210801BXv c2210801BXv = this.x;
                        if (c2210801BXv != null) {
                            c2210801BXv.LIZIZ(str);
                        }
                        C2307581FEb c2307581FEb = this.y;
                        if (c2307581FEb != null) {
                            c2307581FEb.LJFF(1, str);
                        }
                    }
                    C1BVU c1bvuLLIILZL = this.LLIILZL(str);
                    if (c1bvuLLIILZL != null) {
                        String str3 = str2;
                        boolean z2 = z;
                        final MFTopTabComponent mFTopTabComponent = this;
                        if (str3 == null) {
                            c1bvuLLIILZL.E1(null, z2);
                        } else {
                            if (!Intrinsics.areEqual(c1bvuLLIILZL.getText(), str3)) {
                                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1BV6
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MFTopTabComponent mFTopTabComponent2 = mFTopTabComponent;
                                        C1BV4 c1bv4 = mFTopTabComponent2.f;
                                        if (c1bv4 != null) {
                                            int size = ((ArrayList) mFTopTabComponent2.d.LIZJ).size();
                                            boolean z3 = true;
                                            if (size <= 1) {
                                                z3 = false;
                                            }
                                            c1bv4.LIZLLL(z3);
                                        }
                                    }
                                });
                            }
                            c1bvuLLIILZL.E1(str3, z2);
                            mFTopTabComponent.updateContentDescription();
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        C1BTG.LIZIZ.LIZ("MFTopTabComponent", "updateTitle, tabId = null");
    }

    public final int LLIIIZ(String tabId, String componentId, String badgeStyle, boolean z) {
        C1BWK c1bwk;
        float fFloatValue;
        if (!this.E) {
            return 3;
        }
        C1BVN c1bvn = this.l;
        if (c1bvn == null) {
            return 0;
        }
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(badgeStyle, "badgeStyle");
        if (LimitVisibleTabShowBadgeExp.LIZ()) {
            C891703Ts c891703Ts = LimitVisibleTabShowBadgeSetting.LIZ;
            ArrayList<String> arrayListLIZ = ((C891703Ts) LimitVisibleTabShowBadgeSetting.LIZIZ.getValue()).LIZ();
            if (arrayListLIZ != null && arrayListLIZ.contains(tabId) && (c1bwk = c1bvn.LJIIIIZZ) != null && !c1bwk.LIZIZ(tabId)) {
                Float f = c1bwk.getTabVisiblePercentage().get(tabId);
                if (f != null) {
                    fFloatValue = f.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                InterfaceC2306861FBh interfaceC2306861FBh = HomepageGuideComponentMobHelper.LIZ;
                HomepageGuideComponentMobHelper.LIZ.LJ(fFloatValue, componentId, tabId);
                return 3;
            }
            return 0;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLIL(int r4, java.lang.Integer r5, java.lang.String r6, boolean r7) {
        /*
            r3 = this;
            X.1BUN r0 = com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachTakeoverBadgeHideInFrameworkAB.LIZ
            java.lang.String r2 = "TopTab.hideRedPointOrBadge"
            X.1BXN r1 = X.C1BXN.LIZIZ
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachTakeoverBadgeHideInFrameworkAB.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.1BUN r0 = (X.C1BUN) r0
            boolean r0 = r1.D7(r0, r6, r7, r2)
            if (r0 == 0) goto L15
            return
        L15:
            if (r5 == 0) goto L4c
            int r1 = r5.intValue()
            r0 = 2
            if (r1 != r0) goto L38
            java.lang.String r1 = "NumberDot"
        L20:
            X.1BXW r0 = r3.w
            if (r0 == 0) goto L27
            r0.LJIIIIZZ(r4, r6, r1)
        L27:
            X.1BVU r0 = r3.LLIILZL(r6)
            if (r0 == 0) goto L30
            r0.i4()
        L30:
            X.1BVN r0 = r3.l
            if (r0 == 0) goto L37
            r0.LJIIJ(r6)
        L37:
            return
        L38:
            int r1 = r5.intValue()
            r0 = 1
            if (r1 != r0) goto L42
            java.lang.String r1 = "RedDot"
            goto L20
        L42:
            int r1 = r5.intValue()
            r0 = 3
            if (r1 != r0) goto L4c
            java.lang.String r1 = "BadgeText"
            goto L20
        L4c:
            java.lang.String r1 = ""
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent.LLIL(int, java.lang.Integer, java.lang.String, boolean):void");
    }

    @Override // X.InterfaceC972880bJb
    public final void ec0(String str, String str2, String componentId, final Function1 callback, List list) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("verifyBadgeTextV2, \ttabId:");
        sb.append(str);
        sb.append(" \tbizId:");
        sb.append(str2);
        sb.append("\tcomponentId:");
        sb.append(componentId);
        sb.append(" txt:");
        sb.append("红点");
        c1buj.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb));
        C1BVN c1bvn = this.l;
        C1BVS c1bvs = new C1BVS(str, str2, new C1790880wax("TopTab.verifyBadgeTextV2"), "BadgeText", componentId, list, null);
        c1bvs.LJII = new InterfaceC2210491BWq() { // from class: X.1BWE
            @Override // X.InterfaceC2210491BWq
            public final void LIZ(int i, C2210191BVm c2210191BVm, C972920bJf mrVerifyResult) {
                Intrinsics.checkNotNullParameter(mrVerifyResult, "mrVerifyResult");
                callback.invoke(mrVerifyResult);
            }
        };
        C1BVM.LIZJ("top_bar", c1bvn, c1bvs);
    }

    @Override // X.InterfaceC972880bJb
    public final void Xm0(final String str, final String str2, String componentId, final Function1 callback, List list) {
        String str3;
        final String str4 = "红点";
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (str == null) {
            C2210231BVq.LIZ(callback, 8, null, null, "tabId null", null, 22);
            return;
        }
        int iLLIIIZ = LLIIIZ(str, componentId, "BadgeText", true);
        C1005530cAG c1005530cAG = TabConstant$ShowBadgeResult.Companion;
        Integer numValueOf = Integer.valueOf(iLLIIIZ);
        c1005530cAG.getClass();
        if (!C1005530cAG.LIZ(numValueOf)) {
            if (iLLIIIZ == 3) {
                C2210231BVq.LIZ(callback, 7, null, null, null, null, 28);
                return;
            } else {
                C2210231BVq.LIZ(callback, 999, null, null, null, null, 28);
                return;
            }
        }
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("verifyBadgeText, \ttabId:");
        sb.append(str);
        sb.append(" \tbizId:");
        sb.append(str2);
        sb.append("\tcomponentId:");
        sb.append(componentId);
        sb.append(" txt:");
        sb.append("红点");
        c1buj.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(str2)) {
            str3 = str2;
            if (str3 == null) {
                str3 = "";
            }
        } else {
            str3 = str;
        }
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{str3, "top_bar"});
        C1BXY homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility();
        if (homeTabPzAbility != null) {
            homeTabPzAbility.iI0(str, componentId, listListOf, "BadgeText", list, new Function2<C1791600wc7, InterfaceC1790950wb4, Unit>() { // from class: com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent$verifyBadgeText$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                /* JADX WARN: Removed duplicated region for block: B:25:0x0050  */
                @Override // kotlin.jvm.functions.Function2
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C1791600wc7 r14, X.InterfaceC1790950wb4 r15) {
                    /*
                        r13 = this;
                        r6 = r15
                        r11 = r14
                        X.0wc7 r11 = (X.C1791600wc7) r11
                        X.0wb4 r6 = (X.InterfaceC1790950wb4) r6
                        java.lang.String r0 = "verifyResult"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                        boolean r0 = r11.LJ()
                        if (r0 == 0) goto L56
                        com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent r1 = r13.this$0
                        java.lang.String r8 = r3
                        java.lang.String r5 = r4
                        java.lang.String r9 = r5
                        java.lang.String r10 = "BadgeText"
                        X.1BVU r0 = r1.LLIILZL(r8)
                        r4 = 4
                        if (r0 == 0) goto L54
                        X.1BVN r7 = r1.l
                        r3 = 0
                        if (r7 == 0) goto L52
                        r12 = 1
                        int r2 = r7.LJIILIIL(r8, r9, r10, r11, r12)
                    L2c:
                        r1 = 1
                        if (r5 == 0) goto L4d
                        int r0 = r5.length()
                        if (r0 == 0) goto L4d
                        boolean r0 = kotlin.text.StringsKt.isBlank(r5)
                        if (r0 != 0) goto L4d
                        if (r2 == 0) goto L42
                    L3d:
                        if (r2 == r1) goto L4b
                        if (r2 != r4) goto L50
                        r3 = 4
                    L42:
                        kotlin.jvm.functions.Function1<X.0bJf, kotlin.Unit> r1 = r6
                        r0 = 0
                        X.C2210231BVq.LIZIZ(r1, r3, r6, r0, r4)
                    L48:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L4b:
                        r3 = 3
                        goto L42
                    L4d:
                        if (r2 == 0) goto L50
                        goto L3d
                    L50:
                        r3 = 5
                        goto L42
                    L52:
                        r2 = 0
                        goto L2c
                    L54:
                        r3 = 7
                        goto L42
                    L56:
                        int r5 = X.C2210231BVq.LIZJ(r11, r6)
                        kotlin.jvm.functions.Function1<X.0bJf, kotlin.Unit> r4 = r6
                        r7 = 0
                        r10 = 28
                        r8 = r7
                        r9 = r7
                        X.C2210231BVq.LIZ(r4, r5, r6, r7, r8, r9, r10)
                        goto L48
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent$verifyBadgeText$2.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                }
            });
        } else {
            C2210231BVq.LIZIZ(callback, 0, null, "getHomeTabPzAbility null", 2);
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        TopTabShadowColorManager topTabShadowColorManager;
        C1BPZ c1bpz;
        C1BVU c1bvuLJJLIIIJLLLLLLLZ;
        C1BXE c1bxe;
        C1BQV c1bqv;
        FragmentManager childFragmentManager;
        InterfaceC790590Ut4 interfaceC790590Ut4Remove;
        super.run(i, state, bundle, c039g, z);
        if (i == 201) {
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCreate ");
            sb.append(this);
            c1btg.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb));
            LLIIJI("onCreate", new ALambdaS869S0100000_38(this, 389));
            return;
        }
        if (i == 202) {
            LLIIJI("onStart", new ALambdaS877S0100000_46(this, 796));
            return;
        }
        if (i == 203) {
            LLIIJI("onStop", new ALambdaS877S0100000_46(this, 797));
            return;
        }
        if (i == 204) {
            ALog.i("MFTopTabComponent", "onDestroyView");
            this.G = true;
            InterfaceC2210131BVg interfaceC2210131BVg = this.n;
            if (interfaceC2210131BVg != null) {
                interfaceC2210131BVg.onDestroy();
            }
            Fragment fragment = getFragment();
            if (fragment != null && (childFragmentManager = fragment.getChildFragmentManager()) != null && (interfaceC790590Ut4Remove = C790580Ut3.LIZ.remove(Integer.valueOf(childFragmentManager.hashCode()))) != null) {
                childFragmentManager.removeFragmentOnAttachListener(interfaceC790590Ut4Remove);
                return;
            }
            return;
        }
        if (i == 205) {
            C1BTG c1btg2 = C1BTG.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onDestroy ");
            sb2.append(this);
            c1btg2.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb2));
            TabComponentReqHolder tabComponentReqHolder = this.D;
            if (tabComponentReqHolder != null) {
                ((ArrayList) tabComponentReqHolder.LIZJ).clear();
                tabComponentReqHolder.LIZLLL = true;
            }
            EventBusWrapper.unregister(this);
            List<C2207911BMs> list = this.d.LIZJ;
            if (list != null) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    C2207911BMs c2207911BMs = (C2207911BMs) it.next();
                    C1BN7 c1bn7 = c2207911BMs.LJI;
                    if ((c1bn7 instanceof C1BQV) && (c1bqv = (C1BQV) c1bn7) != null) {
                        C1BQV.LJJIJIL(c1bqv);
                    }
                    C1BVV c1bvv = this.g;
                    if (c1bvv != null) {
                        c1bvuLJJLIIIJLLLLLLLZ = c1bvv.LJJLIIIJLLLLLLLZ(c2207911BMs.LIZ);
                    } else {
                        c1bvuLJJLIIIJLLLLLLLZ = null;
                    }
                    if ((c1bvuLJJLIIIJLLLLLLLZ instanceof C1BXE) && (c1bxe = (C1BXE) c1bvuLJJLIIIJLLLLLLLZ) != null) {
                        c1bxe.unbind();
                    }
                }
            }
            this.d.LJ("MFTopTabComponent_destroy");
            C1BVV c1bvv2 = this.g;
            if (c1bvv2 != null) {
                ((LinkedHashMap) c1bvv2.LJ).clear();
                if (((Number) RightTabOverClickExp.LIZ.getValue()).intValue() == 1) {
                    ViewParent viewParent = c1bvv2.LIZIZ;
                    if ((viewParent instanceof C1BPZ) && (c1bpz = (C1BPZ) viewParent) != null) {
                        c1bpz.setDispatchDelegate(null);
                    }
                }
            }
            TransmitHandler transmitHandler = this.s;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
            }
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(ITopTabAbility.class, this);
            C1BXW c1bxw = this.w;
            if (c1bxw != null) {
                c1bxw.LJIIJ();
            }
            C2210801BXv c2210801BXv = this.x;
            if (c2210801BXv != null) {
                c2210801BXv.LIZJ();
            }
            C2307581FEb c2307581FEb = this.y;
            if (c2307581FEb != null) {
                c2307581FEb.LJI();
            }
            C1BVN c1bvn = this.l;
            if (c1bvn != null) {
                c1bvn.LJII = null;
                c1bvn.LJIIIIZZ = null;
            }
            C853420XTd c853420XTd = this.A;
            if (c853420XTd != null) {
                EventBusWrapper.unregister(c853420XTd);
                C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
                if (mPFTabChangeAbility != null) {
                    mPFTabChangeAbility.zM0(c853420XTd.LJIIL, "homepage_home");
                }
            }
            C2332108yC c2332108yC = this.B;
            if (c2332108yC != null) {
                JobKt__JobKt.cancelChildren$default(c2332108yC.LIZIZ.getCoroutineContext(), (CancellationException) null, 1, (Object) null);
            }
            if (HpTopTabChangeShadowColorExp.LIZ() && (topTabShadowColorManager = this.C) != null) {
                EventBusWrapper.unregister(topTabShadowColorManager);
                AbstractC21647719h2 abstractC21647719h2 = topTabShadowColorManager.LJI;
                if (abstractC21647719h2 != null) {
                    AObjectS182S0100000_46 observer = topTabShadowColorManager.LJIIJJI;
                    Intrinsics.checkNotNullParameter(observer, "observer");
                    abstractC21647719h2.l.removeObserver(observer);
                }
                AbstractC21647719h2 abstractC21647719h22 = topTabShadowColorManager.LJI;
                if (abstractC21647719h22 != null) {
                    AObjectS182S0100000_46 observer2 = topTabShadowColorManager.LJIIL;
                    Intrinsics.checkNotNullParameter(observer2, "observer");
                    abstractC21647719h22.f4537m.removeObserver(observer2);
                }
            }
            C981080bWp c981080bWp = C973350bKM.LIZ;
            if (c981080bWp != null) {
                Looper.myQueue().removeIdleHandler(c981080bWp.LJ);
                c981080bWp.LIZJ.set(true);
            }
            C973350bKM.LIZ = null;
            InterfaceC790530Usy interfaceC790530Usy = this.k;
            if (interfaceC790530Usy != null) {
                interfaceC790530Usy.onDestroy();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void showRedPointSync(String tabId, Integer num, String bizId, String componentId, Function1<? super Integer, Unit> function1, C853280XSp c853280XSp) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
    }

    @Override // X.InterfaceC972880bJb
    public final void iX0(String tabId, Integer num, String bizId, String componentId, final Function1<? super C972920bJf, Unit> callback, List<C1790480waJ> list) {
        String str;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("verifyRedPointV2:");
        sb.append(num);
        sb.append(", \ttabId:");
        sb.append(tabId);
        sb.append(" \tbizId:");
        sb.append(bizId);
        sb.append("\tcomponentId:");
        sb.append(componentId);
        c1buj.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb));
        C1BVN c1bvn = this.l;
        C1790880wax c1790880wax = new C1790880wax("TopTab.verifyRedPointV2");
        if (num != null && num.intValue() > 0) {
            str = "NumberDot";
        } else {
            str = "RedDot";
        }
        C1BVS c1bvs = new C1BVS(tabId, bizId, c1790880wax, str, componentId, list, null);
        c1bvs.LJII = new InterfaceC2210491BWq() { // from class: X.1BWD
            @Override // X.InterfaceC2210491BWq
            public final void LIZ(int i, C2210191BVm c2210191BVm, C972920bJf mrVerifyResult) {
                Intrinsics.checkNotNullParameter(mrVerifyResult, "mrVerifyResult");
                callback.invoke(mrVerifyResult);
            }
        };
        C1BVM.LIZJ("top_bar", c1bvn, c1bvs);
    }

    @Override // X.InterfaceC972880bJb
    public final void cr0(String tabId, Integer num, String bizId, String componentId, Function1<? super C972920bJf, Unit> callback, List<C1790480waJ> list) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("verifyRedPoint:");
        sb.append(num);
        sb.append(", \ttabId:");
        sb.append(tabId);
        sb.append(" \tbizId:");
        sb.append(bizId);
        sb.append("\tcomponentId:");
        sb.append(componentId);
        c1buj.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb));
        if (num != null && num.intValue() > 0) {
            str = "NumberDot";
        } else {
            str = "RedDot";
        }
        int iLLIIIZ = LLIIIZ(tabId, componentId, str, true);
        C1005530cAG c1005530cAG = TabConstant$ShowBadgeResult.Companion;
        Integer numValueOf = Integer.valueOf(iLLIIIZ);
        c1005530cAG.getClass();
        if (!C1005530cAG.LIZ(numValueOf)) {
            if (iLLIIIZ == 3) {
                C2210231BVq.LIZ(callback, 7, null, null, null, null, 28);
                return;
            } else {
                C2210231BVq.LIZ(callback, 999, null, null, null, null, 28);
                return;
            }
        }
        if (!TextUtils.isEmpty(bizId)) {
            str2 = bizId;
        } else {
            str2 = tabId;
        }
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{str2, "top_bar"});
        C1BXY homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility();
        if (homeTabPzAbility != null) {
            homeTabPzAbility.iI0(tabId, componentId, listListOf, str, list, new ALambdaS5S3300000_46(this, (MFTopTabComponent) tabId, (String) num, (Integer) bizId, str, (String) callback, (Function1<? super C972920bJf, Unit>) 0));
        } else {
            C2210231BVq.LIZIZ(callback, 0, null, "getHomeTabPzAbility null", 2);
        }
    }

    public final int LLILLL(String str, String str2, String str3, String str4, C853280XSp c853280XSp, C1791600wc7 c1791600wc7, C1758680vl1 c1758680vl1) {
        int iLJIILIIL;
        boolean z;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10 = str3;
        C1BVU c1bvuLLIILZL = LLIILZL(str);
        if (c1bvuLLIILZL != null) {
            C1BVN c1bvn = this.l;
            if (c1bvn != null) {
                iLJIILIIL = c1bvn.LJIILIIL(str, str10, "BadgeText", c1791600wc7, false);
            } else {
                iLJIILIIL = 0;
            }
            if (str2 != null && str2.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            String str11 = "";
            if (!z && !StringsKt__StringsKt.isBlank(str2) && iLJIILIIL == 0) {
                int iLJII = c1bvuLLIILZL.LJII(str2, c1758680vl1);
                C1BVN c1bvn2 = this.l;
                if (c1bvn2 != null) {
                    if (str == null) {
                        str8 = "";
                    } else {
                        str8 = str;
                    }
                    if (str10 == null) {
                        str10 = "";
                    }
                    if (str == null) {
                        str9 = "";
                    } else {
                        str9 = str;
                    }
                    Integer numValueOf = Integer.valueOf(getBadgeStyle(str9));
                    if (str != null) {
                        str11 = str;
                    }
                    c1bvn2.LIZ(str8, str10, numValueOf, str4, str2, "", c853280XSp, 0, false, getBadgeBackgroundStyle(str11));
                }
                return iLJII;
            }
            c1bvuLLIILZL.p4(0, c1758680vl1);
            C1BVN c1bvn3 = this.l;
            if (c1bvn3 != null) {
                if (str == null) {
                    str5 = "";
                } else {
                    str5 = str;
                }
                if (str10 == null) {
                    str6 = "";
                } else {
                    str6 = str10;
                }
                if (str == null) {
                    str7 = "";
                } else {
                    str7 = str;
                }
                Integer numValueOf2 = Integer.valueOf(getBadgeStyle(str7));
                if (str != null) {
                    str11 = str;
                }
                c1bvn3.LIZ(str5, str6, numValueOf2, str4, "", "", c853280XSp, iLJIILIIL, false, getBadgeBackgroundStyle(str11));
            }
            C1BUJ c1buj = C1BUJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DEGRADE_SHOW Text, tabId:");
            sb.append(str);
            sb.append(" bizId:");
            sb.append(str10);
            c1buj.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb));
            return 1;
        }
        return 2;
    }

    public final int LLILZLL(String str, String str2, String str3, String str4, C853280XSp c853280XSp, C1758680vl1 c1758680vl1, List<C1790480waJ> list) {
        String string;
        String str5;
        String str6;
        int i;
        BadgeTask badgeTaskLIZLLL;
        C1791600wc7 c1791600wc7LJIILL;
        C1BXW c1bxw;
        String str7;
        String str8;
        String str9;
        String str10;
        Map<String, Object> map;
        String str11 = str;
        String strHo0 = str4;
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showBadgeText, \ttabId:");
        sb.append(str11);
        sb.append(" \tbizId:");
        sb.append(str3);
        sb.append("\tcomponentId:");
        sb.append(strHo0);
        sb.append(" txt:");
        sb.append(str2);
        sb.append("\textarMobParams:");
        if (c853280XSp != null && (map = c853280XSp.LIZ) != null) {
            string = map.toString();
        } else {
            string = null;
        }
        sb.append(string);
        c1buj.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb));
        if (str11 == null) {
            str5 = "";
        } else {
            str5 = str11;
        }
        int iLLIIIZ = LLIIIZ(str5, strHo0, "BadgeText", false);
        if (iLLIIIZ != 2 && iLLIIIZ != 3) {
            if (!TextUtils.isEmpty(str3)) {
                str6 = str3;
            } else {
                str6 = str11;
            }
            if (str6 == null) {
                str6 = "";
            }
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{str6, "top_bar"});
            if (TextUtils.isEmpty(strHo0)) {
                C1BXY homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility();
                if (homeTabPzAbility == null || (strHo0 = homeTabPzAbility.Ho0(1, str6)) == null) {
                    strHo0 = "";
                }
                if (HomeGuideDefaultCidReport.LIZ()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("MFTopTabComponent-showBadgeText-");
                    sb2.append(str6);
                    Ensure.ensureNotReachHereWithLogType("PizzaException", new RuntimeException(StringBuilderCache.release(sb2)), "TabBadgeTextGuide#DefaultCid");
                }
                Lazy lazy = HomeRejectDefaultDotComponentAB.LIZ;
                if (str11 == null) {
                    str10 = "";
                } else {
                    str10 = str11;
                }
                if (HomeRejectDefaultDotComponentAB.LIZ(str10)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("reject empty id dot:");
                    sb3.append(str2);
                    sb3.append(", \ttabId:");
                    sb3.append(str11);
                    sb3.append(" \tbizId:");
                    sb3.append(str3);
                    sb3.append('\t');
                    c1buj.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb3));
                    InterfaceC2306861FBh interfaceC2306861FBh = HomepageGuideComponentMobHelper.LIZ;
                    HomepageGuideComponentMobHelper.LJIIIIZZ(1, str11, str3, str2);
                    return 2;
                }
            }
            if (this.w != null) {
                if (str11 == null) {
                    str9 = "";
                } else {
                    str9 = str11;
                }
                i = 2;
                badgeTaskLIZLLL = C1BXW.LIZLLL(str9, strHo0, str3, "BadgeText", listListOf, c853280XSp, list);
            } else {
                i = 2;
                badgeTaskLIZLLL = null;
            }
            C1BXW c1bxw2 = this.w;
            if (c1bxw2 != null) {
                if (str11 == null) {
                    str8 = "";
                } else {
                    str8 = str11;
                }
                c1791600wc7LJIILL = c1bxw2.LJIILL(str8, badgeTaskLIZLLL);
                if (c1791600wc7LJIILL != null && !c1791600wc7LJIILL.LJ()) {
                    return i;
                }
            } else {
                c1791600wc7LJIILL = null;
            }
            C1BXW c1bxw3 = this.w;
            if (c1bxw3 != null) {
                if (str11 == null) {
                    str7 = "";
                } else {
                    str7 = str11;
                }
                c1bxw3.LJIIIZ(4, str7, "");
            }
            c853280XSp.LJ = C1BVM.LIZ(this, str11, strHo0, "BadgeText", str2, null);
            int iLLILLL = LLILLL(str11, str2, str3, strHo0, c853280XSp, c1791600wc7LJIILL, c1758680vl1);
            if (iLLILLL != 2 && (c1bxw = this.w) != null) {
                if (str11 == null) {
                    str11 = "";
                }
                c1bxw.LJIILJJIL(str11, badgeTaskLIZLLL);
            }
            return iLLILLL;
        }
        return iLLIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void showBadgeText(String str, String str2, String str3, String componentId, Function1<? super Integer, Unit> function1, C853280XSp c853280XSp, C1758680vl1 c1758680vl1, List<C1790480waJ> list) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showBadgeText-");
        sb.append(str);
        sb.append('-');
        sb.append(str2);
        LLIIJI(StringBuilderCache.release(sb), new ALambdaS1S4500000_46(c853280XSp, (C853280XSp) str, (String) this, (MFTopTabComponent) str2, str3, componentId, (String) c1758680vl1, (C1758680vl1) list, (List<C1790480waJ>) function1, (Function1<? super Integer, Unit>) 3));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void showBadgeTextV1(String str, String str2, String str3, String componentId, Function1<? super Integer, Unit> function1, C853280XSp guideComponentParams, C1758680vl1 c1758680vl1, List<C1790480waJ> list) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(guideComponentParams, "guideComponentParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showBadgeTextV1-");
        sb.append(str);
        sb.append('-');
        sb.append(str2);
        LLIIJI(StringBuilderCache.release(sb), new ALambdaS1S4500000_46(str, (String) this, (MFTopTabComponent) str2, str3, componentId, (String) guideComponentParams, (C853280XSp) c1758680vl1, (C1758680vl1) list, (List<C1790480waJ>) function1, (Function1<? super Integer, Unit>) 4));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void showRedPoint(String tabId, Integer num, String bizId, String componentId, Function1<? super Integer, Unit> function1, C853280XSp c853280XSp, C1758680vl1 c1758680vl1, List<C1790480waJ> list) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showRedPoint-");
        sb.append(tabId);
        sb.append('-');
        sb.append(num);
        LLIIJI(StringBuilderCache.release(sb), new ALambdaS3S3600000_46(c853280XSp, (C853280XSp) tabId, (String) this, (MFTopTabComponent) num, (Integer) bizId, componentId, (String) c1758680vl1, (C1758680vl1) list, (List<C1790480waJ>) function1, (Function1<? super Integer, Unit>) 3));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void showRedPointV2(String str, Integer num, String str2, String componentId, Function1<? super Integer, Unit> function1, C853280XSp guideComponentParams, C1758680vl1 c1758680vl1, List<C1790480waJ> list) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(guideComponentParams, "guideComponentParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showRedPointV2-");
        sb.append(str);
        sb.append('-');
        sb.append(num);
        LLIIJI(StringBuilderCache.release(sb), new ALambdaS3S3600000_46(num, (Integer) str, str2, componentId, (String) guideComponentParams, (C853280XSp) this, (MFTopTabComponent) function1, (Function1<? super Integer, Unit>) list, (List<C1790480waJ>) c1758680vl1, (C1758680vl1) 5));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void changeAvatar(boolean z, String str, SimpleUser simpleUser, InterfaceC2308021FFt interfaceC2308021FFt, String str2, String componentId, C853280XSp c853280XSp, boolean z2) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeAvatar: ");
        sb.append(str);
        sb.append(", ");
        sb.append(z);
        ALog.i("MFTopTabComponent", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("changeAvatar-");
        sb2.append(z);
        sb2.append('-');
        sb2.append(str);
        LLIIJI(StringBuilderCache.release(sb2), new ALambdaS0S3420000_46(this, str, z, simpleUser, componentId, interfaceC2308021FFt, z2, str2, c853280XSp, 2));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void showBadgeTextV2(final String str, final String str2, final String str3, String componentId, Function1<? super Integer, Unit> function1, final C853280XSp guideComponentParams, final C1758680vl1 c1758680vl1, List<C1790480waJ> list) {
        String string;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(guideComponentParams, "guideComponentParams");
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showBadgeTextV2, \ttabId:");
        sb.append(str);
        sb.append(" \tbizId:");
        sb.append(str3);
        sb.append("\tcomponentId:");
        sb.append(componentId);
        sb.append(" txt:");
        sb.append(str2);
        sb.append("\textraMobParams:");
        Map<String, Object> map = guideComponentParams.LIZ;
        if (map != null) {
            string = map.toString();
        } else {
            string = null;
        }
        sb.append(string);
        c1buj.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb));
        C1BVM.LIZLLL("TopTab.showBadgeTextV2", "top_bar", "BadgeText", str, str3, componentId, this.l, this.w, function1, guideComponentParams, list, new Function1<C2210191BVm, Integer>() { // from class: com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent.showBadgeTextV2.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(C2210191BVm c2210191BVm) {
                boolean z;
                int iLJII;
                String str4;
                String str5;
                String str6;
                String str7;
                String str8;
                C2210191BVm badgeVerifyResult = c2210191BVm;
                Intrinsics.checkNotNullParameter(badgeVerifyResult, "badgeVerifyResult");
                guideComponentParams.LJ = C1BVM.LIZ(this, str, badgeVerifyResult.LIZ.LIZIZ, "BadgeText", str2, null);
                MFTopTabComponent mFTopTabComponent = this;
                String str9 = str;
                String str10 = str2;
                String str11 = str3;
                int i = badgeVerifyResult.LIZJ;
                String str12 = badgeVerifyResult.LIZ.LIZIZ;
                C853280XSp c853280XSp = guideComponentParams;
                C1758680vl1 c1758680vl12 = c1758680vl1;
                C1BVU c1bvuLLIILZL = mFTopTabComponent.LLIILZL(str9);
                if (c1bvuLLIILZL == null) {
                    iLJII = 2;
                } else {
                    if (str10 != null && str10.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    String str13 = "";
                    if (!z && !StringsKt__StringsKt.isBlank(str10) && i == 0) {
                        iLJII = c1bvuLLIILZL.LJII(str10, c1758680vl12);
                        C1BVN c1bvn = mFTopTabComponent.l;
                        if (c1bvn != null) {
                            if (str9 == null) {
                                str7 = "";
                            } else {
                                str7 = str9;
                            }
                            if (str11 == null) {
                                str11 = "";
                            }
                            if (str9 == null) {
                                str8 = "";
                            } else {
                                str8 = str9;
                            }
                            Integer numValueOf = Integer.valueOf(mFTopTabComponent.getBadgeStyle(str8));
                            if (str9 == null) {
                                str9 = "";
                            }
                            c1bvn.LIZ(str7, str11, numValueOf, str12, str10, "", c853280XSp, 0, false, mFTopTabComponent.getBadgeBackgroundStyle(str9));
                        }
                    } else {
                        c1bvuLLIILZL.p4(0, c1758680vl12);
                        C1BVN c1bvn2 = mFTopTabComponent.l;
                        if (c1bvn2 != null) {
                            if (str9 == null) {
                                str4 = "";
                            } else {
                                str4 = str9;
                            }
                            if (str11 == null) {
                                str5 = "";
                            } else {
                                str5 = str11;
                            }
                            if (str9 == null) {
                                str6 = "";
                            } else {
                                str6 = str9;
                            }
                            Integer numValueOf2 = Integer.valueOf(mFTopTabComponent.getBadgeStyle(str6));
                            if (str9 != null) {
                                str13 = str9;
                            }
                            c1bvn2.LIZ(str4, str5, numValueOf2, str12, "", "", c853280XSp, i, false, mFTopTabComponent.getBadgeBackgroundStyle(str13));
                        }
                        C1BUJ c1buj2 = C1BUJ.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("DEGRADE_SHOW Text, tabId:");
                        sb2.append(str9);
                        sb2.append(" bizId:");
                        sb2.append(str11);
                        c1buj2.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb2));
                        iLJII = 1;
                    }
                }
                return Integer.valueOf(iLJII);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void showRedPointV1(String tabId, Integer num, String bizId, String componentId, Function1<? super Integer, Unit> function1, C853280XSp guideComponentParams, C1758680vl1 c1758680vl1, List<C1790480waJ> list) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(guideComponentParams, "guideComponentParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showRedPointV1-");
        sb.append(tabId);
        sb.append('-');
        sb.append(num);
        LLIIJI(StringBuilderCache.release(sb), new ALambdaS3S3600000_46(num, (Integer) tabId, bizId, componentId, (String) guideComponentParams, (C853280XSp) this, (MFTopTabComponent) function1, (Function1<? super Integer, Unit>) list, (List<C1790480waJ>) c1758680vl1, (C1758680vl1) 4));
    }

    public final int LLILZ(String str, Integer num, String str2, String str3, C853280XSp c853280XSp, C1791600wc7 c1791600wc7, C1758680vl1 c1758680vl1, String str4) {
        int iLJIILIIL;
        Integer num2 = num;
        C1BVU c1bvuLLIILZL = LLIILZL(str);
        if (c1bvuLLIILZL != null) {
            C1BVN c1bvn = this.l;
            if (c1bvn != null) {
                iLJIILIIL = c1bvn.LJIILIIL(str, str2, str4, c1791600wc7, false);
            } else {
                iLJIILIIL = 0;
            }
            if (num2 != null) {
                if (num2.intValue() > 0 && iLJIILIIL != 0) {
                    c1bvuLLIILZL.p4(0, c1758680vl1);
                    C1BVN c1bvn2 = this.l;
                    if (c1bvn2 != null) {
                        c1bvn2.LIZ(str, str2, Integer.valueOf(getBadgeStyle(str)), str3, "", "", c853280XSp, iLJIILIIL, false, getBadgeBackgroundStyle(str));
                    }
                    C1BUJ c1buj = C1BUJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DEGRADE_SHOW Count, tabId:");
                    sb.append(str);
                    sb.append(" bizId:");
                    sb.append(str2);
                    c1buj.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb));
                    return 1;
                }
                if (num2.intValue() > 99 && isShowOnLast(str)) {
                    num2 = 99;
                }
            }
            c1bvuLLIILZL.p4(num2, c1758680vl1);
            C1BVN c1bvn3 = this.l;
            if (c1bvn3 == null) {
                return 0;
            }
            c1bvn3.LIZ(str, str2, Integer.valueOf(getBadgeStyle(str)), str3, "", String.valueOf(num2), c853280XSp, 0, false, getBadgeBackgroundStyle(str));
            return 0;
        }
        return 2;
    }
}
