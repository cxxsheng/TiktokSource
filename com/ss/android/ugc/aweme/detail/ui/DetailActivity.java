package com.ss.android.ugc.aweme.detail.ui;

import O.O;
import X.AbstractC1296810jk4;
import X.AbstractC1979207iN;
import X.AbstractC21647719h2;
import X.AnonymousClass1463;
import X.C071K;
import X.C0J1W;
import X.C0L3C;
import X.C0LMC;
import X.C0LMZ;
import X.C0LNI;
import X.C0LNS;
import X.C0LPE;
import X.C0LPN;
import X.C0M3A;
import X.C0M3B;
import X.C0M3V;
import X.C0YWG;
import X.C1066960dlL;
import X.C1180380giH;
import X.C1180390giI;
import X.C1212510hY6;
import X.C1217830hgg;
import X.C1220930hlg;
import X.C1224750hrq;
import X.C1289380jY5;
import X.C1296460jjV;
import X.C1296570jjg;
import X.C1296610jjk;
import X.C1296690jjs;
import X.C1296820jk5;
import X.C1296840jk7;
import X.C1296850jk8;
import X.C1297560jlH;
import X.C1298350jmY;
import X.C1298540jmr;
import X.C1301940jsL;
import X.C1303230juQ;
import X.C1306520jzj;
import X.C1313540kB3;
import X.C1320800kMl;
import X.C1351240l9r;
import X.C138O;
import X.C14HE;
import X.C152000bL;
import X.C1679780thl;
import X.C1681330tkG;
import X.C1681590tkg;
import X.C19X2;
import X.C1AS4;
import X.C1I11;
import X.C200060139j;
import X.C2002107m4;
import X.C20123413hl;
import X.C20800716La;
import X.C21629319e4;
import X.C21629419e5;
import X.C21629519e6;
import X.C21634619ev;
import X.C454070HkY;
import X.C546350LOc;
import X.C551480LdH;
import X.C564150Lxi;
import X.C565630M0g;
import X.C566400M3f;
import X.C707770Rim;
import X.C788130Up6;
import X.C817760Vvn;
import X.C819630Vyo;
import X.C822060W6n;
import X.C841900Wtd;
import X.C895903Vi;
import X.C912980Zkz;
import X.InterfaceC1227810hwm;
import X.InterfaceC1263580isT;
import X.InterfaceC1296500jjZ;
import X.InterfaceC1296520jjb;
import X.InterfaceC1296550jje;
import X.InterfaceC1296560jjf;
import X.InterfaceC1296600jjj;
import X.InterfaceC1296730jjw;
import X.InterfaceC1313520kB1;
import X.InterfaceC207641166y;
import X.InterfaceC2137908Ja;
import X.InterfaceC21599019Yb;
import X.InterfaceC551390Ld8;
import X.InterfaceC714370RtQ;
import Y.AObjectS121S0000000_28;
import Y.AObjectS196S0200000_28;
import Y.AObjectS319S0100000_28;
import Y.AObjectS484S0100000_1;
import Y.AObjectS507S0100000_28;
import Y.AObserverS255S0100000_25;
import Y.ARunnableS364S0100000_28;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.collection.RenamedArrayMap;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.service.IWidgetLiveService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.android.ug.VideoCutDiversionTraceUtil;
import com.bytedance.common.jato.memory.HeapReferenceCutter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.sliding.DmtSlidingPaneLayout;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStaggerScaleAnimStore;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.im.core.model.ImMsgIndexEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ainflate.StrongGcAsyncInflater;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.utils.DetailSlideBackHelper;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.c2feed.exp.C2CardAnimCoveredOpt;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.settings.CommentFeedFragmentSwipeFixSettings;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdService;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdServiceImpl;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.detail.ab.DetailExitCleanPrepareSession;
import com.ss.android.ugc.aweme.detail.experiment.DetailDragDownSetting;
import com.ss.android.ugc.aweme.detail.experiment.DetailDragExitAB;
import com.ss.android.ugc.aweme.detail.experiment.DetailDragExitABV2;
import com.ss.android.ugc.aweme.detail.experiment.DetailDragExitClearOpt;
import com.ss.android.ugc.aweme.detail.experiment.DetailExitAnimTimeOptExp;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimAbility;
import com.ss.android.ugc.aweme.detail.logs.EnterFullscreenEvent;
import com.ss.android.ugc.aweme.detail.model.VideoViewLocation;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.detail.widget.FakeCoverTransitionView;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradePageWhitelistServiceImpl;
import com.ss.android.ugc.aweme.experiment.DetailSeekBarEnableDragJudge;
import com.ss.android.ugc.aweme.experiment.DetailSlideFixLeakAB;
import com.ss.android.ugc.aweme.experiment.HpUseSwipeBackWhenDetailRebuildExp;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.experiment.MeasureOnceOpt;
import com.ss.android.ugc.aweme.experiment.NPreCreateV2AB;
import com.ss.android.ugc.aweme.experiment.PreciseDetailEnterLiveOpt;
import com.ss.android.ugc.aweme.experiment.QuickDragExitDurationExp;
import com.ss.android.ugc.aweme.experiment.StrongGcInflaterOpt;
import com.ss.android.ugc.aweme.experiment.VideoDetailLaunchOptAB;
import com.ss.android.ugc.aweme.experiment.VideoDetailNitaPreloadV4;
import com.ss.android.ugc.aweme.experiment.X2CInflaterLeakFix;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.NitaOptInflate;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.bottombar.ab.FeedBottomBarMobOptimize;
import com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomBarMobHelper;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeFlowMemberServiceImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IPageWhitelistService;
import com.ss.android.ugc.aweme.horizon.model.HorizonImageLoadParams;
import com.ss.android.ugc.aweme.hotsoon.flame.IFlamePendant;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.camera.ImEditOutData;
import com.ss.android.ugc.aweme.im.sdk.service.ImAwemeDetailService;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainer;
import com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainerNew;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService;
import com.ss.android.ugc.aweme.national_task_impl.NationalTaskServiceImpl;
import com.ss.android.ugc.aweme.opt.DetailMemoryOptUtils;
import com.ss.android.ugc.aweme.opt.LeakLiveWidgetRemoveAB;
import com.ss.android.ugc.aweme.opt.LeakObjectRemoveAB;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.search.input.model.SearchInputMode;
import com.ss.android.ugc.aweme.search.selection.ISearchTvSelectionService;
import com.ss.android.ugc.aweme.setting.DeepLinkBackUrlAllowListSetting;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.swipe.DragSwipeManager;
import com.ss.android.ugc.aweme.swipe.DragSwipeServiceImpl;
import com.ss.android.ugc.aweme.swipe.DragSwipeType;
import com.ss.android.ugc.aweme.swipe.HpMainStructSwipeBackConfigExp;
import com.ss.android.ugc.aweme.swipe.IDragSwipeService;
import com.ss.android.ugc.aweme.swipe.ISwipeBackListener;
import com.ss.android.ugc.aweme.swipe.QuitType;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.aweme.view.swipe.SwipeDismissFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant_base.impl.PendantConfigImpl;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.DaspSignal;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public class DetailActivity extends AmeSSActivity implements C0LNI, InterfaceC21599019Yb, AnonymousClass1463, InterfaceC207641166y, InterfaceC1296600jjj, InterfaceC1263580isT {
    public static boolean v1;
    public static InterfaceC1296520jjb x1;
    public ActivityResultListener C;
    public DetailSlideBackHelper E;
    public InterfaceC1296500jjZ F;
    public int Q;
    public FrameLayout R;
    public FrameLayout S;
    public int V;
    public C1180380giH W;
    public DetailFragment a;
    public List<InterfaceC714370RtQ> b;
    public C1I11 b1;
    public FrameLayout g;
    public C1224750hrq g1;
    public FrameLayout h;
    public FakeCoverTransitionView i;
    public FrameLayout j;
    public FrameLayout k;
    public AbstractC21647719h2 r;
    public C0LMZ s;

    /* renamed from: t, reason: collision with root package name */
    public ICommerceNationalTaskService f9327t;
    public int u1;
    public C1296850jk8 x;
    public C1296840jk7 y;
    public static final HashSet<Integer> y1 = new HashSet<>();
    public static final HashSet<Integer> C1 = new HashSet<>();
    public Long c = -1L;
    public boolean d = false;
    public String e = "";
    public BottomBarName f = BottomBarName.NULL;
    public volatile boolean l = false;

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f9326m = false;
    public volatile boolean n = false;
    public volatile boolean o = false;
    public volatile boolean p = false;
    public boolean q = false;
    public String u = "";
    public String v = "";
    public boolean w = false;
    public FeedParam z = null;
    public C1220930hlg A = null;
    public final C21634619ev B = new C21634619ev();
    public final C1298540jmr D = new C1298540jmr();
    public QuitType G = null;
    public boolean H = true;
    public String I = "";

    /* renamed from: J, reason: collision with root package name */
    public final C1296460jjV f9322J = new ViewPager.OnPageChangeListener() { // from class: X.0jjV
        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageSelected(int i) {
            DetailActivity detailActivity;
            BottomBarName bottomBarName;
            String str;
            if (i == 0) {
                this.a.c = Long.valueOf(SystemClock.elapsedRealtime());
                ImmersionBar immersionBarWith = ImmersionBar.with(this.a);
                immersionBarWith.statusBarDarkFont(false);
                immersionBarWith.init();
                return;
            }
            if (i != 1 || (bottomBarName = (detailActivity = this.a).f) == null || bottomBarName == BottomBarName.NULL || (str = detailActivity.e) == null || str.length() == 0 || this.a.c.longValue() <= 0) {
                return;
            }
            if (!FeedBottomBarMobHelper.INSTANCE.shouldFixBottomBarMob(this.a.f.getNameValue())) {
                C1320800kMl c1320800kMl = C1320800kMl.LIZ;
                DetailActivity detailActivity2 = this.a;
                c1320800kMl.LIZ(SystemClock.elapsedRealtime() - this.a.c.longValue(), detailActivity2.e, detailActivity2.f.getNameValue());
            }
            this.a.c = -1L;
        }
    };
    public final C0M3A K = new C0M3A(this);
    public boolean L = false;
    public String M = "click";
    public String N = "click";

    /* renamed from: O, reason: collision with root package name */
    public String f9323O = "";
    public boolean P = false;
    public int T = -1;
    public long U = 0;

    /* renamed from: X, reason: collision with root package name */
    public boolean f9324X = false;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f9325Y = false;
    public boolean Z = true;
    public boolean H0 = true;
    public final ArrayList<InterfaceC1296550jje> L0 = new ArrayList<>();
    public boolean P0 = false;
    public int V0 = 0;
    public boolean p1 = false;

    public void Z3(FragmentTransaction fragmentTransaction) {
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public boolean enableUIRefreshMonitor() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public boolean isRegisterEventBus() {
        return true;
    }

    public void l4() {
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public boolean useNewActivitySlideStyle() {
        return false;
    }

    public int v4() {
        return R.layout.__res_0x7f0d0b27;
    }

    public FrameLayout C0() {
        return this.h;
    }

    public String K0() {
        return this.M;
    }

    public boolean N4() {
        return this.q;
    }

    public C0M3A q4() {
        return this.K;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public void setStatusBarColor() {
        StatusBarUtils.setTransparent(this);
    }

    public FrameLayout u1() {
        return this.k;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x06ab  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x070b  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x076f  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0777  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0782  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0785  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0796  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x07a5  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x07b4  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x07c5  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x07c8  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x07ea  */
    /* JADX WARN: Removed duplicated region for block: B:385:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a4  */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void finish() {
        /*
            Method dump skipped, instructions count: 2106
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.detail.ui.DetailActivity.finish():void");
    }

    public final boolean J4() {
        if (this.F != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public String[] getDeepLinkBackUrlAllowListSetting() {
        return DeepLinkBackUrlAllowListSetting.getDeepLinkBackUrlAllowListSetting();
    }

    public AbstractC1979207iN LLIFFJFJJ() {
        C1351240l9r c1351240l9rCV;
        DetailFragment detailFragment = this.a;
        if (detailFragment == null || (c1351240l9rCV = detailFragment.CV()) == null) {
            return null;
        }
        return c1351240l9rCV.u;
    }

    public boolean LLZZZIL() {
        AbstractC21647719h2 abstractC21647719h2 = this.r;
        if (abstractC21647719h2 == null) {
            return false;
        }
        return abstractC21647719h2.isCurrentPager("page_feed");
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        AssetManager assetManagerLIZIZ = C1220930hlg.LIZIZ(this.A);
        if (assetManagerLIZIZ != null) {
            return assetManagerLIZIZ;
        }
        return super.getAssets();
    }

    public String getEnterFrom() {
        FeedParam feedParam = this.z;
        if (feedParam == null) {
            return null;
        }
        return feedParam.getEventType();
    }

    @Override // X.InterfaceC1263580isT
    public final Map<String, String> getExtraInfo() {
        RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
        renamedArrayMap.put("event_type", o4());
        return renamedArrayMap;
    }

    public InterfaceC1296730jjw getHelper() {
        DetailFragment detailFragment = this.a;
        if (detailFragment != null) {
            return detailFragment.d;
        }
        return null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resourcesLIZLLL = C1220930hlg.LIZLLL(this.A);
        if (resourcesLIZLLL != null) {
            return resourcesLIZLLL;
        }
        return super.getResources();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme themeLJ = C1220930hlg.LJ(this.A);
        if (themeLJ != null) {
            return themeLJ;
        }
        return super.getTheme();
    }

    public final String n4() {
        Aweme aweme;
        DetailFragment detailFragment = this.a;
        if (detailFragment == null || (aweme = detailFragment.n) == null) {
            return "";
        }
        return aweme.getAid();
    }

    public String o4() {
        FeedParam feedParam = this.z;
        if (feedParam != null) {
            return feedParam.getEventType();
        }
        return "";
    }

    public String r4() {
        FeedParam feedParam = this.z;
        if (feedParam != null) {
            return feedParam.getFromEntrance();
        }
        return "";
    }

    public Aweme LJJLIIIJJI() {
        C1351240l9r c1351240l9rCV;
        C0LMC c0lmc;
        IFeedViewHolder curFeedViewHolder;
        DetailFragment detailFragment = this.a;
        if (detailFragment == null || (c1351240l9rCV = detailFragment.CV()) == null || (c0lmc = c1351240l9rCV.u) == null || (curFeedViewHolder = c0lmc.getCurFeedViewHolder()) == null) {
            return null;
        }
        return curFeedViewHolder.getAweme();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.utils.SwipeBackHelperV2.OnSwipeChangeListener
    public boolean onSwipePreCancelConfirm() {
        Aweme aweme;
        DetailFragment detailFragment = this.a;
        if (detailFragment == null || this.mSwipeBackHelperV2 == null || (aweme = detailFragment.n) == null || aweme.getAwemeType() == 101) {
            return false;
        }
        return super.onSwipePreCancelConfirm();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public void onUserLeaveHint() {
        C1351240l9r c1351240l9rCV;
        C0LMC c0lmc;
        IFeedViewHolder curFeedViewHolder;
        super.onUserLeaveHint();
        DetailFragment detailFragment = this.a;
        if (detailFragment != null && (c1351240l9rCV = detailFragment.CV()) != null && (c0lmc = c1351240l9rCV.u) != null && (curFeedViewHolder = c0lmc.getCurFeedViewHolder()) != null) {
            curFeedViewHolder.onUserLeaveHint();
        }
    }

    public Boolean L4() {
        Boolean bool = Boolean.FALSE;
        Intent intent = getIntent();
        if (intent != null) {
            PlayletVideoParam playletVideoParam = (PlayletVideoParam) intent.getSerializableExtra("playlet_video_list_params");
            MixVideoParam mixVideoParam = (MixVideoParam) intent.getSerializableExtra("mix_video_list_params");
            if (playletVideoParam != null) {
                return Boolean.valueOf(playletVideoParam.isXTabPage());
            }
            if (mixVideoParam == null) {
                return bool;
            }
            return Boolean.valueOf(mixVideoParam.isXTabPage());
        }
        return bool;
    }

    public boolean P4() {
        boolean zBooleanValue = ((Boolean) DetailDragDownSetting.LIZ.getValue()).booleanValue();
        if ("homepage_mediumvideo".equals(getEnterFrom())) {
            if (zBooleanValue && DetailDragExitABV2.LIZ().LIZJ()) {
                return true;
            }
            return false;
        }
        return zBooleanValue;
    }

    public final void V4() {
        if (!this.l) {
            this.l = true;
            this.g.animate().alpha(0.0f).withEndAction(new ARunnableS364S0100000_28(this, 8)).setDuration(50L).start();
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        C0LMZ c0lmz;
        super.onRestart();
        this.K.onActivityReStart();
        DetailFragment detailFragment = this.a;
        if (detailFragment != null && detailFragment.CV() != null && this.a.CV().u != null && (c0lmz = this.a.CV().u.d) != null) {
            c0lmz.LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        InterfaceC1296730jjw interfaceC1296730jjw;
        super.onStart();
        C822060W6n.LIZ = true;
        this.K.onActivityStart();
        DetailFragment detailFragment = this.a;
        if (detailFragment != null && (interfaceC1296730jjw = detailFragment.d) != null) {
            interfaceC1296730jjw.addOnPageChangeListener(this.f9322J);
        }
        ALog.e("AwemeHolderClick", "DetailActivity onStart");
        this.c = Long.valueOf(SystemClock.elapsedRealtime());
        C20123413hl.LJIIIZ(System.currentTimeMillis(), o4(), "detail_activity_start_end");
    }

    @Override // X.C0QLV
    /* renamed from: t4, reason: merged with bridge method [inline-methods] */
    public C1180380giH getInflater() {
        if (this.W == null) {
            if ((((Number) StrongGcInflaterOpt.LIZ.getValue()).intValue() & 1) == 1) {
                this.W = new StrongGcAsyncInflater(this);
            } else {
                this.W = C1180390giI.LIZ(ImSdkSlowDbOpCostLimitSettings.DEFAULT, this);
            }
        }
        return this.W;
    }

    public boolean a4() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canShowFloatOnDylite, disableCoinPendant=");
        sb.append(this.K.LJJ());
        ALog.i("DetailActivity", StringBuilderCache.release(sb));
        if (this.z.getExtra() != null) {
            str = this.z.getExtra().get("show_nearby_pendant_schema");
        } else {
            str = "";
        }
        if (!this.K.LJJ() && TextUtils.isEmpty(str)) {
            return ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS319S0100000_28(this, 3))).booleanValue();
        }
        return false;
    }

    public void b5() {
        IPageWhitelistService iPageWhitelistServiceLIZ = DowngradePageWhitelistServiceImpl.LIZ();
        IVideoPendant iVideoPendantLIZIZ = PendantFactoryImpl.LJII().LIZIZ();
        if (iPageWhitelistServiceLIZ.shouldShowInPage("video_detail")) {
            if (iVideoPendantLIZIZ != null && this.z != null) {
                if (L4().booleanValue()) {
                    iVideoPendantLIZIZ.updateShowScene("video_detail_content");
                    return;
                }
                if ("ecom_merge".equals(this.z.getEnterFrom())) {
                    iVideoPendantLIZIZ.updateShowScene("video_detail_ecom");
                    return;
                }
                iVideoPendantLIZIZ.updateShowScene("video_detail");
                if (TextUtils.isEmpty(this.z.getFrom())) {
                    return;
                }
                iVideoPendantLIZIZ.updateFromPage(this.z.getFrom());
                return;
            }
            return;
        }
        if (iVideoPendantLIZIZ == null) {
            return;
        }
        iVideoPendantLIZIZ.mobPendantVisible(false, "video_detail", this);
    }

    public View d4() {
        String eventType;
        if (VideoDetailNitaPreloadV4.LIZ()) {
            l4();
            C546350LOc c546350LOcLIZIZ = NitaOptInflate.LIZIZ(R.layout.__res_0x7f0d0b17, this);
            FeedParam feedParam = this.z;
            if (feedParam != null) {
                eventType = feedParam.getEventType();
            } else {
                eventType = "";
            }
            C20123413hl.LIZIZ(Boolean.valueOf(c546350LOcLIZIZ.LIZIZ), eventType, "activity_xml_has_cache");
            return c546350LOcLIZIZ.LIZ;
        }
        if (NPreCreateV2AB.LIZJ()) {
            Nita nita = Nita.INSTANCE;
            if (nita.hasNitaView("DetailActNitaView")) {
                AbsGlobalNitaView absGlobalNitaView = (AbsGlobalNitaView) nita.getNitaView("DetailActNitaView");
                l4();
                return absGlobalNitaView.getReuseViewWithActvity(R.layout.__res_0x7f0d0b17, this, true);
            }
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this);
        l4();
        return layoutInflaterFrom.inflate(R.layout.__res_0x7f0d0b17, (ViewGroup) null);
    }

    @Override // android.app.Activity
    public void onEnterAnimationComplete() {
        boolean zPush = SceneContextTracker.push(this, "onEnterAnimationComplete", "activity");
        super.onEnterAnimationComplete();
        String from = this.z.getFrom();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEnterAnimationComplete,from:");
        sb.append(from);
        ALog.i("yh_test", StringBuilderCache.release(sb));
        if (TextUtils.equals("from_search_mix", from) || TextUtils.equals("from_search", from) || TextUtils.equals("from_search_common", from)) {
            ISearchService.Companion companion = ISearchService.LIZ;
            companion.getClass();
            ISearchService.Companion.LIZ(companion).LLJLLIL(n4());
        }
        SceneContextTracker.pop(zPush);
    }

    public int[] w4() {
        if (VideoDetailNitaPreloadV4.LIZ()) {
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LLJLLL();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            new Intent().putExtra("video_from", this.z.getFrom());
            return new int[]{R.layout.__res_0x7f0d0448, commentServiceLLLL.LLJLL(), R.layout.__res_0x7f0d0b48, R.layout.__res_0x7f0d0888};
        }
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLJLLL();
        CommentService commentServiceLLLL2 = CommentServiceImpl.LLLL();
        new Intent().putExtra("video_from", this.z.getFrom());
        return new int[]{R.layout.__res_0x7f0d0b26, v4(), R.layout.__res_0x7f0d0448, commentServiceLLLL2.LLJLL(), R.layout.__res_0x7f0d0888};
    }

    public void H4() {
        final FeedParam feedParam = this.z;
        if (feedParam == null) {
            return;
        }
        LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
        C841900Wtd c841900WtdLIZIZ = SlidesStaggerScaleAnimStore.LIZIZ(feedParam.getAid());
        if (c841900WtdLIZIZ == null) {
            return;
        }
        C1296820jk5.LIZ(feedParam.getEventType(), feedParam.getAid());
        final SwipeDismissFrameLayout swipeDismissFrameLayout = (SwipeDismissFrameLayout) findViewById(R.id.fyh);
        if (!J4()) {
            swipeDismissFrameLayout.setEnableSwipeDismiss(true);
            swipeDismissFrameLayout.setEnableDragDown(P4());
            swipeDismissFrameLayout.setDismissMinDragWidthRatio(DetailDragExitAB.LIZJ().LIZLLL());
            swipeDismissFrameLayout.setQuickDragExitDuration(((Number) QuickDragExitDurationExp.LIZ.getValue()).intValue());
        }
        final ImageView imageView = (ImageView) findViewById(R.id.i7o);
        final FrameLayout frameLayout = (FrameLayout) findViewById(R.id.hkp);
        imageView.setVisibility(8);
        final ImageView imageView2 = (ImageView) findViewById(R.id.i7n);
        final View viewFindViewById = findViewById(R.id.giw);
        if (DetailDragExitAB.LIZIZ()) {
            viewFindViewById.setVisibility(0);
            if (viewFindViewById.getBackground() instanceof ColorDrawable) {
                this.u1 = ((ColorDrawable) viewFindViewById.getBackground()).getColor();
            }
        }
        swipeDismissFrameLayout.LIZIZ(this, c841900WtdLIZIZ);
        Bitmap bitmap = c841900WtdLIZIZ.LJFF;
        if (bitmap != null && !bitmap.isRecycled()) {
            imageView2.setImageDrawable(new BitmapDrawable(c841900WtdLIZIZ.LJFF));
        } else {
            swipeDismissFrameLayout.setEnableSwipeDismiss(false);
            C1296820jk5.LIZIZ(1, feedParam.getEventType(), feedParam.getAid());
        }
        Bitmap bitmap2 = c841900WtdLIZIZ.LJ;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            imageView.setImageDrawable(new BitmapDrawable(c841900WtdLIZIZ.LJ));
        }
        if (M4(o4()) && DetailDragExitAB.LJFF()) {
            C2002107m4.Yk1(this, this, new InterfaceC2137908Ja() { // from class: X.0jjY
                @Override // X.InterfaceC2137908Ja
                public final void Uj(Aweme aweme) {
                    SwipeDismissFrameLayout swipeDismissFrameLayout2 = swipeDismissFrameLayout;
                    String aid = aweme.getAid();
                    if (!TextUtils.isEmpty(aid)) {
                        swipeDismissFrameLayout2.setCurAid(aid);
                    }
                }
            });
        }
        swipeDismissFrameLayout.LIZ(new AbstractC1296810jk4() { // from class: X.0jk2
            public boolean LIZ = true;
            public boolean LIZIZ;
            public final CleanModeCommand LIZJ;

            @Override // X.InterfaceC2354961H0h
            public final boolean LIZLLL(MotionEvent motionEvent) {
                return !this.LJIIIZ.j4(motionEvent);
            }

            @Override // X.InterfaceC2354961H0h
            public final void LIZIZ(SwipeDismissFrameLayout swipeDismissFrameLayout2) {
                if (DetailDragExitAB.LIZIZ()) {
                    viewFindViewById.setAlpha(0.0f);
                }
                if (DetailDragExitAB.LJ() && this.LIZ) {
                    PhotosService.LIZIZ.LJJLIIIJILLIZJL("slide-reset", false);
                    ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
                }
                if (DetailDragExitAB.LIZ()) {
                    ICleanModeService iCleanModeServiceLJJIIJZLJL = CleanModeServiceImpl.LJJIIJZLJL();
                    DetailActivity detailActivity = this.LJIIIZ;
                    iCleanModeServiceLJJIIJZLJL.toggleCleanMode(detailActivity, detailActivity.o4(), this.LIZJ.LJ());
                }
                this.LJIIIZ.Z4(ViewCompat.MEASURED_STATE_MASK);
            }

            @Override // X.InterfaceC2354961H0h
            public final void LIZ(SwipeDismissFrameLayout swipeDismissFrameLayout2) {
                C1296820jk5.LIZLLL(feedParam.getEventType(), feedParam.getAid());
                DetailActivity detailActivity = this.LJIIIZ;
                if (detailActivity.M4(detailActivity.o4()) && DetailDragExitAB.LJFF()) {
                    String strLJFF = C21629519e6.LJFF(C2002107m4.al1(this.LJIIIZ));
                    LruCache<String, C841900Wtd> lruCache2 = SlidesStaggerScaleAnimStore.LIZ;
                    this.LJIIIZ.c5(imageView2, imageView, SlidesStaggerScaleAnimStore.LIZIZ(strLJFF));
                } else if (TextUtils.equals(this.LJIIIZ.o4(), "homepage_square") && C2CardAnimCoveredOpt.LIZ()) {
                    swipeDismissFrameLayout.setCurAid(feedParam.getAid());
                    LruCache<String, C841900Wtd> lruCache3 = SlidesStaggerScaleAnimStore.LIZ;
                    this.LJIIIZ.c5(imageView2, imageView, SlidesStaggerScaleAnimStore.LIZIZ(feedParam.getAid()));
                } else {
                    Intent intent = this.LJIIIZ.getIntent();
                    if (intent != null && intent.getBooleanExtra("update_stagger_view", false)) {
                        swipeDismissFrameLayout.setCurAid(feedParam.getAid());
                        LruCache<String, C841900Wtd> lruCache4 = SlidesStaggerScaleAnimStore.LIZ;
                        this.LJIIIZ.c5(imageView2, imageView, SlidesStaggerScaleAnimStore.LIZIZ(feedParam.getAid()));
                    }
                }
                if (DetailDragExitAB.LJ()) {
                    boolean zIsPlaying = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying();
                    this.LIZ = zIsPlaying;
                    if (zIsPlaying) {
                        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
                    }
                }
                if (DetailDragExitAB.LIZ()) {
                    ICleanModeService iCleanModeServiceLJJIIJZLJL = CleanModeServiceImpl.LJJIIJZLJL();
                    DetailActivity detailActivity2 = this.LJIIIZ;
                    iCleanModeServiceLJJIIJZLJL.toggleCleanMode(detailActivity2, detailActivity2.o4(), this.LIZJ);
                }
                this.LIZIZ = swipeDismissFrameLayout2.getIsDragDown();
                if (!DetailDragExitAB.LIZIZ()) {
                    DetailActivity detailActivity3 = this.LJIIIZ;
                    if (detailActivity3.p1) {
                        detailActivity3.Z4(0);
                    }
                }
            }

            @Override // X.InterfaceC2354961H0h
            public final void LIZJ(SwipeDismissFrameLayout swipeDismissFrameLayout2, float f) {
                if (DetailDragExitAB.LIZIZ()) {
                    float f2 = 1.0f - f;
                    viewFindViewById.setAlpha(f2);
                    DetailActivity detailActivity = this.LJIIIZ;
                    if (detailActivity.p1) {
                        detailActivity.Z4(ColorUtils.setAlphaComponent(detailActivity.u1, Math.max(0, Math.min((int) (Color.alpha(detailActivity.u1) * f2), 255))));
                    }
                }
            }

            @Override // X.InterfaceC2354961H0h
            public final void LJ(SwipeDismissFrameLayout swipeDismissFrameLayout2, boolean z) {
                if (!z) {
                    if (DetailDragExitABV2.LIZ().LJFF()) {
                        frameLayout.setVisibility(8);
                    }
                    imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = -1;
                        layoutParams.height = -1;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
                    }
                    imageView.setAlpha(1.0f);
                    imageView.setScaleX(1.0f);
                    imageView.setScaleY(1.0f);
                    imageView.setVisibility(0);
                    return;
                }
                C1296820jk5.LIZJ(feedParam.getEventType(), feedParam.getAid());
                DetailActivity detailActivity = this.LJIIIZ;
                detailActivity.L = true;
                detailActivity.M = "drag";
                if (this.LIZIZ) {
                    detailActivity.N = "pull_down";
                } else {
                    detailActivity.N = "slide_right";
                }
                detailActivity.finish();
                if (DetailExitAnimTimeOptExp.LIZ()) {
                    this.LJIIIZ.overridePendingTransition(0, R.anim.__res_0x7f010478);
                } else {
                    this.LJIIIZ.overridePendingTransition(0, R.anim.__res_0x7f0103b9);
                }
            }

            {
                CleanModeCommand cleanModeCommand = new CleanModeCommand(true, "drag_exit");
                cleanModeCommand.LJFF = false;
                this.LIZJ = cleanModeCommand;
            }
        });
        TimonTransmit.android_view_View_post(swipeDismissFrameLayout, new ARunnableS364S0100000_28(this, 11));
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        String aid;
        String authorUid;
        String string;
        super.onPause();
        this.K.onActivityPause();
        ALog.e("AwemeHolderClick", "DetailActivity onPause");
        this.q = false;
        C1066960dlL.LIZ = false;
        C1289380jY5.LIZLLL();
        FeedParam feedParam = this.z;
        if (feedParam != null) {
            String eventType = feedParam.getEventType();
            if (TextUtils.equals(eventType, "challenge") || TextUtils.equals(eventType, "personal_homepage") || TextUtils.equals(eventType, "others_homepage")) {
                NationalTaskServiceImpl.LJJIIJZLJL().LJJII();
            }
        }
        if (VideoCutDiversionTraceUtil.isBackToMiddlePage() && this.f9323O == VideoCutDiversionTraceUtil.EXIT_TYPE_EXIT) {
            VideoCutDiversionTraceUtil.needContinueRecodeOnExitMiddlePage();
            return;
        }
        String str = this.f9323O;
        if (LJJLIIIJJI() == null) {
            aid = "";
        } else {
            aid = LJJLIIIJJI().getAid();
        }
        if (LJJLIIIJJI() == null) {
            authorUid = "";
        } else {
            authorUid = LJJLIIIJJI().getAuthorUid();
        }
        if (LJJLIIIJJI() == null) {
            string = "";
        } else {
            string = LJJLIIIJJI().getTemplateInfoId().toString();
        }
        VideoCutDiversionTraceUtil.endRecodeOnExitMiddlePage(str, "", aid, authorUid, string);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0066  */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onResume() {
        /*
            r4 = this;
            super.onResume()
            X.0M3A r0 = r4.K
            r0.onActivityResume()
            r2 = 1
            r4.q = r2
            java.lang.String r1 = "AwemeHolderClick"
            java.lang.String r0 = "DetailActivity onResume"
            com.ss.android.agilelogger.ALog.e(r1, r0)
            X.C1066960dlL.LIZ = r2
            boolean r0 = r4.a4()
            if (r0 == 0) goto L1d
            r4.b5()
        L1d:
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r4.z
            if (r0 == 0) goto L34
            java.lang.String r1 = r0.getEventType()
            java.lang.String r0 = "challenge"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L92
            com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService r0 = com.ss.android.ugc.aweme.national_task_impl.NationalTaskServiceImpl.LJJIIJZLJL()
            r0.LIZ()
        L34:
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r4.z
            java.lang.String r1 = r0.getFrom()
            java.lang.String r0 = "from_video_cut_detail"
            boolean r0 = r0.equals(r1)
            java.lang.String r2 = "bottom_bar"
            if (r0 != 0) goto L66
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r4.z
            java.lang.String r1 = r0.getMusicFeedEnterFrom()
            java.lang.String r0 = "jianying_mv_try_feed"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L66
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r4.z
            java.lang.String r1 = r0.getFromEntrance()
            java.lang.String r0 = "music_detail_page"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L66
            boolean r0 = r2.equals(r1)
            if (r0 == 0) goto L7f
        L66:
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r4.z
            java.lang.String r0 = r0.getFromEntrance()
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L8d
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r4.z
            java.lang.String r1 = r0.getPreviousPage()
        L78:
            java.lang.String r0 = r4.r4()
            com.bytedance.android.ug.VideoCutDiversionTraceUtil.beginRecordOnEnterMiddlePage(r1, r0)
        L7f:
            java.lang.String r3 = r4.o4()
            java.lang.String r2 = "detail_activity_resume_end"
            long r0 = java.lang.System.currentTimeMillis()
            X.C20123413hl.LJIIIZ(r0, r3, r2)
            return
        L8d:
            java.lang.String r1 = r4.o4()
            goto L78
        L92:
            java.lang.String r0 = "personal_homepage"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto La2
            java.lang.String r0 = "others_homepage"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L34
        La2:
            com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService r0 = com.ss.android.ugc.aweme.national_task_impl.NationalTaskServiceImpl.LJJIIJZLJL()
            r0.LIZ()
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.detail.ui.DetailActivity.onResume():void");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        boolean z;
        String nameValue;
        BottomBarName bottomBarName;
        String str;
        super.onStop();
        C822060W6n.LIZ = false;
        int iLJIIJJI = C14HE.LJIIJJI();
        if (iLJIIJJI == 0) {
            z = true;
        } else {
            z = false;
        }
        C071K.LIZJ.LIZ().LIZJ(iLJIIJJI, z);
        LiveOuterService.LLLLLLIL().LJLZ();
        this.K.onActivityStop();
        ALog.e("AwemeHolderClick", "DetailActivity onStop");
        BottomBarName bottomBarName2 = this.f;
        if (bottomBarName2 != null) {
            nameValue = bottomBarName2.getNameValue();
        } else {
            nameValue = null;
        }
        if (!FeedBottomBarMobHelper.INSTANCE.shouldFixBottomBarMob(nameValue)) {
            String str2 = this.e;
            if ((!((Boolean) FeedBottomBarMobOptimize.LIZ.getValue()).booleanValue() || ((nameValue != null && nameValue.length() != 0) || !Intrinsics.areEqual(str2, "general_search"))) && (bottomBarName = this.f) != null && bottomBarName != BottomBarName.NULL && (str = this.e) != null && str.length() != 0 && this.c.longValue() > 0) {
                C1320800kMl.LIZIZ(SystemClock.elapsedRealtime() - this.c.longValue(), this.e, this.f.getNameValue(), new AObjectS319S0100000_28(this, 2));
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.de.ui.det", "com_ss_android_ugc_aweme_detail_ui_DetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        DetailActivity detailActivity;
        Aweme aweme;
        String str;
        C1180380giH c1180380giH;
        ILiveOuterService iLiveOuterServiceLLLLLLIL;
        ILive iLiveLLLFF;
        IWidgetLiveService widgetLiveService;
        InterfaceC1296730jjw interfaceC1296730jjw;
        Lifecycle lifecycle;
        super.onDestroy();
        C21629319e4.LIZ = null;
        C21629319e4.LIZIZ = null;
        if (((Number) DetailExitCleanPrepareSession.LIZ.getValue()).intValue() == 2) {
            AbstractC1979207iN abstractC1979207iNLLIFFJFJJ = LLIFFJFJJ();
            if (abstractC1979207iNLLIFFJFJJ instanceof C0LMC) {
                BaseListFragmentPanel baseListFragmentPanel = (BaseListFragmentPanel) abstractC1979207iNLLIFFJFJJ;
                baseListFragmentPanel.getFeedContext();
                baseListFragmentPanel.feedPlayerContext().LIZLLL(C1298350jmY.c);
            }
        }
        C138O.LJ(new DaspSignal("nav_detail_page", false));
        this.K.onActivityDestroy();
        C551480LdH.LIZLLL(this);
        C0M3B c0m3b = this.K.e;
        LifecycleOwner lifecycleOwner = c0m3b.d;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(c0m3b);
        }
        c0m3b.c = null;
        c0m3b.d = null;
        v1 = false;
        DetailFragment detailFragment = this.a;
        if (detailFragment != null && (interfaceC1296730jjw = detailFragment.d) != null) {
            interfaceC1296730jjw.removeOnPageChangeListener(this.f9322J);
        }
        VideoViewLocation.aweme = null;
        if (SettingsManager.getInstance().getBooleanValue("fix_detail_immersionbar_leak", true)) {
            ImmersionBar.with(this).destroy();
        }
        C1220930hlg.LJIIJJI(this.A);
        if (VideoDetailLaunchOptAB.LIZIZ().LIZ() && VideoDetailLaunchOptAB.LIZJ(this.z.getEventType())) {
            C0LPE.LIZIZ = null;
            C0LPE.LJFF = null;
            try {
                Future<Boolean> future = C0LPE.LJI;
                if (future != null) {
                    future.cancel(true);
                    C0LPE.LJI = null;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.de.ut.det17", "rel", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        DetailSlideBackHelper detailSlideBackHelper = this.E;
        if (detailSlideBackHelper != null && DetailSlideFixLeakAB.LIZ()) {
            WeakReference<Activity> weakReference = detailSlideBackHelper.LIZLLL;
            if (weakReference != null) {
                weakReference.clear();
            }
            detailSlideBackHelper.LIZLLL = null;
            detailSlideBackHelper.LJFF = null;
            detailSlideBackHelper.LJII = null;
        }
        DetailFeedAnimAbility detailFeedAnimAbility = this.K.f;
        InterfaceC551390Ld8 interfaceC551390Ld8 = detailFeedAnimAbility.LJIIJJI;
        if (interfaceC551390Ld8 != null) {
            interfaceC551390Ld8.LJJL(null);
        }
        if (((Boolean) DetailDragExitClearOpt.LIZ.getValue()).booleanValue() || NewHubbleHomePageSearchPlan.LIZ()) {
            FragmentActivity fragmentActivity = detailFeedAnimAbility.LIZ;
            if ((fragmentActivity instanceof DetailActivity) && (detailActivity = (DetailActivity) fragmentActivity) != null && detailActivity.J4()) {
                LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
                SlidesStaggerScaleAnimStore.LIZ(detailFeedAnimAbility.LIZIZ.LJJIL().getAid());
            }
        }
        AbstractC1979207iN abstractC1979207iNLLIFFJFJJ2 = LLIFFJFJJ();
        if (abstractC1979207iNLLIFFJFJJ2 instanceof C0LMC) {
            BaseListFragmentPanel baseListFragmentPanel2 = (BaseListFragmentPanel) abstractC1979207iNLLIFFJFJJ2;
            baseListFragmentPanel2.getFeedContext();
            baseListFragmentPanel2.feedPlayerContext().LIZJ();
        }
        Lazy lazy = DetailMemoryOptUtils.LIZ;
        final WeakReference weakReference2 = new WeakReference(this);
        Lazy lazy2 = LeakObjectRemoveAB.LIZ;
        if (((Number) lazy2.getValue()).longValue() > 0) {
            ThreadUtils.LIZJ(((Number) lazy2.getValue()).longValue(), new Runnable() { // from class: X.02c1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1E8W c1e8w = C1E8W.H1;
                    Lazy lazy3 = DetailMemoryOptUtils.LIZ;
                    ExecutorService executorService = (ExecutorService) DetailMemoryOptUtils.LIZ.getValue();
                    final WeakReference<DetailActivity> weakReference3 = weakReference2;
                    executorService.execute(new Runnable() { // from class: X.02c0
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            DetailActivity detailActivity2 = weakReference3.get();
                            if (detailActivity2 != null) {
                                HeapReferenceCutter.ReplaceReference(CollectionsKt__CollectionsKt.mutableListOf(detailActivity2).toArray(new DetailActivity[0]), CollectionsKt__CollectionsKt.mutableListOf(C1E8W.H1).toArray(new C1E8W[0]), true);
                                Log log = Log.INSTANCE;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(" do replace finish ");
                                sb.append(detailActivity2);
                                log.d("DetailMemoryOptUtils", StringBuilderCache.release(sb));
                            }
                        }
                    });
                }
            });
        }
        if (((Boolean) LeakLiveWidgetRemoveAB.LIZ.getValue()).booleanValue() && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null && iLiveOuterServiceLLLLLLIL.LIZIZ() && (iLiveLLLFF = iLiveOuterServiceLLLLLLIL.LLLFF()) != null && (widgetLiveService = iLiveLLLFF.getWidgetLiveService()) != null) {
            widgetLiveService.clearWidgetCache();
        }
        if (X2CInflaterLeakFix.LIZ() && (c1180380giH = this.W) != null) {
            c1180380giH.LJFF();
            this.W = null;
        }
        if (this.a == null) {
            return;
        }
        String from = this.z.getFrom();
        if (getIntent() != null && C21629319e4.LIZ(from) && this.V != -1 && (aweme = this.a.n) != null) {
            from.getClass();
            if (!from.equals("from_hot")) {
                if (!from.equals("from_nearby")) {
                    return;
                } else {
                    str = "homepage_fresh";
                }
            } else {
                str = "homepage_hot";
            }
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("feed_back");
            mobClickObtain.setLabelName(str);
            mobClickObtain.setValue(this.a.n.getAid());
            mobClickObtain.setJsonObject(RequestIdService.LJ().LIZ(this.V, aweme));
            MobClickHelper.onEvent(mobClickObtain);
        }
        C0L3C.LIZIZ.LIZ(this);
        InterfaceC1296500jjZ interfaceC1296500jjZ = this.F;
        if (interfaceC1296500jjZ != null) {
            interfaceC1296500jjZ.onDestroy();
        }
        C071K.LIZJ.LIZ().LIZIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012d  */
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBackPressed() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 944
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.detail.ui.DetailActivity.onBackPressed():void");
    }

    public void W4(String str) {
        this.f9323O = str;
    }

    public void X4(String str) {
        this.M = str;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.activity.IActivityResult
    public void setActivityResultListener(ActivityResultListener activityResultListener) {
        this.C = activityResultListener;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMsgJumpEvent(ImMsgIndexEvent imMsgIndexEvent) {
        if (this.z.isFromChatDetail()) {
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        InterfaceC1296500jjZ interfaceC1296500jjZ = this.F;
        if (interfaceC1296500jjZ != null) {
            interfaceC1296500jjZ.LIZJ();
        }
    }

    @Override // android.view.ContextThemeWrapper
    public void setTheme(Resources.Theme theme) {
        super.setTheme(theme);
        C1220930hlg.LJIIIZ(this.A);
    }

    public void unRegisterActivityOnKeyDownListener(InterfaceC714370RtQ interfaceC714370RtQ) {
        List<InterfaceC714370RtQ> list = this.b;
        if (list != null) {
            ((ArrayList) list).remove(interfaceC714370RtQ);
        }
    }

    public boolean M4(String str) {
        if (!TextUtils.equals(str, "personal_homepage") && !TextUtils.equals(str, "others_homepage")) {
            return false;
        }
        return true;
    }

    public final void Z4(int i) {
        if (!this.p1) {
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(getWindow(), i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ui.det", "updateNavBarColor", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public void addLayoutInflaterFactory(C1301940jsL c1301940jsL) {
        super.addLayoutInflaterFactory(c1301940jsL);
        if (MeasureOnceOpt.LIZ() == 3 || MeasureOnceOpt.LIZ() == 4) {
            c1301940jsL.LIZ(new C1303230juQ());
        }
    }

    @Subscribe
    public void onVideoEvent(C21629419e5 c21629419e5) {
        InterfaceC1296520jjb interfaceC1296520jjb = x1;
        if (interfaceC1296520jjb != null && 21 == c21629419e5.LIZ) {
            Object obj = c21629419e5.LIZIZ;
            if (obj instanceof Aweme) {
                interfaceC1296520jjb.LIZ((Aweme) obj);
            }
        }
    }

    public void registerActivityOnKeyDownListener(InterfaceC714370RtQ interfaceC714370RtQ) {
        if (this.b == null) {
            this.b = new ArrayList();
        }
        if (!this.b.contains(interfaceC714370RtQ)) {
            this.b.add(interfaceC714370RtQ);
        }
    }

    public final void c4(boolean z) {
        super.onWindowFocusChanged(z);
        this.K.onWindowFocusChanged(z);
        if (N4()) {
            PhotosService.LIZIZ.LJJLIIIJILLIZJL("focus", !z);
        }
        ((IFlamePendant) ServiceManager.get().getService(IFlamePendant.class)).LIZIZ();
        if (this.H && z) {
            this.H = false;
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0jjx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    HpMainStructSwipeBackConfigExp.LIZ(this.a);
                }
            });
        }
        InterfaceC1296500jjZ interfaceC1296500jjZ = this.F;
        if (interfaceC1296500jjZ != null) {
            interfaceC1296500jjZ.onWindowFocusChanged(z);
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if ("layout_inflater".equals(str) && !isFinishing() && C1220930hlg.LJI(this.A)) {
            if (getBaseContext() != null) {
                LayoutInflater layoutInflaterLIZJ = this.A.LIZJ(this, "detail");
                if (layoutInflaterLIZJ != null) {
                    return layoutInflaterLIZJ;
                }
            } else {
                throw new IllegalStateException("System services not available to Activities before onCreate()");
            }
        }
        return super.getSystemService(str);
    }

    public DetailFragment h4(FeedParam feedParam) {
        Bundle bundle;
        Intent intent = getIntent();
        if (intent == null || (bundle = intent.getExtras()) == null) {
            bundle = new Bundle();
        }
        String string = bundle.getString("com.ss.android.ugc.aweme.intent.extra.EVENT_TYPE", "");
        if (feedParam.getEventType() != null && feedParam.getEventType().isEmpty() && !string.isEmpty()) {
            feedParam.setEventType(string);
        }
        bundle.putSerializable("feed_param", feedParam);
        DetailFragment detailFragment = new DetailFragment();
        detailFragment.setArguments(bundle);
        return detailFragment;
    }

    public final boolean isSearchIntercepted(Intent intent) {
        ISearchService.Companion companion = ISearchService.LIZ;
        companion.getClass();
        ISearchTvSelectionService iSearchTvSelectionServiceK = ISearchService.Companion.LIZ(companion).k();
        if (iSearchTvSelectionServiceK != null && iSearchTvSelectionServiceK.interceptSearchIntentAndJump(intent, this, o4(), n4(), "graphic_detail")) {
            return true;
        }
        return false;
    }

    public final void k4(IFeedViewHolder iFeedViewHolder) {
        if (iFeedViewHolder instanceof VideoViewHolder) {
            VideoViewHolder videoViewHolder = (VideoViewHolder) iFeedViewHolder;
            BaseFeedPlayerView baseFeedPlayerViewLJIILIIL = videoViewHolder.LJIILIIL();
            if (baseFeedPlayerViewLJIILIIL != null && baseFeedPlayerViewLJIILIIL.LJIIL()) {
                videoViewHolder.LJJIII();
                videoViewHolder.LJJII(true);
                C1AS4.LIZIZ.LIZLLL("DetailActivity", "ensureSurfaceViewTranslateX: onScrollEnd");
            }
            videoViewHolder.H0.O6.setValue(Boolean.FALSE);
        }
    }

    @Subscribe
    public void onAppMixOpertaion(C20800716La c20800716La) {
        if (TextUtils.equals(this.z.getEventType(), "personal_homepage")) {
            User curUser = AccountProxyService.userService().getCurUser();
            curUser.setMixCount(curUser.getMixCount() + 1);
            Activity[] activityStack = ActivityStack.getActivityStack();
            if (activityStack.length >= 2 && activityStack[activityStack.length - 2] == this) {
                finish();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onImShootFinish(ImEditOutData imEditOutData) {
        if (imEditOutData == null) {
            return;
        }
        boolean zIsFromChatDetail = this.z.isFromChatDetail();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onImShootFinish fromChatDetail ");
        sb.append(zIsFromChatDetail);
        sb.append(" imFinishActivity ");
        sb.append(imEditOutData.getImFinishActivity());
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        if (zIsFromChatDetail && imEditOutData.getImFinishActivity()) {
            finish();
        }
    }

    public boolean preloadView(String str) {
        if (!this.f9325Y && "click".equals(str)) {
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJLIIL(this, str);
            this.f9325Y = true;
            this.f9324X = true;
            return true;
        }
        if (!this.f9324X && "page_selected".equals(str)) {
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJLIIL(this, str);
            this.f9324X = true;
            return true;
        }
        return false;
    }

    public final void F4(final DragSwipeType dragSwipeType) {
        IDragSwipeService iDragSwipeServiceLIZIZ;
        final String aid;
        final int videoType;
        final String enterFrom;
        if (this.F == null) {
            SwipeDismissFrameLayout swipeDismissFrameLayout = (SwipeDismissFrameLayout) findViewById(R.id.fyh);
            swipeDismissFrameLayout.setEnableSwipeDismiss(false);
            swipeDismissFrameLayout.setBanScrollWhenSwipeDisable(true);
            final View viewFindViewById = findViewById(R.id.giw);
            if (DetailDragExitAB.LIZIZ()) {
                viewFindViewById.setVisibility(0);
            }
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDragSwipeService.class, false);
            if (serviceFromMap != null) {
                iDragSwipeServiceLIZIZ = (IDragSwipeService) serviceFromMap;
            } else {
                iDragSwipeServiceLIZIZ = DragSwipeServiceImpl.LIZIZ();
            }
            DragSwipeManager dragSwipeManagerLIZ = iDragSwipeServiceLIZIZ.LIZ(this, dragSwipeType, o4());
            this.F = dragSwipeManagerLIZ;
            InterfaceC1227810hwm interfaceC1227810hwmLJ = dragSwipeManagerLIZ.LJ();
            FeedParam feedParam = this.z;
            if (feedParam != null) {
                aid = feedParam.getAid();
                videoType = this.z.getVideoType();
                enterFrom = this.z.getEnterFrom();
            } else {
                aid = "";
                videoType = 0;
                enterFrom = "";
            }
            interfaceC1227810hwmLJ.setAnimModelGroupId(aid);
            interfaceC1227810hwmLJ.lD(new ISwipeBackListener() { // from class: X.0jk1
                public boolean LIZ = true;
                public final CleanModeCommand LIZIZ;

                @Override // com.ss.android.ugc.aweme.swipe.ISwipeBackListener
                public final boolean LIZIZ(MotionEvent motionEvent) {
                    return !this.LJII.j4(motionEvent);
                }

                @Override // com.ss.android.ugc.aweme.swipe.ISwipeBackListener
                public final void LIZJ(float f) {
                    if (DetailDragExitAB.LIZIZ()) {
                        viewFindViewById.setAlpha(1.0f - f);
                    }
                }

                public final void LIZLLL(IFeedViewHolder iFeedViewHolder) {
                    BaseFeedVideoViewHolder baseFeedVideoViewHolder;
                    BaseFeedPlayerView baseFeedPlayerViewLJIILIIL;
                    C1AS4 c1as4 = C1AS4.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setPageDragSwipeCancel: nextHolder = ");
                    sb.append(iFeedViewHolder);
                    c1as4.LIZLLL("DetailActivity", StringBuilderCache.release(sb));
                    if ((iFeedViewHolder instanceof VideoViewHolder) && (baseFeedPlayerViewLJIILIIL = (baseFeedVideoViewHolder = (BaseFeedVideoViewHolder) iFeedViewHolder).LJIILIIL()) != null && baseFeedPlayerViewLJIILIIL.LJIIL()) {
                        c1as4.LIZLLL("DetailActivity", "setPageDragSwipeCancel do onPageDragSwipe(false)");
                        baseFeedVideoViewHolder.LJJII(false);
                    }
                }

                @Override // com.ss.android.ugc.aweme.swipe.ISwipeBackListener
                public final void LIZ(ISwipeBackListener.SwipeState swipeState) throws NoSuchMethodException, SecurityException {
                    BaseListFragmentPanel baseListFragmentPanel;
                    C0LMC c0lmc;
                    C0ZR5 c0zr5;
                    BaseListFragmentPanel baseListFragmentPanel2;
                    DetailActivity detailActivity = this.LJII;
                    int i = videoType;
                    String str = aid;
                    String str2 = enterFrom;
                    detailActivity.getClass();
                    EventBusWrapper.post(new C880910YaM(swipeState.ordinal(), i, C21629519e6.LJFF(C2002107m4.al1(detailActivity)), str, str2, detailActivity.z.getSearchDragSwipeParam()));
                    if (swipeState == ISwipeBackListener.SwipeState.IDLE) {
                        if (dragSwipeType == DragSwipeType.ZOOM && (baseListFragmentPanel2 = (BaseListFragmentPanel) this.LJII.LLIFFJFJJ()) != null) {
                            IFeedViewHolder nextViewHolderWithCache = baseListFragmentPanel2.getNextViewHolderWithCache();
                            LIZLLL(nextViewHolderWithCache);
                            IFeedViewHolder prevViewHolderWithCache = baseListFragmentPanel2.getPrevViewHolderWithCache();
                            LIZLLL(prevViewHolderWithCache);
                            C1AS4 c1as4 = C1AS4.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("notifyPageDragSwipeCancel: nextHolder = ");
                            sb.append(nextViewHolderWithCache);
                            sb.append(", prevHolder = ");
                            sb.append(prevViewHolderWithCache);
                            c1as4.LIZLLL("DetailActivity", StringBuilderCache.release(sb));
                            return;
                        }
                        return;
                    }
                    if (swipeState == ISwipeBackListener.SwipeState.DRAGGING) {
                        C1351240l9r c1351240l9rCV = this.LJII.a.CV();
                        View view = null;
                        if (c1351240l9rCV != null && (c0lmc = c1351240l9rCV.u) != null) {
                            IFeedViewHolder curFeedViewHolder = c0lmc.getCurFeedViewHolder();
                            if (curFeedViewHolder instanceof VideoViewHolder) {
                                VideoSurfaceHolder surfaceHolder = ((BaseFeedVideoViewHolder) curFeedViewHolder).j.getSurfaceHolder();
                                if (surfaceHolder != null) {
                                    view = surfaceHolder.getView();
                                }
                                if ((view instanceof C0ZR5) && (c0zr5 = (C0ZR5) view) != null) {
                                    c0zr5.LIZ();
                                }
                            }
                        }
                        if (dragSwipeType == DragSwipeType.ZOOM && (baseListFragmentPanel = (BaseListFragmentPanel) this.LJII.LLIFFJFJJ()) != null) {
                            IFeedViewHolder nextViewHolderWithCache2 = baseListFragmentPanel.getNextViewHolderWithCache();
                            this.LJII.k4(nextViewHolderWithCache2);
                            IFeedViewHolder prevViewHolderWithCache2 = baseListFragmentPanel.getPrevViewHolderWithCache();
                            this.LJII.k4(prevViewHolderWithCache2);
                            C1AS4 c1as42 = C1AS4.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("ensurePreAndNextHolderTranslateX: nextHolder = ");
                            sb2.append(nextViewHolderWithCache2);
                            sb2.append(", prevHolder = ");
                            sb2.append(prevViewHolderWithCache2);
                            c1as42.LIZLLL("DetailActivity", StringBuilderCache.release(sb2));
                        }
                        if (DetailDragExitAB.LJ()) {
                            boolean zIsPlaying = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying();
                            this.LIZ = zIsPlaying;
                            if (zIsPlaying) {
                                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
                            }
                        }
                        if (!DetailDragExitAB.LIZ()) {
                            return;
                        }
                        ICleanModeService iCleanModeServiceLJJIIJZLJL = CleanModeServiceImpl.LJJIIJZLJL();
                        DetailActivity detailActivity2 = this.LJII;
                        iCleanModeServiceLJJIIJZLJL.toggleCleanMode(detailActivity2, detailActivity2.o4(), this.LIZIZ);
                        return;
                    }
                    if (swipeState == ISwipeBackListener.SwipeState.SETTLING_TO_CANCEL) {
                        if (DetailDragExitAB.LIZIZ()) {
                            viewFindViewById.setAlpha(0.0f);
                        }
                        if (DetailDragExitAB.LJ() && this.LIZ) {
                            PhotosService.LIZIZ.LJJLIIIJILLIZJL("slide-reset", false);
                            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
                        }
                        if (!DetailDragExitAB.LIZ()) {
                            return;
                        }
                        ICleanModeService iCleanModeServiceLJJIIJZLJL2 = CleanModeServiceImpl.LJJIIJZLJL();
                        DetailActivity detailActivity3 = this.LJII;
                        iCleanModeServiceLJJIIJZLJL2.toggleCleanMode(detailActivity3, detailActivity3.o4(), this.LIZIZ.LJ());
                        return;
                    }
                    if (swipeState != ISwipeBackListener.SwipeState.FINISHED) {
                        return;
                    }
                    DetailActivity detailActivity4 = this.LJII;
                    detailActivity4.L = true;
                    detailActivity4.M = "drag";
                    if (detailActivity4.G == null) {
                        detailActivity4.G = QuitType.SWIPE;
                    }
                    LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
                    SlidesStaggerScaleAnimStore.LIZ(aid);
                }

                {
                    CleanModeCommand cleanModeCommand = new CleanModeCommand(true, "drag_exit");
                    cleanModeCommand.LJFF = false;
                    this.LIZIZ = cleanModeCommand;
                }
            });
        }
    }

    public void LLLLIILL(FeedParam feedParam) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        DetailFragment detailFragment = (DetailFragment) supportFragmentManager.findFragmentByTag("detailFragment");
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        if (detailFragment != null) {
            this.a = detailFragment;
        } else {
            DetailFragment detailFragmentH4 = h4(feedParam);
            this.a = detailFragmentH4;
            Bundle arguments = detailFragmentH4.getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            Bundle fromBundle = getIntent().getExtras();
            Map<String, Map<String, Object>> map = C564150Lxi.a;
            Intrinsics.checkNotNullParameter(fromBundle, "fromBundle");
            String string = fromBundle.getString("ezparam-page-kay");
            if (string != null) {
                arguments.putString("ezparam-page-kay", string);
            }
            this.a.setArguments(arguments);
            if (C1296570jjg.LIZ(this)) {
                fragmentTransactionBeginTransaction.add(R.id.hkp, this.a, "detailFragment");
            } else {
                fragmentTransactionBeginTransaction.replace(R.id.hkp, this.a, "detailFragment");
            }
        }
        Z3(fragmentTransactionBeginTransaction);
        C0LPN.LIZ(getParent(), this.a);
        fragmentTransactionBeginTransaction.show(this.a);
        fragmentTransactionBeginTransaction.commit();
        this.a.setUserVisibleHint(true);
    }

    public void Y4(FeedParam feedParam) {
        ISearchAdService iSearchAdServiceLIZJ;
        ViewGroup viewGroup = (ViewGroup) findViewById(android.R.id.content);
        if (getIntent().getBooleanExtra("is_search_ad_motivate", false) && (viewGroup instanceof FrameLayout)) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchAdService.class, false);
            if (serviceFromMap != null) {
                iSearchAdServiceLIZJ = (ISearchAdService) serviceFromMap;
            } else {
                iSearchAdServiceLIZJ = ISearchAdServiceImpl.LIZJ();
            }
            iSearchAdServiceLIZJ.LIZIZ((FrameLayout) viewGroup);
            return;
        }
        if (((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS121S0000000_28(1))).booleanValue()) {
            return;
        }
        DowngradePageWhitelistServiceImpl.LIZ();
        PendantConfigImpl.LIZ().showVideoPendantWithDefaultConfig(viewGroup, new AObjectS484S0100000_1(feedParam, 0), null);
        AbstractC21647719h2 abstractC21647719h2 = this.r;
        if (abstractC21647719h2 != null) {
            abstractC21647719h2.ul1(this, new AObserverS255S0100000_25(this, 0));
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public <T extends View> T findViewById(int i) {
        T t2 = (T) super.findViewById(i);
        if (t2 == null) {
            if (y1.contains(Integer.valueOf(i))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("findViewById is null and id is ");
                sb.append(i);
                ALog.d("live_fragment_id", StringBuilderCache.release(sb));
                return (T) super.findViewById(R.id._07q_res_0x7f0ab0c6);
            }
            if (C1.contains(Integer.valueOf(i))) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("findViewById is null and id is ");
                sb2.append(i);
                ALog.d("replayContainer_id", StringBuilderCache.release(sb2));
                return (T) super.findViewById(R.id._07q_res_0x7f0ab0c6);
            }
        }
        return t2;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, configuration);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ui.det", "INVOKESPECIAL_com_ss_android_ugc_aweme_detail_ui_DetailActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        this.K.onConfigurationChanged(configuration);
        C1220930hlg.LJIIIIZZ(this.A);
        PadCommonServiceImpl.LIZJ().executeOperationInPadMode(new AObjectS507S0100000_28(this, 5));
        this.D.LIZ(this, configuration);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onJsBroadCastEvent(C895903Vi c895903Vi) {
        Aweme awemeById;
        try {
            if (TextUtils.equals("adVideoReportSuccess", JSONObjectProtectorUtils.getString(c895903Vi.LIZIZ, "eventName"))) {
                try {
                    JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(c895903Vi.LIZIZ, "data");
                    if (jSONObject.opt("object_id") != null) {
                        String string = JSONObjectProtectorUtils.getString(jSONObject, "object_id");
                        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                        if (iAwemeServiceLJIJI != null && (awemeById = iAwemeServiceLJIJI.getAwemeById(string)) != null) {
                            AwemeRawAdExtensions.LIZIZ(awemeById);
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.de.ui.det", "ojsbrocase", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ui.det", "ojsbrocase", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Subscribe
    public void onNetworkChanged(C1297560jlH c1297560jlH) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNetworkChanged() called with: event = [");
        sb.append(c1297560jlH);
        sb.append("], networkType = [");
        sb.append(c1297560jlH.LIZ);
        sb.append("]");
        CrashlyticsWrapper.log(4, "DetailActivity", StringBuilderCache.release(sb));
        if (FreeFlowMemberServiceImpl.LJIJI().LJ(c1297560jlH.LIZ, this.Q, this.P)) {
            FreeFlowMemberServiceImpl.LJIJI().LJIIJJI(this, true);
        }
        this.Q = c1297560jlH.LIZ;
    }

    @Subscribe(sticky = true)
    public void onRetrieveMobileDataInfoSuccessEvent(C819630Vyo c819630Vyo) {
        c819630Vyo.getClass();
        this.P = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRetrieveMobileDataInfoSuccessEvent() called with: event = [");
        sb.append(c819630Vyo);
        sb.append("], isFreeFlowCard = [");
        sb.append(this.P);
        sb.append("]");
        CrashlyticsWrapper.log(4, "DetailActivity", StringBuilderCache.release(sb));
        UGPermissionsCert.LIZ.getClass();
        if (NetworkUtils.isMobileWithCert(this, UGPermissionsCert.LIZLLL) && !FreeFlowMemberServiceImpl.LJIJI().LIZLLL() && this.P) {
            FreeFlowMemberServiceImpl.LJIJI().LJIIJJI(this, false);
        }
    }

    @Subscribe
    public void onSlidesImageLoadParamsEvent(HorizonImageLoadParams horizonImageLoadParams) throws NumberFormatException {
        long j;
        HashMap<String, String> map;
        String str;
        if (horizonImageLoadParams.LIZJ == 1 && horizonImageLoadParams.LJ == 0 && horizonImageLoadParams.LJIIIIZZ == 1 && this.k.getVisibility() == 0) {
            FeedParam feedParam = this.z;
            if (feedParam != null && (map = feedParam.extra) != null && (str = map.get("transition_pic_container_gone_delay")) != null && !TextUtils.isEmpty(str)) {
                try {
                    j = Long.parseLong(str);
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ui.det", "osli1imlope", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                }
                TimonTransmit.android_view_View_postDelayed(this.h, new ARunnableS364S0100000_28(this, 9), j);
            } else {
                j = 0;
                TimonTransmit.android_view_View_postDelayed(this.h, new ARunnableS364S0100000_28(this, 9), j);
            }
        }
        if (getIntent().getBooleanExtra("image_cover_transition", false) && this.g.getVisibility() == 0) {
            TimonTransmit.android_view_View_postDelayed(this.g, new ARunnableS364S0100000_28(this, 12), 40L);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            c4(z);
            return;
        }
        if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
            VideoBrightHelper.getInstance().recoverSystemAdjust(this, z);
        }
        MLCommonService.instance().onWindowFocusChanged(this, z);
        SplashAdServices.getSplashServiceV2().onWindowFocusChanged(this, z);
        c4(z);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetailFragment detailFragment;
        if (this.f9327t == null) {
            this.f9327t = NationalTaskServiceImpl.LJJIIJZLJL();
        }
        if (this.s == null && (detailFragment = this.a) != null && detailFragment.CV() != null && this.a.CV().u != null && this.a.CV().u.d != null) {
            this.s = this.a.CV().u.d;
        }
        C0LMZ c0lmz = this.s;
        if (c0lmz != null && (c0lmz instanceof C19X2)) {
            this.f9327t.onDispatchTouchEvent((C19X2) c0lmz, motionEvent);
        }
        long j = C200060139j.LIZJ;
        if (j > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - this.U >= j) {
                C1212510hY6.LIZIZ.feedMotionEvent(motionEvent);
                if (motionEvent.getAction() == 1) {
                    this.U = jElapsedRealtime;
                }
            } else {
                C1212510hY6.LIZIZ.LIZIZ(motionEvent);
            }
        }
        C21634619ev c21634619ev = this.B;
        if (c21634619ev.LIZ) {
            if (c21634619ev.LIZ(motionEvent)) {
                return true;
            }
            super.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        String simpleName;
        C566400M3f c566400M3f;
        this.K.onSaveInstanceState(bundle);
        C0LNS c0lnsLIZ = C0M3V.LIZ(this);
        if (c0lnsLIZ != null && (c566400M3f = c0lnsLIZ.a) != null && C1296570jjg.LIZ(c566400M3f.LIZ)) {
            c566400M3f.LIZIZ();
            Iterator<View> it = c566400M3f.LJFF.iterator();
            while (it.hasNext()) {
                it.next().setAlpha(1.0f);
            }
            View view = c566400M3f.LJ;
            if (view != null) {
                view.setVisibility(0);
                view.setAlpha(1.0f);
            }
            C707770Rim.LIZ(c566400M3f.LIZ);
        }
        bundle.putString("rebuild_event_type", o4());
        bundle.putString("rebuild_aid", n4());
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            simpleName = currentActivity.getClass().getSimpleName();
        } else {
            simpleName = "";
        }
        bundle.putString("rebuild_act", simpleName);
        AwemePaasTargetUtilsKt.call(new AObjectS196S0200000_28(this, bundle, 0));
        bundle.putBoolean("can_swipe_back_when_rebuild", ((Boolean) HpUseSwipeBackWhenDetailRebuildExp.LIZ.getValue()).booleanValue());
        super.onSaveInstanceState(bundle);
        this.K.afterSaveInstanceState(bundle);
    }

    public void B4(Bundle bundle) {
        int i;
        this.V = getIntent().getIntExtra("page_type", -1);
        if (TextUtils.isEmpty(getIntent().getStringExtra("from_micro_app")) && getIntent().getData() != null) {
            getIntent().getData().getQueryParameter("from");
        }
        FeedParam feedParam = this.z;
        if (!TextUtils.isEmpty(this.u)) {
            feedParam.setScene(this.u);
        }
        if (this.w && TextUtils.isEmpty(this.u)) {
            feedParam.setPreviousPage("null");
        }
        if (C152000bL.LIZ && (i = this.V) != -1) {
            feedParam.setPageType(i);
        }
        C1296850jk8 c1296850jk8 = this.x;
        String str = this.u;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c1296850jk8.a = str;
        Intrinsics.checkNotNullParameter(this.v, "<set-?>");
        HashMap<String, String> param = feedParam.getLogExtra();
        Intrinsics.checkNotNullParameter(param, "param");
        C0YWG.LIZ(this).a.putAll(param);
        if (TextUtils.isEmpty(feedParam.getAid()) && TextUtils.isEmpty(feedParam.getIds()) && TextUtils.isEmpty(feedParam.getPushParams()) && !feedParam.isHotSpot() && !feedParam.hasExclusivePoiWidget() && !feedParam.isShowPoiNews() && !feedParam.isSearchTopic()) {
            finish();
            return;
        }
        try {
            CrashlyticsWrapper.log(4, "DetailActivity", O.C("enter detail page,param from:", feedParam.getFrom(), ",eventType:", feedParam.getEventType()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ui.det", "in", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        this.d = feedParam.isShowVideoRank();
        this.e = feedParam.getPreviousPage();
        C1296610jjk c1296610jjk = BottomBarName.Companion;
        String nameValue = feedParam.getEnterBarFrom();
        Intrinsics.checkNotNullParameter(nameValue, "nameValue");
        this.f = (BottomBarName) MapsKt__MapsKt.getValue(BottomBarName.map, nameValue);
        this.r = C565630M0g.LIZ(this);
        final DetailFeedAnimAbility detailFeedAnimAbility = this.K.f;
        if (C0M3V.LIZIZ(detailFeedAnimAbility.LIZ) && bundle == null) {
            detailFeedAnimAbility.LIZ.overridePendingTransition(0, 0);
            detailFeedAnimAbility.LIZ.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            C707770Rim.LIZIZ(detailFeedAnimAbility.LIZ);
            final FeedParam param2 = detailFeedAnimAbility.LIZIZ.LJJIL();
            VideoViewLocation videoViewLocationLIZ = C912980Zkz.LIZ(detailFeedAnimAbility.LIZ);
            Intrinsics.checkNotNullParameter(param2, "param");
            if (videoViewLocationLIZ != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("ARGS_KEY_AID", param2.getAid());
                bundle2.putSerializable("ARGS_KEY_VIDEO_LOCATION", videoViewLocationLIZ);
                C1313540kB3 c1313540kB3 = new C1313540kB3();
                c1313540kB3.setArguments(bundle2);
                final FragmentManager supportFragmentManager = detailFeedAnimAbility.LIZ.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                c1313540kB3.f = new InterfaceC1313520kB1() { // from class: X.0jjW
                    @Override // X.InterfaceC1313520kB1
                    public final void onFinished() {
                        if (!supportFragmentManager.isStateSaved()) {
                            FragmentActivity fragmentActivity = detailFeedAnimAbility.LIZ;
                            if (fragmentActivity instanceof DetailActivity) {
                                ((DetailActivity) fragmentActivity).LLLLIILL(param2);
                                return;
                            } else {
                                fragmentActivity.finish();
                                return;
                            }
                        }
                        detailFeedAnimAbility.LIZ.finish();
                    }
                };
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.replace(R.id.hkp, c1313540kB3, "DetailVideoEnterTransitionFragment");
                fragmentTransactionBeginTransaction.commit();
            }
        } else {
            if (this.h.getVisibility() == 8 && this.k.getVisibility() == 8) {
                LLLLIILL(feedParam);
            }
            if (C1217830hgg.LIZJ(feedParam) && PreciseDetailEnterLiveOpt.INSTANCE.enablePrePullStream()) {
                overridePendingTransition(0, 0);
                getWindow().setBackgroundDrawable(new ColorDrawable(0));
                C707770Rim.LIZIZ(this);
            }
        }
        try {
            Intent intent = getIntent();
            if (this.z.isVideoFromDcd()) {
                EnterFullscreenEvent enterFullscreenEvent = new EnterFullscreenEvent();
                enterFullscreenEvent.LJIJJLI = this.z.getAid();
                enterFullscreenEvent.LJIJJ = "general_search";
                enterFullscreenEvent.LJIL = ((LogPbBean) intent.getSerializableExtra("extra_log_pb")).getImprId();
                enterFullscreenEvent.post();
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.de.ui.det", "enful1jus1fodon4che6di", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.0jzj, com.bytedance.ies.dmt.ui.sliding.DmtSlidingPaneLayout] */
    public void E4(int i) {
        View viewLJII;
        int i2;
        Activity activity;
        Activity activity2;
        final DetailSlideBackHelper detailSlideBackHelper = new DetailSlideBackHelper(this, C0M3V.LIZIZ(this));
        this.E = detailSlideBackHelper;
        if (Build.VERSION.SDK_INT > 23) {
            Window window = detailSlideBackHelper.LIZ.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
            }
            final Activity activity3 = detailSlideBackHelper.LIZ;
            ?? r6 = new DmtSlidingPaneLayout(detailSlideBackHelper, activity3) { // from class: X.0jzj
                public boolean w;
                public float x;
                public final /* synthetic */ DetailSlideBackHelper y;

                public final boolean getEnableSliding() {
                    return this.w;
                }

                @Override // com.bytedance.ies.dmt.ui.sliding.DmtSlidingPaneLayout
                public final boolean LIZJ() {
                    boolean z = C155700bw.LIZ;
                    return C155700bw.LIZ;
                }

                @Override // com.bytedance.ies.dmt.ui.sliding.DmtSlidingPaneLayout
                public final boolean LIZLLL() {
                    boolean z = C1306540jzl.LIZ;
                    return C1306540jzl.LIZ;
                }

                @Override // com.bytedance.ies.dmt.ui.sliding.DmtSlidingPaneLayout
                public final boolean LJ() {
                    boolean z = C1306540jzl.LIZ;
                    return C1306540jzl.LIZIZ;
                }

                @Override // com.bytedance.ies.dmt.ui.sliding.DmtSlidingPaneLayout
                public final boolean LJFF() {
                    boolean z = C1306540jzl.LIZ;
                    return C1306540jzl.LIZJ;
                }

                public final void setEnableSliding(boolean z) {
                    this.w = z;
                }

                /* JADX WARN: Removed duplicated region for block: B:29:0x0080  */
                /* JADX WARN: Removed duplicated region for block: B:30:0x0085  */
                @Override // com.bytedance.ies.dmt.ui.sliding.DmtSlidingPaneLayout, android.view.ViewGroup
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean onInterceptTouchEvent(android.view.MotionEvent r10) {
                    /*
                        r9 = this;
                        r3 = r9
                        if (r10 == 0) goto L85
                        int r0 = r10.getActionMasked()
                        java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                        if (r1 == 0) goto L85
                        int r0 = r1.intValue()
                        if (r0 != 0) goto L39
                        float r0 = r10.getX()
                        r3.x = r0
                        com.ss.android.ugc.aweme.base.utils.DetailSlideBackHelper r0 = r3.y
                        X.0jjr r0 = r0.LJII
                        r1 = 0
                        if (r0 == 0) goto L37
                        X.0jjs r0 = (X.C1296690jjs) r0
                        com.ss.android.ugc.aweme.detail.ui.DetailActivity r0 = r0.LIZIZ
                        boolean r0 = r0.j4(r10)
                    L28:
                        r3.w = r0
                        if (r0 != 0) goto L80
                    L2c:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
                        if (r0 == 0) goto La9
                        boolean r5 = r0.booleanValue()
                        goto L8a
                    L37:
                        r0 = 0
                        goto L28
                    L39:
                        int r1 = r1.intValue()
                        r0 = 2
                        if (r1 != r0) goto L85
                        float r2 = r10.getX()
                        float r1 = r10.getY()
                        boolean r0 = r3.w
                        if (r0 != 0) goto L51
                        boolean r1 = super.onInterceptTouchEvent(r10)
                        goto L2c
                    L51:
                        boolean r0 = r3.LJIIL()
                        if (r0 != 0) goto L6f
                        r5 = 0
                        float r0 = r3.x
                        float r0 = r2 - r0
                        int r6 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
                        int r7 = kotlin.math.MathKt__MathJVMKt.roundToInt(r2)
                        int r8 = kotlin.math.MathKt__MathJVMKt.roundToInt(r1)
                        r4 = r3
                        boolean r0 = r3.LIZ(r4, r5, r6, r7, r8)
                        if (r0 != 0) goto L73
                    L6f:
                        boolean r0 = r3.w
                        if (r0 != 0) goto L80
                    L73:
                        android.view.MotionEvent r1 = android.view.MotionEvent.obtain(r10)
                        r0 = 3
                        r1.setAction(r0)
                        boolean r1 = super.onInterceptTouchEvent(r1)
                        goto L2c
                    L80:
                        boolean r1 = super.onInterceptTouchEvent(r10)
                        goto L2c
                    L85:
                        boolean r1 = super.onInterceptTouchEvent(r10)
                        goto L2c
                    L8a:
                        X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L9c
                        boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L9c
                        if (r0 == 0) goto La8
                        X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L9c
                        boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L9c
                        if (r0 == 0) goto La8
                        defpackage.v2.LIZIZ(r5, r10, r3)     // Catch: java.lang.Exception -> L9c
                        return r5
                    L9c:
                        r4 = move-exception
                        java.lang.String r3 = "java/lang/Exception"
                        java.lang.String r2 = "1"
                        java.lang.String r1 = "c.s.a.u.aw.ba.ut.det37"
                        java.lang.String r0 = "com_ss_android_ugc_aweme_base_utils_DetailSlideBackHelper$DetailSlidingPanelLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                    La8:
                        return r5
                    La9:
                        java.lang.NullPointerException r1 = new java.lang.NullPointerException
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1306520jzj.onInterceptTouchEvent(android.view.MotionEvent):boolean");
                }

                @Override // com.bytedance.ies.dmt.ui.sliding.DmtSlidingPaneLayout, android.view.View
                public final boolean onTouchEvent(MotionEvent ev) {
                    Intrinsics.checkNotNullParameter(ev, "ev");
                    boolean zOnTouchEvent = true;
                    if (!this.y.LJIIIIZZ || (ev.getAction() & 255) != 5) {
                        int actionMasked = ev.getActionMasked();
                        if (actionMasked != 0) {
                            if (actionMasked != 1) {
                                if (actionMasked == 2) {
                                    if (this.w) {
                                        float f = this.x;
                                        if (f == 0.0f || f >= 80.0f) {
                                        }
                                    }
                                    zOnTouchEvent = false;
                                }
                            } else {
                                this.x = 0.0f;
                            }
                        } else {
                            this.x = ev.getX();
                            ev.getY();
                        }
                        try {
                            zOnTouchEvent = super.onTouchEvent(ev);
                        } catch (IllegalArgumentException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ut.det37", "com_ss_android_ugc_aweme_base_utils_DetailSlideBackHelper$DetailSlidingPanelLayout__onTouchEvent$___twin___", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, ev, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ba.ut.det37", "com_ss_android_ugc_aweme_base_utils_DetailSlideBackHelper$DetailSlidingPanelLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(activity3);
                    Intrinsics.checkNotNullParameter(activity3, "context");
                    this.w = true;
                }

                @Override // com.bytedance.ies.dmt.ui.sliding.DmtSlidingPaneLayout
                public final int LJI(int i3, Activity activity4) {
                    int size;
                    int iLJIIIZ;
                    boolean z = C155600bv.LIZ;
                    if (C155600bv.LIZ && activity4 != null) {
                        if (DeviceUtils.hasNavBar(activity4)) {
                            size = View.MeasureSpec.getSize(i3) - DmtSlidingPaneLayout.LJIIIZ(activity4);
                            iLJIIIZ = DmtSlidingPaneLayout.LJIIIIZZ(activity4);
                        } else {
                            size = View.MeasureSpec.getSize(i3);
                            iLJIIIZ = DmtSlidingPaneLayout.LJIIIZ(activity4);
                        }
                        return size - iLJIIIZ;
                    }
                    return super.LJI(i3, activity4);
                }
            };
            r6.setPanelSlideListener(detailSlideBackHelper);
            r6.setSliderFadeColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C817760Vvn.LJ(), android.R.color.transparent));
            detailSlideBackHelper.LJFF = r6;
            detailSlideBackHelper.LIZJ = i;
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
            if (i != 1) {
                if (i != 2) {
                    r6.setShadowResourceLeft(R.drawable.__res_0x7f085bfe);
                    r6.setEnableMask(true);
                } else {
                    r6.setShadowResourceLeft(R.drawable.__res_0x7f085bfe);
                    r6.setEnableMask(false);
                }
            } else {
                r6.setShadowDrawableLeft(null);
                r6.setEnableMask(false);
            }
            Activity previousActivity = ActivityStack.getPreviousActivity(detailSlideBackHelper.LIZ);
            if (DetailSlideFixLeakAB.LIZ()) {
                WeakReference<Activity> weakReference = detailSlideBackHelper.LIZLLL;
                if (weakReference != null) {
                    activity = weakReference.get();
                } else {
                    activity = null;
                }
                if (activity != previousActivity) {
                    WeakReference<Activity> weakReference2 = detailSlideBackHelper.LIZLLL;
                    if (weakReference2 != null) {
                        weakReference2.clear();
                    }
                    detailSlideBackHelper.LIZLLL = new WeakReference<>(previousActivity);
                }
                WeakReference<Activity> weakReference3 = detailSlideBackHelper.LIZLLL;
                if (weakReference3 != null) {
                    activity2 = weakReference3.get();
                } else {
                    activity2 = null;
                }
                viewLJII = detailSlideBackHelper.LJII(activity2);
            } else {
                detailSlideBackHelper.LJ = previousActivity;
                viewLJII = detailSlideBackHelper.LJII(previousActivity);
            }
            if (viewLJII == null) {
                CrashlyticsWrapper.log(4, "DetailSlideBackHelper", "preView == null");
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(detailSlideBackHelper.LJFF(), new ViewGroup.LayoutParams(-1, -1));
                detailSlideBackHelper.LJFF().setPreContentView(viewLJII);
                C1306520jzj c1306520jzj = detailSlideBackHelper.LJFF;
                if (c1306520jzj != null) {
                    c1306520jzj.addView(detailSlideBackHelper.LJFF(), 0);
                }
                Window window2 = detailSlideBackHelper.LIZ.getWindow();
                if (window2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
                }
                if (!(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup)) {
                    CrashlyticsWrapper.log(4, "DetailSlideBackHelper", "currentDecorView !is ViewGroup");
                } else {
                    ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == null) {
                        CrashlyticsWrapper.log(4, "DetailSlideBackHelper", "currentView == null");
                    } else {
                        Resources resourcesLJ = C817760Vvn.LJ();
                        if (detailSlideBackHelper.LIZIZ) {
                            i2 = R.color.transparent;
                        } else {
                            i2 = R.color.BGPrimary;
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resourcesLJ, i2));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                        viewGroup.addView(detailSlideBackHelper.LJFF);
                        C1306520jzj c1306520jzj2 = detailSlideBackHelper.LJFF;
                        if (c1306520jzj2 != null) {
                            c1306520jzj2.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, 1);
                        }
                    }
                }
            }
        }
        DetailSlideBackHelper detailSlideBackHelper2 = this.E;
        C1296690jjs c1296690jjs = new C1296690jjs(this);
        detailSlideBackHelper2.getClass();
        detailSlideBackHelper2.LJII = c1296690jjs;
    }

    public final boolean j4(MotionEvent motionEvent) {
        int rawX;
        float rawY;
        C1681330tkG c1681330tkG;
        DetailFragment detailFragment = this.a;
        if (detailFragment == null) {
            return true;
        }
        if (this.P0) {
            return false;
        }
        C1351240l9r c1351240l9rCV = detailFragment.CV();
        if (c1351240l9rCV == null) {
            return true;
        }
        C788130Up6.LIZ.getClass();
        InterfaceC1296560jjf interfaceC1296560jjf = (InterfaceC1296560jjf) C788130Up6.LJFF(InterfaceC1296560jjf.class, this);
        if (interfaceC1296560jjf != null && interfaceC1296560jjf.getMode() != null && interfaceC1296560jjf.getMode() == SearchInputMode.InputPanel) {
            return false;
        }
        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
        IPinchViewModel pinchViewModel = feedPinchService.getPinchViewModel(this, o4());
        if ((pinchViewModel != null && pinchViewModel.Eg1()) || feedPinchService.getSpeedService().LIZ()) {
            return false;
        }
        Iterator<InterfaceC1296550jje> it = this.L0.iterator();
        while (it.hasNext()) {
            if (it.next().intercept()) {
                return false;
            }
        }
        if (DialogShowingManager.getInstance(this).isAnyDialogShowing(false)) {
            return false;
        }
        Aweme aweme = c1351240l9rCV.getAweme();
        if (aweme != null && aweme.isLive()) {
            return false;
        }
        C1679780thl c1679780thl = (C1679780thl) ViewModelProviders.of(this).get(C1679780thl.class);
        Rect delegateBound = null;
        if (c1679780thl != null && (c1681330tkG = c1679780thl.w) != null) {
            delegateBound = c1681330tkG.getDelegateBound();
        }
        if (((Boolean) DetailSeekBarEnableDragJudge.LIZ.getValue()).booleanValue()) {
            rawX = (int) motionEvent.getX();
            rawY = motionEvent.getY();
        } else {
            rawX = (int) motionEvent.getRawX();
            rawY = motionEvent.getRawY();
        }
        int i = (int) rawY;
        if (delegateBound != null && delegateBound.contains(rawX, i)) {
            return false;
        }
        if (c1679780thl != null && c1679780thl.q) {
            return false;
        }
        if (J4()) {
            CommentService.LIZ.getClass();
            if (CommentServiceImpl.LLLL().LJJJ(this)) {
                return false;
            }
        }
        if (J4() && ((Boolean) CommentFeedFragmentSwipeFixSettings.LIZ.getValue()).booleanValue()) {
            CommentService.LIZ.getClass();
            if (CommentServiceImpl.LLLL().LLIIII(this)) {
                return false;
            }
        }
        return true;
    }

    @Subscribe
    public void onPlayerControllerRenderFirstFrameEvent(C1681590tkg c1681590tkg) throws NumberFormatException {
        HashMap<String, String> map;
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = 0;
        if (this.Z && getIntent() != null && getIntent().getExtras() != null && "homepage_learn".equals(this.v)) {
            long j2 = getIntent().getExtras().getLong("click_video_card_time", -1L);
            if (j2 > 0) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("event_type", "first_frame_show");
                eventMapBuilderNewBuilder.appendParam("cost_time", jCurrentTimeMillis - j2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("detail_feed_performance_statistics", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.detail.ui.DetailActivity", "com.ss.android.ugc.aweme.detail.ui.DetailActivity", "mobFirstFrame", "(J)V", "0");
                this.Z = false;
            }
        }
        Aweme aweme = c1681590tkg.LIZ;
        int curIndex = c1681590tkg.LIZLLL.getCurIndex();
        String from = this.z.getFrom();
        if (from != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mobSearchFirstFrame,from:");
            sb.append(from);
            ALog.i("yh_test", StringBuilderCache.release(sb));
            if (TextUtils.equals("from_search_mix", from) || TextUtils.equals("from_search", from) || TextUtils.equals("from_search_common", from)) {
                ISearchService.Companion companion = ISearchService.LIZ;
                companion.getClass();
                ISearchService iSearchServiceLIZ = ISearchService.Companion.LIZ(companion);
                String aid = aweme.getAid();
                if (C21629519e6.LJJJIL(aweme)) {
                    str = UGCMonitor.TYPE_PHOTO;
                } else {
                    str = UGCMonitor.TYPE_VIDEO;
                }
                iSearchServiceLIZ.LLFZ(curIndex, "render_first_frame", aid, str, from);
            }
        }
        if (this.H0) {
            this.H0 = false;
        }
        if (!TextUtils.isEmpty(getIntent().getStringExtra("origin_cover"))) {
            CrashlyticsWrapper.log("DetailActivity", "onPlayerControllerRenderFirstFrameEvent onVideoCoverEnterTransitionEnd");
            V4();
        }
        if (this.h.getVisibility() == 0) {
            FeedParam feedParam = this.z;
            if (feedParam != null && (map = feedParam.extra) != null) {
                String str2 = map.get("transition_video_container_gone_delay");
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        j = Long.parseLong(str2);
                    } catch (NumberFormatException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ui.det", "oplacon25renfirfrae", "java/lang/NumberFormatException", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e);
                    }
                }
            }
            TimonTransmit.android_view_View_postDelayed(this.h, new ARunnableS364S0100000_28(this, 13), j);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(55:38|(1:40)(1:58)|41|(1:43)(1:57)|44|(1:46)|47|(3:50|(4:206|54|(3:207|56|211)(1:210)|208)(2:209|208)|48)|204|59|(2:62|60)|212|63|(2:66|64)|213|67|(3:69|(2:71|(1:73)(1:134))|74)|75|(1:77)|78|(2:82|(1:84))|85|(2:91|(1:94))|(32:130|(0)|100|(1:102)|103|(1:105)(3:126|(1:128)|129)|106|(1:108)|109|(1:113)|114|(3:118|(1:124)|125)|202|135|138|(1:142)|143|(2:145|(1:147))|148|(1:152)|153|(1:155)(1:161)|156|(4:160|200|162|(4:164|(1:166)(1:172)|167|(3:173|(1:175)|176)(1:171)))|179|(1:183)|184|(2:186|(1:188))|189|(1:191)|192|(2:194|195)(1:214))(1:98)|99|100|(0)|103|(0)(0)|106|(0)|109|(2:111|113)|114|(3:116|118|(3:120|124|125)(0))|202|135|138|(2:140|142)|143|(0)|148|(2:150|152)(0)|153|(0)(0)|156|(5:158|160|200|162|(0))|179|(2:181|183)(0)|184|(0)|189|(0)|192|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x049d, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x049e, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, "c.s.a.u.aw.de.ui.det", "com_ss_android_ugc_aweme_detail_ui_DetailActivity__onCreate$___twin___", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.logException(r8);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x057f A[Catch: all -> 0x05c1, TryCatch #0 {all -> 0x05c1, blocks: (B:162:0x0573, B:164:0x057f, B:166:0x0583, B:167:0x0589, B:169:0x058f, B:173:0x059a, B:175:0x05a4, B:176:0x05a7), top: B:200:0x0573 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0643  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x064c  */
    /* JADX WARN: Removed duplicated region for block: B:214:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v28, types: [X.0hrq, com.bytedance.dux.window.interfaces.OnBreakPointChangeListener] */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r13) {
        /*
            Method dump skipped, instructions count: 1670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.detail.ui.DetailActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        List<InterfaceC714370RtQ> list = this.b;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                if (((InterfaceC714370RtQ) it.next()).onKeyDown(i, keyEvent)) {
                    return true;
                }
            }
        }
        if (i == 4 && this.r.isCurrentPager("page_profile") && this.r.ll1("page_profile")) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i) {
        if (isSearchIntercepted(intent)) {
            return;
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.startActivityForResult(intent, i);
            return;
        }
        if (C0J1W.LIZ) {
            ScenePageContainerNew.tryActiveSceneDialogSupplementAbility(intent, this);
        } else {
            ScenePageContainer.tryActiveSceneDialogSupplementAbility(intent, this);
        }
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.LIZLLL(this, intent);
        }
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper
    public void onApplyThemeResource(Resources.Theme theme, int i, boolean z) {
        super.onApplyThemeResource(theme, i, z);
        C1220930hlg.LJII(this.A);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        if (isSearchIntercepted(intent)) {
            return;
        }
        super.startActivityForResult(intent, i, bundle);
    }

    public static void U4(Context context, Intent intent, View view) {
        try {
            if (view == null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            } else {
                ContextCompat.startActivity(context, intent, ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight()).toBundle());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ui.det", "lauac", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }

    public final void c5(ImageView imageView, ImageView imageView2, C841900Wtd c841900Wtd) {
        if (c841900Wtd != null) {
            Bitmap bitmap = c841900Wtd.LJFF;
            if (bitmap != null && !bitmap.isRecycled()) {
                imageView.setImageDrawable(new BitmapDrawable(c841900Wtd.LJFF));
                Bitmap bitmap2 = c841900Wtd.LJ;
                if (bitmap2 != null && !bitmap2.isRecycled()) {
                    imageView2.setImageDrawable(new BitmapDrawable(c841900Wtd.LJ));
                    return;
                }
                return;
            }
            C1296820jk5.LIZIZ(2, this.z.getEventType(), this.z.getAid());
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        DetailFragment detailFragment = this.a;
        if ((detailFragment == null || detailFragment.CV() == null || this.a.CV().u == null || !this.a.CV().u.onActivityResult(i, i2, intent)) && !((ImAwemeDetailService) IMProxy.get().getAwemeDetailService()).LIZ.LJIL(this, i2, intent)) {
            ActivityResultListener activityResultListener = this.C;
            if (activityResultListener != null) {
                activityResultListener.onActivityResult(i, i2, intent);
            }
            if (i == 10086 && i2 == -1) {
                setResult(-1, intent);
                finish();
                overridePendingTransition(0, 0);
            }
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-activity");
        }
        C454070HkY.LIZ().onRequestPermissionResult(i, strArr, iArr);
        if (!HeliosOptimize.shouldSkip(102611, this)) {
            Object[] objArr = {Integer.valueOf(i), strArr, iArr};
            if (!HeliosOptimize.shouldSkip(102611, this, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(I[Ljava/lang/String;[I)V");
                extraInfo.setHashTokenValue(636668378);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(102611, "com/ss/android/ugc/aweme/base/activity/AmeSSActivity", "onRequestPermissionsResult", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }
}
