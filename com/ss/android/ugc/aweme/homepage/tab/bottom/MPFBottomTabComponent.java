package com.ss.android.ugc.aweme.homepage.tab.bottom;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0M1D;
import X.C0M4G;
import X.C0O4K;
import X.C0X7J;
import X.C0XTZ;
import X.C0XU1;
import X.C1003310c6g;
import X.C1100704Cc;
import X.C11JD;
import X.C1272610j72;
import X.C1289400jY7;
import X.C1360100lO9;
import X.C1658040t8h;
import X.C1758680vl1;
import X.C1790480waJ;
import X.C1790880wax;
import X.C1791600wc7;
import X.C1BK0;
import X.C1BKP;
import X.C1BKW;
import X.C1BL7;
import X.C1BMZ;
import X.C1BN0;
import X.C1BN2;
import X.C1BN7;
import X.C1BNC;
import X.C1BNH;
import X.C1BNI;
import X.C1BNJ;
import X.C1BNM;
import X.C1BOD;
import X.C1BQE;
import X.C1BQF;
import X.C1BQH;
import X.C1BRZ;
import X.C1BUD;
import X.C1BUG;
import X.C1BUJ;
import X.C1BUP;
import X.C1BVE;
import X.C1BVI;
import X.C1BVK;
import X.C1BVM;
import X.C1BVO;
import X.C1BVS;
import X.C1BW2;
import X.C1BW4;
import X.C1BW5;
import X.C1BW7;
import X.C1BWW;
import X.C1BWZ;
import X.C1BXL;
import X.C1BXW;
import X.C1BXY;
import X.C1FJ0;
import X.C20222813xn;
import X.C21626919dg;
import X.C2207811BMi;
import X.C2207831BMk;
import X.C2207911BMs;
import X.C2208361BOl;
import X.C2208461BOv;
import X.C2208711BPu;
import X.C2209171BRo;
import X.C2209211BRs;
import X.C2209371BSi;
import X.C2209401BSl;
import X.C2210231BVq;
import X.C2210251BVs;
import X.C2210581BWz;
import X.C2210691BXk;
import X.C2210801BXv;
import X.C2248311CsU;
import X.C2248551Css;
import X.C2253991D3y;
import X.C2305501F6b;
import X.C2307581FEb;
import X.C2307681FEl;
import X.C2307701FEn;
import X.C2308821FIv;
import X.C2331708y8;
import X.C565630M0g;
import X.C782180UfV;
import X.C782190UfW;
import X.C782350Ufm;
import X.C788130Up6;
import X.C790430Uso;
import X.C793300UxR;
import X.C819780Vz3;
import X.C853280XSp;
import X.C853403Ez;
import X.C858800Xfn;
import X.C951803h3;
import X.C972920bJf;
import X.C985903mY;
import X.C999603ol;
import X.InterfaceC1016603rV;
import X.InterfaceC1339790krO;
import X.InterfaceC2207741BMb;
import X.InterfaceC2209461BSr;
import X.InterfaceC2209471BSs;
import X.InterfaceC2210271BVu;
import X.InterfaceC2210471BWo;
import X.InterfaceC2210491BWq;
import X.InterfaceC2210531BWu;
import X.InterfaceC2210541BWv;
import X.InterfaceC2210681BXj;
import X.InterfaceC2210711BXm;
import X.InterfaceC2210841BXz;
import X.InterfaceC2265571DfE;
import X.InterfaceC2306861FBh;
import X.InterfaceC2308021FFt;
import X.InterfaceC790530Usy;
import X.InterfaceC918303be;
import X.InterfaceC972880bJb;
import X.ViewOnTouchListenerC2209041BRb;
import Y.AObjectS157S0100000_19;
import Y.AObjectS182S0100000_46;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import android.widget.TabHost;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.collect.HashBiMap;
import com.google.gson.JsonElement;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.api.tab.IEnterTabPredict;
import com.ss.android.ugc.aweme.api.tab.ITabSwitcher;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.deprecated.services.TrackPushGdLabelManger;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.downgradeimpl.GrowthShoppingDowngradeImpl;
import com.ss.android.ugc.aweme.experiment.HpTabLoadingRefreshStyleExperiment;
import com.ss.android.ugc.aweme.experiment.HpVpBottomTabColorOpt;
import com.ss.android.ugc.aweme.familiar.notice.FTDSimpleUser;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.monitor.JankDataManager;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService;
import com.ss.android.ugc.aweme.homepage.antiburn.ab.AntiBurnMobExp;
import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import com.ss.android.ugc.aweme.homepage.experiment.FixBottomCurNodeWhenRecreate;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGuideDefaultCidReport;
import com.ss.android.ugc.aweme.homepage.experiment.HomeSkinConfigMigrateExp;
import com.ss.android.ugc.aweme.homepage.experiment.HomepageTabBarConfigSettings;
import com.ss.android.ugc.aweme.homepage.experiment.HpTabPerfOptConfig;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent;
import com.ss.android.ugc.aweme.homepage.skin.HomepageBottomSkinManager;
import com.ss.android.ugc.aweme.homepage.tab.ab.HotSwitchEditCacheOpt;
import com.ss.android.ugc.aweme.homepage.tab.ab.MPFKeyDownCallbackExp;
import com.ss.android.ugc.aweme.homepage.tab.ab.NotifyShowBubbleOnTabUncoverExp;
import com.ss.android.ugc.aweme.homepage.tab.ab.TabFragmentCleanAddCallBackExp;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent;
import com.ss.android.ugc.aweme.homepage.tab.bottom.TabComponentReqHolder;
import com.ss.android.ugc.aweme.homepage.tab.business.XRecommendHomeTab$onBottomTabClickListener$1;
import com.ss.android.ugc.aweme.homepage.tab.defaultimpl.HomePageDiffAbilityDefaultImpl;
import com.ss.android.ugc.aweme.homepage.tab.mob.HomepageGuideComponentMobHelper;
import com.ss.android.ugc.aweme.homepage.tab.monitor.stat.HomeStateSeriesExp;
import com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IBusinessEnterEventConsumer;
import com.ss.android.ugc.aweme.homepage.tab.pztask.BadgeTask;
import com.ss.android.ugc.aweme.homepage.tab.pztask.LottieTask;
import com.ss.android.ugc.aweme.homepage.tab.slomonitor.HomeTabLottieMobHelper;
import com.ss.android.ugc.aweme.homepage.tab.ui.HomeBottomTabContainerCreator;
import com.ss.android.ugc.aweme.homepage.tab.ui.bottom.MainBottomTabViewNew;
import com.ss.android.ugc.aweme.homepage.ui.view.MainTab;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMCoreService;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.main.experiment.BottomBackgroundColorSettings;
import com.ss.android.ugc.aweme.main.experiment.HomeRejectDefaultDotComponentAB;
import com.ss.android.ugc.aweme.main.experiment.SimulateColorChangeExperiment;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.message.model.SimpleUser;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import com.ss.android.ugc.aweme.service.HomepageDetailService;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.ViewBaseComponent;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS0S3420000_46;
import kotlin.jvm.internal.ALambdaS163S0400000_46;
import kotlin.jvm.internal.ALambdaS170S1200000_46;
import kotlin.jvm.internal.ALambdaS193S1200000_46;
import kotlin.jvm.internal.ALambdaS1S1100001_46;
import kotlin.jvm.internal.ALambdaS1S4500000_46;
import kotlin.jvm.internal.ALambdaS220S1100000_46;
import kotlin.jvm.internal.ALambdaS22S2300000_25;
import kotlin.jvm.internal.ALambdaS24S1210000_46;
import kotlin.jvm.internal.ALambdaS323S0300000_50;
import kotlin.jvm.internal.ALambdaS34S1110000_46;
import kotlin.jvm.internal.ALambdaS355S0300000_46;
import kotlin.jvm.internal.ALambdaS3S3600000_46;
import kotlin.jvm.internal.ALambdaS42S1101000_46;
import kotlin.jvm.internal.ALambdaS42S2200000_25;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.JobKt__JobKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes42.dex */
public final class MPFBottomTabComponent extends ViewBaseComponent<C782350Ufm> implements InterfaceC2207741BMb, IHomeBottomTabAbility, InterfaceC1016603rV, InterfaceC2210541BWv, InterfaceC2209461BSr, InterfaceC972880bJb, InterfaceC918303be, InterfaceC1339790krO {

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ Collection f10367X;
    public C2307581FEb A;
    public boolean B;
    public C2331708y8 C;
    public C0XTZ D;
    public C1BUG E;
    public boolean F;
    public TabComponentReqHolder G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f10368J;
    public boolean K;
    public final C2209171BRo L;
    public final MPFBottomTabComponent$tabChangeListener$1 M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f10369O;
    public final Lazy P;
    public String Q;
    public String R;
    public boolean S;
    public String T;
    public String U;
    public final String V;
    public final String W;
    public final C1BNI d;
    public final C2207911BMs e;
    public boolean f;
    public String g;
    public MainBottomTabViewNew h;
    public View i;
    public View j;
    public LinearLayout k;
    public C1BVE l;

    /* renamed from: m, reason: collision with root package name */
    public C1BQF f10370m;
    public C2210581BWz n;
    public C1BVO o;
    public InterfaceC790530Usy p;
    public C999603ol q;
    public Boolean r;
    public final Map<String, ViewOnTouchListenerC2209041BRb> s;

    /* renamed from: t, reason: collision with root package name */
    public final Set<C1BRZ> f10371t;
    public final Map<String, List<Pair<String, WeakReference<C1BK0>>>> u;
    public final Lazy v;
    public final Set<InterfaceC2210531BWu> w;
    public C1BQE x;
    public C1BXW y;
    public C2210801BXv z;

    static {
        ArrayList arrayList = new ArrayList(7);
        f10367X = arrayList;
        arrayList.add(new C0O4K(201, 0, State.ON_VIEW_CREATED, false, "onViewCreate"));
        arrayList.add(new C0O4K(202, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(203, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(204, 0, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(205, 0, State.ON_PAUSE, false, "onPause"));
        arrayList.add(new C0O4K(206, 0, State.ON_STOP, false, "onStop"));
        arrayList.add(new C0O4K(207, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return C1100704Cc.LIZ(super.getComponentMessages(), f10367X);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final SimpleUser getCurrentUser(String str) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final int getTabType() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFBottomTabComponent";
    }

    @Override // X.InterfaceC2210541BWv
    public final C1BWZ LJIIIZ() {
        return this.o;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final boolean Ql() {
        return this.F;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final String V40() {
        return this.Q;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final View getContainerView() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final View getContentView() {
        return this.i;
    }

    @Override // X.InterfaceC2209461BSr
    public final String zg() {
        return this.R;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC1005090c9Y
    public final C782350Ufm getViewModel() {
        return (C782350Ufm) getViewModel();
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final C1BKP ph1() {
        return C858800Xfn.LIZ("homepage_home");
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final int FM0() {
        View view = this.a;
        if (view != null) {
            return view.getWidth();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final void Hn() {
        LLIL("refreshBottomTabColor", new ALambdaS877S0100000_46(this, 774), true);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final String currentShowTab() {
        String str;
        C2207911BMs c2207911BMs = this.e.LIZLLL;
        if (c2207911BMs == null || (str = c2207911BMs.LIZ) == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final int currentTabPosition() {
        C2207911BMs c2207911BMs = this.e.LIZLLL;
        if (c2207911BMs != null) {
            return c2207911BMs.LJ;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final void e31() {
        LLIL("refreshTheme", new ALambdaS877S0100000_46(this, 775), true);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final int getTabCount() {
        return ((ArrayList) this.e.LIZJ).size();
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final Integer getVisibility() {
        MainBottomTabViewNew mainBottomTabViewNew = this.h;
        if (mainBottomTabViewNew != null) {
            return Integer.valueOf(mainBottomTabViewNew.getVisibility());
        }
        return null;
    }

    @Override // X.InterfaceC918303be
    public final boolean KK0() {
        if (!this.H) {
            return true;
        }
        C999603ol c999603ol = this.q;
        if (c999603ol != null) {
            return c999603ol.KK0();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.tetris.ViewBaseComponent
    public final void LLI() {
        if (this.c == -1) {
            LLILLJJLI("afterAttachHolder");
            BootHomeStyleService.LIZ.getClass();
            BootHomeStyleService.Companion.LIZ().LJIILIIL(new Runnable() { // from class: X.1BVk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MPFBottomTabComponent mPFBottomTabComponent = this.a;
                    if (mPFBottomTabComponent.K) {
                        C2207811BMi.LIZIZ.LJIIIIZZ("MPFBottomTabComponent", "init bottom tab call when onDestroyViewCalled");
                        return;
                    }
                    mPFBottomTabComponent.LLIIII(0);
                    this.a.LLILLL();
                    TabComponentReqHolder tabComponentReqHolder = this.a.G;
                    if (tabComponentReqHolder != null) {
                        tabComponentReqHolder.LIZLLL();
                    }
                }
            }, "bottom_tab");
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.ViewBaseComponent
    public final int LLII() {
        BootHomeStyleService.LIZ.getClass();
        if (BootHomeStyleService.Companion.LIZ().LIZLLL("bottom_tab")) {
            return -1;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final void Q8() {
        LLIL("setMaskBackground", new ALambdaS42S1101000_46("C2PinchComponent_setBottomMaskBackground", this, R.color.__res_0x7f0603d9, 1), true);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final String fH0() {
        String str;
        HashBiMap<String, String> hashBiMap = C2208711BPu.LIZ;
        C2207911BMs c2207911BMs = this.e.LIZLLL;
        if (c2207911BMs != null) {
            str = c2207911BMs.LIZ;
        } else {
            str = null;
        }
        return C2208711BPu.LIZJ(str);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final float getAlpha() {
        if (!this.H) {
            return 1.0f;
        }
        MainBottomTabViewNew mainBottomTabViewNew = this.h;
        if (mainBottomTabViewNew != null) {
            return mainBottomTabViewNew.getAlpha();
        }
        return 0.0f;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1BWz] */
    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final InterfaceC2265571DfE getBubbleManager() {
        if (this.n == null) {
            this.n = new InterfaceC2265571DfE() { // from class: X.1BWz
                @Override // X.InterfaceC2265571DfE
                public final void LIZ() {
                }

                @Override // X.InterfaceC2265571DfE
                public final boolean LIZIZ() {
                    return false;
                }
            };
        }
        C2210581BWz c2210581BWz = this.n;
        Intrinsics.checkNotNull(c2210581BWz);
        return c2210581BWz;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final Fragment getCurrentFragment() {
        C1BQH c1bqhLIZ = C0M1D.LIZ(getActivity());
        if (c1bqhLIZ != null) {
            HashBiMap<String, String> hashBiMap = C2208711BPu.LIZ;
            return c1bqhLIZ.cQ0(C2208711BPu.LIZJ(currentShowTab()));
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final boolean jg0() {
        C1BN7 c1bn7;
        C2207911BMs c2207911BMs = this.e.LIZLLL;
        if (c2207911BMs != null && (c1bn7 = c2207911BMs.LJI) != null) {
            return c1bn7.isDarkMode();
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final void Bs() {
        final String str = "homepage_home";
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRightIcon-");
        sb.append("homepage_home");
        String strRelease = StringBuilderCache.release(sb);
        final int i = R.drawable.__res_0x7f08247f;
        final int i2 = R.drawable.__res_0x7f082480;
        LLIL(strRelease, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent$setRightIcon$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                C1BWW c1bww;
                C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("showRightIcon: ");
                sb2.append(str);
                c2207811BMi.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb2));
                ViewParent viewParentLLILIL = this.LLILIL(str);
                if ((viewParentLLILIL instanceof C1BWW) && (c1bww = (C1BWW) viewParentLLILIL) != null) {
                    c1bww.LJJIJ(i, i2);
                }
                return Unit.INSTANCE;
            }
        }, true);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final String rQ() {
        String strCurrentShowTab;
        if (Intrinsics.areEqual(currentShowTab(), "homepage_home")) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                strCurrentShowTab = topTabAbility.currentShowTab(true);
            }
            return "";
        }
        strCurrentShowTab = currentShowTab();
        if (strCurrentShowTab == null) {
            return "";
        }
        return strCurrentShowTab;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final void xB() {
        C2209401BSl c2209401BSl;
        C2207811BMi.LIZIZ.LIZLLL("MPFBottomTabComponent", "tryRestoreTabState");
        Bundle bundleKc = C0M1D.LIZ(getActivity()).Yk1().kc();
        if (bundleKc != null) {
            String string = bundleKc.getString(this.W);
            this.U = bundleKc.getString(this.V);
            this.T = string;
            if (string != null && StringExtKt.isNotNullOrEmpty(string)) {
                C2209371BSi c2209371BSi = C2209211BRs.LIZ(getActivity()).f;
                c2209371BSi.getClass();
                C2209401BSl c2209401BSlLIZIZ = c2209371BSi.LIZIZ.LIZIZ(string);
                if (c2209401BSlLIZIZ != null && (c2209401BSl = c2209401BSlLIZIZ.LIZLLL) != null) {
                    c2209401BSl.LJFF = c2209401BSlLIZIZ;
                }
            }
            this.S = true;
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.1BRo] */
    /* JADX WARN: Type inference failed for: r0v12, types: [com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent$tabChangeListener$1] */
    public MPFBottomTabComponent() {
        C1BNI c1bni = new C1BNI();
        this.d = c1bni;
        this.e = c1bni.LIZ;
        this.g = "HOME";
        this.s = new LinkedHashMap();
        this.f10371t = new LinkedHashSet();
        this.u = new LinkedHashMap();
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(350));
        this.w = new LinkedHashSet();
        this.L = new ITabSwitcher() { // from class: X.1BRo
            @Override // com.ss.android.ugc.aweme.api.tab.ITabSwitcher
            public final boolean switchToTab(int i, TabRouteConfig tabRouteConfig) {
                return C1BL7.LIZ(this, i, tabRouteConfig);
            }

            @Override // com.ss.android.ugc.aweme.api.tab.ITabSwitcher
            public final boolean switchToTab(String str, TabRouteConfig tabRouteConfig) {
                return C1BL7.LIZIZ(this, str, tabRouteConfig);
            }

            @Override // com.ss.android.ugc.aweme.api.tab.ITabSwitcher
            public final boolean switchToTab(String tabId, Bundle args) {
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(args, "args");
                C2209211BRs.LIZ(this.a.getActivity()).e.LIZ(args, tabId);
                return true;
            }

            @Override // com.ss.android.ugc.aweme.api.tab.ITabSwitcher
            public final boolean switchToTab(int i, Bundle args) {
                Intrinsics.checkNotNullParameter(args, "args");
                switchToTab(((C2207911BMs) ((ArrayList) this.a.e.LIZJ).get(i)).LIZ, args);
                return true;
            }
        };
        this.M = new InterfaceC2209471BSs() { // from class: com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent$tabChangeListener$1
            public final void LIZ(final String toFragmentTag, final String str, final boolean z, final boolean z2) {
                Intrinsics.checkNotNullParameter(toFragmentTag, "toFragmentTag");
                C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onTabChanged, to=");
                sb.append(toFragmentTag);
                sb.append(", last=");
                sb.append(str);
                c2207811BMi.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb));
                MPFBottomTabComponent mPFBottomTabComponent = this.a;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onTabChanged-");
                sb2.append(toFragmentTag);
                sb2.append('-');
                sb2.append(str);
                String strRelease = StringBuilderCache.release(sb2);
                final MPFBottomTabComponent mPFBottomTabComponent2 = this.a;
                mPFBottomTabComponent.LLIL(strRelease, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent$tabChangeListener$1$onTabChanged$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    /* JADX WARN: Removed duplicated region for block: B:128:0x02b5  */
                    /* JADX WARN: Removed duplicated region for block: B:151:0x02f7  */
                    /* JADX WARN: Removed duplicated region for block: B:158:0x030d  */
                    /* JADX WARN: Removed duplicated region for block: B:159:0x0311  */
                    /* JADX WARN: Removed duplicated region for block: B:183:0x0363  */
                    /* JADX WARN: Removed duplicated region for block: B:190:0x0377  */
                    /* JADX WARN: Removed duplicated region for block: B:8:0x0044  */
                    @Override // kotlin.jvm.functions.Function0
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                        /*
                            Method dump skipped, instructions count: 926
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent$tabChangeListener$1$onTabChanged$1.invoke():java.lang.Object");
                    }
                }, false);
                MPFBottomTabComponent mPFBottomTabComponent3 = this.a;
                C2207911BMs c2207911BMs = mPFBottomTabComponent3.e;
                if (c2207911BMs.LIZLLL == null && !mPFBottomTabComponent3.H) {
                    c2207911BMs.LIZLLL = C2207911BMs.LIZJ(c2207911BMs, C2208711BPu.LIZIZ(toFragmentTag), false);
                }
            }

            @Override // X.InterfaceC2209471BSs
            public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
                LIZ(str, str2, z, z2);
            }
        };
        this.N = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 769));
        this.f10369O = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 776));
        this.P = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, CameraPositionConfigMaxFrameSize.DEFAULT));
        this.R = "";
        this.S = true;
        this.V = "last_fragment";
        this.W = "cur_fragment";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLILLL() {
        ((C782350Ufm) getViewModel()).a.observe(getActivity(), new C853403Ez(new ALambdaS930S0100000_46(this, 480)));
        if (HomeSkinConfigMigrateExp.LIZ()) {
            if (HomepageBottomSkinManager.LIZ.LJIIIIZZ(false)) {
                C0M1D.LIZ(getActivity()).x7((C1BVI) this.N.getValue());
                C565630M0g c565630M0g = AbstractC21647719h2.w;
                FragmentActivity activity = getActivity();
                c565630M0g.getClass();
                C565630M0g.LIZ(activity).Cl1(getActivity(), (Observer) this.f10369O.getValue());
            }
            HomepageBottomSkinManager.LJ = (C1BW7) this.P.getValue();
            return;
        }
        if (HomepageTabBarConfigSettings.LJ() || HomepageTabBarConfigSettings.LJFF()) {
            C0M1D.LIZ(getActivity()).x7(new InterfaceC2209471BSs() { // from class: X.1BVH
                public final void LIZ(String str, String str2, boolean z, boolean z2) {
                    boolean zIsDarkMode;
                    if (Intrinsics.areEqual(str, "HOME") && !((Boolean) this.a.v.getValue()).booleanValue()) {
                        C1BN7 c1bn7LIZ = this.a.d.LIZ(str);
                        boolean zLJ = false;
                        if (c1bn7LIZ != null) {
                            zIsDarkMode = c1bn7LIZ.isDarkMode();
                        } else {
                            zIsDarkMode = false;
                        }
                        C1BN7 c1bn7LIZ2 = this.a.d.LIZ(str);
                        if (c1bn7LIZ2 != null) {
                            zLJ = c1bn7LIZ2.LJ();
                        }
                        if (zIsDarkMode && zLJ) {
                            C2207811BMi.LIZIZ.LIZLLL("MPFBottomTabComponent", "no need to invalidate, because it will be transparent later");
                            return;
                        }
                    }
                    MPFBottomTabComponent mPFBottomTabComponent = this.a;
                    Collection collection = MPFBottomTabComponent.f10367X;
                    mPFBottomTabComponent.LLILZ(null);
                }

                @Override // X.InterfaceC2209471BSs
                public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
                    LIZ(str, str2, z, z2);
                }
            });
        }
        if (!HomepageTabBarConfigSettings.LJFF()) {
            return;
        }
        C565630M0g c565630M0g2 = AbstractC21647719h2.w;
        FragmentActivity activity2 = getActivity();
        c565630M0g2.getClass();
        C565630M0g.LIZ(activity2).Cl1(getActivity(), new AObjectS182S0100000_46(this, 142));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final String getComponentId(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return "";
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final void GY(float f) {
        LLIL("setMaskAlpha", new ALambdaS1S1100001_46(this, f, "C2PinchComponent_updateBottomMaskAlpha", 1), true);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final void UC0(int i) {
        LLIL("setMaskVisibility", new ALambdaS42S1101000_46("C2PinchComponent_updateBottomMaskVisibility", i, this, 2), true);
    }

    @Override // X.InterfaceC2207741BMb
    public final void Wf1(C1BRZ clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Set<C1BRZ> set = this.f10371t;
        if (set != null) {
            set.add(clickListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final List<Pair<String, WeakReference<C1BK0>>> cM0(String observableTabId) {
        Intrinsics.checkNotNullParameter(observableTabId, "observableTabId");
        return (List) ((LinkedHashMap) this.u).get(observableTabId);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final String getTabId(int i) {
        C2207911BMs c2207911BMsLIZIZ = this.e.LIZIZ(i);
        if (c2207911BMsLIZIZ != null) {
            return c2207911BMsLIZIZ.LIZ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final View getTabView(String str) {
        if (str == null) {
            str = "";
        }
        return LLILIL(str);
    }

    @Override // X.InterfaceC1016603rV
    public final void lK0(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        InterfaceC790530Usy interfaceC790530Usy = this.p;
        if (interfaceC790530Usy != null) {
            interfaceC790530Usy.LIZ(30, tabId);
        }
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final View md1(String str) {
        View tabView = getTabView(str);
        if (tabView != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tabView, R.id.content_layout);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void removeAllBadgeStateListener(final String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        ThreadUtils.LIZIZ(new Runnable() { // from class: com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent.removeAllBadgeStateListener.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MPFBottomTabComponent mPFBottomTabComponent = MPFBottomTabComponent.this;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("removeAllBadgeStateListener-");
                sb.append(tabId);
                mPFBottomTabComponent.LLIL(StringBuilderCache.release(sb), new ALambdaS220S1100000_46(MPFBottomTabComponent.this, tabId, 1), false);
            }
        });
    }

    @Override // X.InterfaceC1339790krO
    public final void H00(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C2331708y8 c2331708y8 = this.C;
        if (c2331708y8 == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(c2331708y8.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new BottomTabAntiBurnCheck$checkPublishViewColorFilter$1(c2331708y8, view, null), 2, null);
    }

    @Override // X.InterfaceC918303be
    public final void KY(C951803h3 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        LLIL("updateBottomTabCoverView", new ALambdaS526S0200000_1(this, config, 37), false);
    }

    public final MainTab LLILIL(String str) {
        View tabView;
        C1BVE c1bve = this.l;
        if (c1bve != null) {
            tabView = c1bve.getTabView(str);
        } else {
            tabView = null;
        }
        if (!(tabView instanceof MainTab)) {
            return null;
        }
        return (MainTab) tabView;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final void QO0(Animation animation) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showOrHideRightIcon-");
        sb.append("homepage_home");
        LLIL(StringBuilderCache.release(sb), new ALambdaS170S1200000_46("homepage_home", this, animation, 11), true);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final Integer getBadgeBackgroundStyle(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (getBadgeStyle(tabId) != 0) {
            return 0;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final int getBadgeCount(String tabId) {
        C1BW4 c1bw4;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        ViewParent viewParentLLILIL = LLILIL(tabId);
        if ((viewParentLLILIL instanceof C1BW4) && (c1bw4 = (C1BW4) viewParentLLILIL) != null) {
            return c1bw4.getBadgeCount();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final C853280XSp getBadgeGuideComponentParams(String tabId) {
        BadgeTask badgeTaskLJI;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C1BXW c1bxw = this.y;
        if (c1bxw != null && (badgeTaskLJI = c1bxw.LJI(tabId, "")) != null) {
            return badgeTaskLJI.LJFF;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final int getBadgeStyle(String tabId) {
        C1BW4 c1bw4;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        ViewParent viewParentLLILIL = LLILIL(tabId);
        if ((viewParentLLILIL instanceof C1BW4) && (c1bw4 = (C1BW4) viewParentLLILIL) != null) {
            return c1bw4.getBadgeStyle();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final String getBadgeText(String tabId) {
        C1BW4 c1bw4;
        String badgeText;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        ViewParent viewParentLLILIL = LLILIL(tabId);
        if (!(viewParentLLILIL instanceof C1BW4) || (c1bw4 = (C1BW4) viewParentLLILIL) == null || (badgeText = c1bw4.getBadgeText()) == null) {
            return "";
        }
        return badgeText;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final C2307701FEn getCurShowingLottieInfo(String tabId) {
        C1BW5 c1bw5;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        ViewParent viewParentLLILIL = LLILIL(tabId);
        if (!(viewParentLLILIL instanceof C1BW5) || (c1bw5 = (C1BW5) viewParentLLILIL) == null) {
            return null;
        }
        return c1bw5.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final <T extends IAbility> T getTabAbility(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        return (T) C788130Up6.LJFF(clazz, activity);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final JsonElement getTabDataExtra(String tabId) {
        C1BOD c1bodLJIILIIL;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        C1BNJ c1bnjLJIIL = C2208461BOv.LIZIZ().LJIIL(tabId);
        if (c1bnjLJIIL != null && (c1bodLJIILIIL = c1bnjLJIIL.LJIILIIL()) != null) {
            return c1bodLJIILIIL.LIZIZ();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final boolean isAnimShowing(String str) {
        C1BW5 c1bw5;
        ViewParent viewParentLLILIL = LLILIL(str);
        if ((viewParentLLILIL instanceof C1BW5) && (c1bw5 = (C1BW5) viewParentLLILIL) != null) {
            return c1bw5.LJIILIIL();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final boolean isAvatarAnimShowing(String str) {
        InterfaceC2210271BVu interfaceC2210271BVu;
        ViewParent viewParentLLILIL = LLILIL(str);
        if ((viewParentLLILIL instanceof InterfaceC2210271BVu) && (interfaceC2210271BVu = (InterfaceC2210271BVu) viewParentLLILIL) != null) {
            return interfaceC2210271BVu.LJFF();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final boolean isAvatarShowing(String str) {
        InterfaceC2210271BVu interfaceC2210271BVu;
        ViewParent viewParentLLILIL = LLILIL(str);
        if ((viewParentLLILIL instanceof InterfaceC2210271BVu) && (interfaceC2210271BVu = (InterfaceC2210271BVu) viewParentLLILIL) != null) {
            return interfaceC2210271BVu.LJIIJJI();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final boolean isCurrentTabLottieTipsShow(String str) {
        C1BW4 c1bw4;
        ViewParent viewParentLLILIL = LLILIL(str);
        if ((viewParentLLILIL instanceof C1BW4) && (c1bw4 = (C1BW4) viewParentLLILIL) != null) {
            return c1bw4.LJIJI();
        }
        return false;
    }

    @Subscribe
    public final void onNavigateToTab(C1272610j72 ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        String tab = ev.LIZ;
        Intrinsics.checkNotNullExpressionValue(tab, "tab");
        String routeCid = ev.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(routeCid, "routeCid");
        String str = "navigate_to_tab";
        ga0(tab, new TabRouteConfig(str, str, routeCid, 0));
    }

    @Subscribe
    public final void onRefreshEndEvent(C20222813xn event) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!TextUtils.isEmpty(event.LIZ)) {
            str = event.LIZ;
        } else {
            str = "HOME";
        }
        p40(str, false);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final Boolean rC0(FragmentActivity activity) {
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(activity, "activity");
        C782180UfV c782180UfVLIZ = C782190UfW.LIZ(activity);
        if (c782180UfVLIZ != null && (mutableLiveData = c782180UfVLIZ.c) != null) {
            return mutableLiveData.getValue();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final Fragment te1(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C1BQH c1bqhLIZ = C0M1D.LIZ(getActivity());
        if (c1bqhLIZ != null) {
            return c1bqhLIZ.cQ0(C2208711BPu.LIZJ(tabId));
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final boolean ux(String tabId) {
        C1BN7 c1bn7;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C2207911BMs c2207911BMs = this.e;
        c2207911BMs.getClass();
        C2207911BMs c2207911BMsLIZJ = C2207911BMs.LIZJ(c2207911BMs, tabId, false);
        if (c2207911BMsLIZJ != null && (c1bn7 = c2207911BMsLIZJ.LJI) != null) {
            return c1bn7.isDarkMode();
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final void xZ0(Animation animation) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showOrHideRightIcon-");
        sb.append("homepage_home");
        LLIL(StringBuilderCache.release(sb), new ALambdaS170S1200000_46("homepage_home", this, animation, 8), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLILII(String str) {
        Boolean boolValueOf;
        this.g = str;
        C1BN7 c1bn7LIZ = this.d.LIZ(str);
        MutableLiveData<Boolean> mutableLiveData = ((C782350Ufm) getViewModel()).a;
        if (c1bn7LIZ != null) {
            boolValueOf = Boolean.valueOf(c1bn7LIZ.isDarkMode());
        } else {
            boolValueOf = Boolean.FALSE;
        }
        mutableLiveData.setValue(boolValueOf);
    }

    public final void LLILLJJLI(String str) {
        if (!this.f10368J) {
            LLIIIL(null, null);
            this.f10368J = true;
            C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initBindTabNode, from:");
            sb.append(str);
            c2207811BMi.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb));
        }
    }

    public final void LLILZ(Boolean bool) {
        C1BN7 c1bn7;
        boolean zIsDarkMode;
        if (SplashAdServices.getSplashAdService().LIZIZ()) {
            C2207811BMi.LIZIZ.LJIIIIZZ("MPFBottomTabComponent", "invalidateHolidayBgConfig: splash showing");
            return;
        }
        C2207811BMi.LIZIZ.LIZLLL("MPFBottomTabComponent", "invalidateHolidayBgConfig");
        C2207911BMs c2207911BMs = this.e.LIZLLL;
        if (c2207911BMs != null) {
            c1bn7 = c2207911BMs.LJI;
        } else {
            c1bn7 = null;
        }
        MainBottomTabViewNew mainBottomTabViewNew = this.h;
        if (mainBottomTabViewNew != null) {
            if (bool != null) {
                zIsDarkMode = bool.booleanValue();
            } else if (c1bn7 != null) {
                zIsDarkMode = c1bn7.isDarkMode();
            } else {
                zIsDarkMode = true;
            }
            mainBottomTabViewNew.LJFF(zIsDarkMode);
        }
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final void gB(Animation animation) {
        C2210251BVs c2210251BVs;
        Intrinsics.checkNotNullParameter(animation, "animation");
        String strLIZIZ = C2208711BPu.LIZIZ("homepage_home");
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playAnimation: ");
        sb.append(strLIZIZ);
        c2207811BMi.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb));
        MainTab mainTabLLILIL = LLILIL(strLIZIZ);
        if ((mainTabLLILIL instanceof C2210251BVs) && (c2210251BVs = (C2210251BVs) mainTabLLILIL) != null) {
            c2210251BVs.h.LJIIZILJ(animation);
        }
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final boolean gI0(boolean z) {
        Float fValueOf;
        if (!this.H) {
            return true;
        }
        if (Intrinsics.areEqual(Boolean.valueOf(z), this.r)) {
            MainBottomTabViewNew mainBottomTabViewNew = this.h;
            if (mainBottomTabViewNew != null) {
                fValueOf = Float.valueOf(mainBottomTabViewNew.getAlpha());
            } else {
                fValueOf = null;
            }
            if (Intrinsics.areEqual(fValueOf, 1.0f)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final int getTabPosition(String tabId) {
        C2207911BMs next;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Iterator<C2207911BMs> it = this.e.LIZJ.iterator();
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
            return c2207911BMs.LJ;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final String getTitle(String str) {
        TextView tabTitle;
        CharSequence text;
        String string;
        C1BUP c1bup;
        C1BNM c1bnm;
        String str2;
        if (!this.H) {
            C2207911BMs c2207911BMsLIZLLL = C2207911BMs.LIZLLL(this.e, str);
            C1BN7 c1bn7 = null;
            if (c2207911BMsLIZLLL != null) {
                c1bn7 = c2207911BMsLIZLLL.LJI;
            }
            if (!(c1bn7 instanceof C1BUP) || (c1bup = (C1BUP) c1bn7) == null || (c1bnm = c1bup.a) == null || (str2 = c1bnm.LJFF) == null) {
                return "";
            }
            return str2;
        }
        MainTab mainTabLLILIL = LLILIL(str);
        if (mainTabLLILIL == null || (tabTitle = mainTabLLILIL.getTabTitle()) == null || (text = tabTitle.getText()) == null || (string = text.toString()) == null) {
            return "";
        }
        return string;
    }

    @Override // X.InterfaceC1339790krO
    public final void zv0(WeakReference<ViewGroup> viewRef) {
        C2331708y8 c2331708y8;
        Intrinsics.checkNotNullParameter(viewRef, "viewRef");
        if (!((Boolean) AntiBurnMobExp.LIZ.getValue()).booleanValue() || (c2331708y8 = this.C) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(c2331708y8.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new BottomTabAntiBurnCheck$checkPublishViewAlpha$1(viewRef, null), 2, null);
    }

    public final void LLILZLL(String str) {
        String strLIZIZ = C2208711BPu.LIZIZ(str);
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshTabEnd: tabName ");
        sb.append(str);
        sb.append(", tabId ");
        sb.append(strLIZIZ);
        c2207811BMi.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb));
        MainTab mainTabLLILIL = LLILIL(strLIZIZ);
        if (mainTabLLILIL != null && mainTabLLILIL.a) {
            mainTabLLILIL.a = false;
            mainTabLLILIL.LJJIII();
        }
        Iterator<InterfaceC2210531BWu> it = this.w.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
        if (TextUtils.equals(str, "HOME")) {
            ThreadUtils.LIZJ(0L, new Runnable() { // from class: X.0UxS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C782180UfV c782180UfVLIZ = C782190UfW.LIZ(this.a.getActivity());
                    if (c782180UfVLIZ != null) {
                        c782180UfVLIZ.c.setValue(Boolean.FALSE);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final boolean Y10(boolean z) {
        C1BUG c1bug;
        String str;
        boolean z2 = false;
        if (!this.H) {
            return false;
        }
        if (z && Intrinsics.areEqual("HOME", "HOME") && (c1bug = this.E) != null && (str = c1bug.LIZ) != null && Intrinsics.areEqual("HOME", str)) {
            C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isTabRefreshing: tabName ");
            sb.append("HOME");
            sb.append(", return true because tabLoadingTimeManager?.isLoading() is true");
            c2207811BMi.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb));
            return true;
        }
        MainTab mainTabLLILIL = LLILIL(C2208711BPu.LIZIZ("HOME"));
        if (mainTabLLILIL != null) {
            z2 = mainTabLLILIL.a;
        }
        C2207811BMi c2207811BMi2 = C2207811BMi.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isTabRefreshing: tabName ");
        sb2.append("HOME");
        sb2.append(", result ");
        sb2.append(z2);
        c2207811BMi2.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb2));
        return z2;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final Class<?> bj0(String str) {
        Object next;
        C2207911BMs rootNode = this.e;
        FragmentActivity context = getActivity();
        Intrinsics.checkNotNullParameter(rootNode, "rootNode");
        Intrinsics.checkNotNullParameter(context, "context");
        Iterator it = ((ArrayList) rootNode.LIZJ).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C2207911BMs) next).LIZ, str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C2207911BMs c2207911BMsLIZ = (C2207911BMs) next;
        if (c2207911BMsLIZ == null) {
            C2208461BOv c2208461BOv = C2208461BOv.LIZ;
            C1BNJ c1bnjLJIIL = C2208461BOv.LIZIZ().LJIIL(str);
            if (c1bnjLJIIL == null || (c2207911BMsLIZ = C1BNH.LIZ(rootNode, context, c1bnjLJIIL)) == null) {
                return null;
            }
        }
        C1BN7 c1bn7 = c2207911BMsLIZ.LJI;
        if (c1bn7 == null) {
            return null;
        }
        return c1bn7.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final int getBadgeCountForAppIcon(String tabId) {
        Object obj;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C853280XSp badgeGuideComponentParams = getBadgeGuideComponentParams(tabId);
        C2248311CsU c2248311CsU = null;
        if (badgeGuideComponentParams != null) {
            obj = badgeGuideComponentParams.LIZJ;
        } else {
            obj = null;
        }
        if (obj instanceof C2248311CsU) {
            c2248311CsU = (C2248311CsU) obj;
        }
        if (c2248311CsU != null) {
            int i = c2248311CsU.LIZJ;
            C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getBadgeCountForAppIcon by ShowTabCountState: ");
            sb.append(i);
            c2207811BMi.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb));
            return i;
        }
        int badgeCount = getBadgeCount(tabId);
        C2207811BMi c2207811BMi2 = C2207811BMi.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getBadgeCountForAppIcon by getBadgeCount method: ");
        sb2.append(badgeCount);
        c2207811BMi2.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb2));
        return badgeCount;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC977603lD
    public final void init(Object fragmentOrActivity) {
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
        super.init(fragmentOrActivity);
        getActivity();
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC2207741BMb.class, this, activity);
        FragmentActivity activity2 = getActivity();
        c788130Up6.getClass();
        C788130Up6.LIZ(IHomeBottomTabAbility.class, this, activity2);
        FragmentActivity activity3 = getActivity();
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC1016603rV.class, this, activity3);
        FragmentActivity activity4 = getActivity();
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC918303be.class, this, activity4);
        BootHomeStyleService.LIZ.getClass();
        if (BootHomeStyleService.Companion.LIZ().LIZLLL("bottom_tab")) {
            this.G = new TabComponentReqHolder("bottom_tab");
        } else {
            LLILLL();
        }
        C0M1D.LIZ(getActivity()).x7(this.M);
        C2209211BRs.LIZ(getActivity()).g.LJ("page_feed", this);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final void hg0(String tabId) {
        C1BN7 c1bn7;
        C1BUP c1bup;
        Class<?> clsLJIIJ;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cleanTabFragment tabId: ");
        sb.append(tabId);
        c2207811BMi.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb));
        C1BQH c1bqhLIZ = C0M1D.LIZ(getActivity());
        C2207911BMs c2207911BMsLIZLLL = C2207911BMs.LIZLLL(this.e, tabId);
        String str = null;
        if (c2207911BMsLIZLLL != null) {
            c1bn7 = c2207911BMsLIZLLL.LJI;
        } else {
            c1bn7 = null;
        }
        if ((c1bn7 instanceof C1BUP) && (c1bup = (C1BUP) c1bn7) != null && (clsLJIIJ = c1bup.LJIIJ()) != null) {
            C2207911BMs c2207911BMs = this.e.LIZLLL;
            if (c2207911BMs != null) {
                str = c2207911BMs.LIZ;
            }
            if (Intrinsics.areEqual(str, tabId)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cleanTabFragment tabId: ");
                sb2.append(tabId);
                sb2.append(", currentTabId: ");
                sb2.append(str);
                c2207811BMi.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb2));
                return;
            }
            if (((Number) TabFragmentCleanAddCallBackExp.LIZ.getValue()).intValue() > 0) {
                c1bup.getClass();
                c1bqhLIZ.Yk1().bY(clsLJIIJ);
                c1bup.LJJJJIZL();
                return;
            }
            c1bqhLIZ.Yk1().bY(clsLJIIJ);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("cleanTabFragment tabId: ");
        sb3.append(tabId);
        sb3.append(", clazz is null");
        c2207811BMi.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb3));
    }

    @Subscribe
    public final void onBottomTabTransParentEvent(C1658040t8h event) {
        Boolean boolValueOf;
        Integer numLIZ;
        C1BN7 c1bn7;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z = event.LIZ;
        C2207911BMs c2207911BMs = this.e.LIZLLL;
        if (c2207911BMs != null && (c1bn7 = c2207911BMs.LJI) != null) {
            boolValueOf = Boolean.valueOf(c1bn7.LJ());
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && jg0()) {
            if (z) {
                C2207811BMi.LIZIZ.LIZLLL("MPFBottomTabComponent", "setBackground");
                MainBottomTabViewNew mainBottomTabViewNew = this.h;
                if (mainBottomTabViewNew != null) {
                    mainBottomTabViewNew.setBackground(null);
                    return;
                }
                return;
            }
            C2207811BMi.LIZIZ.LIZLLL("MPFBottomTabComponent", "resetBottomBarBackground");
            MainBottomTabViewNew mainBottomTabViewNew2 = this.h;
            if (mainBottomTabViewNew2 != null) {
                if (SimulateColorChangeExperiment.LIZ() && (numLIZ = BottomBackgroundColorSettings.LIZ()) != null) {
                    int iIntValue = numLIZ.intValue();
                    String str = mainBottomTabViewNew2.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setBottomBarBackground() = ");
                    sb.append(iIntValue);
                    sb.append(", argb = ");
                    sb.append(Integer.toHexString(iIntValue));
                    sb.append(", from screenInBurnStrategyV6");
                    ALog.i(str, StringBuilderCache.release(sb));
                    mainBottomTabViewNew2.setBackgroundColor(iIntValue);
                } else {
                    mainBottomTabViewNew2.setBackgroundResource(R.color.ConstBGInverse);
                }
            }
            LLILZ(null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v34, types: [X.1BQE, com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v5, types: [X.1BUD, X.1BUG] */
    @Override // com.ss.android.ugc.aweme.tetris.ViewBaseComponent, X.InterfaceC202376140l
    public final View LJJJIL(ViewGroup parent) {
        MainBottomTabViewNew mainBottomTabViewNewLIZJ;
        MutableLiveData<Boolean> mutableLiveData;
        TextView tabTitle;
        C1BUP c1bup;
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.H = true;
        Lazy lazy = HomeBottomTabContainerCreator.LIZ;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Context context2 = IMCoreService.createIIMCoreServicebyMonsterPlugin(false).wrapZoomContext(context);
        C1BW2 c1bw2 = (C1BW2) HomeBottomTabContainerCreator.LIZ.getValue();
        if (c1bw2 != null) {
            Intrinsics.checkNotNull(context2);
            Intrinsics.checkNotNullParameter(context2, "context");
            mainBottomTabViewNewLIZJ = c1bw2.a;
            if (mainBottomTabViewNewLIZJ != null) {
                if ((context2 instanceof Activity) && !(mainBottomTabViewNewLIZJ.getContext() instanceof Activity)) {
                    Field field = C2305501F6b.LIZ;
                    C2305501F6b.LIZLLL((Activity) context2, mainBottomTabViewNewLIZJ);
                }
                c1bw2.a = null;
            } else {
                mainBottomTabViewNewLIZJ = C1BVK.LIZJ(context2);
            }
        } else {
            Intrinsics.checkNotNull(context2);
            mainBottomTabViewNewLIZJ = C1BVK.LIZJ(context2);
        }
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mainBottomTabViewNewLIZJ, R.id.a_x_res_0x7f0a0c61);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mainBottomTabViewNewLIZJ, R.id.qd4);
        this.k = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mainBottomTabViewNewLIZJ, R.id.root_view);
        LLILLJJLI("createComponentView");
        LinearLayout linearLayout = this.k;
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.setClipChildren(false);
        Fragment fragment = getFragment();
        View view = this.i;
        Intrinsics.checkNotNull(view);
        LinearLayout linearLayout2 = this.k;
        Intrinsics.checkNotNull(linearLayout2);
        this.l = new C1BVE(fragment, mainBottomTabViewNewLIZJ, view, linearLayout2);
        this.f10370m = new C1BQF();
        C790430Uso c790430Uso = InterfaceC790530Usy.LIZ;
        C793300UxR c793300UxR = new C793300UxR();
        c790430Uso.getClass();
        InterfaceC790530Usy interfaceC790530UsyLIZ = C790430Uso.LIZ(c793300UxR);
        this.p = interfaceC790530UsyLIZ;
        Intrinsics.checkNotNull(interfaceC790530UsyLIZ);
        Fragment fragment2 = getFragment();
        Intrinsics.checkNotNull(fragment2);
        interfaceC790530UsyLIZ.init(fragment2);
        C999603ol c999603ol = new C999603ol(mainBottomTabViewNewLIZJ);
        this.q = c999603ol;
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.kf1(c999603ol.d);
        }
        LLIIIZ(false);
        this.h = mainBottomTabViewNewLIZJ;
        this.o = new C1BVO();
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createComponentView, children");
        sb.append(this.e.LIZJ);
        c2207811BMi.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb));
        for (int size = ((ArrayList) this.e.LIZJ).size() - 1; -1 < size; size--) {
            C1BN7 c1bn7 = ((C2207911BMs) ((ArrayList) this.e.LIZJ).get(size)).LJI;
            if ((c1bn7 instanceof C1BUP) && (c1bup = (C1BUP) c1bn7) != null) {
                c1bup.b.LJFF(null);
            }
        }
        final C1BVE c1bve = this.l;
        final C1BVO c1bvo = this.o;
        this.y = new C1BXW("root", new InterfaceC2210681BXj(c1bve, c1bvo) { // from class: X.1BVF
            public final C1BXD LIZ;
            public final C1BWZ LIZIZ;

            @Override // X.InterfaceC2210681BXj
            public final void LIZJ(String tabId) {
                Object tabView;
                Object obj;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                C1BXD c1bxd = this.LIZ;
                C1BW4 c1bw4 = null;
                if (c1bxd != null) {
                    tabView = c1bxd.getTabView(tabId);
                } else {
                    tabView = null;
                }
                if (tabView instanceof MainTab) {
                    obj = (MainTab) tabView;
                } else {
                    obj = null;
                }
                if (obj instanceof C1BW4) {
                    c1bw4 = (C1BW4) obj;
                }
                if (c1bw4 != null) {
                    c1bw4.LJIILL(0);
                }
                C1BWZ c1bwz = this.LIZIZ;
                if (c1bwz != null) {
                    c1bwz.LIZIZ(0, tabId);
                }
            }

            @Override // X.InterfaceC2210681BXj
            public final boolean LIZ(String tabId) {
                View tabView;
                ViewParent viewParent;
                C1BW4 c1bw4;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                C1BXD c1bxd = this.LIZ;
                if (c1bxd != null) {
                    tabView = c1bxd.getTabView(tabId);
                } else {
                    tabView = null;
                }
                if (tabView instanceof MainTab) {
                    viewParent = (MainTab) tabView;
                } else {
                    viewParent = null;
                }
                if (viewParent instanceof C1BW4) {
                    c1bw4 = (C1BW4) viewParent;
                } else {
                    c1bw4 = null;
                }
                if (c1bw4 != null) {
                    int badgeStyle = c1bw4.getBadgeStyle();
                    C1BUJ c1buj = C1BUJ.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("degradeTabDotDirectly, tabId:");
                    sb2.append(tabId);
                    sb2.append(" badgeStyle:");
                    sb2.append(badgeStyle);
                    c1buj.LIZLLL("PzBottomTabBadgesHandler", StringBuilderCache.release(sb2));
                    if (badgeStyle == 2 || badgeStyle == 3) {
                        c1bw4.LJIIL(0, null);
                        return true;
                    }
                }
                return false;
            }

            {
                this.LIZ = c1bve;
                this.LIZIZ = c1bvo;
            }

            @Override // X.InterfaceC2210681BXj
            public final void LIZIZ(String tabId, String bizId, Integer num, String componentId, String dotText, String dotNumber, C853280XSp extraMobParams, int i) {
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(bizId, "bizId");
                Intrinsics.checkNotNullParameter(componentId, "componentId");
                Intrinsics.checkNotNullParameter(dotText, "dotText");
                Intrinsics.checkNotNullParameter(dotNumber, "dotNumber");
                Intrinsics.checkNotNullParameter(extraMobParams, "extraMobParams");
                C1BWZ c1bwz = this.LIZIZ;
                if (c1bwz != null) {
                    c1bwz.LIZ(tabId, bizId, num, componentId, dotText, dotNumber, extraMobParams, i, true, null);
                }
            }
        });
        C2331708y8 c2331708y8 = new C2331708y8();
        MainTab mainTabLLILIL = LLILIL("homepage_home");
        if (mainTabLLILIL != null && (tabTitle = mainTabLLILIL.getTabTitle()) != null) {
            BuildersKt__Builders_commonKt.launch$default(c2331708y8.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new BottomTabAntiBurnCheck$checkTabTileColor$1(c2331708y8, tabTitle, null), 2, null);
        }
        BuildersKt__Builders_commonKt.launch$default(c2331708y8.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new BottomTabAntiBurnCheck$tryReportTabColorInfo$1(c2331708y8, null), 2, null);
        this.C = c2331708y8;
        C2207811BMi c2207811BMi2 = C2207811BMi.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("addMultiTabsUpdateListener, ");
        sb2.append(this);
        c2207811BMi2.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb2));
        ?? r0 = new C1360100lO9() { // from class: X.1BQE
            @Override // com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent
            public final void LIZ(MultiTabChangeEvent.Reason reason, C781740Uen params) {
                String str;
                String str2;
                LinkedHashSet linkedHashSet;
                C1BUP c1bup2;
                Object objCreateFailure;
                String str3;
                Class<?> clsLJIIJ;
                C1BUP c1bup3;
                Intrinsics.checkNotNullParameter(reason, "reason");
                Intrinsics.checkNotNullParameter(params, "params");
                if (reason != MultiTabChangeEvent.Reason.MAIN_TAB_CONFIG) {
                    if (((Number) HotSwitchEditCacheOpt.LIZ.getValue()).intValue() == 1 || reason != MultiTabChangeEvent.Reason.OFFLINE_TAB) {
                        MPFBottomTabComponent mPFBottomTabComponent = this.LIZ;
                        mPFBottomTabComponent.getClass();
                        C2207811BMi c2207811BMi3 = C2207811BMi.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("onChange ");
                        sb3.append(reason);
                        sb3.append(", ");
                        sb3.append(mPFBottomTabComponent);
                        c2207811BMi3.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb3));
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        for (int size2 = ((ArrayList) mPFBottomTabComponent.e.LIZJ).size() - 1; -1 < size2; size2--) {
                            C2207911BMs c2207911BMs = (C2207911BMs) ((ArrayList) mPFBottomTabComponent.e.LIZJ).get(size2);
                            String str4 = c2207911BMs.LIZ;
                            C1BN7 c1bn72 = c2207911BMs.LJI;
                            if ((c1bn72 instanceof C1BUP) && (c1bup3 = (C1BUP) c1bn72) != null) {
                                clsLJIIJ = c1bup3.LJIIJ();
                            } else {
                                clsLJIIJ = null;
                            }
                            linkedHashMap.put(str4, clsLJIIJ);
                            arrayList.add(c2207911BMs.LIZ);
                            C2207811BMi c2207811BMi4 = C2207811BMi.LIZIZ;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("bottomTab hotswitch old tab: ");
                            sb4.append(c2207911BMs.LIZ);
                            c2207811BMi4.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb4));
                        }
                        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
                        for (String str5 : C2208461BOv.LIZIZ().LIZJ()) {
                            arrayList2.add(str5);
                            C2207811BMi c2207811BMi5 = C2207811BMi.LIZIZ;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("bottomTab hotswitch new tab: ");
                            sb5.append(str5);
                            c2207811BMi5.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb5));
                        }
                        List listReversed = CollectionsKt___CollectionsKt.reversed(arrayList2);
                        if (listReversed.size() == arrayList.size()) {
                            int size3 = listReversed.size();
                            for (int i = 0; i < size3; i++) {
                                C2207811BMi c2207811BMi6 = C2207811BMi.LIZIZ;
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("bottom tab, ");
                                sb6.append(i);
                                sb6.append(' ');
                                sb6.append((String) listReversed.get(i));
                                sb6.append(' ');
                                sb6.append((String) arrayList.get(i));
                                c2207811BMi6.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb6));
                                if (Intrinsics.areEqual(listReversed.get(i), arrayList.get(i))) {
                                }
                            }
                            C2207811BMi.LIZIZ.LIZLLL("MPFBottomTabComponent", "bottom tab not change, not trigger hot switch");
                            return;
                        }
                        C2207811BMi c2207811BMi7 = C2207811BMi.LIZIZ;
                        c2207811BMi7.LIZLLL("MPFBottomTabComponent", "bottom tab has change, trigger hot switch");
                        int iLIZIZ = C1BOT.LIZIZ(reason);
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("hot_switch_reason", iLIZIZ);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_bottom_tab_hot_switch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.mob.HomeDataMonitorHelper", "com.ss.android.ugc.aweme.homepage.tab.mob.HomeDataMonitorHelper", "mobBottomTabHotSwitch", "(I)V", ProfileManager.VERSION);
                        Bundle bundle = new Bundle();
                        FragmentBundleDataDelegateKt.put(bundle, "key_tab_change_from", Integer.valueOf(iLIZIZ));
                        C2207911BMs c2207911BMs2 = mPFBottomTabComponent.e.LIZLLL;
                        mPFBottomTabComponent.LLIIIL(bundle, Integer.valueOf(iLIZIZ));
                        C2207911BMs c2207911BMs3 = mPFBottomTabComponent.e;
                        if (c2207911BMs2 != null) {
                            str = c2207911BMs2.LIZ;
                        } else {
                            str = null;
                        }
                        c2207911BMs3.LIZLLL = C2207911BMs.LIZLLL(c2207911BMs3, str);
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("bottom tab hot switch start, ");
                        sb7.append(mPFBottomTabComponent.f10370m);
                        sb7.append(", ");
                        sb7.append(mPFBottomTabComponent);
                        c2207811BMi7.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb7));
                        C1BQF c1bqf = mPFBottomTabComponent.f10370m;
                        if (c1bqf != null) {
                            FragmentActivity activity = mPFBottomTabComponent.getActivity();
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            C2209221BRt c2209221BRtLIZ = C2209211BRs.LIZ(activity);
                            C2209381BSj c2209381BSj = c2209221BRtLIZ.g;
                            C1BQH c1bqhLIZ = C0M1D.LIZ(activity);
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("onChange ");
                            sb8.append(reason);
                            sb8.append(": ");
                            sb8.append(activity);
                            sb8.append(", tetrisManager=");
                            sb8.append(c2209221BRtLIZ);
                            c2207811BMi7.LIZLLL("BottomTabChangeManager", StringBuilderCache.release(sb8));
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append(" onTabRebuild, newTabs: ");
                            sb9.append(arrayList2);
                            c2207811BMi7.LIZLLL("BottomTabChangeManager", StringBuilderCache.release(sb9));
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                String str6 = (String) it.next();
                                if (!linkedHashMap.containsKey(str6)) {
                                    C2207811BMi c2207811BMi8 = C2207811BMi.LIZIZ;
                                    StringBuilder sb10 = StringBuilderCache.get();
                                    sb10.append(" onTabRebuild, tab id: ");
                                    sb10.append(str6);
                                    c2207811BMi8.LIZLLL("BottomTabChangeManager", StringBuilderCache.release(sb10));
                                    if (str6 == null) {
                                        str3 = "";
                                    } else {
                                        str3 = str6;
                                    }
                                    Class<?> clsLJIILJJIL = C1BTA.LIZIZ.LJIILJJIL(activity, str3);
                                    if (!HpTabPerfOptConfig.LIZIZ()) {
                                        StringBuilder sb11 = StringBuilderCache.get();
                                        sb11.append("onTabRebuild new tab id ");
                                        sb11.append(str3);
                                        sb11.append(", fragment ");
                                        sb11.append(clsLJIILJJIL);
                                        String strRelease = StringBuilderCache.release(sb11);
                                        if (!HpHomeLogPerformanceOptExp.LIZ()) {
                                            PLog.LIZJ("BottomTabChangeManager", strRelease);
                                        }
                                    }
                                    if (clsLJIILJJIL != null) {
                                        String strLIZJ = C2208711BPu.LIZJ(str6);
                                        String strLIZLLL = C2208711BPu.LIZLLL(str6);
                                        StringBuilder sb12 = StringBuilderCache.get();
                                        sb12.append("onTabRebuild, ");
                                        sb12.append(str3);
                                        sb12.append(", ");
                                        sb12.append(strLIZJ);
                                        sb12.append(", ");
                                        sb12.append(strLIZLLL);
                                        sb12.append(", ");
                                        sb12.append(linkedHashMap.containsKey(str3));
                                        sb12.append(", ");
                                        sb12.append(c2209221BRtLIZ.d.LJFF(strLIZLLL));
                                        c2207811BMi8.LIZLLL("BottomTabChangeManager", StringBuilderCache.release(sb12));
                                        if (str3.length() > 0 && !linkedHashMap.containsKey(str3) && c2209221BRtLIZ.d.LJFF(strLIZLLL) == null) {
                                            c2209381BSj = c2209381BSj;
                                            c2209381BSj.LIZIZ(-1, "page_feed", strLIZLLL, true, false);
                                            c1bqhLIZ.Of(null, strLIZJ, clsLJIILJJIL);
                                        }
                                    }
                                }
                            }
                            str2 = null;
                            C2207811BMi c2207811BMi9 = C2207811BMi.LIZIZ;
                            StringBuilder sb13 = StringBuilderCache.get();
                            sb13.append(" onTabRebuild, oldTabs: ");
                            sb13.append(linkedHashMap);
                            c2207811BMi9.LIZLLL("BottomTabChangeManager", StringBuilderCache.release(sb13));
                            linkedHashSet = new LinkedHashSet();
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                String str7 = (String) entry.getKey();
                                if (str7 != null && !arrayList2.contains(str7)) {
                                    linkedHashSet.add(str7);
                                    Class<?> cls = (Class) entry.getValue();
                                    if (!HpTabPerfOptConfig.LIZIZ()) {
                                        C2207811BMi c2207811BMi10 = C2207811BMi.LIZIZ;
                                        StringBuilder sb14 = StringBuilderCache.get();
                                        sb14.append("onTabRebuild remove oldTab id ");
                                        sb14.append(str7);
                                        sb14.append(", fragment ");
                                        sb14.append(cls);
                                        String strRelease2 = StringBuilderCache.release(sb14);
                                        if (!HpHomeLogPerformanceOptExp.LIZ()) {
                                            c2207811BMi10.getClass();
                                            PLog.LIZJ("BottomTabChangeManager", strRelease2);
                                        }
                                    }
                                    if (cls != null) {
                                        c1bqhLIZ.Yk1().eX0(cls);
                                        try {
                                            synchronized (c1bqf.LIZ) {
                                                c2209381BSj.LJFF(C2208711BPu.LIZLLL(str7));
                                            }
                                            objCreateFailure = Unit.INSTANCE;
                                            Result.m1866constructorimpl(objCreateFailure);
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.bot.bot33", "otabreb", "java/lang/Throwable", ProfileManager.VERSION);
                                            objCreateFailure = ResultKt.createFailure(th);
                                            Result.m1866constructorimpl(objCreateFailure);
                                        }
                                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                                        if (thM1869exceptionOrNullimpl != null) {
                                            StringBuilder sb15 = StringBuilderCache.get();
                                            sb15.append("remove Children error ");
                                            sb15.append(thM1869exceptionOrNullimpl.getMessage());
                                            Ensure.ensureNotReachHereWithLogType("BottomTabChange", new Throwable(StringBuilderCache.release(sb15)), "BottomTabChangeManager_remove_children_error");
                                        }
                                        entry.toString();
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        } else {
                            str2 = null;
                            linkedHashSet = null;
                        }
                        C2207811BMi c2207811BMi11 = C2207811BMi.LIZIZ;
                        StringBuilder sb16 = StringBuilderCache.get();
                        sb16.append("bottom tab hot switch end, ");
                        sb16.append(mPFBottomTabComponent);
                        sb16.append(", children");
                        sb16.append(mPFBottomTabComponent.e.LIZJ);
                        c2207811BMi11.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb16));
                        mPFBottomTabComponent.LLIIIZ(true);
                        for (int size4 = ((ArrayList) mPFBottomTabComponent.e.LIZJ).size() - 1; -1 < size4; size4--) {
                            C1BN7 c1bn73 = ((C2207911BMs) ((ArrayList) mPFBottomTabComponent.e.LIZJ).get(size4)).LJI;
                            if ((c1bn73 instanceof C1BUP) && (c1bup2 = (C1BUP) c1bn73) != null) {
                                c1bup2.b.LJFF(bundle);
                                c1bup2.LJJIZ(iLIZIZ);
                            }
                        }
                        Set<String> setSubtract = CollectionsKt___CollectionsKt.subtract(arrayList2, arrayList);
                        if (setSubtract.size() == 1) {
                            str = str2;
                            for (String str8 : setSubtract) {
                            }
                        } else {
                            str8 = str2;
                        }
                        Set<String> setSubtract2 = CollectionsKt___CollectionsKt.subtract(arrayList, arrayList2);
                        if (setSubtract2.size() == 1) {
                            str = str2;
                            for (String str9 : setSubtract2) {
                            }
                        } else {
                            str9 = str2;
                        }
                        C1BQH c1bqhLIZ2 = C0M1D.LIZ(mPFBottomTabComponent.getActivity());
                        if (c2207911BMs2 != null) {
                            str2 = c2207911BMs2.LIZ;
                        }
                        TabRouteConfig tabRouteConfig = new TabRouteConfig("on_bottom_tab_rebuild", "hot_switch", "MPFBottomTabComponent_onTabRebuild_" + reason, 0);
                        if (reason == MultiTabChangeEvent.Reason.MAIN_TOP_BOTTOM_REPLACE && str8 != null && str8.length() != 0 && str9 != null && str9.length() != 0) {
                            String strLIZLLL2 = C2208711BPu.LIZLLL(str8);
                            Bundle bundle2 = new Bundle();
                            bundle2.putBoolean("from_top_bottom_replace", true);
                            bundle2.putString("key_replace_to_bottom_tab_id", str8);
                            bundle2.putString("key_replace_to_top_tab_id", str9);
                            tabRouteConfig.d = bundle2;
                            C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
                            if (iMPFPageAbility != null) {
                                iMPFPageAbility.qC(strLIZLLL2, tabRouteConfig);
                                return;
                            }
                            return;
                        }
                        if (str2 == null || (linkedHashSet != null && linkedHashSet.contains(str2))) {
                            c1bqhLIZ2.GW(HomePageDiffAbilityDefaultImpl.LJJIJIIJIL().LJJIIJZLJL(AFLambdaS344S0000000_46.get$arr$(328)), tabRouteConfig);
                            return;
                        }
                        String strLIZLLL3 = C2208711BPu.LIZLLL(str2);
                        c1bqhLIZ2.GW(strLIZLLL3, tabRouteConfig);
                        mPFBottomTabComponent.g = "";
                        mPFBottomTabComponent.LLIILZL(strLIZLLL3, strLIZLLL3);
                    }
                }
            }
        };
        this.x = r0;
        Intrinsics.checkNotNull(r0);
        C2208361BOl.LIZ(r0);
        C0X7J c0x7jLJI = C0X7J.LJI();
        MainBottomTabViewNew mainBottomTabViewNew = this.h;
        if (mainBottomTabViewNew != null) {
            c0x7jLJI.r = mainBottomTabViewNew;
        } else {
            c0x7jLJI.getClass();
        }
        Fragment fragment3 = getFragment();
        if (fragment3 instanceof LifecycleOwner) {
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity activity = getActivity();
            c565630M0g.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
            if (abstractC21647719h2LIZ != null && (mutableLiveData = abstractC21647719h2LIZ.u) != null) {
                mutableLiveData.observe(fragment3, new AObjectS157S0100000_19(this, 61));
            }
        }
        if (NotifyShowBubbleOnTabUncoverExp.LIZ()) {
            this.D = new C0XTZ(getActivity());
        }
        if (HpTabLoadingRefreshStyleExperiment.LIZLLL()) {
            ?? r3 = new C1BUD() { // from class: X.1BUG
                @Override // X.C1BUD
                public final void LIZ(String str, boolean z) {
                    super.LIZ(str, z);
                    this.LJFF.LLILZLL(str);
                }

                @Override // X.C1BUD
                public final void LIZIZ(String str, boolean z) {
                    super.LIZIZ(str, z);
                    this.LJFF.LLILZIL(str, z);
                }
            };
            this.E = r3;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("TabLoading-");
            sb3.append("BottomClick");
            r3.LJ = StringBuilderCache.release(sb3);
        }
        return this.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLIIIZ(boolean r16) {
        /*
            Method dump skipped, instructions count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent.LLIIIZ(boolean):void");
    }

    @Override // X.InterfaceC2209461BSr
    public final boolean V6(int i, Bundle args) {
        Intrinsics.checkNotNullParameter(args, "args");
        throw new RuntimeException("not impl");
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ITabSwitcher
    public final boolean switchToTab(String tabId, TabRouteConfig config) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(config, "config");
        return C1BL7.LIZIZ(this, tabId, config);
    }

    @Override // X.InterfaceC1339790krO
    public final void B91(View view, String badgeType) {
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        Intrinsics.checkNotNullParameter(view, "view");
        C2331708y8 c2331708y8 = this.C;
        if (c2331708y8 != null) {
            c2331708y8.LIZ(view, badgeType);
        }
    }

    public final void LLIIJI(boolean z, boolean z2) {
        this.F = true;
        MainBottomTabViewNew mainBottomTabViewNew = this.h;
        if (mainBottomTabViewNew != null) {
            mainBottomTabViewNew.LIZ(z, z2, null);
        }
        this.F = false;
        LLILZ(Boolean.valueOf(z));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void addBadgeDowngradeListener(final String tabId, final C1BXL listener) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.1BWO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1BXW c1bxw = this.a.y;
                if (c1bxw != null) {
                    c1bxw.LIZ(tabId, listener);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final void c40(String bizId, boolean z) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        LLIL("setBottomBarOpacity", new ALambdaS34S1110000_46(bizId, z, this, 1), true);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void degradeTabDot(String tabId, boolean z) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("degradeTabDot-");
        sb.append(tabId);
        LLIL(StringBuilderCache.release(sb), new ALambdaS34S1110000_46(tabId, z, this, 0), false);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final void gb(float f, String caller) {
        Intrinsics.checkNotNullParameter(caller, "caller");
        LLIL("setAlpha", new ALambdaS1S1100001_46(this, f, caller, 0), true);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final Map<String, String> getExtraWhenTabStayTimeMob(String tabId, C1BKW publicMobParams) {
        C1BN7 c1bn7;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
        C2207911BMs c2207911BMsLIZLLL = C2207911BMs.LIZLLL(this.e, tabId);
        if (c2207911BMsLIZLLL != null && (c1bn7 = c2207911BMsLIZLLL.LJI) != null) {
            return c1bn7.LJJIJIIJI(publicMobParams);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void hideLottieTask(String tabId, int i) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideLottieTask-");
        sb.append(tabId);
        LLIL(StringBuilderCache.release(sb), new ALambdaS42S1101000_46(this, tabId, i, 0), false);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final void i81(String caller, boolean z) {
        Intrinsics.checkNotNullParameter(caller, "caller");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVisibilityWithAnim-");
        sb.append(z);
        LLIL(StringBuilderCache.release(sb), new ALambdaS34S1110000_46(caller, z, this, 2), false);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final void lm(String str, boolean z) {
        C1BUG c1bug;
        if (Intrinsics.areEqual(str, "HOME") && (c1bug = this.E) != null) {
            C1BUD.LIZJ(c1bug, str, true, false, z, 4);
        } else {
            LLILZIL(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void observeBadgeStateChange(final String tabId, final InterfaceC2210711BXm listener) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ThreadUtils.LIZIZ(new Runnable() { // from class: com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent.observeBadgeStateChange.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MPFBottomTabComponent mPFBottomTabComponent = MPFBottomTabComponent.this;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("observeBadgeStateChange-");
                sb.append(tabId);
                mPFBottomTabComponent.LLIL(StringBuilderCache.release(sb), new ALambdaS170S1200000_46(MPFBottomTabComponent.this, tabId, listener, 9), false);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final void p40(String str, boolean z) {
        C1BUG c1bug;
        if (Intrinsics.areEqual(str, "HOME") && (c1bug = this.E) != null) {
            C1BUD.LIZJ(c1bug, str, false, z, false, 8);
        } else {
            LLILZLL(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void removeBadgeDowngradeListener(final String tabId, final C1BXL listener) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.1BVv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1BXW c1bxw = this.a.y;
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
        ThreadUtils.LIZIZ(new Runnable() { // from class: com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent.removeBadgeStateListener.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MPFBottomTabComponent mPFBottomTabComponent = MPFBottomTabComponent.this;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("removeBadgeStateListener-");
                sb.append(tabId);
                mPFBottomTabComponent.LLIL(StringBuilderCache.release(sb), new ALambdaS170S1200000_46(MPFBottomTabComponent.this, tabId, listener, 10), false);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ITabSwitcher
    public final boolean switchToTab(String tabId, Bundle args) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(args, "args");
        return this.e.LJI(args, tabId);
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
            X.1BXW r1 = r3.y
            if (r1 == 0) goto L22
            java.lang.String r0 = ""
            com.ss.android.ugc.aweme.homepage.tab.pztask.BadgeTask r0 = r1.LJI(r4, r0)
            if (r0 == 0) goto L22
            java.lang.String r2 = r0.LIZIZ
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent.getComponentId(java.lang.String, int):java.lang.String");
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
            X.1BXW r1 = r3.y
            if (r1 == 0) goto L22
            java.lang.String r0 = ""
            com.ss.android.ugc.aweme.homepage.tab.pztask.BadgeTask r0 = r1.LJI(r4, r0)
            if (r0 == 0) goto L22
            long r0 = r0.LJIIJJI
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent.getComponentShowTimestamp(java.lang.String, int):java.lang.Long");
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ITabSwitcher
    public final boolean switchToTab(int i, Bundle args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return this.e.LJFF(i, args);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final void DW(String observerTabId, XRecommendHomeTab$onBottomTabClickListener$1 observerListener) {
        Intrinsics.checkNotNullParameter(observerTabId, "observerTabId");
        Intrinsics.checkNotNullParameter(observerListener, "observerListener");
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.u;
        Object arrayList = linkedHashMap.get("homepage_home");
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put("homepage_home", arrayList);
        }
        List list = (List) arrayList;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((Reference) ((Pair) it.next()).getSecond()).get(), observerListener)) {
                return;
            }
        }
        list.add(new Pair(observerTabId, new WeakReference(observerListener)));
    }

    public final void LLIIZ(String str, boolean z) {
        Boolean boolValueOf;
        boolean zBooleanValue;
        C1BN7 c1bn7LIZ = this.d.LIZ(str);
        if (c1bn7LIZ != null) {
            boolValueOf = Boolean.valueOf(c1bn7LIZ.LJ());
        } else {
            boolValueOf = null;
        }
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeTabColor: toTabName=");
        sb.append(str);
        sb.append(", isDarkMode = ");
        sb.append(z);
        sb.append(", supportTransparent = ");
        sb.append(boolValueOf);
        c2207811BMi.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb));
        boolean zBooleanValue2 = true;
        if (!SplashAdServices.getSplashAdService().LIZIZ()) {
            if (boolValueOf != null) {
                zBooleanValue = boolValueOf.booleanValue();
            } else {
                zBooleanValue = true;
            }
            LLIIJI(z, zBooleanValue);
        }
        if (str == null) {
            str = "HOME";
        }
        if (boolValueOf != null) {
            zBooleanValue2 = boolValueOf.booleanValue();
        }
        LLIILII(str, z, zBooleanValue2);
    }

    public final void LLILL(boolean z, boolean z2) {
        if (Intrinsics.areEqual(this.r, Boolean.valueOf(z)) && !z2) {
            return;
        }
        this.r = Boolean.valueOf(z);
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = getActivity();
        c565630M0g.getClass();
        String str = C565630M0g.LIZ(activity).j;
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleDarkModeChange toTabName: ");
        sb.append(str);
        sb.append(", isDarkMode: ");
        sb.append(z);
        sb.append(", isForceUpdate: ");
        sb.append(z2);
        c2207811BMi.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb));
        LLIIZ(str, z);
    }

    public final void LLILZIL(String str, boolean z) {
        C782180UfV c782180UfVLIZ;
        MainTab mainTabLLILIL;
        String strLIZIZ = C2208711BPu.LIZIZ(str);
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshTab: tabName ");
        sb.append(str);
        sb.append(", tabId ");
        sb.append(strLIZIZ);
        sb.append(", needAnimate ");
        sb.append(z);
        c2207811BMi.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb));
        if (z && (mainTabLLILIL = LLILIL(strLIZIZ)) != null && !mainTabLLILIL.a) {
            mainTabLLILIL.a = true;
            mainTabLLILIL.LJJIIJZLJL();
        }
        Iterator<InterfaceC2210531BWu> it = this.w.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        if (TextUtils.equals(str, "HOME") && (c782180UfVLIZ = C782190UfW.LIZ(getActivity())) != null) {
            c782180UfVLIZ.c.setValue(Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC2207741BMb
    public final void Rx0(String tabName, final ViewOnTouchListenerC2209041BRb doubleClickListener) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(doubleClickListener, "doubleClickListener");
        final String strLIZIZ = C2208711BPu.LIZIZ(tabName);
        if (strLIZIZ == null) {
            return;
        }
        this.s.put(strLIZIZ, doubleClickListener);
        if (!HomeStateSeriesExp.LIZ() && !((Boolean) MPFKeyDownCallbackExp.LIZ.getValue()).booleanValue()) {
            MainTab mainTabLLILIL = LLILIL(strLIZIZ);
            if (mainTabLLILIL != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(mainTabLLILIL, doubleClickListener);
                return;
            }
            return;
        }
        View.OnTouchListener onTouchListener = new View.OnTouchListener() { // from class: X.1BRX
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                C1BN7 c1bn7;
                LifecycleOwner viewLifecycleOwner;
                LifecycleOwner viewLifecycleOwner2 = null;
                C1BN7 c1bn72 = null;
                if (HomeStateSeriesExp.LIZ()) {
                    IBusinessEnterEventConsumer.Companion companion = IBusinessEnterEventConsumer.j1;
                    Fragment fragment = this.a.getFragment();
                    if (fragment != null) {
                        viewLifecycleOwner = fragment.getViewLifecycleOwner();
                    } else {
                        viewLifecycleOwner = null;
                    }
                    companion.getClass();
                    IBusinessEnterEventConsumer iBusinessEnterEventConsumerLIZ = IBusinessEnterEventConsumer.Companion.LIZ(viewLifecycleOwner);
                    C2207911BMs c2207911BMsLIZLLL = C2207911BMs.LIZLLL(this.a.e, strLIZIZ);
                    if (c2207911BMsLIZLLL != null) {
                        c1bn72 = c2207911BMsLIZLLL.LJI;
                    }
                    Intrinsics.checkNotNull(motionEvent);
                    iBusinessEnterEventConsumerLIZ.onMotionEvent(c1bn72, motionEvent);
                } else if (motionEvent.getAction() == 0) {
                    InterfaceC21636619fF.LIZ.getClass();
                    C2207911BMs c2207911BMsLIZLLL2 = C2207911BMs.LIZLLL(this.a.e, strLIZIZ);
                    if (c2207911BMsLIZLLL2 != null) {
                        c1bn7 = c2207911BMsLIZLLL2.LJI;
                    } else {
                        c1bn7 = null;
                    }
                    IEnterTabPredict.SCENE scene = IEnterTabPredict.SCENE.SCENE_KEY_DOWN;
                    Fragment fragment2 = this.a.getFragment();
                    if (fragment2 != null) {
                        viewLifecycleOwner2 = fragment2.getViewLifecycleOwner();
                    }
                    C1BRW.LIZ(c1bn7, scene, viewLifecycleOwner2);
                }
                return doubleClickListener.onTouch(view, motionEvent);
            }
        };
        MainTab mainTabLLILIL2 = LLILIL(strLIZIZ);
        if (mainTabLLILIL2 == null) {
            return;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(mainTabLLILIL2, onTouchListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028 A[RETURN] */
    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getEnterFrom(java.lang.String r5, boolean r6) {
        /*
            r4 = this;
            java.lang.String r0 = "tabId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r3 = 1
            r2 = 0
            r1 = 0
            if (r6 == 0) goto L29
            java.lang.String r0 = "homepage_home"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L29
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            if (r1 == 0) goto L45
            java.lang.String r0 = r1.currentShowTab(r2)
            java.lang.String r1 = r1.getEnterFrom(r0, r3)
        L20:
            if (r1 == 0) goto L45
        L22:
            int r0 = r1.length()
            if (r0 == 0) goto L45
            return r1
        L29:
            X.1BMs r0 = r4.e
            X.1BMs r0 = X.C2207911BMs.LIZLLL(r0, r5)
            if (r0 == 0) goto L45
            java.lang.Object r0 = r0.LJFF
            if (r0 != 0) goto L36
            r0 = r1
        L36:
            X.1BNK r0 = (X.C1BNK) r0
            if (r0 == 0) goto L45
            java.lang.String r1 = r0.LIZ()
            if (r1 != 0) goto L22
            java.lang.String r1 = r0.LIZLLL()
            goto L20
        L45:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent.getEnterFrom(java.lang.String, boolean):java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ITabSwitcher
    public final boolean switchToTab(int i, TabRouteConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return C1BL7.LIZ(this, i, config);
    }

    @Override // X.InterfaceC2209461BSr
    public final boolean Da(Bundle args, String to) {
        TabHost tabHost;
        View view;
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(args, "args");
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" switchToNode: ");
        sb.append(to);
        sb.append(", ");
        sb.append(args);
        c2207811BMi.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb));
        if (!TextUtils.equals("HOME", to)) {
            boolean z = JankDataManager.LJFF;
            C819780Vz3.LIZ().getClass();
            C1289400jY7.LIZ();
        }
        Fragment fragment = getFragment();
        if (fragment != null && (view = fragment.getView()) != null) {
            tabHost = (TabHost) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qff);
        } else {
            tabHost = null;
        }
        if (tabHost == null) {
            c2207811BMi.LIZ("MPFBottomTabComponent", " switchToNode tabhost is null");
            return false;
        }
        String strLIZIZ = C2208711BPu.LIZIZ(to);
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        if (strLIZIZ.length() > 0 && !C1BNC.LIZ(args, strLIZIZ)) {
            C1BN2.LIZIZ.LIZ("MPFBottomTabComponent", "TabGatewayManager return false");
            return false;
        }
        tabHost.setCurrentTabByTag(HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getTagForCurrentTabInMainPageFragment(tabHost.getCurrentTabTag(), to));
        if (this.S) {
            String str = this.T;
            if (str != null && Intrinsics.areEqual(str, to)) {
                this.R = this.U;
            } else {
                this.R = this.T;
            }
        } else {
            this.R = C2209211BRs.LIZ(getActivity()).d.LIZJ("page_feed");
        }
        this.S = false;
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = getActivity();
        c565630M0g.getClass();
        C565630M0g.LIZ(activity).j = to;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" switchToNode lastPage:");
        sb2.append(this.R);
        sb2.append(" toPage:");
        sb2.append(to);
        c2207811BMi.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb2));
        HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).afterTabChangedInMainPageFragment(to);
        return true;
    }

    public final void LLIIJLIL(String str, String str2) {
        if (!TextUtils.equals(str, "HOME")) {
            gb(1.0f, "MPFBottomTabComponent_changeButton");
        }
        if (TextUtils.equals(str, str2)) {
            if (!TextUtils.equals(this.g, str) && !TextUtils.equals(str, "PUBLISH")) {
                if (C2308821FIv.LIZ.isEnable()) {
                    LLILII(str);
                    MainTab mainTabLLILIL = LLILIL(C2208711BPu.LIZIZ(str));
                    if (mainTabLLILIL != null) {
                        mainTabLLILIL.setSelectedTab(str);
                        mainTabLLILIL.LJJJ();
                        return;
                    }
                    return;
                }
                MainTab mainTabLLILIL2 = LLILIL(C2208711BPu.LIZIZ(str));
                if (mainTabLLILIL2 != null) {
                    mainTabLLILIL2.setSelectedTab(str);
                    mainTabLLILIL2.LJJJ();
                }
                LLILII(str);
                return;
            }
            return;
        }
        if (TextUtils.equals(str, "PUBLISH")) {
            return;
        }
        MainTab mainTabLLILIL3 = LLILIL(C2208711BPu.LIZIZ(str));
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeButton, toTabName=");
        sb.append(str);
        sb.append(", lastTabName=");
        sb.append(str2);
        c2207811BMi.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb));
        MainTab mainTabLLILIL4 = LLILIL(C2208711BPu.LIZIZ(str2));
        if (C2308821FIv.LIZ.isEnable()) {
            LLILII(str);
            if (mainTabLLILIL3 != null) {
                mainTabLLILIL3.setSelectedTab(str);
                mainTabLLILIL3.LJJJ();
            }
            if (mainTabLLILIL4 != null) {
                mainTabLLILIL4.setSelectedTab(str);
                mainTabLLILIL4.setSelected(false);
                if (mainTabLLILIL4.a) {
                    mainTabLLILIL4.LJJIJLIJ();
                    return;
                } else {
                    mainTabLLILIL4.LJJIJIL();
                    return;
                }
            }
            return;
        }
        if (mainTabLLILIL3 != null) {
            mainTabLLILIL3.setSelectedTab(str);
            mainTabLLILIL3.LJJJ();
        }
        if (mainTabLLILIL4 != null) {
            mainTabLLILIL4.setSelectedTab(str);
            mainTabLLILIL4.setSelected(false);
            if (mainTabLLILIL4.a) {
                mainTabLLILIL4.LJJIJLIJ();
            } else {
                mainTabLLILIL4.LJJIJIL();
            }
        }
        LLILII(str);
    }

    public final void LLIIIL(Bundle bundle, Integer num) {
        C1BUP c1bup;
        C1BUP c1bup2;
        String strLIZLLL;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.e.LIZJ);
        this.e.LJ("MPFBottomTabComponent_before_bindTabNode");
        C2207911BMs c2207911BMs = this.e;
        C2209171BRo tabSwitcher = this.L;
        c2207911BMs.getClass();
        Intrinsics.checkNotNullParameter(tabSwitcher, "tabSwitcher");
        c2207911BMs.LJII = new WeakReference<>(tabSwitcher);
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        for (String str : C2208461BOv.LIZIZ().LIZJ()) {
            C2208461BOv c2208461BOv2 = C2208461BOv.LIZ;
            C1BNJ c1bnjLJIIL = C2208461BOv.LIZIZ().LJIIL(str);
            if (c1bnjLJIIL == null || (strLIZLLL = c1bnjLJIIL.LIZLLL()) == null) {
                strLIZLLL = "";
            }
            C2207911BMs c2207911BMsLIZ = C2207831BMk.LIZ(strLIZLLL, arrayList);
            if (c2207911BMsLIZ != null) {
                C2207911BMs.LIZ(this.e, c2207911BMsLIZ);
            } else {
                C1BNH.LIZ(this.e, getActivity(), c1bnjLJIIL);
            }
        }
        if (num != null) {
            Iterator it = ((ArrayList) this.e.LIZJ).iterator();
            while (it.hasNext()) {
                C1BN7 c1bn7 = ((C2207911BMs) it.next()).LJI;
                if ((c1bn7 instanceof C1BUP) && (c1bup2 = (C1BUP) c1bn7) != null) {
                    c1bup2.LJJJIL(num.intValue());
                }
            }
        }
        Iterator it2 = CollectionsKt___CollectionsKt.subtract(arrayList, this.e.LIZJ).iterator();
        while (it2.hasNext()) {
            C1BN7 c1bn72 = ((C2207911BMs) it2.next()).LJI;
            if ((c1bn72 instanceof C1BUP) && (c1bup = (C1BUP) c1bn72) != null) {
                C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dispatchTabDestroy by hot switch, tabId:");
                sb.append(c1bup.tabId());
                c2207811BMi.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb));
                c1bup.b.LJI(bundle);
                C1BXW c1bxw = this.y;
                if (c1bxw != null) {
                    c1bxw.LJIIJJI(c1bup.tabId());
                }
                C2210801BXv c2210801BXv = this.z;
                if (c2210801BXv != null) {
                    c2210801BXv.LIZLLL(c1bup.tabId());
                }
                C2307581FEb c2307581FEb = this.A;
                if (c2307581FEb != null) {
                    String tabId = c1bup.tabId();
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    c2307581FEb.LIZJ(tabId, "cur_tab_destroy");
                    c2307581FEb.LJ(7, tabId, false);
                }
                C1BXY homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility();
                if (homeTabPzAbility != null) {
                    homeTabPzAbility.dN0(c1bup.tabId());
                }
                C2331708y8 c2331708y8 = this.C;
                if (c2331708y8 != null) {
                    JobKt__JobKt.cancelChildren$default(c2331708y8.LIZIZ.getCoroutineContext(), (CancellationException) null, 1, (Object) null);
                }
            }
        }
        C2210691BXk c2210691BXk = C2210691BXk.LIZJ;
        List<C2207911BMs> list = this.e.LIZJ;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it3 = ((ArrayList) list).iterator();
        while (it3.hasNext()) {
            arrayList2.add(((C2207911BMs) it3.next()).LIZ);
        }
        c2210691BXk.LIZJ(arrayList2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:94:0x018d A[PHI: r4
      0x018d: PHI (r4v8 java.lang.String) = (r4v1 java.lang.String), (r4v9 java.lang.String) binds: [B:27:0x0087, B:25:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLIILZL(final java.lang.String r12, final java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent.LLIILZL(java.lang.String, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final void ga0(String bottomTabName, TabRouteConfig routeConfig) {
        String string;
        Aweme aweme;
        C1BUP c1bup;
        InterfaceC2210471BWo interfaceC2210471BWo;
        InterfaceC2210471BWo interfaceC2210471BWo2;
        Intrinsics.checkNotNullParameter(bottomTabName, "bottomTabName");
        Intrinsics.checkNotNullParameter(routeConfig, "routeConfig");
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBottomTabClick ");
        sb.append(bottomTabName);
        c2207811BMi.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb));
        if (!this.H) {
            BootHomeStyleService.LIZ.getClass();
            if (BootHomeStyleService.Companion.LIZ().LIZLLL("bottom_tab")) {
                c2207811BMi.LIZLLL("MPFBottomTabComponent", "onBottomTabClick call before createComponentViewCalled");
                BootHomeStyleService.Companion.LIZ().LJII("bottom_tab", "tab_click");
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity activity = getActivity();
        c565630M0g.getClass();
        AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
        C1BQH c1bqhLIZ = C0M1D.LIZ(getActivity());
        if (!Intrinsics.areEqual(abstractC21647719h2LIZ.j, bottomTabName)) {
            TrackPushGdLabelManger.LIZJ().LIZIZ(getActivity());
        }
        ActivityResultCaller fragment = getFragment();
        C1BN7 c1bn7 = null;
        if ((fragment instanceof InterfaceC2210471BWo) && (interfaceC2210471BWo2 = (InterfaceC2210471BWo) fragment) != null && interfaceC2210471BWo2.interceptBottomTabClick(bottomTabName)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" onBottomTabClick, onBottomTabClickReturn is true.bottomTabName: ");
            sb2.append(bottomTabName);
            c2207811BMi.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb2));
            return;
        }
        Bundle bundle = new Bundle();
        String strLJIILLIIL = HomepageDetailService.LIZ().LJIILLIIL(getActivity(), c1bqhLIZ.sc());
        bundle.putLong("start_time", jCurrentTimeMillis);
        bundle.putString("bottomTabName", bottomTabName);
        bundle.putString("enter_from", strLJIILLIIL);
        bundle.putParcelable("hp_route_config", routeConfig);
        Fragment fragment2 = getFragment();
        if (fragment2 != null) {
            bundle.putString("event_type", C0XU1.LIZ(fragment2).b);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            string = activity2.getString(R.string.__res_0x7f1157c4);
        } else {
            string = null;
        }
        bundle.putString("login_tile", string);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onBottomTabClick: bottomTabName = ");
        sb3.append(bottomTabName);
        c2207811BMi.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb3));
        ActivityResultCaller fragment3 = getFragment();
        if ((fragment3 instanceof InterfaceC2210471BWo) && (interfaceC2210471BWo = (InterfaceC2210471BWo) fragment3) != null) {
            interfaceC2210471BWo.dispatchBottomTabClickEvent(bundle);
        }
        String str = abstractC21647719h2LIZ.j;
        String strLIZIZ = C2208711BPu.LIZIZ(bottomTabName);
        getFragment();
        C1BMZ c1bmz = new C1BMZ(bottomTabName, str, strLJIILLIIL, getActivity());
        C2207911BMs c2207911BMsLIZLLL = C2207911BMs.LIZLLL(this.e, strLIZIZ);
        if (c2207911BMsLIZLLL != null) {
            c1bn7 = c2207911BMsLIZLLL.LJI;
        }
        if ((c1bn7 instanceof C1BUP) && (c1bup = (C1BUP) c1bn7) != null) {
            c1bup.LJJJJJ(c1bmz);
        } else if (Intrinsics.areEqual(strLIZIZ, "homepage_publish")) {
            ToolsExternalBusinessServiceImpl.LJJJJZI().LJIJJ(c1bmz);
        }
        if (!Intrinsics.areEqual(bottomTabName, "HOME")) {
            EventBusWrapper.post(new C1003310c6g());
        } else {
            EventBusWrapper.post(new C985903mY());
        }
        IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
        if (Intrinsics.areEqual("HOME", c1bqhLIZ.sc()) && iMFPageAbility != null && iMFPageAbility.W70()) {
            IGrowthShoppingService iGrowthShoppingServiceLJIL = GrowthShoppingDowngradeImpl.LJIL();
            C21626919dg c21626919dgLIZ = C0M4G.LIZ(getActivity());
            if (c21626919dgLIZ != null && (aweme = c21626919dgLIZ.i) != null) {
                aweme.getAwemeType();
            }
            iGrowthShoppingServiceLJIL.LJIIJ("click", strLJIILLIIL);
        }
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void showAnimation(C2307681FEl params, C853280XSp c853280XSp) {
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showAnimation-");
        sb.append(params.LIZ);
        LLIL(StringBuilderCache.release(sb), new ALambdaS323S0300000_50(params, this, c853280XSp, 10), false);
    }

    public final void LLIL(String str, Function0<Unit> function0, boolean z) {
        TabComponentReqHolder tabComponentReqHolder;
        if (!this.H && (tabComponentReqHolder = this.G) != null) {
            tabComponentReqHolder.LIZ(str, function0, z);
        } else {
            function0.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final void UP0(final float f, final boolean z, final boolean z2) {
        LLIL("changeThemeWithProgress", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent$changeThemeWithProgress$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                boolean z3;
                Integer numValueOf;
                float f2 = f;
                if (f2 >= 0.0f && f2 <= 1.0f) {
                    if (f2 <= 0.5f) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z2 && (!C11JD.LIZ() || !Intrinsics.areEqual(((C782350Ufm) this.getViewModel()).a.getValue(), Boolean.valueOf(z3)))) {
                        ((C782350Ufm) this.getViewModel()).a.setValue(Boolean.valueOf(z3));
                    }
                    boolean z4 = !Intrinsics.areEqual(((C782350Ufm) this.getViewModel()).a.getValue(), Boolean.valueOf(z3));
                    MainBottomTabViewNew mainBottomTabViewNew = this.h;
                    if (mainBottomTabViewNew != null) {
                        float f3 = f;
                        int iLIZIZ = mainBottomTabViewNew.LIZIZ(true, false);
                        int iLIZIZ2 = mainBottomTabViewNew.LIZIZ(false, false);
                        numValueOf = Integer.valueOf(((int) (Color.blue(iLIZIZ) + ((Color.blue(iLIZIZ2) - Color.blue(iLIZIZ)) * f3) + 0.5f)) | (((int) ((Color.alpha(iLIZIZ) + ((Color.alpha(iLIZIZ2) - Color.alpha(iLIZIZ)) * f3)) + 0.5f)) << 24) | (((int) ((Color.red(iLIZIZ) + ((Color.red(iLIZIZ2) - Color.red(iLIZIZ)) * f3)) + 0.5f)) << 16) | (((int) ((Color.green(iLIZIZ) + ((Color.green(iLIZIZ2) - Color.green(iLIZIZ)) * f3)) + 0.5f)) << 8));
                    } else {
                        numValueOf = null;
                    }
                    MPFBottomTabComponent mPFBottomTabComponent = this;
                    boolean z5 = z;
                    mPFBottomTabComponent.F = true;
                    MainBottomTabViewNew mainBottomTabViewNew2 = mPFBottomTabComponent.h;
                    if (mainBottomTabViewNew2 != null) {
                        mainBottomTabViewNew2.LIZ(z3, z5, numValueOf);
                    }
                    mPFBottomTabComponent.F = false;
                    if (z4) {
                        mPFBottomTabComponent.LLILZ(Boolean.valueOf(z3));
                    }
                }
                return Unit.INSTANCE;
            }
        }, true);
    }

    @Override // X.InterfaceC1016603rV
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
        InterfaceC790530Usy interfaceC790530Usy = this.p;
        if (interfaceC790530Usy != null) {
            interfaceC790530Usy.LIZ(i, tabId);
        }
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final void ZD0(final String tabId, final C1FJ0 c1fj0, final int i) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchStage-");
        sb.append(tabId);
        LLIL(StringBuilderCache.release(sb), new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent$switchStage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                C1BWW c1bww;
                C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("switchStage: ");
                sb2.append(tabId);
                c2207811BMi.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb2));
                ViewParent viewParentLLILIL = this.LLILIL(tabId);
                if ((viewParentLLILIL instanceof C1BWW) && (c1bww = (C1BWW) viewParentLLILIL) != null) {
                    c1bww.LJIL(c1fj0, i);
                }
                return Unit.INSTANCE;
            }
        }, true);
    }

    public final boolean LLJILLL(String str, String str2, C2307681FEl c2307681FEl) {
        if (c2307681FEl == null) {
            HomeTabLottieMobHelper.LIZ(str2, "harm", str, "bottom_tab", HomeTabLottieMobHelper.LottieError.NO_OPERATION_CONFIG);
            return false;
        }
        if (!Intrinsics.areEqual(str, c2307681FEl.LIZ)) {
            HomeTabLottieMobHelper.LIZ(str2, "harm", str, "bottom_tab", HomeTabLottieMobHelper.LottieError.TAB_ID_UNMATCHED);
            return false;
        }
        List<String> list = c2307681FEl.LJIIIZ;
        if (list != null && list.contains("bottom_tab")) {
            return true;
        }
        HomeTabLottieMobHelper.LIZ(str2, "harm", str, "bottom_tab", HomeTabLottieMobHelper.LottieError.TAB_POSITION_UNMATCHED);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final Map<String, String> getExtraMobParams(String tabId, MainPageMobEvent event, C1BKW publicMobParams) {
        C1BN7 c1bn7;
        Map<String, String> mapLJLL;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
        C2207911BMs c2207911BMsLIZLLL = C2207911BMs.LIZLLL(this.e, tabId);
        if (c2207911BMsLIZLLL == null || (c1bn7 = c2207911BMsLIZLLL.LJI) == null || (mapLJLL = c1bn7.LJLL(event, publicMobParams)) == null) {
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
        LLIL(StringBuilderCache.release(sb), new ALambdaS24S1210000_46(this, tabId, num, z, 0), false);
    }

    public final void LLIILII(String toTab, boolean z, boolean z2) {
        View view;
        int i;
        C1BUP c1bup;
        if (this.l != null) {
            C2207911BMs rootNode = this.e;
            Intrinsics.checkNotNullParameter(rootNode, "rootNode");
            Intrinsics.checkNotNullParameter(toTab, "toTab");
            int size = ((ArrayList) rootNode.LIZJ).size();
            for (int i2 = 0; i2 < size; i2++) {
                C1BN7 c1bn7 = ((C2207911BMs) ((ArrayList) rootNode.LIZJ).get(i2)).LJI;
                if ((c1bn7 instanceof C1BUP) && (c1bup = (C1BUP) c1bn7) != null) {
                    c1bup.LJJJJZ(toTab, z, z2);
                }
            }
        }
        if (z) {
            View view2 = this.j;
            if (view2 != null) {
                FragmentActivity activity = getActivity();
                if (z2) {
                    i = R.color.Transparent;
                } else {
                    i = R.color.__res_0x7f06010d;
                }
                view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, i));
            }
        } else {
            View view3 = this.j;
            if (view3 != null) {
                view3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getActivity(), R.color.LineReverse2));
            }
        }
        if (C2248551Css.LIZIZ.LJ() && (view = this.j) != null) {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getActivity(), R.color.Transparent));
        }
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void showAnimation(String tabId, String bizId, C853280XSp c853280XSp) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showAnimation-");
        sb.append(tabId);
        LLIL(StringBuilderCache.release(sb), new ALambdaS42S2200000_25(this, tabId, bizId, c853280XSp, 0), false);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void showAnimation(C2307681FEl params, C853280XSp c853280XSp, InterfaceC2210841BXz interfaceC2210841BXz) {
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showAnimation-");
        sb.append(params.LIZ);
        LLIL(StringBuilderCache.release(sb), new ALambdaS163S0400000_46(params, this, c853280XSp, interfaceC2210841BXz, 8), false);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void updateTitle(final String str, final String str2, final Boolean bool, final boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateTitle-");
        sb.append(str);
        LLIL(StringBuilderCache.release(sb), new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent.updateTitle.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                LottieTask lottieTaskLIZ;
                C2210801BXv c2210801BXv;
                C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updateTitle: ");
                sb2.append(str);
                sb2.append(", ");
                sb2.append(str2);
                sb2.append(", ");
                sb2.append(bool);
                c2207811BMi.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb2));
                String str3 = str;
                boolean zBooleanValue = false;
                if (str3 != null && str3.length() != 0) {
                    if (!z) {
                        C2210801BXv c2210801BXv2 = this.z;
                        if (c2210801BXv2 != null && (lottieTaskLIZ = c2210801BXv2.LIZ(str)) != null && lottieTaskLIZ.LJ == 1 && (c2210801BXv = this.z) != null) {
                            c2210801BXv.LIZIZ(str);
                        }
                        C2307581FEb c2307581FEb = this.A;
                        if (c2307581FEb != null) {
                            c2307581FEb.LJFF(1, str);
                        }
                    }
                    MainTab mainTabLLILIL = this.LLILIL(str);
                    if (mainTabLLILIL != null) {
                        String str4 = str2;
                        Boolean bool2 = bool;
                        if (bool2 != null) {
                            zBooleanValue = bool2.booleanValue();
                        }
                        mainTabLLILIL.LJIJ(str4, zBooleanValue, z);
                    }
                } else {
                    c2207811BMi.LIZ("MPFBottomTabComponent", "updateTitle, tabId = null");
                }
                return Unit.INSTANCE;
            }
        }, false);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final boolean J21(final int i, final int i2, final String caller, final boolean z) {
        Intrinsics.checkNotNullParameter(caller, "caller");
        if (this.H) {
            return LLJI(i, i2, caller, z);
        }
        TabComponentReqHolder tabComponentReqHolder = this.G;
        if (tabComponentReqHolder != null) {
            tabComponentReqHolder.LIZ("setVisibility", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent$setVisibility$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    this.this$0.LLJI(i, i2, caller, z);
                    return Unit.INSTANCE;
                }
            }, false);
        }
        C2207811BMi.LIZIZ.LIZLLL("HsBottomTabVisibility", "[MPFBottomTabComponent]setVisibility delay, return false by default");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void showAnimation(String tabId, String bizId, C853280XSp c853280XSp, InterfaceC2210841BXz interfaceC2210841BXz) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showAnimation-");
        sb.append(tabId);
        LLIL(StringBuilderCache.release(sb), new ALambdaS22S2300000_25(this, tabId, bizId, c853280XSp, interfaceC2210841BXz, 0), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLILLIZIL(int r4, java.lang.Integer r5, java.lang.String r6, boolean r7) {
        /*
            r3 = this;
            X.1BUN r0 = com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachTakeoverBadgeHideInFrameworkAB.LIZ
            java.lang.String r2 = "BottomTab.hideRedPointOrBadge"
            X.1BXN r1 = X.C1BXN.LIZIZ
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachTakeoverBadgeHideInFrameworkAB.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.1BUN r0 = (X.C1BUN) r0
            boolean r0 = r1.D7(r0, r6, r7, r2)
            if (r0 == 0) goto L15
            return
        L15:
            if (r5 == 0) goto L63
            int r1 = r5.intValue()
            r0 = 2
            if (r1 != r0) goto L4f
            java.lang.String r1 = "NumberDot"
        L20:
            X.1BXW r0 = r3.y
            if (r0 == 0) goto L27
            r0.LJIIIIZZ(r4, r6, r1)
        L27:
            com.ss.android.ugc.aweme.homepage.ui.view.MainTab r2 = r3.LLILIL(r6)
            boolean r0 = r2 instanceof X.C1BW4
            if (r0 == 0) goto L4d
            X.1BW4 r2 = (X.C1BW4) r2
        L31:
            r1 = 0
            if (r2 == 0) goto L3d
            if (r5 == 0) goto L4b
            int r0 = r5.intValue()
        L3a:
            r2.LJIILL(r0)
        L3d:
            X.1BVO r0 = r3.o
            if (r0 == 0) goto L4a
            if (r5 == 0) goto L47
            int r1 = r5.intValue()
        L47:
            r0.LIZIZ(r1, r6)
        L4a:
            return
        L4b:
            r0 = 0
            goto L3a
        L4d:
            r2 = 0
            goto L31
        L4f:
            int r1 = r5.intValue()
            r0 = 1
            if (r1 != r0) goto L59
            java.lang.String r1 = "RedDot"
            goto L20
        L59:
            int r1 = r5.intValue()
            r0 = 3
            if (r1 != r0) goto L63
            java.lang.String r1 = "BadgeText"
            goto L20
        L63:
            java.lang.String r1 = ""
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent.LLILLIZIL(int, java.lang.Integer, java.lang.String, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LLJI(int i, int i2, String str, boolean z) {
        boolean zBooleanValue;
        Boolean boolLJIIJJI;
        MainBottomTabViewNew mainBottomTabViewNew = this.h;
        boolean z2 = false;
        if (mainBottomTabViewNew != null && (boolLJIIJJI = mainBottomTabViewNew.LJIIJJI(i, i2, z)) != null) {
            zBooleanValue = boolLJIIJJI.booleanValue();
        } else {
            zBooleanValue = false;
        }
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MPFBottomTabComponent caller:");
        sb.append(str);
        sb.append(" setVisibilityInner,resultVisibility: ");
        sb.append(getVisibility());
        sb.append(", callerVisibility: ");
        sb.append(i);
        sb.append(", callerPriority: ");
        sb.append(i2);
        sb.append(", resetLowerPriority: ");
        sb.append(z);
        c2207811BMi.LIZLLL("HsBottomTabVisibility", StringBuilderCache.release(sb));
        Boolean value = ((C782350Ufm) getViewModel()).b.getValue();
        Integer visibility = getVisibility();
        if (visibility != null && visibility.intValue() == 0) {
            z2 = true;
        }
        ((C782350Ufm) getViewModel()).b.setValue(Boolean.valueOf(z2));
        if (!Intrinsics.areEqual(value, Boolean.valueOf(z2))) {
            this.Q = str;
        }
        return zBooleanValue;
    }

    @Override // X.InterfaceC972880bJb
    public final void ec0(String str, String str2, String componentId, final Function1 callback, List list) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("verifyBadgeTextV2: ");
        sb.append("红点");
        sb.append(", \ttabId:");
        sb.append(str);
        sb.append(" \tbizId:");
        sb.append(str2);
        sb.append("\tcomponentId:");
        sb.append(componentId);
        c1buj.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb));
        C1BVS c1bvs = new C1BVS(str, str2, new C1790880wax("BottomTab.verifyBadgeTextV2"), "BadgeText", componentId, list, null);
        c1bvs.LJII = new InterfaceC2210491BWq() { // from class: X.1BWC
            @Override // X.InterfaceC2210491BWq
            public final void LIZ(int i, C2210191BVm c2210191BVm, C972920bJf mrVerifyResult) {
                Intrinsics.checkNotNullParameter(mrVerifyResult, "mrVerifyResult");
                callback.invoke(mrVerifyResult);
            }
        };
        C1BVM.LIZJ("bottom_bar", null, c1bvs);
    }

    @Override // X.InterfaceC972880bJb
    public final void Xm0(String str, String str2, String componentId, Function1 callback, List list) {
        String str3 = str2;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("verifyBadgeText: ");
        sb.append("红点");
        sb.append(", \ttabId:");
        sb.append(str);
        sb.append(" \tbizId:");
        sb.append(str3);
        sb.append("\tcomponentId:");
        sb.append(componentId);
        c1buj.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb));
        if (str == null) {
            C2210231BVq.LIZ(callback, 8, null, null, null, null, 28);
            return;
        }
        if (!TextUtils.isEmpty(str3)) {
            if (str3 == null) {
                str3 = "";
            }
        } else {
            str3 = str;
        }
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{str3, "bottom_bar"});
        C1BXY homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility();
        if (homeTabPzAbility != null) {
            homeTabPzAbility.iI0(str, componentId, listListOf, "BadgeText", list, new ALambdaS193S1200000_46(this, (MPFBottomTabComponent) "红点", (String) callback, (Function1<? super C972920bJf, Unit>) 1));
        } else {
            C2210231BVq.LIZIZ(callback, 0, null, "getHomeTabPzAbility null", 2);
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        C1BUP c1bup;
        String strTabId;
        C2210251BVs c2210251BVs;
        String strSc;
        super.run(i, state, bundle, c039g, z);
        String str = "";
        if (i == 201) {
            C2207811BMi.LIZIZ.LIZLLL("MPFBottomTabComponent", "onViewCreate");
            if (this.e.LIZLLL == null && ((Boolean) FixBottomCurNodeWhenRecreate.LIZ.getValue()).booleanValue()) {
                if (TextUtils.isEmpty(C0M1D.LIZ(getActivity()).sc())) {
                    strSc = "HOME";
                } else {
                    strSc = C0M1D.LIZ(getActivity()).sc();
                }
                C2207911BMs c2207911BMs = this.e;
                HashBiMap<String, String> hashBiMap = C2208711BPu.LIZ;
                if (strSc != null) {
                    str = strSc;
                }
                c2207911BMs.LIZLLL = C2207911BMs.LIZLLL(c2207911BMs, C2208711BPu.LIZIZ(str));
                return;
            }
            return;
        }
        if (i == 202) {
            C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDestroyView ");
            sb.append(this);
            c2207811BMi.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb));
            this.K = true;
            C1BQE c1bqe = this.x;
            if (c1bqe != null) {
                C2208361BOl.LJI(c1bqe);
            }
            C1BUG c1bug = this.E;
            if (c1bug != null) {
                c1bug.LIZLLL = true;
            }
            this.E = null;
            C999603ol c999603ol = this.q;
            if (c999603ol != null) {
                C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
                if (mPFTabChangeAbility != null) {
                    mPFTabChangeAbility.bH0(c999603ol.d);
                }
                ((LinkedHashMap) c999603ol.b).clear();
            }
            this.q = null;
            return;
        }
        if (i == 203) {
            LLIL("onCreate", new ALambdaS877S0100000_46(this, 770), false);
            return;
        }
        if (i == 204) {
            C2207811BMi.LIZIZ.LIZLLL("MPFBottomTabComponent", "onResume");
            LLIL("onResume", new ALambdaS877S0100000_46(this, 772), false);
            return;
        }
        if (i == 205) {
            C2207811BMi.LIZIZ.LIZLLL("MPFBottomTabComponent", "onPause");
            LLIL("onPause", new ALambdaS877S0100000_46(this, 771), false);
            return;
        }
        if (i == 206) {
            LLIL("onStop", new ALambdaS877S0100000_46(this, 773), false);
            return;
        }
        if (i == 207) {
            TabComponentReqHolder tabComponentReqHolder = this.G;
            if (tabComponentReqHolder != null) {
                ((ArrayList) tabComponentReqHolder.LIZJ).clear();
                tabComponentReqHolder.LIZLLL = true;
            }
            EventBusWrapper.unregister(this);
            C1BVE c1bve = this.l;
            if (c1bve != null) {
                C2207911BMs rootNode = this.e;
                Intrinsics.checkNotNullParameter(rootNode, "rootNode");
                int size = ((ArrayList) rootNode.LIZJ).size();
                for (int i2 = 0; i2 < size; i2++) {
                    C2207911BMs c2207911BMs2 = (C2207911BMs) ((ArrayList) rootNode.LIZJ).get(i2);
                    if (c2207911BMs2 != null) {
                        C1BN7 c1bn7 = c2207911BMs2.LJI;
                        if (c1bn7 == null || (strTabId = c1bn7.tabId()) == null) {
                            strTabId = "";
                        }
                        View tabView = c1bve.getTabView(strTabId);
                        if ((tabView instanceof C2210251BVs) && (c2210251BVs = (C2210251BVs) tabView) != null) {
                            c2210251BVs.setOperator(null);
                        }
                    }
                }
            }
            C2207811BMi c2207811BMi2 = C2207811BMi.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onDestroy, children:");
            sb2.append(this.e.LIZJ);
            c2207811BMi2.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb2));
            Iterator it = ((ArrayList) this.e.LIZJ).iterator();
            while (it.hasNext()) {
                C1BN7 c1bn72 = ((C2207911BMs) it.next()).LJI;
                if ((c1bn72 instanceof C1BUP) && (c1bup = (C1BUP) c1bn72) != null) {
                    c1bup.b.LJI(null);
                }
            }
            this.e.LJ("MPFBottomTabComponent_destroy");
            C1BVE c1bve2 = this.l;
            if (c1bve2 != null) {
                Collection<WeakReference<View>> collectionValues = c1bve2.LJFF.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                Iterator<T> it2 = collectionValues.iterator();
                while (it2.hasNext()) {
                    View view = (View) ((Reference) it2.next()).get();
                    if (view instanceof MainTab) {
                        ((C2210251BVs) ((MainTab) view)).h.LJIILLIIL();
                    }
                }
                c1bve2.LJFF.clear();
            }
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            c788130Up6.getClass();
            C788130Up6.LJIIIIZZ(InterfaceC2207741BMb.class, this);
            c788130Up6.getClass();
            C788130Up6.LJIIIIZZ(IHomeBottomTabAbility.class, this);
            this.f10371t.clear();
            this.w.clear();
            ((LinkedHashMap) this.u).clear();
            C1BXW c1bxw = this.y;
            if (c1bxw != null) {
                c1bxw.LJIIJ();
            }
            C2210801BXv c2210801BXv = this.z;
            if (c2210801BXv != null) {
                c2210801BXv.LIZJ();
            }
            C2307581FEb c2307581FEb = this.A;
            if (c2307581FEb != null) {
                c2307581FEb.LJI();
            }
            C2331708y8 c2331708y8 = this.C;
            if (c2331708y8 != null) {
                JobKt__JobKt.cancelChildren$default(c2331708y8.LIZIZ.getCoroutineContext(), (CancellationException) null, 1, (Object) null);
            }
            InterfaceC790530Usy interfaceC790530Usy = this.p;
            if (interfaceC790530Usy != null) {
                interfaceC790530Usy.onDestroy();
            }
            HomepageBottomSkinManager.LIZ.getClass();
            HomepageBottomSkinManager.LJ = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final void nJ0(final float f, final boolean z, final boolean z2, final boolean z3, final boolean z4, final boolean z5) {
        LLIL("changeThemeWhenPageScroll", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent$changeThemeWhenPageScroll$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                boolean z6;
                Integer numValueOf;
                float f2 = f;
                if (f2 >= 0.0f && f2 <= 1.0f) {
                    if (f2 <= 0.5f) {
                        z6 = z;
                    } else {
                        z6 = z2;
                    }
                    if (z5 && (!C11JD.LIZ() || !Intrinsics.areEqual(((C782350Ufm) this.getViewModel()).a.getValue(), Boolean.valueOf(z6)))) {
                        ((C782350Ufm) this.getViewModel()).a.setValue(Boolean.valueOf(z6));
                    }
                    boolean z7 = !Intrinsics.areEqual(((C782350Ufm) this.getViewModel()).a.getValue(), Boolean.valueOf(z6));
                    MainBottomTabViewNew mainBottomTabViewNew = this.h;
                    if (mainBottomTabViewNew != null) {
                        float f3 = f;
                        boolean z8 = z;
                        boolean z9 = z2;
                        boolean z10 = z3;
                        boolean z11 = z4;
                        int iLIZIZ = mainBottomTabViewNew.LIZIZ(z8, z10);
                        int iLIZIZ2 = mainBottomTabViewNew.LIZIZ(z9, z11);
                        numValueOf = Integer.valueOf(((int) (Color.blue(iLIZIZ) + ((Color.blue(iLIZIZ2) - Color.blue(iLIZIZ)) * f3) + 0.5f)) | (((int) ((Color.alpha(iLIZIZ) + ((Color.alpha(iLIZIZ2) - Color.alpha(iLIZIZ)) * f3)) + 0.5f)) << 24) | (((int) ((Color.red(iLIZIZ) + ((Color.red(iLIZIZ2) - Color.red(iLIZIZ)) * f3)) + 0.5f)) << 16) | (((int) ((Color.green(iLIZIZ) + ((Color.green(iLIZIZ2) - Color.green(iLIZIZ)) * f3)) + 0.5f)) << 8));
                    } else {
                        numValueOf = null;
                    }
                    MPFBottomTabComponent mPFBottomTabComponent = this;
                    boolean z12 = z3;
                    mPFBottomTabComponent.F = true;
                    MainBottomTabViewNew mainBottomTabViewNew2 = mPFBottomTabComponent.h;
                    if (mainBottomTabViewNew2 != null) {
                        mainBottomTabViewNew2.LIZ(z6, z12, numValueOf);
                    }
                    mPFBottomTabComponent.F = false;
                    if (z7) {
                        mPFBottomTabComponent.LLILZ(Boolean.valueOf(z6));
                    }
                    if (((Boolean) HpVpBottomTabColorOpt.LIZ.getValue()).booleanValue()) {
                        this.LLILL(z6, false);
                    }
                }
                return Unit.INSTANCE;
            }
        }, true);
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
        sb.append("verifyRedPointV2: ");
        sb.append(num);
        sb.append(", \ttabId:");
        sb.append(tabId);
        sb.append(" \tbizId:");
        sb.append(bizId);
        sb.append("\tcomponentId:");
        sb.append(componentId);
        c1buj.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb));
        C1790880wax c1790880wax = new C1790880wax("BottomTab.verifyRedPointV2");
        if (num != null && num.intValue() > 0) {
            str = "NumberDot";
        } else {
            str = "RedDot";
        }
        C1BVS c1bvs = new C1BVS(tabId, bizId, c1790880wax, str, componentId, list, null);
        c1bvs.LJII = new InterfaceC2210491BWq() { // from class: X.1BWB
            @Override // X.InterfaceC2210491BWq
            public final void LIZ(int i, C2210191BVm c2210191BVm, C972920bJf mrVerifyResult) {
                Intrinsics.checkNotNullParameter(mrVerifyResult, "mrVerifyResult");
                callback.invoke(mrVerifyResult);
            }
        };
        C1BVM.LIZJ("bottom_bar", null, c1bvs);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void showRedPointSync(final String tabId, final Integer num, final String bizId, final String componentId, final Function1<? super Integer, Unit> function1, C853280XSp c853280XSp) {
        final C853280XSp c853280XSp2 = c853280XSp;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        if (c853280XSp2 == null) {
            c853280XSp2 = new C853280XSp(null, null, null, null, 15);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showRedPointSync-");
        sb.append(tabId);
        sb.append('-');
        sb.append(num);
        LLIL(StringBuilderCache.release(sb), new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent.showRedPointSync.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:21:0x00a9  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x0140  */
            /* JADX WARN: Type inference failed for: r1v13, types: [T, java.lang.String] */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                /*
                    Method dump skipped, instructions count: 410
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent.C2431271.invoke():java.lang.Object");
            }
        }, false);
    }

    @Override // X.InterfaceC972880bJb
    public final void cr0(String tabId, Integer num, String bizId, String componentId, Function1<? super C972920bJf, Unit> callback, List<C1790480waJ> list) {
        String str;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("verifyRedPoint: ");
        sb.append(num);
        sb.append(", \ttabId:");
        sb.append(tabId);
        sb.append(" \tbizId:");
        sb.append(bizId);
        sb.append("\tcomponentId:");
        sb.append(componentId);
        c1buj.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(bizId)) {
            bizId = tabId;
        }
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{bizId, "bottom_bar"});
        if (num != null && num.intValue() > 0) {
            str = "NumberDot";
        } else {
            str = "RedDot";
        }
        C1BXY homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility();
        if (homeTabPzAbility != null) {
            homeTabPzAbility.iI0(tabId, componentId, listListOf, str, list, new ALambdaS355S0300000_46(this, (MPFBottomTabComponent) num, (Integer) callback, (Function1<? super C972920bJf, Unit>) 1));
        } else {
            C2210231BVq.LIZIZ(callback, 0, null, "getHomeTabPzAbility null", 2);
        }
    }

    public final int LLIZ(String str, String str2, String str3, String str4, C853280XSp c853280XSp, C1791600wc7 c1791600wc7, C1758680vl1 c1758680vl1) {
        boolean z;
        C1BW4 c1bw4;
        int i;
        C1BW4 c1bw42;
        String str5 = str3;
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || StringsKt__StringsKt.isBlank(str2) || (c1791600wc7 != null && c1791600wc7.LIZ())) {
            ViewParent viewParentLLILIL = LLILIL(str);
            if ((viewParentLLILIL instanceof C1BW4) && (c1bw4 = (C1BW4) viewParentLLILIL) != null) {
                c1bw4.LJIIL(0, c1758680vl1);
            }
        } else {
            ViewParent viewParentLLILIL2 = LLILIL(str);
            if ((viewParentLLILIL2 instanceof C1BW4) && (c1bw42 = (C1BW4) viewParentLLILIL2) != null) {
                c1bw42.LJII(str2, c1758680vl1);
            }
        }
        int badgeStyle = getBadgeStyle(str);
        if (badgeStyle != 0) {
            String str6 = "";
            if (badgeStyle != 1) {
                if (badgeStyle != 3) {
                    if (TextUtils.isEmpty(str2)) {
                        return 0;
                    }
                } else {
                    C1BVO c1bvo = this.o;
                    if (c1bvo == null) {
                        return 0;
                    }
                    if (str5 == null) {
                        str5 = "";
                    }
                    if (str2 != null) {
                        str6 = str2;
                    }
                    c1bvo.LIZ(str, str5, 3, str4, str6, "", c853280XSp, 0, false, getBadgeBackgroundStyle(str));
                    return 0;
                }
            } else {
                C1BVO c1bvo2 = this.o;
                if (c1bvo2 != null) {
                    if (str5 != null) {
                        str6 = str5;
                    }
                    if (c1791600wc7 != null && c1791600wc7.LIZ()) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    c1bvo2.LIZ(str, str6, 1, str4, "", "", c853280XSp, i, false, getBadgeBackgroundStyle(str));
                }
            }
            return 1;
        }
        return 2;
    }

    public final int LLJ(String str, Integer num, String str2, String str3, C853280XSp c853280XSp, C1791600wc7 c1791600wc7, C1758680vl1 c1758680vl1) {
        Integer num2;
        int i;
        int i2;
        C1BW4 c1bw4;
        int iIntValue;
        if (c1791600wc7 != null && c1791600wc7.LIZ() && num != null && num.intValue() > 0) {
            num2 = 0;
        } else {
            num2 = num;
        }
        ViewParent viewParentLLILIL = LLILIL(str);
        if ((viewParentLLILIL instanceof C1BW4) && (c1bw4 = (C1BW4) viewParentLLILIL) != null) {
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = 0;
            }
            c1bw4.LJIIL(iIntValue, c1758680vl1);
        }
        int badgeStyle = getBadgeStyle(str);
        if (badgeStyle != 0) {
            if (badgeStyle != 2) {
                if (num != null && num.intValue() > 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                C1BVO c1bvo = this.o;
                if (c1bvo != null) {
                    if (c1791600wc7 != null && c1791600wc7.LIZ() && i == 1) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    c1bvo.LIZ(str, str2, 1, str3, "", "", c853280XSp, i2, false, getBadgeBackgroundStyle(str));
                }
                return i;
            }
            C1BVO c1bvo2 = this.o;
            if (c1bvo2 == null) {
                return 0;
            }
            c1bvo2.LIZ(str, str2, 2, str3, "", String.valueOf(num2), c853280XSp, 0, false, getBadgeBackgroundStyle(str));
            return 0;
        }
        return 2;
    }

    public final int LLJIJIL(String str, String str2, String str3, String str4, C853280XSp c853280XSp, C1758680vl1 c1758680vl1, List<C1790480waJ> list) {
        String string;
        String str5;
        BadgeTask badgeTaskLIZLLL;
        C1791600wc7 c1791600wc7LJIILL;
        C1BXW c1bxw;
        Map<String, Object> map;
        String strHo0 = str4;
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showBadgeText: ");
        sb.append(str2);
        sb.append(", \ttabId:");
        sb.append(str);
        sb.append(" \tbizId:");
        sb.append(str3);
        sb.append("\tcomponentId:");
        sb.append(strHo0);
        sb.append("\textarMobParams:");
        if (c853280XSp != null && (map = c853280XSp.LIZ) != null) {
            string = map.toString();
        } else {
            string = null;
        }
        sb.append(string);
        c1buj.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb));
        if (str == null) {
            return 2;
        }
        if (!TextUtils.isEmpty(str3)) {
            str5 = str3;
        } else {
            str5 = str;
        }
        if (str5 == null) {
            str5 = "";
        }
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{str5, "bottom_bar"});
        if (TextUtils.isEmpty(strHo0)) {
            C1BXY homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility();
            if (homeTabPzAbility == null || (strHo0 = homeTabPzAbility.Ho0(1, str5)) == null) {
                strHo0 = "";
            }
            if (HomeGuideDefaultCidReport.LIZ()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MPFBottomTabComponent-showBadgeText-");
                sb2.append(str5);
                Ensure.ensureNotReachHereWithLogType("PizzaException", new RuntimeException(StringBuilderCache.release(sb2)), "TabBadgeTextGuide#DefaultCid");
            }
            if (HomeRejectDefaultDotComponentAB.LIZ(str)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("reject empty id dot: ");
                sb3.append(str2);
                sb3.append(", \ttabId:");
                sb3.append(str);
                sb3.append(" \tbizId:");
                sb3.append(str3);
                sb3.append('\t');
                c1buj.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb3));
                InterfaceC2306861FBh interfaceC2306861FBh = HomepageGuideComponentMobHelper.LIZ;
                HomepageGuideComponentMobHelper.LJIIIIZZ(1, str, str3, str2);
                return 2;
            }
        }
        if (this.y != null) {
            badgeTaskLIZLLL = C1BXW.LIZLLL(str, strHo0, str3, "BadgeText", listListOf, c853280XSp, list);
        } else {
            badgeTaskLIZLLL = null;
        }
        C1BXW c1bxw2 = this.y;
        if (c1bxw2 != null) {
            c1791600wc7LJIILL = c1bxw2.LJIILL(str, badgeTaskLIZLLL);
            if (c1791600wc7LJIILL != null && !c1791600wc7LJIILL.LJ()) {
                return 2;
            }
        } else {
            c1791600wc7LJIILL = null;
        }
        C1BXW c1bxw3 = this.y;
        if (c1bxw3 != null) {
            c1bxw3.LJIIIZ(4, str, "");
        }
        c853280XSp.LJ = C1BVM.LIZ(this, str, strHo0, "BadgeText", str2, null);
        int iLLIZ = LLIZ(str, str2, str3, strHo0, c853280XSp, c1791600wc7LJIILL, c1758680vl1);
        if (iLLIZ != 2 && (c1bxw = this.y) != null) {
            c1bxw.LJIILJJIL(str, badgeTaskLIZLLL);
        }
        return iLLIZ;
    }

    public final int LLJILJIL(String str, Integer num, String str2, String str3, C853280XSp c853280XSp, C1758680vl1 c1758680vl1, List<C1790480waJ> list) {
        String string;
        String str4;
        String str5;
        BadgeTask badgeTaskLIZLLL;
        C1791600wc7 c1791600wc7LJIILL;
        C1BXW c1bxw;
        String str6;
        Map<String, Object> map;
        String strHo0 = str3;
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showRedPoint: ");
        sb.append(num);
        sb.append(", \ttabId:");
        sb.append(str);
        sb.append(" \tbizId:");
        sb.append(str2);
        sb.append("\tcomponentId:");
        sb.append(strHo0);
        sb.append("\textarMobParams:");
        if (c853280XSp != null && (map = c853280XSp.LIZ) != null) {
            string = map.toString();
        } else {
            string = null;
        }
        sb.append(string);
        c1buj.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(str2)) {
            str4 = str2;
        } else {
            str4 = str;
        }
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{str4, "bottom_bar"});
        if (TextUtils.isEmpty(strHo0)) {
            C1BXY homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility();
            if (homeTabPzAbility == null || (strHo0 = homeTabPzAbility.Ho0(1, str4)) == null) {
                strHo0 = "";
            }
            if (HomeGuideDefaultCidReport.LIZ()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MPFBottomTabComponent-showRedPoint-");
                sb2.append(str4);
                RuntimeException runtimeException = new RuntimeException(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                if (num != null && num.intValue() > 0) {
                    str6 = "TabNumDotGuide";
                } else {
                    str6 = "TabDotGuide";
                }
                sb3.append(str6);
                sb3.append("#DefaultCid");
                Ensure.ensureNotReachHereWithLogType("PizzaException", runtimeException, StringBuilderCache.release(sb3));
            }
            if (HomeRejectDefaultDotComponentAB.LIZ(str)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("reject empty id dot: ");
                sb4.append(num);
                sb4.append(", \ttabId:");
                sb4.append(str);
                sb4.append(" \tbizId:");
                sb4.append(str2);
                sb4.append('\t');
                c1buj.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb4));
                HomepageGuideComponentMobHelper.LJIIIIZZ(1, str, str2, "");
                return 2;
            }
        }
        if (num != null && num.intValue() > 0) {
            str5 = "NumberDot";
        } else {
            str5 = "RedDot";
        }
        if (this.y != null) {
            badgeTaskLIZLLL = C1BXW.LIZLLL(str, strHo0, str2, str5, listListOf, c853280XSp, list);
        } else {
            badgeTaskLIZLLL = null;
        }
        C1BXW c1bxw2 = this.y;
        if (c1bxw2 != null) {
            c1791600wc7LJIILL = c1bxw2.LJIILL(str, badgeTaskLIZLLL);
            if (c1791600wc7LJIILL != null && !c1791600wc7LJIILL.LJ()) {
                return 2;
            }
        } else {
            c1791600wc7LJIILL = null;
        }
        C1BXW c1bxw3 = this.y;
        if (c1bxw3 != null) {
            c1bxw3.LJIIIZ(4, str, "");
        }
        c853280XSp.LJ = C1BVM.LIZ(this, str, strHo0, str5, null, num);
        int iLLJ = LLJ(str, num, str2, strHo0, c853280XSp, c1791600wc7LJIILL, c1758680vl1);
        if (iLLJ != 2 && (c1bxw = this.y) != null) {
            c1bxw.LJIILJJIL(str, badgeTaskLIZLLL);
        }
        return iLLJ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility
    public final void C20(boolean z, FTDSimpleUser fTDSimpleUser, String str, C2253991D3y c2253991D3y, String str2, String componentId, C853280XSp c853280XSp, boolean z2) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeAvatar-");
        sb.append(z);
        sb.append('-');
        sb.append(str);
        LLIL(StringBuilderCache.release(sb), new ALambdaS0S3420000_46(str, z, this, fTDSimpleUser, c2253991D3y, z2, str2, componentId, c853280XSp, 0), false);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void changeAvatar(boolean z, String str, SimpleUser simpleUser, InterfaceC2308021FFt interfaceC2308021FFt, String str2, String componentId, C853280XSp c853280XSp, boolean z2) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeAvatar-");
        sb.append(z);
        sb.append('-');
        sb.append(str);
        LLIL(StringBuilderCache.release(sb), new ALambdaS0S3420000_46(str, z, this, simpleUser, interfaceC2308021FFt, z2, str2, componentId, c853280XSp, 1), false);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void showBadgeText(String str, String str2, String str3, String componentId, Function1<? super Integer, Unit> function1, C853280XSp c853280XSp, C1758680vl1 c1758680vl1, List<C1790480waJ> list) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showBadgeText-");
        sb.append(str);
        sb.append('-');
        sb.append(str2);
        LLIL(StringBuilderCache.release(sb), new ALambdaS1S4500000_46(c853280XSp, (C853280XSp) str, (String) this, (MPFBottomTabComponent) str2, str3, componentId, (String) c1758680vl1, (C1758680vl1) list, (List<C1790480waJ>) function1, (Function1<? super Integer, Unit>) 0), false);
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
        LLIL(StringBuilderCache.release(sb), new ALambdaS1S4500000_46(str, (String) this, (MPFBottomTabComponent) str2, str3, componentId, (String) guideComponentParams, (C853280XSp) c1758680vl1, (C1758680vl1) list, (List<C1790480waJ>) function1, (Function1<? super Integer, Unit>) 1), false);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon
    public final void showBadgeTextV2(String str, String str2, String str3, String componentId, Function1<? super Integer, Unit> function1, C853280XSp guideComponentParams, C1758680vl1 c1758680vl1, List<C1790480waJ> list) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(guideComponentParams, "guideComponentParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showBadgeTextV2-");
        sb.append(str);
        sb.append('-');
        sb.append(str2);
        LLIL(StringBuilderCache.release(sb), new ALambdaS1S4500000_46(str2, str, str3, componentId, (String) guideComponentParams, (C853280XSp) this, (MPFBottomTabComponent) function1, (Function1<? super Integer, Unit>) list, (List<C1790480waJ>) c1758680vl1, (C1758680vl1) 2), false);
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
        LLIL(StringBuilderCache.release(sb), new ALambdaS3S3600000_46(num, (Integer) str, str2, componentId, (String) guideComponentParams, (C853280XSp) this, (MPFBottomTabComponent) function1, (Function1<? super Integer, Unit>) list, (List<C1790480waJ>) c1758680vl1, (C1758680vl1) 2), false);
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
        LLIL(StringBuilderCache.release(sb), new ALambdaS3S3600000_46(c853280XSp, (C853280XSp) tabId, (String) this, (MPFBottomTabComponent) num, (Integer) bizId, componentId, (String) c1758680vl1, (C1758680vl1) list, (List<C1790480waJ>) function1, (Function1<? super Integer, Unit>) 0), false);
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
        LLIL(StringBuilderCache.release(sb), new ALambdaS3S3600000_46(tabId, (String) this, (MPFBottomTabComponent) num, (Integer) bizId, componentId, (String) guideComponentParams, (C853280XSp) c1758680vl1, (C1758680vl1) list, (List<C1790480waJ>) function1, (Function1<? super Integer, Unit>) 1), false);
    }
}
