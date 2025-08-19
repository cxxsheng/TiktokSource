package com.ss.android.ugc.aweme.search.activity;

import X.AbstractC1170380gS9;
import X.C0G0D;
import X.C0L1M;
import X.C0O2W;
import X.C0QLV;
import X.C0XIN;
import X.C0Y0B;
import X.C0YD7;
import X.C0YDX;
import X.C0YR2;
import X.C0YR4;
import X.C0YXN;
import X.C0Z83;
import X.C0Z8G;
import X.C0Z8L;
import X.C0Z8X;
import X.C0ZD8;
import X.C1162700gFl;
import X.C1162760gFr;
import X.C1162770gFs;
import X.C1162790gFu;
import X.C1163630gHG;
import X.C1163990gHq;
import X.C1164640gIt;
import X.C1165660gKX;
import X.C1165780gKj;
import X.C1166380gLh;
import X.C1167600gNf;
import X.C1167880gO7;
import X.C1167910gOA;
import X.C1168060gOP;
import X.C1168120gOV;
import X.C1168130gOW;
import X.C1168140gOX;
import X.C1168380gOv;
import X.C1168440gP1;
import X.C1169910gRO;
import X.C1170200gRr;
import X.C1170210gRs;
import X.C1170220gRt;
import X.C1170410gSC;
import X.C1170500gSL;
import X.C1170690gSe;
import X.C1170830gSs;
import X.C1172620gVl;
import X.C1175810gau;
import X.C1176270gbe;
import X.C1178020geT;
import X.C1178410gf6;
import X.C1178420gf7;
import X.C1178480gfD;
import X.C1178550gfK;
import X.C1178580gfN;
import X.C1178590gfO;
import X.C1178600gfP;
import X.C1178640gfT;
import X.C1179530ggu;
import X.C1181120gjT;
import X.C1181340gjp;
import X.C1185200gq3;
import X.C1185610gqi;
import X.C1186070grS;
import X.C1189670gxG;
import X.C1190960gzL;
import X.C1212390hXu;
import X.C1212510hY6;
import X.C1217930hgq;
import X.C1220930hlg;
import X.C1320800kMl;
import X.C135L;
import X.C1384500m1V;
import X.C1413505Yk;
import X.C1697090u9g;
import X.C19591911eE;
import X.C1IUN;
import X.C200060139j;
import X.C211500kw;
import X.C212600l7;
import X.C21403518ik;
import X.C2234501CQz;
import X.C2329561G0p;
import X.C2397761Imx;
import X.C331701Ai;
import X.C335701Bw;
import X.C677230Qac;
import X.C8398039t;
import X.C860380XiL;
import X.C860960XjH;
import X.C870190XyA;
import X.C877460YNp;
import X.C878160YQh;
import X.C879910YXa;
import X.C886210Yiu;
import X.C888000Yln;
import X.C895310Yxa;
import X.C898920Z8d;
import X.C898930Z8e;
import X.C900800ZFj;
import X.InterfaceC1017790cU2;
import X.InterfaceC1162440gFL;
import X.InterfaceC1170510gSM;
import X.InterfaceC1176160gbT;
import X.InterfaceC1178470gfC;
import X.InterfaceC1178520gfH;
import X.InterfaceC1181330gjo;
import X.InterfaceC1212400hXv;
import X.InterfaceC1220940hlh;
import X.InterfaceC1992507kW;
import X.InterfaceC714370RtQ;
import Y.ACallableS406S0100000_19;
import Y.ACallableS413S0100000_26;
import Y.ARunnableS352S0100000_16;
import Y.ARunnableS359S0100000_23;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.ILiveVideoFloatWindowService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.api.TriggerCloseHalfType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.gyf.barlibrary.ImmersionBar;
import com.optimize.statistics.FrescoMonitor;
import com.optimize.statistics.IMonitorHookV2;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdHAREnableExperiment;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.bullet.SearchBulletRegister;
import com.ss.android.ugc.aweme.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.bullet.transcode.ab.SearchBulletBidRegisterOptimizeExperiment;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commercialize.depend.CommercialFlowFeedDependImpl;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdStackInfo;
import com.ss.android.ugc.aweme.commercialize.search.viewmodel.SearchAdEggViewModel;
import com.ss.android.ugc.aweme.commercialize.service.SearchAdLoadMoreParamsService;
import com.ss.android.ugc.aweme.commercialize.setting.SearchAdDebugInfoControlEnable;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.absettings.AddLifeLiveTabExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchPreloadBulletCoreExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchResultParamManagerExperiment;
import com.ss.android.ugc.aweme.discover.commodity.helper.CommodityHasMoreTabHelper;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.StayEnterSearchViewModel;
import com.ss.android.ugc.aweme.discover.net.SearchNetPriorityExperiment;
import com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.mob.MobForAmpleShowManager;
import com.ss.android.ugc.aweme.discover.viewmodel.InterceptTouchEventViewModel;
import com.ss.android.ugc.aweme.entertainment.ab.MobExp;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomBarMobHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.SearchTabLifeMallSettings;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import com.ss.android.ugc.aweme.helper.imagex.preconnect.SearchImagePreConnectHelper;
import com.ss.android.ugc.aweme.helper.mermory.activity.SearchActivityInfoMonitorSettings;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.local_test.services.ButtonBuilder;
import com.ss.android.ugc.aweme.local_test.services.IPanelController;
import com.ss.android.ugc.aweme.local_test.services.ISearchInfoView;
import com.ss.android.ugc.aweme.local_test.services.PanelItemInfo;
import com.ss.android.ugc.aweme.local_test.services.SwitchBuilder;
import com.ss.android.ugc.aweme.local_test.services.search.memoryleak.SearchMemoryLeakHelperService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.api.SmartHARService;
import com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService;
import com.ss.android.ugc.aweme.national_task_impl.NationalTaskServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.playlet.mob.SeriesMobParams;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.IByteSyncInitService;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptAB;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptEdgeConfigAB;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptimize;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchExperienceOptExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchInfoViewEnable;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchKeyboardAutoHideExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchStartupPerfOptExperiment;
import com.ss.android.ugc.aweme.search.api.appwidget.SearchWidgetKevaHelper;
import com.ss.android.ugc.aweme.search.api.mob.SearchWidgetPerformanceMobEvent;
import com.ss.android.ugc.aweme.search.back.SearchBackServiceImpl;
import com.ss.android.ugc.aweme.search.bytesync.BytesyncStreamDataManager;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.gson.BusinessTypeAdapterFactoryDelegate;
import com.ss.android.ugc.aweme.search.helper.SharedCollectStatusHelper;
import com.ss.android.ugc.aweme.search.mob.EnterSearchMobEvent;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultSessionFinishMobEvent;
import com.ss.android.ugc.aweme.search.model.FilterSettingsModel;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.performance.SearchAsyncInflater;
import com.ss.android.ugc.aweme.search.performance.SearchInflaterMonitorAB;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.aweme.search.swipeback.SearchPageSlideTool;
import com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBackViewModel;
import com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseActivity;
import com.ss.android.ugc.aweme.search.swipeback.SwipeBackLayout;
import com.ss.android.ugc.aweme.search.tasks.When;
import com.ss.android.ugc.aweme.search.util.CommentSuggestWordMap;
import com.ss.android.ugc.aweme.search.util.SearchMixFeedMobHelper;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.android.ugc.aweme.search.utils.SearchTestEnv;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.service.PerfServiceImpl;
import com.ss.android.ugc.aweme.service.lite.ISearchGoldService;
import com.ss.android.ugc.aweme.services.ByteSyncInitServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.settings.OrderCenterTabSettings;
import com.ss.android.ugc.aweme.settings.SearchMemoryMonitorSettings;
import com.ss.android.ugc.aweme.settings.SearchResultActivityAudioFocusSettings;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.tools.tools.SearchIntentParamOptHelper;
import com.ss.android.ugc.aweme.utils.ActivityRecordHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.aweme.utils.SearchResultActivityStack;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.ALambdaS117S0110000_1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.ALambdaS963S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class SearchResultActivity extends SearchSwipeBaseActivity implements C0QLV, C0L1M, C0XIN, InterfaceC1181330gjo, InterfaceC1178470gfC, InterfaceC1162440gFL {
    public static boolean L;
    public static int M;
    public int A;
    public Integer B;
    public boolean C;
    public final C1185200gq3 D;
    public final Lazy E;
    public C1189670gxG F;
    public final List<InterfaceC1178520gfH> G;
    public final CopyOnWriteArrayList<InterfaceC1178520gfH> H;
    public C1220930hlg I;

    /* renamed from: J, reason: collision with root package name */
    public long f11987J;
    public final Lazy K;
    public SearchResultParam c;
    public long f;

    /* renamed from: t, reason: collision with root package name */
    public ActivityResultListener f11989t;
    public final C1185610gqi u;
    public final SearchMemoryLeakHelperService v;
    public final C1186070grS w;
    public C1178590gfO x;
    public boolean y;
    public boolean z;
    public String d = "";
    public String e = "";
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 450));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 457));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 454));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 817));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS857S0100000_26(this, 452));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 816));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11988m = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 814));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 815));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 453));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 818));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 451));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 455));
    public final List<InterfaceC714370RtQ> s = new ArrayList();

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public final boolean enableUIRefreshMonitor() {
        return true;
    }

    public int getLayoutId() {
        return R.layout.__res_0x7f0d2ec1;
    }

    static {
        ActivityRecordHelper.Companion.init();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        E4(true, false);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
        C1186070grS c1186070grS = this.w;
    }

    private final StayEnterSearchViewModel k4() {
        return (StayEnterSearchViewModel) this.k.getValue();
    }

    private final C1165660gKX n4() {
        SearchResultFragment searchResultFragmentO4 = o4();
        if (searchResultFragmentO4 != null) {
            return searchResultFragmentO4.QW();
        }
        return null;
    }

    @Override // X.InterfaceC1181330gjo
    public final C0YD7 C1() {
        return (C0YD7) this.l.getValue();
    }

    @Override // X.C0QLV
    public final InterfaceC1017790cU2 getInflater() {
        return (InterfaceC1017790cU2) this.K.getValue();
    }

    @Override // X.InterfaceC1181330gjo
    public final SearchResultParam h2() {
        SearchResultFragment searchResultFragmentO4 = o4();
        if (searchResultFragmentO4 != null) {
            return searchResultFragmentO4.LJJ();
        }
        return null;
    }

    public final SearchIntermediateViewModel j4() {
        return (SearchIntermediateViewModel) this.g.getValue();
    }

    @Override // android.app.Activity
    public final void onEnterAnimationComplete() {
        boolean zPush = SceneContextTracker.push(this, "onEnterAnimationComplete", "activity");
        super.onEnterAnimationComplete();
        SceneContextTracker.pop(zPush);
    }

    public final SearchSwipeBackViewModel r4() {
        return (SearchSwipeBackViewModel) this.p.getValue();
    }

    @Override // X.InterfaceC1181330gjo
    public final void F3() {
        if (NewHubbleHomePageSearchPlan.LIZ()) {
            return;
        }
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("container");
        if (fragmentFindFragmentByTag instanceof SearchResultFragment) {
            ((SearchResultFragment) fragmentFindFragmentByTag).C2 = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity
    public final boolean enableAudioFocusIntercept() {
        Lazy lazy = SearchResultActivityAudioFocusSettings.LIZ;
        if (((Boolean) SearchResultActivityAudioFocusSettings.LIZ.getValue()).booleanValue()) {
            return false;
        }
        return super.enableAudioFocusIntercept();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        AssetManager assetManagerLIZIZ = C1220930hlg.LIZIZ(this.I);
        if (assetManagerLIZIZ != null) {
            return assetManagerLIZIZ;
        }
        AssetManager assets = super.getAssets();
        Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
        return assets;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        Resources resourcesLIZLLL = C1220930hlg.LIZLLL(this.I);
        if (resourcesLIZLLL != null) {
            return resourcesLIZLLL;
        }
        Resources resources = super.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return resources;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme themeLJ = C1220930hlg.LJ(this.I);
        if (themeLJ != null) {
            return themeLJ;
        }
        Resources.Theme theme = super.getTheme();
        Intrinsics.checkNotNullExpressionValue(theme, "getTheme(...)");
        return theme;
    }

    public final SearchResultFragment o4() {
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("container");
        if (fragmentFindFragmentByTag instanceof SearchResultFragment) {
            return (SearchResultFragment) fragmentFindFragmentByTag;
        }
        return null;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public void setStatusBarColor() {
        Intrinsics.checkNotNullParameter(this, "activity");
        StatusBarUtils.setTransparent(this);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!C0Z8X.LIZ(this));
        immersionBarWith.navigationBarColor(R.color.__res_0x7f06013d);
        immersionBarWith.init();
    }

    public final SearchEnterParam l4() {
        boolean zLJJIIZ;
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null) {
            zLJJIIZ = ecommerceServiceLIZIZ.LJJIIZ(this);
        } else {
            zLJJIIZ = false;
        }
        if (SearchResultParamManagerExperiment.LIZ() && !zLJJIIZ) {
            return ((C1172620gVl) this.r.getValue()).al1();
        }
        SearchResultParam searchResultParam = this.c;
        if (searchResultParam != null) {
            return searchResultParam.getSearchEnterParam();
        }
        return null;
    }

    public final SearchResultParam q4() {
        boolean zLJJIIZ;
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null) {
            zLJJIIZ = ecommerceServiceLIZIZ.LJJIIZ(this);
        } else {
            zLJJIIZ = false;
        }
        if (SearchResultParamManagerExperiment.LIZ() && !zLJJIIZ) {
            return ((C1172620gVl) this.r.getValue()).Zk1();
        }
        return this.c;
    }

    @Override // X.InterfaceC1181330gjo
    public final String r3() {
        if (j4().Dl1()) {
            return "result";
        }
        if (j4().Cl1()) {
            return "middle";
        }
        if (j4().El1()) {
            return "sug";
        }
        return null;
    }

    @Override // X.InterfaceC1181330gjo
    public final String v() {
        if (j4().Fl1()) {
            return "result";
        }
        if (j4().Bl1()) {
            return "middle";
        }
        if (j4().Gl1()) {
            return "sug";
        }
        return null;
    }

    public final void F4() {
        if (this.y) {
            return;
        }
        if (!C1170410gSC.LIZ) {
            C1170410gSC.LIZIZ = LiveOuterService.LLLLLLIL().isLiveAvailable();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("live plugin : ");
            sb.append(C1170410gSC.LIZIZ);
            C1181120gjT.LIZ("gongcong", StringBuilderCache.release(sb));
            C1165780gKj.LJFF(null);
            C1170410gSC.LIZ = true;
        }
        if (ServiceManagerExt.getOrNull(IMusicExternalService.class) != null) {
            C1178590gfO c1178590gfO = new C1178590gfO(this);
            MusicPlayHelper musicPlayHelper = (MusicPlayHelper) ViewModelProviders.of(this).get(MusicPlayHelper.class);
            c1178590gfO.LIZIZ = musicPlayHelper;
            musicPlayHelper.h.observe(this, c1178590gfO.LJ, false);
            this.x = c1178590gfO;
        }
        if (SearchBackGestureOptAB.LJ(this)) {
            C1165780gKj.LJFF(this);
        } else {
            C1165780gKj.LJFF(null);
        }
        this.y = true;
    }

    public void J4() {
        boolean z;
        int i;
        Integer numValueOf;
        Integer numValueOf2;
        SearchEnterParam searchEnterParamL4 = l4();
        int i2 = 1;
        if (searchEnterParamL4 != null && searchEnterParamL4.getCloseLastActFadeAnim()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2;
        } else {
            i = 0;
        }
        if (SearchExperienceOptExperiment.LIZ(1)) {
            overridePendingTransition(0, 0);
            return;
        }
        SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(this).a;
        if (searchEnterParam != null && (numValueOf2 = Integer.valueOf(searchEnterParam.getCloseTransition())) != null && (numValueOf2.intValue() == 2 || numValueOf2.intValue() == 4)) {
            return;
        }
        SearchEnterParam searchEnterParam2 = C1168140gOX.LJIJI(this).a;
        if (searchEnterParam2 == null || (numValueOf = Integer.valueOf(searchEnterParam2.getCloseTransition())) == null || numValueOf.intValue() != 5) {
            i2 = i;
        }
        C0O2W.LIZ(i2, this, false);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        C1168380gOv c1168380gOv = C1168440gP1.LIZIZ;
        if (c1168380gOv != null) {
            c1168380gOv.LJIILLIIL = System.currentTimeMillis();
        }
        Set<String> set = C0YR4.LIZ;
        C0YR4.LIZ(l4());
        C1185610gqi c1185610gqi = this.u;
        if (c1185610gqi != null && c1185610gqi.LIZ != null) {
            c1185610gqi.LIZIZ.postDelayed(c1185610gqi.LIZLLL, 5000L);
        }
        super.onStart();
        if (StringUtilsKt.isNonNullOrEmpty(this.d) && StringUtilsKt.isNonNullOrEmpty(this.e)) {
            this.f = SystemClock.elapsedRealtime();
        }
        C1168380gOv c1168380gOv2 = C1168440gP1.LIZIZ;
        if (c1168380gOv2 != null) {
            c1168380gOv2.LJIIZILJ = System.currentTimeMillis() - c1168380gOv2.LJIILLIIL;
        }
    }

    @Override // com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseActivity, X.AbstractActivityC336610D1k, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        C1185610gqi c1185610gqi = this.u;
        if (c1185610gqi != null) {
            QmiHandler.removeCallbacks2(c1185610gqi.LIZIZ, c1185610gqi.LIZLLL);
            c1185610gqi.LJ = false;
        }
        if (!FeedBottomBarMobHelper.INSTANCE.shouldFixBottomBarMob(this.e) && StringUtilsKt.isNonNullOrEmpty(this.d) && StringUtilsKt.isNonNullOrEmpty(this.e) && this.f > 0) {
            C1320800kMl.LIZIZ(SystemClock.elapsedRealtime() - this.f, this.d, this.e, null);
        }
        Iterator<InterfaceC1170510gSM> it = C0Z83.LIZ.iterator();
        while (it.hasNext()) {
            InterfaceC1170510gSM next = it.next();
            if (next != null) {
                next.LJJIJIL();
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.act.sea63", "com_ss_android_ugc_aweme_search_activity_SearchResultActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        String searchEnterFromPage;
        String groupId;
        long jCurrentTimeMillis = System.currentTimeMillis();
        k4().hl1(jCurrentTimeMillis);
        k4().el1(jCurrentTimeMillis);
        k4().ll1(jCurrentTimeMillis);
        StayEnterSearchViewModel stayEnterSearchViewModelK4 = k4();
        SearchResultParam searchResultParamQ4 = q4();
        String str = "";
        if (searchResultParamQ4 == null || (searchEnterFromPage = searchResultParamQ4.getSearchEnterFromPage()) == null) {
            searchEnterFromPage = "";
        }
        stayEnterSearchViewModelK4.setEnterFrom(searchEnterFromPage);
        StayEnterSearchViewModel stayEnterSearchViewModelK42 = k4();
        SearchEnterParam searchEnterParamL4 = l4();
        if (searchEnterParamL4 != null && (groupId = searchEnterParamL4.getGroupId()) != null) {
            str = groupId;
        }
        stayEnterSearchViewModelK42.dl1(str);
        k4().al1();
        super.onPause();
        C1176270gbe.LJIIIIZZ.put(Integer.valueOf(hashCode()), Long.valueOf(System.currentTimeMillis()));
        CachalotALog.LJ("SearchResultActivity", "onPause");
        C877460YNp.LIZ = null;
        C1IUN.LIZJ.LLIIZ(null);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchResultActivity_onPause_handler");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0gf9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C21403518ik.LIZ.getClass();
                C21403518ik.LIZIZ = false;
            }
        }, 300L);
        ISearchInfoView.DefaultImpls.hideSearchInfoView$default(LocalTest.get().getSearchInfoView(), false, 1, null);
        if (isFinishing()) {
            SearchAdLoadMoreParamsService.LJ().LIZIZ();
        }
        String str2 = C1170830gSs.LIZ;
        SearchNetPriorityExperiment.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseActivity, X.InterfaceC1178560gfL
    public final boolean swipeBackPriority() {
        C1165660gKX c1165660gKXN4;
        SwipeBackLayout swipeBackLayoutVV;
        SearchResultFragment searchResultFragmentO4;
        C1175810gau c1175810gauVW;
        SwipeBackLayout swipeBackLayoutVV2;
        C1165660gKX c1165660gKXN42;
        SwipeBackLayout swipeBackLayoutVV3;
        Integer value = j4().yl1().getValue();
        if (SearchBackGestureOptimize.LIZLLL() && SearchBackGestureOptimize.LIZJ().getXiaomiSwipeBugFix()) {
            if (value != null && value.intValue() != 1) {
                if (value.intValue() == 2 || value.intValue() == 3) {
                    return false;
                }
                if (value.intValue() == 0) {
                    if (!SearchBackGestureOptimize.LJFF(this)) {
                        return false;
                    }
                    SearchResultFragment searchResultFragmentO42 = o4();
                    if (searchResultFragmentO42 != null && !searchResultFragmentO42.SX(C1168140gOX.LJIJI(this).a)) {
                        return false;
                    }
                }
            }
            return true;
        }
        if (value != null) {
            if (value.intValue() == 1) {
                if (!SearchBackGestureOptAB.LIZJ(this) || (c1165660gKXN42 = n4()) == null || (swipeBackLayoutVV3 = c1165660gKXN42.vV()) == null || !swipeBackLayoutVV3.getEnableGesture()) {
                    return false;
                }
            } else if (value.intValue() != 2 && value.intValue() != 3) {
                if (value.intValue() == 0) {
                    if (!SearchBackGestureOptAB.LJ(this) || (searchResultFragmentO4 = o4()) == null || (c1175810gauVW = searchResultFragmentO4.VW()) == null || (swipeBackLayoutVV2 = c1175810gauVW.vV()) == null || !swipeBackLayoutVV2.getEnableGesture()) {
                        return false;
                    }
                    SearchResultFragment searchResultFragmentO43 = o4();
                    if (searchResultFragmentO43 != null && !searchResultFragmentO43.SX(C1168140gOX.LJIJI(this).a)) {
                        return false;
                    }
                }
            } else {
                if (!SearchBackGestureOptAB.LIZJ(this) || (c1165660gKXN4 = n4()) == null || (swipeBackLayoutVV = c1165660gKXN4.vV()) == null || !swipeBackLayoutVV.getEnableGesture()) {
                    return false;
                }
                SearchResultFragment searchResultFragmentO44 = o4();
                if (searchResultFragmentO44 != null && searchResultFragmentO44.TX()) {
                    return false;
                }
            }
        }
        return true;
    }

    public SearchResultActivity() {
        C1185610gqi c1185610gqi;
        SearchMemoryLeakHelperService searchMemoryLeakHelperService;
        if (SearchMemoryMonitorSettings.LIZ()) {
            c1185610gqi = new C1185610gqi();
        } else {
            c1185610gqi = null;
        }
        this.u = c1185610gqi;
        LocalTestApi localTestApi = LocalTest.get();
        if (localTestApi != null) {
            searchMemoryLeakHelperService = localTestApi.getSearchMemoryLeakHelperService();
        } else {
            searchMemoryLeakHelperService = null;
        }
        this.v = searchMemoryLeakHelperService;
        this.w = ((Boolean) SearchActivityInfoMonitorSettings.LIZ.getValue()).booleanValue() ? new C1186070grS() : null;
        this.z = true;
        this.D = new C1185200gq3();
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 456));
        BusinessTypeAdapterFactoryDelegate businessTypeAdapterFactoryDelegate = BusinessTypeAdapterFactoryDelegate.INSTANCE;
        businessTypeAdapterFactoryDelegate.addFactory("CachalotBusiness", AFLambdaS324S0000000_26.get$arr$(601));
        businessTypeAdapterFactoryDelegate.addFactory("SearchDynamicPatch", AFLambdaS324S0000000_26.get$arr$(602));
        this.G = new ArrayList();
        this.H = new CopyOnWriteArrayList<>();
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 446));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void v4() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.activity.SearchResultActivity.v4():void");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public void finish() {
        String name;
        String resourceEntryName;
        Resources resources;
        Set<SearchAsyncInflater> set = C870190XyA.LIZ;
        WeakReference weakReference = new WeakReference(this);
        ConcurrentHashMap<Integer, SearchCommonMobParam> concurrentHashMapLIZJ = null;
        if (SearchInflaterMonitorAB.LIZ() && C870190XyA.LJ) {
            JSONObject jSONObject = new JSONObject();
            try {
                for (SearchAsyncInflater searchAsyncInflater : C870190XyA.LIZ) {
                    ConcurrentHashMap<Integer, LinkedList<View>> concurrentHashMap = searchAsyncInflater.b;
                    ConcurrentHashMap<Integer, Integer> concurrentHashMap2 = searchAsyncInflater.g;
                    for (Map.Entry<Integer, LinkedList<View>> entry : concurrentHashMap.entrySet()) {
                        int iIntValue = entry.getKey().intValue();
                        LinkedList<View> value = entry.getValue();
                        Integer num = concurrentHashMap2.get(Integer.valueOf(iIntValue));
                        if (num != null && num.intValue() != 0 && value.size() != 0) {
                            jSONObject.put("utilization", Float.valueOf((num.intValue() - value.size()) / num.intValue()));
                            Activity activity = (Activity) weakReference.get();
                            if (activity != null) {
                                name = activity.getClass().getName();
                            } else {
                                name = null;
                            }
                            jSONObject.put("activity", name);
                            Activity activity2 = (Activity) weakReference.get();
                            if (activity2 != null && (resources = activity2.getResources()) != null) {
                                resourceEntryName = resources.getResourceEntryName(iIntValue);
                            } else {
                                resourceEntryName = null;
                            }
                            jSONObject.put("res_id", resourceEntryName);
                            jSONObject.put("pre_inflate_count", num.intValue());
                            jSONObject.put("used_count", num.intValue() - value.size());
                            jSONObject.put("update_version", AppContextManager.INSTANCE.getUpdateVersionCode());
                            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_pre_inflate_monitor", jSONObject, "com.ss.android.ugc.aweme.search.performance.SearchInflaterMonitor", "com.ss.android.ugc.aweme.search.performance.SearchInflaterMonitor", "reportPreInflateMonitor", "(Ljava/lang/ref/WeakReference;)V", "0");
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.pe.sea265", "rpre1infmo", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject.put(PushMessageHelper.ERROR_MESSAGE, e.getMessage());
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_pre_inflate_monitor", jSONObject, "com.ss.android.ugc.aweme.search.performance.SearchInflaterMonitor", "com.ss.android.ugc.aweme.search.performance.SearchInflaterMonitor", "reportPreInflateMonitor", "(Ljava/lang/ref/WeakReference;)V", "0");
            }
        }
        C870190XyA.LIZ.clear();
        super.finish();
        C1190960gzL c1190960gzL = C1190960gzL.LIZ;
        C1190960gzL.LIZ(hashCode());
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZIZ = C1178580gfN.LIZ.LIZIZ(hashCode());
        SearchResultSessionFinishMobEvent searchResultSessionFinishMobEvent = SearchResultSessionFinishMobEvent.LJJIFFI;
        if (iSearchCommonMobParamProviderLIZIZ != null) {
            concurrentHashMapLIZJ = iSearchCommonMobParamProviderLIZIZ.LIZJ();
        }
        searchResultSessionFinishMobEvent.getClass();
        SearchResultSessionFinishMobEvent.LJJIIZ = concurrentHashMapLIZJ;
        for (TabFeedModel tabFeedModel : C1163990gHq.LIZ(this).m9()) {
            if (iSearchCommonMobParamProviderLIZIZ != null) {
                String tabType = tabFeedModel.tabType;
                Intrinsics.checkNotNullExpressionValue(tabType, "tabType");
                if (iSearchCommonMobParamProviderLIZIZ.LJFF(tabType)) {
                    Lazy<MobForAmpleShowManager> lazy = MobForAmpleShowManager.LIZLLL;
                    MobForAmpleShowManager mobForAmpleShowManagerLIZ = C0ZD8.LIZ();
                    String tabType2 = tabFeedModel.tabType;
                    Intrinsics.checkNotNullExpressionValue(tabType2, "tabType");
                    mobForAmpleShowManagerLIZ.LIZIZ(iSearchCommonMobParamProviderLIZIZ.getMobParamByTabType(tabType2).LIZ);
                }
            }
        }
        C1178580gfN.LIZ.LIZJ(hashCode());
        J4();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        String keyword;
        Integer numValueOf;
        String searchFrom;
        String str = C1170830gSs.LIZ;
        SearchNetPriorityExperiment.LIZ();
        C1168380gOv c1168380gOv = C1168440gP1.LIZIZ;
        if (c1168380gOv != null) {
            c1168380gOv.LJIJ = System.currentTimeMillis();
        }
        k4().bl1(System.currentTimeMillis());
        boolean z = true;
        int i = this.A + 1;
        this.A = i;
        if (i > 1) {
            C1165780gKj.LJFF(null);
        }
        C1178580gfN c1178580gfN = C1178580gfN.LIZ;
        int iHashCode = hashCode();
        ConcurrentLinkedDeque<Pair<Integer, ISearchCommonMobParamProvider>> concurrentLinkedDeque = C1178580gfN.LIZIZ;
        Pair<Integer, ISearchCommonMobParamProvider> pairPeekFirst = concurrentLinkedDeque.peekFirst();
        if (pairPeekFirst == null || pairPeekFirst.getFirst().intValue() != iHashCode) {
            Iterator<Pair<Integer, ISearchCommonMobParamProvider>> it = concurrentLinkedDeque.iterator();
            Pair<Integer, ISearchCommonMobParamProvider> pair = null;
            while (it.hasNext()) {
                Pair<Integer, ISearchCommonMobParamProvider> next = it.next();
                if (next != null && iHashCode == next.getFirst().intValue()) {
                    C1178580gfN.LIZIZ.remove(next);
                    pair = next;
                }
            }
            if (pair != null) {
                C1178580gfN.LIZIZ.addFirst(pair);
            }
        }
        super.onResume();
        SearchResultParam value = j4().pl1().getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume. keyword=");
        if (value != null) {
            keyword = value.getKeyword();
        } else {
            keyword = null;
        }
        sb.append(keyword);
        sb.append(",index=");
        if (value != null) {
            numValueOf = Integer.valueOf(value.getIndex());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(",searchFrom=");
        if (value != null) {
            searchFrom = value.getSearchFrom();
        } else {
            searchFrom = null;
        }
        sb.append(searchFrom);
        CachalotALog.LJ("SearchResultActivity", StringBuilderCache.release(sb));
        SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
        SearchMediaCenter.LIZJ = hashCode();
        C1IUN.LIZJ.LLIIZ(new WeakReference<>(this));
        M = hashCode();
        C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
        if (c2397761Imx.shouldShowThemeSettingGuide()) {
            c2397761Imx.showThemeSettingGuide(getSupportFragmentManager(), "search_result");
        }
        C21403518ik.LIZ.getClass();
        C21403518ik.LIZIZ = true;
        Lazy lazy = SearchTools.LIZ;
        SearchTools.LJJIIJZLJL(this);
        ISearchInfoView.DefaultImpls.showSearchInfoView$default(LocalTest.get().getSearchInfoView(), false, 1, null);
        C1181340gjp c1181340gjp = C1168140gOX.LJIJI(this).e;
        if (c1181340gjp == null || !c1181340gjp.LIZ()) {
            z = false;
        }
        if (C211500kw.LIZ && !z) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.act.sea63", "fixtra6alp", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (C1170690gSe.LIZ) {
            C877460YNp.LIZ = AccountProxyService.userService().getCurUser();
        }
        C1168380gOv c1168380gOv2 = C1168440gP1.LIZIZ;
        if (c1168380gOv2 != null) {
            c1168380gOv2.LJIJI = System.currentTimeMillis() - c1168380gOv2.LJIJ;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onDestroy() {
        /*
            Method dump skipped, instructions count: 1118
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.activity.SearchResultActivity.onDestroy():void");
    }

    @Override // X.InterfaceC1162440gFL
    public final void H0(InterfaceC1178520gfH interfaceC1178520gfH) {
        if (interfaceC1178520gfH != null) {
            this.H.remove(interfaceC1178520gfH);
        }
    }

    @Override // X.InterfaceC1162440gFL
    public final void LLJJIJIL(InterfaceC1178520gfH interfaceC1178520gfH) {
        if (interfaceC1178520gfH != null) {
            this.H.add(interfaceC1178520gfH);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.activity.IActivityResult
    public final void setActivityResultListener(ActivityResultListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f11989t = listener;
    }

    @Override // X.InterfaceC1162440gFL
    public final void LLLII(InterfaceC1178520gfH interfaceC1178520gfH) {
        if (interfaceC1178520gfH != null) {
            ((ArrayList) this.G).remove(interfaceC1178520gfH);
        }
    }

    @Override // X.InterfaceC1162440gFL
    public final void e(InterfaceC1178520gfH interfaceC1178520gfH) {
        if (interfaceC1178520gfH != null) {
            ((ArrayList) this.G).add(interfaceC1178520gfH);
        }
    }

    @Override // android.view.ContextThemeWrapper
    public final void setTheme(Resources.Theme theme) {
        super.setTheme(theme);
        C1220930hlg.LJIIIZ(this.I);
    }

    @Override // X.C0XIN
    public final void unRegisterActivityOnKeyDownListener(InterfaceC714370RtQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.s).remove(listener);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) throws JSONException {
        Intrinsics.checkNotNullParameter(intent, "intent");
        w4(intent, null, false);
        super.onNewIntent(intent);
        setIntent(intent);
        if (intent.hasExtra("searchParam")) {
            v4();
        }
        C1169910gRO.LIZJ(this);
    }

    @Override // X.C0XIN
    public final void registerActivityOnKeyDownListener(InterfaceC714370RtQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.s).contains(listener)) {
            ((ArrayList) this.s).add(listener);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, android.app.Activity
    public final void onRestoreInstanceState(Bundle savedInstanceState) {
        String string;
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        CachalotALog.LJ("SearchResultActivity", "onRestoreInstanceState");
        NextLiveData<C1167880gO7> nextLiveData = SearchAdvanceNetRequestPresenter.LIZ;
        if (nextLiveData.getValue() == null && (string = savedInstanceState.getString("gsData")) != null) {
            nextLiveData.setValue(new C1167880gO7(1, string, null, null, false, null, 60));
            CachalotALog.LJ("SearchResultActivity", "restore guessLiveData");
        }
        SearchAdvanceNetRequestPresenter.LJFF = System.currentTimeMillis();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String name) {
        LayoutInflater layoutInflaterLIZJ;
        Intrinsics.checkNotNullParameter(name, "name");
        if (Intrinsics.areEqual("layout_inflater", name) && !isFinishing() && C1220930hlg.LJI(this.I)) {
            if (getBaseContext() != null) {
                if (SearchInflaterMonitorAB.LIZ()) {
                    C1189670gxG c1189670gxG = this.F;
                    if (c1189670gxG != null) {
                        return c1189670gxG;
                    }
                    LayoutInflater layoutInflater = (LayoutInflater) super.getSystemService(name);
                    if (layoutInflater != null) {
                        C1189670gxG c1189670gxG2 = new C1189670gxG(layoutInflater);
                        this.F = c1189670gxG2;
                        return c1189670gxG2;
                    }
                } else {
                    C1220930hlg c1220930hlg = this.I;
                    if (c1220930hlg != null && (layoutInflaterLIZJ = c1220930hlg.LIZJ(this, "search")) != null) {
                        return layoutInflaterLIZJ;
                    }
                }
            } else {
                "System services not available to Activities before onCreate()".toString();
                throw new IllegalStateException("System services not available to Activities before onCreate()");
            }
        }
        return super.getSystemService(name);
    }

    public final void h4(boolean z) {
        CopyOnWriteArrayList<InterfaceC1178520gfH> copyOnWriteArrayList;
        super.onWindowFocusChanged(z);
        this.z = z;
        Iterator<InterfaceC1178520gfH> it = this.G.iterator();
        while (it.hasNext()) {
            it.next().onWindowFocusChanged(z);
        }
        C19591911eE c19591911eE = C898930Z8e.LIZ;
        if (Intrinsics.areEqual(C898930Z8e.LIZ.LIZ(), Boolean.TRUE) && (copyOnWriteArrayList = this.H) != null) {
            Iterator<InterfaceC1178520gfH> it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                it2.next().onWindowFocusChanged(z);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        boolean zIsInMultiWindowMode;
        C1175810gau c1175810gauVW;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, newConfig);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.act.sea63", "INVOKESPECIAL_com_ss_android_ugc_aweme_search_activity_SearchResultActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        CachalotALog.LJ("SearchResultActivity", "onConfigurationChanged");
        if (Build.VERSION.SDK_INT >= 24) {
            zIsInMultiWindowMode = isInMultiWindowMode();
        } else {
            zIsInMultiWindowMode = false;
        }
        C860380XiL.LIZLLL(newConfig.screenWidthDp, newConfig.screenHeightDp, zIsInMultiWindowMode);
        if (zIsInMultiWindowMode != L) {
            Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("container");
            if ((fragmentFindFragmentByTag instanceof SearchResultFragment) && (c1175810gauVW = ((SearchResultFragment) fragmentFindFragmentByTag).VW()) != null) {
                T t2 = c1175810gauVW.g.g;
                if (t2 instanceof InterfaceC1176160gbT) {
                    ((InterfaceC1176160gbT) t2).ae();
                }
            }
        }
        L = zIsInMultiWindowMode;
        this.D.LIZIZ(zIsInMultiWindowMode, newConfig);
    }

    @Override // com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            h4(z);
            return;
        }
        if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
            VideoBrightHelper.getInstance().recoverSystemAdjust(this, z);
        }
        MLCommonService.instance().onWindowFocusChanged(this, z);
        SplashAdServices.getSplashServiceV2().onWindowFocusChanged(this, z);
        h4(z);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        Intent intent;
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        CachalotALog.LJ("SearchResultActivity", "onSaveInstanceState");
        outState.putInt("previousMyPid", Process.myPid());
        C1167880gO7 value = SearchAdvanceNetRequestPresenter.LIZ.getValue();
        if (value != null && (str = value.LIZIZ) != null) {
            CachalotALog.LJ("SearchResultActivity", "save guessLiveData");
            outState.putString("gsData", str);
        }
        if (SearchStartupPerfOptExperiment.LJFF && (intent = getIntent()) != null) {
            Serializable serializableExtra = intent.getSerializableExtra("searchParam");
            if (!(serializableExtra instanceof SearchResultParam) || serializableExtra == null) {
                serializableExtra = q4();
            }
            Serializable serializableExtra2 = intent.getSerializableExtra("search_enter_param");
            if (!(serializableExtra2 instanceof SearchEnterParam) || serializableExtra2 == null) {
                serializableExtra2 = l4();
            }
            if (serializableExtra != null && serializableExtra2 != null) {
                outState.putSerializable("searchParam", serializableExtra);
                outState.putSerializable("search_enter_param", SearchEnterParam.Companion);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SearchStartupPerfOptExperiment onSaveInstanceState");
            boolean z2 = true;
            if (serializableExtra == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            if (serializableExtra2 != null) {
                z2 = false;
            }
            sb.append(z2);
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        boolean z;
        View viewFindViewById;
        boolean z2;
        if (motionEvent != null) {
            long j = C200060139j.LIZJ;
            if (j > 0) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (jElapsedRealtime - this.f11987J >= j) {
                    C1212510hY6.LIZIZ.feedMotionEvent(motionEvent);
                    if (motionEvent.getAction() == 1) {
                        this.f11987J = jElapsedRealtime;
                    }
                } else {
                    C1212510hY6.LIZIZ.LIZIZ(motionEvent);
                }
            }
        }
        C1217930hgq c1217930hgq = (C1217930hgq) this.E.getValue();
        Boolean boolValueOf = null;
        if (c1217930hgq != null) {
            if (motionEvent != null && (c1217930hgq.LJI.onTouchEvent(motionEvent) || c1217930hgq.LJII.onTouchEvent(motionEvent))) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolValueOf = Boolean.valueOf(z2);
        }
        if (C0G0D.LIZLLL(boolValueOf)) {
            return true;
        }
        C1178420gf7 c1178420gf7 = (C1178420gf7) this.q.getValue();
        if (c1178420gf7 != null) {
            if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
                if (numValueOf.intValue() == 0) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    c1178420gf7.a = x;
                    c1178420gf7.b = y;
                    if (c1178420gf7.e == -1 && (viewFindViewById = findViewById(R.id.zuy)) != null) {
                        int[] iArr = c1178420gf7.f;
                        iArr[0] = -1;
                        iArr[1] = -1;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewFindViewById, iArr);
                        int i = c1178420gf7.f[1];
                        if (i != -1 && i > 0) {
                            c1178420gf7.e = i;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(c1178420gf7.hashCode());
                        sb.append(" [ensureSetup] tab:");
                        sb.append(viewFindViewById.hashCode());
                        sb.append(" tabY:");
                        sb.append(c1178420gf7.e);
                        sb.append(" xEnable:");
                        sb.append(c1178420gf7.c);
                        StringBuilderCache.release(sb);
                    }
                    if (c1178420gf7.c == -1) {
                        int iDip2Px = (int) UIUtils.dip2Px(this, 20.0f);
                        c1178420gf7.c = iDip2Px;
                        c1178420gf7.d = iDip2Px;
                    }
                    int iDip2Px2 = c1178420gf7.e;
                    if (iDip2Px2 == -1) {
                        iDip2Px2 = (int) UIUtils.dip2Px(this, 128.0f);
                    }
                    if (c1178420gf7.b > iDip2Px2 && c1178420gf7.a < c1178420gf7.c) {
                        c1178420gf7.h = true;
                    }
                } else if (numValueOf.intValue() == 2) {
                    float x2 = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(c1178420gf7.hashCode());
                    sb2.append(" [onActionMove] x:");
                    sb2.append(x2);
                    sb2.append(" y:");
                    sb2.append(y2);
                    new StringBuilder(StringBuilderCache.release(sb2));
                    if (c1178420gf7.b > c1178420gf7.e) {
                        float f = c1178420gf7.a;
                        if (f < c1178420gf7.c) {
                            if (x2 - f > c1178420gf7.d) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c1178420gf7.g = z;
                        }
                    }
                } else if (numValueOf != null) {
                    if (numValueOf.intValue() == 1) {
                        ALambdaS857S0100000_26 aLambdaS857S0100000_26 = new ALambdaS857S0100000_26(this, 447);
                        if (c1178420gf7.g) {
                            aLambdaS857S0100000_26.invoke();
                        }
                        c1178420gf7.a = -1.0f;
                        c1178420gf7.b = -1.0f;
                        c1178420gf7.g = false;
                        c1178420gf7.h = false;
                    } else if (numValueOf.intValue() == 3) {
                        c1178420gf7.a = -1.0f;
                        c1178420gf7.b = -1.0f;
                        c1178420gf7.g = false;
                        c1178420gf7.h = false;
                    }
                }
            }
            if (c1178420gf7.h) {
                return true;
            }
        }
        if (motionEvent != null) {
            ((LiveData) ((InterceptTouchEventViewModel) this.f11988m.getValue()).a.getValue()).setValue(motionEvent);
            Integer numValueOf2 = Integer.valueOf(motionEvent.getAction());
            if (numValueOf2 != null) {
                if (numValueOf2.intValue() == 0) {
                    Integer value = j4().yl1().getValue();
                    if (value != null && value.intValue() == 0) {
                        C1162770gFs c1162770gFsLIZIZ = C1162760gFr.LIZIZ();
                        if (c1162770gFsLIZIZ != null) {
                            c1162770gFsLIZIZ.LIZ = System.currentTimeMillis();
                        }
                        float x3 = motionEvent.getX();
                        float y3 = motionEvent.getY();
                        C1162770gFs c1162770gFsLIZIZ2 = C1162760gFr.LIZIZ();
                        if (c1162770gFsLIZIZ2 != null) {
                            c1162770gFsLIZIZ2.LJ = (int) x3;
                            c1162770gFsLIZIZ2.LJFF = (int) y3;
                        }
                    } else {
                        C1162790gFu c1162790gFu = C1162760gFr.LIZJ;
                        c1162790gFu.getClass();
                        c1162790gFu.LIZ = System.currentTimeMillis();
                        float x4 = motionEvent.getX();
                        float y4 = motionEvent.getY();
                        c1162790gFu.LIZJ = (int) x4;
                        c1162790gFu.LIZLLL = (int) y4;
                    }
                    if (!SearchKeyboardAutoHideExp.LIZ()) {
                        C1413505Yk.LIZ(this, motionEvent);
                    }
                } else if (numValueOf2.intValue() == 1) {
                    Integer value2 = j4().yl1().getValue();
                    if (value2 != null && value2.intValue() == 0) {
                        C1162770gFs c1162770gFsLIZIZ3 = C1162760gFr.LIZIZ();
                        if (c1162770gFsLIZIZ3 != null) {
                            c1162770gFsLIZIZ3.LIZIZ = System.currentTimeMillis();
                        }
                    } else {
                        C1162790gFu c1162790gFu2 = C1162760gFr.LIZJ;
                        c1162790gFu2.getClass();
                        c1162790gFu2.LIZIZ = System.currentTimeMillis();
                    }
                }
            }
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (motionEvent != null) {
            ((LiveData) ((InterceptTouchEventViewModel) this.f11988m.getValue()).b.getValue()).setValue(motionEvent);
            if (motionEvent.getAction() == 1) {
                ThreadUtils.LIZJ(500L, new Runnable() { // from class: X.0YD2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C867270XtS.LIZ("other");
                    }
                });
            }
        }
        return zDispatchTouchEvent;
    }

    /* JADX WARN: Type inference failed for: r0v230, types: [X.0gfI] */
    /* JADX WARN: Type inference failed for: r0v73, types: [X.0gfJ] */
    /* JADX WARN: Type inference failed for: r1v45, types: [X.0hXu] */
    @Override // com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        boolean zLJJJLL;
        boolean zLJJII;
        SearchEnterParam searchEnterParam;
        String enterSearchFrom;
        SearchEnterParam searchEnterParam2;
        SearchEnterParam searchEnterParam3;
        String searchStyle;
        SearchEnterParam searchEnterParam4;
        C1170220gRt c1170220gRtLJJJIL;
        C1170200gRr c1170200gRrLJIILL;
        C1170220gRt c1170220gRtLJJJIL2;
        Map<String, String> nationalTaskParams;
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService;
        String enterSearchFrom2;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Map<String, List<String>> mapLIZIZ;
        List<String> list;
        Boolean boolValueOf;
        ILiveVideoFloatWindowService iLiveVideoFloatWindowService2;
        SearchEnterParam searchEnterParam5;
        int i;
        String str;
        String keyword;
        C1170210gRs c1170210gRsLJIJ;
        SearchEnterParam searchEnterParam6;
        SearchEnterParam searchEnterParam7;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        B4(intent, bundle);
        Integer numValueOf = null;
        C1169910gRO.LIZ(this).LIZJ(When.SEARCH_PAGE_BOOT_START, null);
        C1168380gOv c1168380gOv = C1168440gP1.LIZIZ;
        if (c1168380gOv != null) {
            c1168380gOv.LJIILJJIL = System.currentTimeMillis();
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Runnable runnable = new Runnable() { // from class: X.0f7Y
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (C017B.LIZ()) {
                    int i2 = SearchWidgetKevaHelper.LIZ().getInt("keva_key_widget_start_from", 0);
                    Keva kevaLIZ = SearchWidgetKevaHelper.LIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("keva_key_widget_start_timestamp_");
                    sb.append(i2);
                    long j = jCurrentTimeMillis - kevaLIZ.getLong(StringBuilderCache.release(sb), 0L);
                    if (SearchStartupPerfOptExperiment.LJ && j > 60000) {
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("search widget end: ");
                    sb2.append(jCurrentTimeMillis);
                    sb2.append(", cost: ");
                    sb2.append(j);
                    sb2.append(", from: ");
                    sb2.append(i2);
                    C1181130gjU.LIZJ("SearchWidget", StringBuilderCache.release(sb2));
                    SearchWidgetPerformanceMobEvent searchWidgetPerformanceMobEvent = new SearchWidgetPerformanceMobEvent();
                    searchWidgetPerformanceMobEvent.appendCustomParams("launch_method", String.valueOf(i2));
                    searchWidgetPerformanceMobEvent.appendCustomParams("launch_cost_time", String.valueOf(j));
                    Intrinsics.checkNotNull(searchWidgetPerformanceMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.api.mob.BaseSearchMobEvent");
                    searchWidgetPerformanceMobEvent.post();
                }
            }
        };
        boolean z = SearchStartupPerfOptExperiment.LJ;
        if (z) {
            Task.callInBackground(new ACallableS406S0100000_19(runnable, 60));
        } else {
            runnable.run();
        }
        Object value = this.i.getValue();
        System.currentTimeMillis();
        value.getClass();
        ((C1168130gOW) ViewModelProviders.of(this).get(C1168130gOW.class)).a = (SearchResultParam) getIntent().getSerializableExtra("searchParam");
        SearchResultParam searchResultParam = (SearchResultParam) getIntent().getSerializableExtra("searchParam");
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null) {
            if (searchResultParam != null) {
                searchEnterParam7 = searchResultParam.getSearchEnterParam();
            } else {
                searchEnterParam7 = null;
            }
            zLJJJLL = ecommerceServiceLIZIZ.LJJJLL(searchEnterParam7);
        } else {
            zLJJJLL = false;
        }
        EcommerceService ecommerceServiceLIZIZ2 = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ2 != null) {
            zLJJII = ecommerceServiceLIZIZ2.LJJII(searchResultParam);
        } else {
            zLJJII = false;
        }
        if (searchResultParam != null) {
            searchEnterParam = searchResultParam.getSearchEnterParam();
        } else {
            searchEnterParam = null;
        }
        boolean zLIZ = CommodityHasMoreTabHelper.LIZ(searchEnterParam, false);
        if (searchResultParam != null && (searchEnterParam6 = searchResultParam.getSearchEnterParam()) != null) {
            enterSearchFrom = searchEnterParam6.getEnterSearchFrom();
        } else {
            enterSearchFrom = null;
        }
        if (Intrinsics.areEqual("search_order_center_ecom_live_channel", enterSearchFrom)) {
            TabFeedManager tabFeedManagerLIZ = C1163990gHq.LIZ(this);
            ECSearchHybridService.LIZ.getClass();
            ECSearchHybridService eCSearchHybridServiceLIZ = C0YDX.LIZ();
            if (eCSearchHybridServiceLIZ != null) {
                c1170210gRsLJIJ = eCSearchHybridServiceLIZ.LJIJ();
            } else {
                c1170210gRsLJIJ = null;
            }
            Intrinsics.checkNotNull(c1170210gRsLJIJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.framework.tabfeed.delegate.TabSource");
            tabFeedManagerLIZ.el1(c1170210gRsLJIJ);
        } else if (zLJJII) {
            TabFeedManager tabFeedManagerLIZ2 = C1163990gHq.LIZ(this);
            ECSearchHybridService.LIZ.getClass();
            ECSearchHybridService eCSearchHybridServiceLIZ2 = C0YDX.LIZ();
            if (eCSearchHybridServiceLIZ2 != null) {
                c1170220gRtLJJJIL2 = eCSearchHybridServiceLIZ2.LJJJIL();
            } else {
                c1170220gRtLJJJIL2 = null;
            }
            Intrinsics.checkNotNull(c1170220gRtLJJJIL2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.framework.tabfeed.delegate.TabSource");
            tabFeedManagerLIZ2.el1(c1170220gRtLJJJIL2);
        } else if (zLJJJLL && zLIZ) {
            TabFeedManager tabFeedManagerLIZ3 = C1163990gHq.LIZ(this);
            ECSearchHybridService.LIZ.getClass();
            ECSearchHybridService eCSearchHybridServiceLIZ3 = C0YDX.LIZ();
            if (eCSearchHybridServiceLIZ3 != null) {
                c1170200gRrLJIILL = eCSearchHybridServiceLIZ3.LJIILL();
            } else {
                c1170200gRrLJIILL = null;
            }
            Intrinsics.checkNotNull(c1170200gRrLJIILL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.framework.tabfeed.delegate.TabSource");
            tabFeedManagerLIZ3.el1(c1170200gRrLJIILL);
        } else if (OrderCenterTabSettings.LIZ() && zLJJJLL && !zLIZ) {
            TabFeedManager tabFeedManagerLIZ4 = C1163990gHq.LIZ(this);
            ECSearchHybridService.LIZ.getClass();
            ECSearchHybridService eCSearchHybridServiceLIZ4 = C0YDX.LIZ();
            if (eCSearchHybridServiceLIZ4 != null) {
                c1170220gRtLJJJIL = eCSearchHybridServiceLIZ4.LJJJIL();
            } else {
                c1170220gRtLJJJIL = null;
            }
            Intrinsics.checkNotNull(c1170220gRtLJJJIL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.framework.tabfeed.delegate.TabSource");
            tabFeedManagerLIZ4.el1(c1170220gRtLJJJIL);
        } else {
            Boolean boolValueOf2 = Boolean.valueOf(C1168120gOV.LIZ(this));
            if (boolValueOf2 != null && boolValueOf2.booleanValue()) {
                C1163990gHq.LIZ(this).el1(new AbstractC1170380gS9() { // from class: X.0gS4
                    @Override // X.AbstractC1170380gS9
                    public final List<TabFeedModel> LIZIZ() {
                        return LIZ();
                    }

                    @Override // X.AbstractC1170380gS9
                    public final List<TabFeedModel> LIZJ() {
                        return LIZ();
                    }

                    @Override // X.AbstractC1170380gS9
                    public final List<TabFeedModel> LIZ() {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new TabFeedModel("general", "综合", 1));
                        return arrayList;
                    }
                });
            } else {
                Lazy lazy = AddLifeLiveTabExp.LIZ;
                if (searchResultParam != null) {
                    searchEnterParam2 = searchResultParam.getSearchEnterParam();
                } else {
                    searchEnterParam2 = null;
                }
                if (AddLifeLiveTabExp.LIZ(searchEnterParam2)) {
                    if (searchResultParam != null) {
                        searchEnterParam3 = searchResultParam.getSearchEnterParam();
                    } else {
                        searchEnterParam3 = null;
                    }
                    if (C1168140gOX.LJIILJJIL(searchEnterParam3)) {
                        if (searchResultParam != null && (searchEnterParam4 = searchResultParam.getSearchEnterParam()) != null) {
                            searchStyle = searchEnterParam4.getSearchStyle();
                        } else {
                            searchStyle = null;
                        }
                        if (TextUtils.isEmpty(searchStyle) || Intrinsics.areEqual(searchStyle, "life_mall_search")) {
                            C1163990gHq.LIZ(this).el1(new AbstractC1170380gS9() { // from class: X.0gSP
                                @Override // X.AbstractC1170380gS9
                                public final List<TabFeedModel> LIZIZ() {
                                    return LIZ();
                                }

                                @Override // X.AbstractC1170380gS9
                                public final List<TabFeedModel> LIZJ() {
                                    return LIZ();
                                }

                                @Override // X.AbstractC1170380gS9
                                public final List<TabFeedModel> LIZ() {
                                    List<TabFeedModel> list2 = SearchTabLifeMallSettings.LIZ;
                                    return (List) SearchTabLifeMallSettings.LIZIZ.getValue();
                                }
                            });
                        }
                    }
                }
            }
        }
        C1IUN.LIZJ.LLIIZ(new WeakReference<>(this));
        C888000Yln c888000Yln = C888000Yln.LIZJ;
        c888000Yln.getClass();
        EventBusWrapper.register(c888000Yln);
        c888000Yln.LJ();
        c888000Yln.LIZIZ++;
        ((Map) SearchMixFeedMobHelper.LIZ.getValue()).put(Integer.valueOf(hashCode()), new LinkedHashMap());
        if (MobExp.LIZ()) {
            C1697090u9g.LJIJJ("general_search", null);
        } else {
            SeriesMobParams seriesMobParams = new SeriesMobParams("general_search", Boolean.TRUE);
            MobTracker.INSTANCE.getClass();
            MobTracker.LIZIZ(seriesMobParams);
        }
        final C0Y0B c0y0b = C0Y0B.LIZJ;
        c0y0b.getClass();
        if (!C0Y0B.LIZLLL) {
            Lazy lazy2 = SearchTools.LIZ;
            SearchTools.LIZIZ().registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0Y08
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(outState, "outState");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle2) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    try {
                        C0Y07 c0y07 = c0y0b;
                        c0y07.getClass();
                        if (c0y07.LIZ == null) {
                            Iterator<C0Y0A> it = c0y07.LIZIZ.iterator();
                            while (it.hasNext()) {
                                if (it.next().LIZ(activity)) {
                                }
                            }
                            return;
                        }
                        c0y0b.LIZ(activity);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ut.tra.ActivityParamsTransferCenter$getActParamsTransferCallbacks$1", "oaccr", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            C0Y0B.LIZLLL = true;
        }
        SearchResultActivityStack.LIZIZ(this);
        List<String> list2 = SearchBackGestureOptAB.LIZ;
        if (SearchBackGestureOptimize.LIZLLL() || SearchBackGestureOptAB.LJI().contains("general") || SearchBackGestureOptAB.LJI().contains("vertical") || SearchBackGestureOptAB.LJI().contains("photo_over_scroll_left") || SearchBackGestureOptAB.LJI().contains("intermediate")) {
            Intent intent2 = getIntent();
            SearchResultParam searchResultParam2 = (SearchResultParam) intent2.getSerializableExtra("searchParam");
            SearchEnterParam searchEnterParam8 = (SearchEnterParam) intent2.getSerializableExtra("search_enter_param");
            if (searchEnterParam8 == null) {
                if (searchResultParam2 != null) {
                    searchEnterParam8 = searchResultParam2.getSearchEnterParam();
                } else {
                    searchEnterParam8 = null;
                }
            }
            C1168140gOX.LJIJI(this).cl1(this, searchEnterParam8);
        }
        super.onCreate(bundle);
        C1178600gfP.LIZ.LIZJ(this);
        if (this.I == null) {
            this.I = C1220930hlg.LJIIJ(4, true, new InterfaceC1220940hlh() { // from class: X.0gf8
                @Override // X.InterfaceC1220940hlh
                public final Context LIZIZ() {
                    return this.LIZ;
                }

                @Override // X.InterfaceC1220940hlh
                public final LayoutInflater LIZ() {
                    LayoutInflater layoutInflater = this.LIZ.getLayoutInflater();
                    Intrinsics.checkNotNullExpressionValue(layoutInflater, "getLayoutInflater(...)");
                    return layoutInflater;
                }

                @Override // X.InterfaceC1220940hlh
                public final Resources LIZJ() {
                    Resources resources = super/*androidx.appcompat.app.AppCompatActivity*/.getResources();
                    Intrinsics.checkNotNullExpressionValue(resources, "access$getResources$s2083995762(...)");
                    return resources;
                }

                @Override // X.InterfaceC1220940hlh
                public final Resources.Theme LIZLLL() {
                    Resources.Theme theme = super/*android.app.Activity*/.getTheme();
                    Intrinsics.checkNotNullExpressionValue(theme, "access$getTheme$s2083995762(...)");
                    return theme;
                }
            });
        }
        v4();
        C1169910gRO.LIZ(this).LIZJ(When.SEARCH_PAGE_BOOT_START_AFTER_HANDLE_INTENT, null);
        SearchResultParam searchResultParamQ4 = q4();
        if ((searchResultParamQ4 != null && (keyword = searchResultParamQ4.getKeyword()) != null && StringUtilsKt.isNonNullOrEmpty(keyword)) || !SearchStartupPerfOptExperiment.isEnableV3) {
            F4();
        } else {
            C1162700gFl c1162700gFl = (C1162700gFl) C1169910gRO.LIZ(this).LIZLLL(C1162700gFl.class);
            if (c1162700gFl != null) {
                c1162700gFl.e = new WeakReference<>(this);
            }
        }
        final ?? r0 = new InterfaceC1212400hXv() { // from class: X.0gfJ
            @Override // X.InterfaceC1212400hXv
            public final boolean match(Object obj) {
                return obj instanceof C1212410hXw;
            }
        };
        FrescoMonitor.addMonitorHookV2(new IMonitorHookV2(r0) { // from class: X.0hXt
            public final InterfaceC1212400hXv LIZ;

            {
                this.LIZ = r0;
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0022  */
            @Override // com.optimize.statistics.IMonitorHookV2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final android.util.Pair<java.lang.Boolean, java.util.Map<java.lang.String, java.lang.Object>> onMonitorCompleted(com.facebook.imagepipeline.request.ImageRequest r13, java.lang.Object r14, java.lang.String r15, org.json.JSONObject r16, boolean r17, boolean r18) {
                /*
                    r12 = this;
                    java.lang.String r1 = "biz_tag"
                    X.0hXv r0 = r12.LIZ
                    r2 = 1
                    if (r0 == 0) goto L12
                    boolean r0 = r0.match(r14)
                    if (r0 != 0) goto L12
                    r0 = 1
                Le:
                    r5 = 0
                    if (r0 == 0) goto L14
                    return r5
                L12:
                    r0 = 0
                    goto Le
                L14:
                    r8 = r16
                    if (r8 == 0) goto L22
                    java.lang.String r0 = "is_request_network"
                    boolean r0 = r8.optBoolean(r0)     // Catch: java.lang.Throwable -> L63
                    if (r0 != r2) goto L22
                    r10 = 1
                    goto L23
                L22:
                    r10 = 0
                L23:
                    android.graphics.Point r0 = X.C1886770z5c.LIZ     // Catch: java.lang.Throwable -> L63
                    boolean r0 = r14 instanceof X.C1212410hXw     // Catch: java.lang.Throwable -> L63
                    if (r0 == 0) goto L61
                    r7 = r14
                    X.0hXw r7 = (X.C1212410hXw) r7     // Catch: java.lang.Throwable -> L63
                L2c:
                    r9 = r17
                    r11 = r18
                    r6 = r13
                    X.C1886770z5c.LIZJ(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L63
                    java.util.LinkedHashMap r2 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L63
                    r2.<init>()     // Catch: java.lang.Throwable -> L63
                    boolean r0 = r14 instanceof X.C1212410hXw     // Catch: java.lang.Throwable -> L63
                    if (r0 == 0) goto L54
                    r0 = r14
                    X.0hXw r0 = (X.C1212410hXw) r0     // Catch: java.lang.Throwable -> L63
                    java.lang.String r0 = r0.LIZ     // Catch: java.lang.Throwable -> L63
                    r2.put(r1, r0)     // Catch: java.lang.Throwable -> L63
                    r0 = r14
                    X.0hXw r0 = (X.C1212410hXw) r0     // Catch: java.lang.Throwable -> L63
                    java.lang.String r0 = r0.LIZIZ     // Catch: java.lang.Throwable -> L63
                    r2.put(r1, r0)     // Catch: java.lang.Throwable -> L63
                    X.0hXw r14 = (X.C1212410hXw) r14     // Catch: java.lang.Throwable -> L63
                    java.util.Map<java.lang.String, java.lang.Object> r0 = r14.LIZJ     // Catch: java.lang.Throwable -> L63
                    r2.putAll(r0)     // Catch: java.lang.Throwable -> L63
                L54:
                    android.util.Pair r1 = new android.util.Pair     // Catch: java.lang.Throwable -> L63
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r10)     // Catch: java.lang.Throwable -> L63
                    r1.<init>(r0, r2)     // Catch: java.lang.Throwable -> L63
                    kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L63
                    goto L76
                L61:
                    r7 = r5
                    goto L2c
                L63:
                    r4 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.h.ima2.com211"
                    java.lang.String r2 = "omocom21"
                    java.lang.String r1 = "java/lang/Throwable"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
                    kotlin.Result.m1866constructorimpl(r1)
                L76:
                    boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
                    if (r0 != 0) goto L7d
                    r5 = r1
                L7d:
                    android.util.Pair r5 = (android.util.Pair) r5
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1212380hXt.onMonitorCompleted(com.facebook.imagepipeline.request.ImageRequest, java.lang.Object, java.lang.String, org.json.JSONObject, boolean, boolean):android.util.Pair");
            }
        });
        if (C1178480gfD.LIZ == null) {
            final ?? r02 = new InterfaceC1212400hXv() { // from class: X.0gfI
                @Override // X.InterfaceC1212400hXv
                public final boolean match(Object obj) {
                    if (!(obj instanceof String) && obj != null) {
                        return false;
                    }
                    return true;
                }
            };
            C1178480gfD.LIZ = new IMonitorHookV2(r02) { // from class: X.0hXu
                public final InterfaceC1212400hXv LIZ;

                {
                    this.LIZ = r02;
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0022  */
                @Override // com.optimize.statistics.IMonitorHookV2
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final android.util.Pair<java.lang.Boolean, java.util.Map<java.lang.String, java.lang.Object>> onMonitorCompleted(com.facebook.imagepipeline.request.ImageRequest r13, java.lang.Object r14, java.lang.String r15, org.json.JSONObject r16, boolean r17, boolean r18) {
                    /*
                        r12 = this;
                        r7 = r14
                        X.0hXv r0 = r12.LIZ
                        r4 = 1
                        r3 = 0
                        if (r0 == 0) goto L12
                        boolean r0 = r0.match(r7)
                        if (r0 != 0) goto L12
                        r0 = 1
                    Le:
                        r5 = 0
                        if (r0 == 0) goto L14
                        return r5
                    L12:
                        r0 = 0
                        goto Le
                    L14:
                        r8 = r16
                        if (r8 == 0) goto L22
                        java.lang.String r0 = "is_request_network"
                        boolean r0 = r8.optBoolean(r0)     // Catch: java.lang.Throwable -> L9a
                        if (r0 != r4) goto L22
                        r10 = 1
                        goto L23
                    L22:
                        r10 = 0
                    L23:
                        com.bytedance.ies.abmock.ABManager r2 = com.bytedance.ies.abmock.ABManager.getInstance()     // Catch: java.lang.Throwable -> L9a
                        java.lang.String r1 = "search_image_reporter_opt"
                        r0 = 31744(0x7c00, float:4.4483E-41)
                        int r0 = r2.getIntValue(r4, r1, r0, r3)     // Catch: java.lang.Throwable -> L9a
                        if (r0 == r4) goto L32
                        r4 = 0
                    L32:
                        if (r4 == 0) goto L47
                        android.graphics.Point r0 = X.C1886830z5i.LIZ     // Catch: java.lang.Throwable -> L9a
                        boolean r0 = r7 instanceof java.lang.String     // Catch: java.lang.Throwable -> L9a
                        if (r0 == 0) goto L45
                        java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> L9a
                    L3c:
                        r9 = r17
                        r11 = r18
                        r6 = r13
                        X.C1886830z5i.LIZJ(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L9a
                        goto L47
                    L45:
                        r7 = r5
                        goto L3c
                    L47:
                        if (r8 == 0) goto L54
                        java.lang.String r0 = "duration"
                        java.lang.Object r0 = r8.opt(r0)     // Catch: java.lang.Throwable -> L9a
                        if (r0 == 0) goto L54
                        r0.toString()     // Catch: java.lang.Throwable -> L9a
                    L54:
                        if (r8 == 0) goto L61
                        java.lang.String r0 = "uri"
                        java.lang.Object r0 = r8.opt(r0)     // Catch: java.lang.Throwable -> L9a
                        if (r0 == 0) goto L61
                        r0.toString()     // Catch: java.lang.Throwable -> L9a
                    L61:
                        if (r8 == 0) goto L6e
                        java.lang.String r0 = "file_size"
                        java.lang.Object r0 = r8.opt(r0)     // Catch: java.lang.Throwable -> L9a
                        if (r0 == 0) goto L6e
                        r0.toString()     // Catch: java.lang.Throwable -> L9a
                    L6e:
                        if (r8 == 0) goto L7b
                        java.lang.String r0 = "applied_image_size"
                        java.lang.Object r0 = r8.opt(r0)     // Catch: java.lang.Throwable -> L9a
                        if (r0 == 0) goto L7b
                        r0.toString()     // Catch: java.lang.Throwable -> L9a
                    L7b:
                        if (r8 == 0) goto L88
                        java.lang.String r0 = "view_size"
                        java.lang.Object r0 = r8.opt(r0)     // Catch: java.lang.Throwable -> L9a
                        if (r0 == 0) goto L88
                        r0.toString()     // Catch: java.lang.Throwable -> L9a
                    L88:
                        java.util.LinkedHashMap r2 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L9a
                        r2.<init>()     // Catch: java.lang.Throwable -> L9a
                        android.util.Pair r1 = new android.util.Pair     // Catch: java.lang.Throwable -> L9a
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r10)     // Catch: java.lang.Throwable -> L9a
                        r1.<init>(r0, r2)     // Catch: java.lang.Throwable -> L9a
                        kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L9a
                        goto Lad
                    L9a:
                        r4 = move-exception
                        java.lang.String r3 = "c.s.a.u.aw.h.ima2.com269"
                        java.lang.String r2 = "omocom21"
                        java.lang.String r1 = "java/lang/Throwable"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                        java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
                        kotlin.Result.m1866constructorimpl(r1)
                    Lad:
                        boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
                        if (r0 != 0) goto Lb4
                        r5 = r1
                    Lb4:
                        android.util.Pair r5 = (android.util.Pair) r5
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1212390hXu.onMonitorCompleted(com.facebook.imagepipeline.request.ImageRequest, java.lang.Object, java.lang.String, org.json.JSONObject, boolean, boolean):android.util.Pair");
                }
            };
        }
        C1212390hXu c1212390hXu = C1178480gfD.LIZ;
        Intrinsics.checkNotNull(c1212390hXu, "null cannot be cast to non-null type com.ss.android.ugc.aweme.helper.imagex.ImageMonitorHook");
        if (c1212390hXu != null) {
            FrescoMonitor.addMonitorHookV2(c1212390hXu);
        }
        boolean z2 = C331701Ai.LIZ;
        if (z2) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, C2234501CQz.LIZ(this, getLayoutId()));
        } else {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, getLayoutId());
        }
        Lazy lazy3 = SearchPerformanceHelper.LIZ;
        if (!z2) {
            TransmitHandler transmitHandler = C1179530ggu.LIZ;
            transmitHandler.post(new ARunnableS352S0100000_16(this, 11));
            transmitHandler.post(new ARunnableS352S0100000_16(this, 12));
            transmitHandler.post(new ARunnableS359S0100000_23(this, 3));
        } else {
            String[] strArr = C335701Bw.LIZ;
            if (strArr != null) {
                if (ArraysKt___ArraysKt.contains(strArr, "SugLayoutInflateTask")) {
                    C1179530ggu.LIZ.post(new ARunnableS352S0100000_16(this, 12));
                }
                if (ArraysKt___ArraysKt.contains(strArr, "SearchMixVideoViewHolderLayoutsPreloadTask")) {
                    C1179530ggu.LIZ.post(new ARunnableS359S0100000_23(this, 3));
                }
            }
        }
        C878160YQh.LIZ.getClass();
        C878160YQh.LJJIIJZLJL(this);
        C900800ZFj.LIZ.LIZ();
        int iHashCode = hashCode();
        SearchEnterParam searchEnterParamL4 = l4();
        if (searchEnterParamL4 != null) {
            searchEnterParamL4.getEnterSearchFrom();
        }
        if (!TextUtils.isEmpty(CommentSuggestWordMap.LIZIZ) && (str = CommentSuggestWordMap.LIZIZ) != null) {
            ((SparseArray) CommentSuggestWordMap.LIZ.getValue()).put(iHashCode, str);
            CommentSuggestWordMap.LIZIZ = null;
        }
        C0YR2.LIZIZ.push(Integer.valueOf(hashCode()));
        if (C1168140gOX.LIZJ(this)) {
            C1166380gLh.LIZ(this);
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getBackground() == null) {
            C1166380gLh.LIZ(this);
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
            if (!C0Z8X.LIZ(this)) {
                i = C1166380gLh.LIZ;
            } else {
                i = C1166380gLh.LIZIZ;
            }
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2.setBackgroundColor(i);
        }
        if (((Boolean) SearchInfoViewEnable.LIZ.getValue()).booleanValue()) {
            ISearchInfoView searchInfoView = LocalTest.get().getSearchInfoView();
            if (searchInfoView != null) {
                View viewFindViewById = findViewById(R.id.f_);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                searchInfoView.addSearchInfoView(this, (ViewGroup) viewFindViewById);
            }
            IPanelController searchPanel = LocalTest.get().getSearchPanel();
            if (searchPanel != null) {
                searchPanel.registerButton(this, new ButtonBuilder() { // from class: X.0hMR
                    @Override // com.ss.android.ugc.aweme.local_test.services.IPanelViewBuilder
                    public final PanelItemInfo initPanelInfo() {
                        return new ButtonBuilder.Companion.ButtonInfo(new ALambdaS844S0100000_13(this.LIZ, 679), "清理settings图片文件", "", "jiangzilai.zilai");
                    }
                });
            }
            IPanelController searchPanel2 = LocalTest.get().getSearchPanel();
            if (searchPanel2 != null) {
                searchPanel2.registerButton(this, new ButtonBuilder() { // from class: X.0hMS
                    @Override // com.ss.android.ugc.aweme.local_test.services.IPanelViewBuilder
                    public final PanelItemInfo initPanelInfo() {
                        return new ButtonBuilder.Companion.ButtonInfo(new ALambdaS844S0100000_13(this.LIZ, 680), "清理keva缓存", "", "jiangzilai.zilai");
                    }
                });
            }
        }
        if (!SearchAdDebugInfoControlEnable.INSTANCE.isOpen()) {
            BulletEnv.Companion.getInstance().LIZ = false;
        }
        C879910YXa c879910YXa = C879910YXa.a;
        if (!C879910YXa.c) {
            C1181120gjT.LIZLLL("SearchDetailPageMonitor", "startMonitor");
            ApplicationHolder.getApplication().registerActivityLifecycleCallbacks(c879910YXa);
            EventBusWrapper.register(c879910YXa);
            C879910YXa.c = true;
        }
        C879910YXa.LIZIZ(this);
        C0Z8L c0z8l = C0Z8L.a;
        synchronized (c0z8l) {
            if (!C0Z8L.b) {
                C0Z8L.b = true;
                C0Z8G.LJIIIIZZ(c0z8l);
            }
        }
        C1178640gfT.a.LIZ();
        if (!AccountProxyService.userService().isLogin()) {
            ((Map) FilterSettingsModel.LIZ.getValue()).clear();
        }
        SearchAdLoadMoreParamsService.LJ().LIZJ(new SearchAdStackInfo());
        if (SearchAdHAREnableExperiment.LIZ().LIZIZ()) {
            SmartHARService.Companion.getClass();
            C135L.LIZ.triggerSmartHarPredict("0");
        }
        PerfServiceImpl.LIZ().createOrGetRoutePageReport("search", this);
        SearchResultParam searchResultParamQ42 = q4();
        if (searchResultParamQ42 != null && (searchEnterParam5 = searchResultParamQ42.getSearchEnterParam()) != null) {
            nationalTaskParams = searchEnterParam5.getNationalTaskParams();
        } else {
            nationalTaskParams = null;
        }
        NationalTaskServiceImpl.LJJIIJZLJL().LJIIL(nationalTaskParams);
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        SearchDynamicTools.LIZIZ(new Callable() { // from class: X.0giK
            @Override // java.util.concurrent.Callable
            public final Object call() {
                if (((Boolean) SearchPreloadBulletCoreExperiment.LIZ.getValue()).booleanValue()) {
                    IBulletService iBulletServiceCreateIBulletServicebyMonsterPlugin = BulletService.createIBulletServicebyMonsterPlugin(false);
                    iBulletServiceCreateIBulletServicebyMonsterPlugin.ensureInitialized(ILynxKitService.class);
                    iBulletServiceCreateIBulletServicebyMonsterPlugin.getBulletBid();
                }
                return Unit.INSTANCE;
            }
        });
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        SearchDynamicTools.LIZIZ(new ACallableS413S0100000_26(application, 19));
        SharedCollectStatusHelper sharedCollectStatusHelper = SharedCollectStatusHelper.LIZ;
        if (SharedCollectStatusHelper.LIZIZ == 0) {
            EventBusWrapper.register(sharedCollectStatusHelper);
        }
        SharedCollectStatusHelper.LIZIZ++;
        C1178550gfK.LIZ = true;
        Lazy lazy4 = SearchPerformanceHelper.LIZ;
        if (SearchStartupPerfOptExperiment.isEnableV3) {
            Task.callInBackground(new Callable() { // from class: X.0JdN
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    if (C1170690gSe.LIZ) {
                        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).momentsService().getEffectSdkVersion();
                    }
                    return Unit.INSTANCE;
                }
            });
        } else if (C1170690gSe.LIZ) {
            Task.callInBackground(new Callable() { // from class: X.0JdM
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).momentsService().getEffectSdkVersion();
                }
            });
        }
        FamiliarTabService.INSTANCE.getSocialSceneService().enterSearchScene();
        if (C212600l7.LIZ) {
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null) {
                iLiveOuterServiceLLLLLLIL.LLIILZL();
                boolValueOf = Boolean.valueOf(C2329561G0p.LIZ.hasPluginLoaded());
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && (iLiveVideoFloatWindowService2 = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class)) != null) {
                iLiveVideoFloatWindowService2.stopShowNow();
            }
        } else if (LiveOuterService.LLLLLLIL().isLiveAvailable() && (iLiveVideoFloatWindowService = (ILiveVideoFloatWindowService) ServiceManager.getService(ILiveVideoFloatWindowService.class)) != null) {
            iLiveVideoFloatWindowService.stopShowNow();
        }
        SearchEnterParam searchEnterParamL42 = l4();
        if (searchEnterParamL42 != null) {
            enterSearchFrom2 = searchEnterParamL42.getEnterSearchFrom();
        } else {
            enterSearchFrom2 = null;
        }
        C1178410gf6 c1178410gf6 = C898920Z8d.LIZ;
        if (c1178410gf6 != null && c1178410gf6.LJ()) {
            String simpleName = getClass().getSimpleName();
            List<String> listLIZ = c1178410gf6.LIZ();
            if (listLIZ != null && listLIZ.contains(simpleName) && (enterSearchFrom2 == null || enterSearchFrom2.length() == 0 || (mapLIZIZ = c1178410gf6.LIZIZ()) == null || (list = mapLIZIZ.get(simpleName)) == null || !list.contains(enterSearchFrom2))) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (jCurrentTimeMillis2 >= c1178410gf6.LIZLLL() && jCurrentTimeMillis2 <= c1178410gf6.LIZJ() && (window = getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                    Paint paint = new Paint();
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(0.0f);
                    paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setLayerType(2, paint);
                }
            }
        }
        C1185610gqi c1185610gqi = this.u;
        if (c1185610gqi != null) {
            c1185610gqi.LIZ(this);
        }
        if (!((Boolean) SearchBulletBidRegisterOptimizeExperiment.LIZ.getValue()).booleanValue()) {
            SearchBulletRegister.LIZIZ();
        }
        TransmitHandler transmitHandler2 = BytesyncStreamDataManager.LIZ;
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0ggf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TransmitHandler transmitHandler3 = BytesyncStreamDataManager.LIZ;
                IByteSyncInitService iByteSyncInitServiceCreateIByteSyncInitServicebyMonsterPlugin = ByteSyncInitServiceImpl.createIByteSyncInitServicebyMonsterPlugin(false);
                if (iByteSyncInitServiceCreateIByteSyncInitServicebyMonsterPlugin != null) {
                    iByteSyncInitServiceCreateIByteSyncInitServicebyMonsterPlugin.initByteSyncSdk();
                }
            }
        });
        if (SearchTool.LJIIJJI()) {
            boolean z3 = SearchTestEnv.LIZ;
            final ALambdaS857S0100000_26 aLambdaS857S0100000_26 = new ALambdaS857S0100000_26(this, 449);
            if (SearchTestEnv.LIZ) {
                IPanelController searchPanel3 = LocalTest.get().getSearchPanel();
                if (searchPanel3 != null) {
                    searchPanel3.registerSwitch(this, new SwitchBuilder() { // from class: X.0hKV
                        @Override // com.ss.android.ugc.aweme.local_test.services.IPanelViewBuilder
                        public final PanelItemInfo initPanelInfo() {
                            return new SwitchBuilder.Companion.SwitchButtonInfo(SearchTestEnv.LIZIZ, new ALambdaS905S0100000_21(aLambdaS857S0100000_26, (Function0<Unit>) 209), "强制Lynx异步渲染(会退出搜索)", "仅测试异步预渲染不生效时使用，重启app后失效", "jiangzilai");
                        }
                    });
                }
                IPanelController searchPanel4 = LocalTest.get().getSearchPanel();
                if (searchPanel4 != null) {
                    searchPanel4.registerSwitch(this, new SwitchBuilder() { // from class: X.0hKW
                        @Override // com.ss.android.ugc.aweme.local_test.services.IPanelViewBuilder
                        public final PanelItemInfo initPanelInfo() {
                            return new SwitchBuilder.Companion.SwitchButtonInfo(SearchTestEnv.LIZJ, AFLambdaS379S0000000_21.get$arr$(108), "Lynx在主线程渲染时，同时进行异步渲染", "仅异步预渲染有问题时临时关闭，重启app后失效", "jiangzilai");
                        }
                    });
                }
            }
            SearchTestEnv.LIZIZ(this);
            View viewFindViewById2 = findViewById(R.id.f_);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            SearchTestEnv.LIZ((ViewGroup) viewFindViewById2, this);
        }
        if (!z) {
            Lazy<Keva> lazy5 = MultiColumnViewModel.f9482m;
            MultiColumnViewModel multiColumnViewModelLIZIZ = C886210Yiu.LIZIZ(this);
            if (multiColumnViewModelLIZIZ != null) {
                multiColumnViewModelLIZIZ.fl1();
            }
        }
        this.D.LIZ(this);
        TransmitHandler transmitHandler3 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler3, "SearchResultActivity_com_ss_android_ugc_aweme_search_activity_SearchResultActivity__onCreate$___twin___");
        transmitHandler3.post(new Runnable() { // from class: X.0gOx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1168460gP3 c1168460gP3 = C1168440gP1.LIZ;
                C1168380gOv c1168380gOv2 = C1168440gP1.LIZIZ;
                if (c1168380gOv2 != null) {
                    c1168380gOv2.LJIIJJI = System.currentTimeMillis();
                }
            }
        });
        C1168380gOv c1168380gOv2 = C1168440gP1.LIZIZ;
        if (c1168380gOv2 != null) {
            c1168380gOv2.LJIILL = System.currentTimeMillis() - c1168380gOv2.LJIILJJIL;
        }
        if (bundle != null) {
            numValueOf = Integer.valueOf(bundle.getInt("previousMyPid"));
        }
        this.B = numValueOf;
        SearchEnterParam searchEnterParamL43 = l4();
        if (searchEnterParamL43 != null && searchEnterParamL43.getSearchBarTransAnimInfoBundle() != null) {
            overridePendingTransition(0, 0);
        }
        SearchImagePreConnectHelper.LIZIZ(1);
        if (SearchBackGestureOptAB.LIZ(this)) {
            final SwipeBackLayout swipeBackLayoutX3 = X3();
            if (swipeBackLayoutX3 != null) {
                if (SearchBackGestureOptimize.LIZIZ(this) && SearchBackGestureOptimize.LIZJ().getXiaomiSwipeBugFix()) {
                    SearchResultFragment searchResultFragmentO4 = o4();
                    if (searchResultFragmentO4 != null) {
                        searchResultFragmentO4.FX(j4().yl1().getValue());
                    }
                } else {
                    swipeBackLayoutX3.setEnableGesture(SearchBackGestureOptAB.LIZ(this));
                }
                Integer numLIZ = SearchBackGestureOptEdgeConfigAB.LIZ(this);
                if (numLIZ != null) {
                    swipeBackLayoutX3.setEdgeLevel(numLIZ.intValue());
                }
                ((ArrayList) swipeBackLayoutX3.x).add(new C1167600gNf() { // from class: X.0gNd
                    /* JADX WARN: Removed duplicated region for block: B:32:0x008d  */
                    @Override // X.C1167600gNf, X.InterfaceC1200720hF5
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onDragStateChange(int r7) {
                        /*
                            r6 = this;
                            com.ss.android.ugc.aweme.search.activity.SearchResultActivity r0 = r6.LIZ
                            boolean r0 = r0.swipeBackPriority()
                            r3 = 1
                            if (r0 == 0) goto L5c
                            com.ss.android.ugc.aweme.search.activity.SearchResultActivity r0 = r6.LIZ
                            com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBackViewModel r2 = X.C860960XjH.LIZ(r0)
                            if (r2 == 0) goto L5c
                            com.ss.android.ugc.aweme.search.activity.SearchResultActivity r5 = r6.LIZ
                            com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel r0 = r5.j4()
                            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r0 = r0.yl1()
                            java.lang.Object r4 = r0.getValue()
                            java.lang.Integer r4 = (java.lang.Integer) r4
                            if (r4 == 0) goto L8d
                            int r0 = r4.intValue()
                            if (r0 == r3) goto L8a
                            int r1 = r4.intValue()
                            r0 = 2
                            if (r1 == r0) goto L8a
                            int r1 = r4.intValue()
                            r0 = 3
                            if (r1 == r0) goto L8a
                            int r0 = r4.intValue()
                            if (r0 != 0) goto L8d
                            kotlin.Lazy r0 = r5.o
                            java.lang.Object r0 = r0.getValue()
                            com.ss.android.ugc.aweme.helper.ambient.SearchTabStatusViewModel r0 = (com.ss.android.ugc.aweme.helper.ambient.SearchTabStatusViewModel) r0
                            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r0 = r0.Zk1()
                            java.lang.Object r0 = r0.getValue()
                            com.ss.android.ugc.aweme.helper.ambient.TabInfo r0 = (com.ss.android.ugc.aweme.helper.ambient.TabInfo) r0
                            if (r0 == 0) goto L87
                            int r1 = r0.LIZ
                            int r0 = X.C1165780gKj.LIZIZ
                            if (r1 != r0) goto L87
                            com.ss.android.ugc.aweme.search.swipeback.DragScene r0 = com.ss.android.ugc.aweme.search.swipeback.DragScene.GENERAL
                        L59:
                            r2.bl1(r7, r0)
                        L5c:
                            if (r7 != r3) goto L86
                            com.ss.android.ugc.aweme.search.activity.SearchResultActivity r0 = r6.LIZ
                            com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBackViewModel r1 = r0.r4()
                            if (r1 == 0) goto L72
                            com.ss.android.ugc.aweme.search.swipeback.SwipeBackLayout r0 = r2
                            float r0 = r0.getDownX()
                            java.lang.Float r0 = java.lang.Float.valueOf(r0)
                            r1.d = r0
                        L72:
                            com.ss.android.ugc.aweme.search.activity.SearchResultActivity r0 = r6.LIZ
                            com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBackViewModel r1 = r0.r4()
                            if (r1 == 0) goto L86
                            com.ss.android.ugc.aweme.search.swipeback.SwipeBackLayout r0 = r2
                            float r0 = r0.getDownY()
                            java.lang.Float r0 = java.lang.Float.valueOf(r0)
                            r1.e = r0
                        L86:
                            return
                        L87:
                            com.ss.android.ugc.aweme.search.swipeback.DragScene r0 = com.ss.android.ugc.aweme.search.swipeback.DragScene.VERTICAL
                            goto L59
                        L8a:
                            com.ss.android.ugc.aweme.search.swipeback.DragScene r0 = com.ss.android.ugc.aweme.search.swipeback.DragScene.INTERMEDIATE
                            goto L59
                        L8d:
                            com.ss.android.ugc.aweme.search.swipeback.DragScene r0 = com.ss.android.ugc.aweme.search.swipeback.DragScene.IDLE
                            goto L59
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1167580gNd.onDragStateChange(int):void");
                    }
                });
            }
            SearchSwipeBackViewModel searchSwipeBackViewModelR4 = r4();
            if (searchSwipeBackViewModelR4 != null) {
                searchSwipeBackViewModelR4.Zk1(this, new C1163630gHG<>(new ALambdaS963S0100000_26(this, 21)));
            }
        }
    }

    @Override // android.app.Activity
    public final void overridePendingTransition(int i, int i2) {
        super.overridePendingTransition(i, i2);
    }

    public void B4(Intent intent, Bundle bundle) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (SearchStartupPerfOptExperiment.LJFF) {
            boolean z = false;
            if (bundle != null) {
                Serializable serializable = bundle.getSerializable("searchParam");
                Serializable serializable2 = null;
                if (!(serializable instanceof SearchResultParam)) {
                    serializable = null;
                }
                Serializable serializable3 = bundle.getSerializable("search_enter_param");
                if (serializable3 instanceof SearchEnterParam) {
                    serializable2 = serializable3;
                }
                if (serializable != null) {
                    intent.putExtra("searchParam", serializable);
                    z = true;
                }
                if (serializable2 != null) {
                    intent.putExtra("search_enter_param", serializable2);
                }
            }
            w4(intent, bundle, z);
        }
    }

    public void H4(Intent intent, SearchEnterParam searchEnterParam) {
        Integer numValueOf;
        Integer numValueOf2;
        int intExtra = intent.getIntExtra("translation_type", 0);
        if (intExtra == 0 && searchEnterParam.getCloseLastActFadeAnim()) {
            intExtra = 2;
        }
        if (SearchExperienceOptExperiment.LIZ(1)) {
            overridePendingTransition(0, 0);
            return;
        }
        SearchEnterParam searchEnterParam2 = C1168140gOX.LJIJI(this).a;
        if (searchEnterParam2 != null && (numValueOf2 = Integer.valueOf(searchEnterParam2.getCloseTransition())) != null && (numValueOf2.intValue() == 3 || numValueOf2.intValue() == 4)) {
            return;
        }
        SearchEnterParam searchEnterParam3 = C1168140gOX.LJIJI(this).a;
        if (searchEnterParam3 != null && (numValueOf = Integer.valueOf(searchEnterParam3.getCloseTransition())) != null && numValueOf.intValue() == 5) {
            intExtra = 1;
        }
        C0O2W.LIZ(intExtra, this, true);
    }

    public void d4(SearchResultParam param, SearchEnterParam searchEnterParam) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(this, "context");
        Bundle bundle = new Bundle();
        bundle.putSerializable("searchParam", param);
        bundle.putSerializable("search_enter_param", searchEnterParam);
        SearchResultFragment searchResultFragmentLJJIIJZLJL = C1168060gOP.LIZ(this).LJJIIJZLJL();
        searchResultFragmentLJJIIJZLJL.setArguments(bundle);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.replace(R.id.hkp, searchResultFragmentLJJIIJZLJL, "container");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public final void E4(boolean z, boolean z2) {
        String strHV;
        NextLiveData<Integer> nextLiveDataYl1;
        SearchSwipeBackViewModel searchSwipeBackViewModelLIZ;
        SearchResultFragment searchResultFragmentO4 = o4();
        Integer value = null;
        if (searchResultFragmentO4 != null) {
            strHV = searchResultFragmentO4.HV();
        } else {
            strHV = null;
        }
        if (SearchBackServiceImpl.LIZJ().LIZ(this)) {
            return;
        }
        if (((SearchAdEggViewModel) this.j.getValue()).isShowing()) {
            C0YXN c0yxn = ((SearchAdEggViewModel) this.j.getValue()).a;
            if (c0yxn != null) {
                c0yxn.close();
                return;
            }
            return;
        }
        if (CommercialFlowFeedDependImpl.LIZ().isAnchorLightWebPageShowing(this)) {
            CommercialFlowFeedDependImpl.LIZ().dismissAnchorLightWebPage(this);
            return;
        }
        Iterator it = ((ArrayList) this.s).iterator();
        while (it.hasNext()) {
            InterfaceC714370RtQ interfaceC714370RtQ = (InterfaceC714370RtQ) it.next();
            if ((interfaceC714370RtQ instanceof C1384500m1V) && ((C1384500m1V) interfaceC714370RtQ).onKeyDown(4, null)) {
                return;
            }
        }
        CommentService.LIZ.getClass();
        if (CommentServiceImpl.LLLL().LJJLJ(this)) {
            return;
        }
        if (CommercialFlowFeedDependImpl.LIZ().LJIIL(this)) {
            try {
                List<InterfaceC714370RtQ> list = this.s;
                if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
                    Iterator it2 = ((ArrayList) list).iterator();
                    while (it2.hasNext()) {
                        if (((InterfaceC714370RtQ) it2.next()).onKeyDown(4, null)) {
                            return;
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.act.sea63", "onBackPressedInner", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("container");
        if (fragmentFindFragmentByTag instanceof SearchResultFragment) {
            if (SearchBackGestureOptimize.LIZJ().getGestureForbidInteractEnable() && SearchBackGestureOptimize.LIZIZ(this) && (((searchSwipeBackViewModelLIZ = C860960XjH.LIZ(this)) != null && searchSwipeBackViewModelLIZ.Yk1()) || SearchPageSlideTool.LIZ)) {
                return;
            }
            SearchIntermediateViewModel searchIntermediateViewModelJ4 = j4();
            if (searchIntermediateViewModelJ4 != null && (nextLiveDataYl1 = searchIntermediateViewModelJ4.yl1()) != null) {
                value = nextLiveDataYl1.getValue();
            }
            SearchResultFragment searchResultFragment = (SearchResultFragment) fragmentFindFragmentByTag;
            C1178020geT.LJ(this, value, TriggerCloseHalfType.OTHER_ANIM, searchResultFragment);
            if (searchResultFragment.Fo(z, z2)) {
                return;
            }
        }
        if (SearchBackGestureOptimize.LJI(this)) {
            if (this.C) {
                return;
            }
            this.C = true;
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new SearchResultActivity$onBackPressedInner$3(z2, this, z, strHV, null), 3, null);
            return;
        }
        c4(strHV, C677230Qac.LIZ(), null, z, z2);
        super.onBackPressed();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper
    public final void onApplyThemeResource(Resources.Theme theme, int i, boolean z) {
        super.onApplyThemeResource(theme, i, z);
        C1220930hlg.LJII(this.I);
    }

    public static void w4(Intent intent, Bundle bundle, boolean z) {
        if (SearchStartupPerfOptExperiment.LJFF && intent != null) {
            Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS117S0110000_1(bundle, z, 7));
            Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(intent, 448));
            String stringExtra = intent.getStringExtra("_searchParam_key");
            if (stringExtra == null) {
                if (!z) {
                    ((Boolean) lazy2.getValue()).booleanValue();
                }
                EnsureManager.ensureNotReachHere((String) lazy.getValue());
                return;
            }
            Lazy lazy3 = SearchIntentParamOptHelper.LIZ;
            Lazy lazy4 = SearchIntentParamOptHelper.LIZ;
            C1170500gSL c1170500gSL = (C1170500gSL) ((Map) lazy4.getValue()).get(stringExtra);
            ((Map) lazy4.getValue()).remove(stringExtra);
            if (c1170500gSL == null) {
                if (z) {
                    return;
                }
                EnsureManager.ensureNotReachHere((String) lazy.getValue());
            } else {
                intent.putExtra("searchParam", c1170500gSL.LIZ);
                intent.putExtra("search_enter_param", c1170500gSL.LIZIZ);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        SearchResultParam searchResultParamQ4;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        SearchEnterParam searchEnterParamL4 = l4();
        if (searchEnterParamL4 != null && C1167910gOA.LIZ(searchEnterParamL4) && i == 19345 && (searchResultParamQ4 = q4()) != null) {
            t4(searchResultParamQ4, null, UGCMonitor.TYPE_PHOTO);
        }
        ActivityResultListener activityResultListener = this.f11989t;
        if (activityResultListener != null) {
            activityResultListener.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    public final void t4(SearchResultParam searchResultParam, Aweme aweme, String str) {
        SearchEnterParam searchEnterParam;
        Integer numValueOf;
        boolean z;
        String str2;
        if (searchResultParam != null && (searchEnterParam = searchResultParam.getSearchEnterParam()) != null) {
            if (Intrinsics.areEqual(searchEnterParam.getSearchStyle(), "commodity_center") && StringUtilsKt.isNonNullOrEmpty(searchResultParam.getKeyword()) && C1167910gOA.LIZ(searchEnterParam)) {
                return;
            }
            if (StringUtilsKt.isNonNullOrEmpty(searchResultParam.getKeyword()) && TextUtils.equals(searchEnterParam.getTargetTabName(), "experience")) {
                return;
            }
            ISearchGoldService iSearchGoldServiceLLLLZI = C1IUN.LIZJ.LLLLZI();
            final EnterSearchMobEvent enterSearchMobEvent = new EnterSearchMobEvent();
            enterSearchMobEvent.LJJIJIIJI(searchEnterParam.getEnterSearchFrom());
            enterSearchMobEvent.LJJIJIL(searchEnterParam.getGroupId());
            enterSearchMobEvent.LJJIJIIJIL(searchEnterParam.getEnterGroupId());
            enterSearchMobEvent.LJJIFFI(searchEnterParam.getAuthorId());
            enterSearchMobEvent.LJJJ(searchEnterParam.getPreviousPage());
            enterSearchMobEvent.LJJLIIIJLLLLLLLZ(searchEnterParam.getPoiId());
            enterSearchMobEvent.LJLJL(searchEnterParam);
            if (aweme != null) {
                numValueOf = Integer.valueOf(aweme.getAwemeType());
            } else {
                numValueOf = null;
            }
            String strValueOf = String.valueOf(numValueOf);
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            enterSearchMobEvent.LJ("aweme_type", strValueOf, c8398039t);
            enterSearchMobEvent.LJ("is_coin", ISearchGoldService.DefaultImpls.getGoldTypeMobParam$default(iSearchGoldServiceLLLLZI, null, 1, null), c8398039t);
            enterSearchMobEvent.LJ("is_ad_coin", iSearchGoldServiceLLLLZI.getGoldTypeMobParam("search_ad"), c8398039t);
            enterSearchMobEvent.LJ("is_ecom_coin", iSearchGoldServiceLLLLZI.getGoldTypeMobParam("search_ecom"), c8398039t);
            enterSearchMobEvent.LJ("task_type", iSearchGoldServiceLLLLZI.getGoldTaskTypeParam(), c8398039t);
            enterSearchMobEvent.LJ("icon_type", searchResultParam.getIconType(), c8398039t);
            String videoPhWord = searchEnterParam.getVideoPhWord();
            if (videoPhWord != null && !StringsKt__StringsKt.isBlank(videoPhWord)) {
                z = false;
            } else {
                z = true;
            }
            String str3 = "0";
            if (z) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            enterSearchMobEvent.LJ("is_personal_words", str2, c8398039t);
            if (searchEnterParam.isHalfScreen()) {
                str3 = ProfileManager.VERSION;
            }
            enterSearchMobEvent.LJ("is_half_screen", str3, c8398039t);
            enterSearchMobEvent.LIZLLL("search_entrance_style", searchEnterParam.getHomepageMallSearchStyle());
            if (Intrinsics.areEqual(searchEnterParam.getEnterSearchFrom(), "search_widget")) {
                enterSearchMobEvent.LJ("widget_type", searchEnterParam.getWidgetType(), c8398039t);
                enterSearchMobEvent.LJ("add_widget_type", searchEnterParam.getAddWidgetType(), c8398039t);
                enterSearchMobEvent.LJ("widget_tool_type", searchEnterParam.getWidgetToolType(), c8398039t);
                enterSearchMobEvent.LJ("widget_install_type", searchEnterParam.getWidgetInstallType(), c8398039t);
                enterSearchMobEvent.LIZLLL("words_content", searchEnterParam.getWordsContent());
            }
            String str4 = "others_homepage";
            if (Intrinsics.areEqual(searchEnterParam.getEnterSearchFrom(), "others_homepage")) {
                enterSearchMobEvent.LIZLLL("homepage_author_id", searchEnterParam.getAuthorId());
                if (C1168140gOX.LJIIIZ(searchEnterParam)) {
                    str4 = "personal_homepage";
                }
                enterSearchMobEvent.LJJIJIIJI(str4);
                enterSearchMobEvent.LJJJ(searchEnterParam.getPreviousPage());
            }
            if (Intrinsics.areEqual(searchEnterParam.getEnterSearchFrom(), "personal_homepage")) {
                enterSearchMobEvent.LIZLLL("author_id", searchEnterParam.getAuthorId());
                enterSearchMobEvent.LJJJ(searchEnterParam.getPreviousPage());
            }
            enterSearchMobEvent.LIZLLL("page_type", C1164640gIt.LIZ(this));
            if (searchEnterParam.getMobParamsExtra() != null) {
                try {
                    Map<String, String> mapLIZIZ = C1167910gOA.LIZIZ(searchEnterParam);
                    if (mapLIZIZ != null) {
                        for (Map.Entry entry : ((LinkedHashMap) mapLIZIZ).entrySet()) {
                            enterSearchMobEvent.LIZLLL((String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.act.sea63", "henseam", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            if (C1167910gOA.LIZ(searchEnterParam)) {
                enterSearchMobEvent.LIZLLL("current_page", str);
                enterSearchMobEvent.LIZLLL("enter_type", "page");
            }
            if (!TextUtils.equals(this.d, "search_order_center") && !TextUtils.equals(this.d, "homepage_life")) {
                enterSearchMobEvent.post();
            } else {
                getSupportFragmentManager().registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0gLg
                    /* JADX WARN: Removed duplicated region for block: B:22:0x0060 A[LOOP:0: B:20:0x005a->B:22:0x0060, LOOP_END] */
                    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onFragmentCreated(androidx.fragment.app.FragmentManager r5, androidx.fragment.app.Fragment r6, android.os.Bundle r7) {
                        /*
                            r4 = this;
                            java.lang.String r0 = "fm"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                            java.lang.String r0 = "fragment"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                            super.onFragmentCreated(r5, r6, r7)
                            X.0YDX r0 = com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService.LIZ
                            r0.getClass()
                            com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService r0 = X.C0YDX.LIZ()
                            r2 = 1
                            if (r0 == 0) goto L7f
                            boolean r0 = r0.LJJIJLIJ(r6)
                            if (r0 != r2) goto L7f
                            r1 = 1
                        L20:
                            com.ss.android.ugc.aweme.search.life.api.ISearchLifeService r0 = com.ss.android.ugc.aweme.life.service.SearchLifeService.LJIIJ()
                            if (r0 == 0) goto L7d
                            boolean r0 = r0.LJII(r6)
                            if (r0 != r2) goto L7d
                        L2c:
                            if (r1 != 0) goto L78
                            if (r2 == 0) goto L86
                        L30:
                            com.ss.android.ugc.aweme.search.activity.SearchResultActivity r0 = r4.a
                            com.ss.android.ugc.aweme.discover.ui.SearchResultFragment r0 = r0.o4()
                            if (r0 == 0) goto L3f
                            com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment r0 = r0.NW()
                            if (r0 == 0) goto L3f
                            r6 = r0
                        L3f:
                            java.lang.String r3 = "a1128.b7968.c0.d0"
                        L41:
                            com.bytedance.android.btm.api.BtmSDK r2 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
                            com.bytedance.android.btm.api.model.PageFinder r1 = com.bytedance.android.btm.api.model.PageFinder.via(r6)
                            java.lang.String r0 = "via(...)"
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                            java.util.Map r0 = r2.createReportParams(r3, r1)
                            com.ss.android.ugc.aweme.search.mob.EnterSearchMobEvent r3 = r2
                            java.util.Set r0 = r0.entrySet()
                            java.util.Iterator r2 = r0.iterator()
                        L5a:
                            boolean r0 = r2.hasNext()
                            if (r0 == 0) goto L81
                            java.lang.Object r0 = r2.next()
                            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                            java.lang.Object r1 = r0.getKey()
                            java.lang.String r1 = (java.lang.String) r1
                            java.lang.Object r0 = r0.getValue()
                            java.lang.String r0 = java.lang.String.valueOf(r0)
                            r3.LIZLLL(r1, r0)
                            goto L5a
                        L78:
                            if (r2 != 0) goto L30
                            java.lang.String r3 = "a1128.b1925.c0.d0"
                            goto L41
                        L7d:
                            r2 = 0
                            goto L2c
                        L7f:
                            r1 = 0
                            goto L20
                        L81:
                            com.ss.android.ugc.aweme.search.mob.EnterSearchMobEvent r0 = r2
                            r0.post()
                        L86:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1166370gLg.onFragmentCreated(androidx.fragment.app.FragmentManager, androidx.fragment.app.Fragment, android.os.Bundle):void");
                    }
                }, true);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.bytedance.common.utility.ICustomToast
    public final void showCustomToast(int i, String str, int i2, int i3) {
        if (i == 0 && i2 == 2000 && i3 == 17) {
            DmtToast.makeNegativeToast(getApplication(), str).show();
        } else {
            super.showCustomToast(i, str, i2, i3);
        }
    }

    public final void c4(final String str, final String str2, String str3, boolean z, boolean z2) {
        final String str4;
        final String currentTabName;
        final Float f;
        SearchSwipeBackViewModel searchSwipeBackViewModelR4;
        final String str5 = str3;
        if (z2) {
            str4 = "slide";
        } else if (z) {
            str4 = "system_back";
        } else {
            str4 = "click";
        }
        if (z2) {
            str5 = "drawer";
        } else if (str5 == null) {
            str5 = "default";
        }
        SearchResultFragment searchResultFragmentO4 = o4();
        final Float f2 = null;
        if (searchResultFragmentO4 != null) {
            currentTabName = searchResultFragmentO4.getCurrentTabName();
        } else {
            currentTabName = null;
        }
        if (z2 && (searchSwipeBackViewModelR4 = r4()) != null) {
            f = searchSwipeBackViewModelR4.d;
        } else {
            f = null;
            if (z2) {
            }
            Task.call(new Callable() { // from class: X.0ggv
                /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
                @Override // java.util.concurrent.Callable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object call() {
                    /*
                        r7 = this;
                        com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
                        java.lang.String r3 = r4
                        if (r3 == 0) goto L23
                        int r1 = r3.hashCode()
                        r0 = -1787927206(0xffffffff956e655a, float:-4.814367E-26)
                        if (r1 == r0) goto Lc3
                        r0 = -829587742(0xffffffffce8d7ee2, float:-1.18695142E9)
                        if (r1 == r0) goto Lb7
                        r0 = 114245(0x1be45, float:1.60091E-40)
                        if (r1 != r0) goto L23
                        java.lang.String r4 = "sug"
                        boolean r0 = r3.equals(r4)
                        if (r0 != 0) goto L25
                    L23:
                        java.lang.String r4 = r4
                    L25:
                        java.lang.String r3 = r5
                        java.lang.String r1 = ""
                        if (r3 != 0) goto L2c
                        r3 = r1
                    L2c:
                        java.lang.String r0 = "tab_id"
                        r2.appendParam(r0, r3)
                        if (r4 != 0) goto L34
                        r4 = r1
                    L34:
                        java.lang.String r0 = "from_page"
                        r2.appendParam(r0, r4)
                        java.lang.String r0 = r6
                        if (r0 == 0) goto L3e
                        r1 = r0
                    L3e:
                        java.lang.String r0 = "to_page"
                        r2.appendParam(r0, r1)
                        java.lang.String r1 = "quit_method"
                        java.lang.String r0 = r7
                        r2.appendParam(r1, r0)
                        java.lang.String r1 = "animation_type"
                        java.lang.String r0 = r8
                        r2.appendParam(r1, r0)
                        java.lang.String r0 = r7
                        java.lang.String r5 = "slide"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
                        r3 = -4616189618054758400(0xbff0000000000000, double:-1.0)
                        if (r0 == 0) goto L61
                        java.lang.Float r1 = r2
                        if (r1 != 0) goto L65
                    L61:
                        java.lang.Double r1 = java.lang.Double.valueOf(r3)
                    L65:
                        java.lang.String r0 = "slide_x"
                        r2.appendParam(r0, r1)
                        java.lang.String r0 = r7
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
                        if (r0 == 0) goto L76
                        java.lang.Float r1 = r3
                        if (r1 != 0) goto L7a
                    L76:
                        java.lang.Double r1 = java.lang.Double.valueOf(r3)
                    L7a:
                        java.lang.String r0 = "slide_y"
                        r2.appendParam(r0, r1)
                        android.content.Context r0 = r1
                        if (r0 == 0) goto La1
                        int r0 = com.ss.android.ugc.aweme.base.utils.ScreenUtils.getScreenWidth(r0)
                        float r0 = (float) r0
                        java.lang.Float r1 = java.lang.Float.valueOf(r0)
                        java.lang.String r0 = "screen_width"
                        r2.appendParam(r0, r1)
                        android.content.Context r0 = r1
                        int r0 = com.ss.android.ugc.aweme.base.utils.ScreenUtils.getScreenHeight(r0)
                        float r0 = (float) r0
                        java.lang.Float r1 = java.lang.Float.valueOf(r0)
                        java.lang.String r0 = "screen_height"
                        r2.appendParam(r0, r1)
                    La1:
                        java.lang.String r0 = "hp_secondary_page_back_quit"
                        java.util.Map r1 = r2.builder()
                        java.lang.String r2 = "com.ss.android.ugc.aweme.search.swipeback.SearchPageSlideTool"
                        java.lang.String r3 = "com.ss.android.ugc.aweme.search.swipeback.SearchPageSlideTool$mobPageBackQuit$1"
                        java.lang.String r4 = "call"
                        java.lang.String r5 = "()V"
                        java.lang.String r6 = "0"
                        com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r0, r1, r2, r3, r4, r5, r6)
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    Lb7:
                        java.lang.String r0 = "search_middle_page"
                        boolean r0 = r3.equals(r0)
                        if (r0 == 0) goto L23
                        java.lang.String r4 = "square"
                        goto L25
                    Lc3:
                        java.lang.String r0 = "search_result_page"
                        boolean r0 = r3.equals(r0)
                        if (r0 == 0) goto L23
                        java.lang.String r4 = "result"
                        goto L25
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.CallableC1179540ggv.call():java.lang.Object");
                }
            }, ThreadPoolHelper.getBackgroundExecutor());
        }
        SearchSwipeBackViewModel searchSwipeBackViewModelR42 = r4();
        if (searchSwipeBackViewModelR42 != null) {
            f2 = searchSwipeBackViewModelR42.e;
        }
        Task.call(new Callable() { // from class: X.0ggv
            @Override // java.util.concurrent.Callable
            public final Object call() {
                /*
                    this = this;
                    com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
                    java.lang.String r3 = r4
                    if (r3 == 0) goto L23
                    int r1 = r3.hashCode()
                    r0 = -1787927206(0xffffffff956e655a, float:-4.814367E-26)
                    if (r1 == r0) goto Lc3
                    r0 = -829587742(0xffffffffce8d7ee2, float:-1.18695142E9)
                    if (r1 == r0) goto Lb7
                    r0 = 114245(0x1be45, float:1.60091E-40)
                    if (r1 != r0) goto L23
                    java.lang.String r4 = "sug"
                    boolean r0 = r3.equals(r4)
                    if (r0 != 0) goto L25
                L23:
                    java.lang.String r4 = r4
                L25:
                    java.lang.String r3 = r5
                    java.lang.String r1 = ""
                    if (r3 != 0) goto L2c
                    r3 = r1
                L2c:
                    java.lang.String r0 = "tab_id"
                    r2.appendParam(r0, r3)
                    if (r4 != 0) goto L34
                    r4 = r1
                L34:
                    java.lang.String r0 = "from_page"
                    r2.appendParam(r0, r4)
                    java.lang.String r0 = r6
                    if (r0 == 0) goto L3e
                    r1 = r0
                L3e:
                    java.lang.String r0 = "to_page"
                    r2.appendParam(r0, r1)
                    java.lang.String r1 = "quit_method"
                    java.lang.String r0 = r7
                    r2.appendParam(r1, r0)
                    java.lang.String r1 = "animation_type"
                    java.lang.String r0 = r8
                    r2.appendParam(r1, r0)
                    java.lang.String r0 = r7
                    java.lang.String r5 = "slide"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
                    r3 = -4616189618054758400(0xbff0000000000000, double:-1.0)
                    if (r0 == 0) goto L61
                    java.lang.Float r1 = r2
                    if (r1 != 0) goto L65
                L61:
                    java.lang.Double r1 = java.lang.Double.valueOf(r3)
                L65:
                    java.lang.String r0 = "slide_x"
                    r2.appendParam(r0, r1)
                    java.lang.String r0 = r7
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
                    if (r0 == 0) goto L76
                    java.lang.Float r1 = r3
                    if (r1 != 0) goto L7a
                L76:
                    java.lang.Double r1 = java.lang.Double.valueOf(r3)
                L7a:
                    java.lang.String r0 = "slide_y"
                    r2.appendParam(r0, r1)
                    android.content.Context r0 = r1
                    if (r0 == 0) goto La1
                    int r0 = com.ss.android.ugc.aweme.base.utils.ScreenUtils.getScreenWidth(r0)
                    float r0 = (float) r0
                    java.lang.Float r1 = java.lang.Float.valueOf(r0)
                    java.lang.String r0 = "screen_width"
                    r2.appendParam(r0, r1)
                    android.content.Context r0 = r1
                    int r0 = com.ss.android.ugc.aweme.base.utils.ScreenUtils.getScreenHeight(r0)
                    float r0 = (float) r0
                    java.lang.Float r1 = java.lang.Float.valueOf(r0)
                    java.lang.String r0 = "screen_height"
                    r2.appendParam(r0, r1)
                La1:
                    java.lang.String r0 = "hp_secondary_page_back_quit"
                    java.util.Map r1 = r2.builder()
                    java.lang.String r2 = "com.ss.android.ugc.aweme.search.swipeback.SearchPageSlideTool"
                    java.lang.String r3 = "com.ss.android.ugc.aweme.search.swipeback.SearchPageSlideTool$mobPageBackQuit$1"
                    java.lang.String r4 = "call"
                    java.lang.String r5 = "()V"
                    java.lang.String r6 = "0"
                    com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r0, r1, r2, r3, r4, r5, r6)
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                Lb7:
                    java.lang.String r0 = "search_middle_page"
                    boolean r0 = r3.equals(r0)
                    if (r0 == 0) goto L23
                    java.lang.String r4 = "square"
                    goto L25
                Lc3:
                    java.lang.String r0 = "search_result_page"
                    boolean r0 = r3.equals(r0)
                    if (r0 == 0) goto L23
                    java.lang.String r4 = "result"
                    goto L25
                */
                throw new UnsupportedOperationException("Method not decompiled: X.CallableC1179540ggv.call():java.lang.Object");
            }
        }, ThreadPoolHelper.getBackgroundExecutor());
    }
}
