package com.ss.android.ugc.aweme.main;

import O.O;
import X.AbstractC21647719h2;
import X.AnonymousClass0362;
import X.C00FR;
import X.C02V0;
import X.C034S;
import X.C0BMU;
import X.C0J1W;
import X.C0L5J;
import X.C0LNI;
import X.C0M1D;
import X.C0M4G;
import X.C0O4J;
import X.C0UWR;
import X.C0XIN;
import X.C0XS2;
import X.C1020520cYR;
import X.C1027220cjF;
import X.C1147900frt;
import X.C1181490gk4;
import X.C1181510gk6;
import X.C1212510hY6;
import X.C1220930hlg;
import X.C1223420hph;
import X.C1232530i4O;
import X.C1233220i5V;
import X.C1238510iE2;
import X.C1238570iE8;
import X.C1241500iIr;
import X.C1259950imc;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1270090j2y;
import X.C1276040jCZ;
import X.C1302550jtK;
import X.C1303300juX;
import X.C1303310juY;
import X.C1303340jub;
import X.C1303370jue;
import X.C1345620l0n;
import X.C1404830mYI;
import X.C14RR;
import X.C1899930zQq;
import X.C19512111Fk;
import X.C1B2O;
import X.C1BQH;
import X.C200060139j;
import X.C20234413zf;
import X.C21626919dg;
import X.C21633819en;
import X.C21634019ep;
import X.C21634119eq;
import X.C21634419et;
import X.C21634619ev;
import X.C21635019ez;
import X.C2209211BRs;
import X.C237500p8;
import X.C454070HkY;
import X.C501150JeI;
import X.C565630M0g;
import X.C788130Up6;
import X.C789840Urr;
import X.C819780Vz3;
import X.C822060W6n;
import X.C826310WMw;
import X.C858760Xfj;
import X.C997103oM;
import X.InterfaceC1005800cAh;
import X.InterfaceC1017790cU2;
import X.InterfaceC1145560fo7;
import X.InterfaceC1220940hlh;
import X.InterfaceC1296730jjw;
import X.InterfaceC1303290juW;
import X.InterfaceC1303320juZ;
import X.InterfaceC1303330jua;
import X.InterfaceC1303350juc;
import X.InterfaceC1303360jud;
import X.InterfaceC1303380juf;
import X.InterfaceC1345630l0o;
import X.InterfaceC1345640l0p;
import X.InterfaceC21599019Yb;
import X.InterfaceC21634219er;
import X.InterfaceC21634319es;
import X.InterfaceC21634519eu;
import X.InterfaceC2209291BSa;
import X.InterfaceC320010CZo;
import X.InterfaceC714370RtQ;
import Y.ACallableS226S0000000_44;
import Y.AConsumerS183S0000000_20;
import Y.AObjectS135S0000000_44;
import Y.AObjectS47S0000000_44;
import Y.AObjectS522S0100000_44;
import Y.ARunnableS166S0000000_44;
import Y.ARunnableS377S0100000_41;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Movie;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.bdp.appbase.base.ui.viewwindow.ViewWindowManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.bytedance.jedi.arch.ViewModelFactoryOwner;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scalpel.slowlaunch.SlowLaunchTracer;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.ainflate.StrongGcAsyncInflater;
import com.ss.android.ugc.aweme.api.IMainActivityEventService;
import com.ss.android.ugc.aweme.app.deprecated.services.PushParamsManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemepaas_adapt.douyin.DefaultMainFlavorService;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.block.BlockCheckServiceImpl;
import com.ss.android.ugc.aweme.cathy.CathyInitTask;
import com.ss.android.ugc.aweme.cathy.CathyOptV1;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.degrade.experiment.ComponentDegradeConfigExp;
import com.ss.android.ugc.aweme.degrade.experiment.MAOnResumeComponentDelayExp;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.experiment.MainSaveInstanceOptAB;
import com.ss.android.ugc.aweme.experiment.NPreCreateAB;
import com.ss.android.ugc.aweme.experiment.NPreCreateV2AB;
import com.ss.android.ugc.aweme.experiment.RefreshOnNewIntentAB;
import com.ss.android.ugc.aweme.experiment.RestoreProblemAB;
import com.ss.android.ugc.aweme.experiment.StrongGcInflaterGcTime;
import com.ss.android.ugc.aweme.experiment.StrongGcInflaterOpt;
import com.ss.android.ugc.aweme.experiment.XiaoyiFamiliarDonationExperiment;
import com.ss.android.ugc.aweme.experiment.XiaoyiOftenWatchDonationExperiment;
import com.ss.android.ugc.aweme.experiment.XiaoyiRecommendDonationExperiment;
import com.ss.android.ugc.aweme.familiar.notice.service.FamiliarDonationProviderImpl;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.GoldenHouse;
import com.ss.android.ugc.aweme.feed.cache.xiaoyi.RecommendFeedDonationProvider;
import com.ss.android.ugc.aweme.feed.cache.xiaoyi.follow.OftenWatchDonationProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.monitor.BlackScreenDetector;
import com.ss.android.ugc.aweme.feed.monitor.BlackScreenDetectorEnable;
import com.ss.android.ugc.aweme.feed.monitor.JankDataManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.gc.InputStageOptAB;
import com.ss.android.ugc.aweme.homepage.api.IMotionEventFilterDispatcher;
import com.ss.android.ugc.aweme.homepage.business.HomePageBusinessKt;
import com.ss.android.ugc.aweme.homepage.experiment.InputIntercpetDurationAB;
import com.ss.android.ugc.aweme.homepage.tab.defaultimpl.HomePageDiffAbilityDefaultImpl;
import com.ss.android.ugc.aweme.homepage.ui.inflate.X2CActivityMain;
import com.ss.android.ugc.aweme.hotsoon.flame.IFlamePendant;
import com.ss.android.ugc.aweme.im.service.IMFlavorService;
import com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lab.inner.service.IResumePlayService;
import com.ss.android.ugc.aweme.lancet.ActivityLancet;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.lego.preload.LegoPreloadManager;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainer;
import com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainerNew;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility;
import com.ss.android.ugc.aweme.main.experiment.MainACReconstructionMonitorExp;
import com.ss.android.ugc.aweme.main.settings.MATabManagerInstanceSetting;
import com.ss.android.ugc.aweme.main.settings.MainActivityStatusBarChangeSettings;
import com.ss.android.ugc.aweme.main.settings.NightModeColorAbnormalFixSettings;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.api.SmartOHRService;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.push.IPushParamsManager;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.event.SearchResultDeepLinkReturnEvent;
import com.ss.android.ugc.aweme.search.feed.SearchBackToFeedManager;
import com.ss.android.ugc.aweme.search.helper.SearchDeepLinkReturnHelper;
import com.ss.android.ugc.aweme.search.selection.ISearchTvSelectionService;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import com.ss.android.ugc.aweme.service.PerfServiceImpl;
import com.ss.android.ugc.aweme.services.SurfaceSnapShotService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.specact.pendant.manager.GlobalAcViewModelImpl;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.TetrisExecutor;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl;
import com.ss.android.ugc.aweme.xiaoyi.experiment.RegisterTimeFixExperiment;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes40.dex */
public class MainActivity extends AmeSSActivity implements C0LNI, InterfaceC21599019Yb, IMainActivity, InterfaceC1005800cAh, InterfaceC320010CZo, AppMonitor.IHomeActivity, ViewModelFactoryOwner<C0BMU> {
    public static final String TAG = "MainActivity";
    public static boolean firstCreate = true;
    public InterfaceC1017790cU2 asyncInflater;
    public volatile Resources cacheResources;
    public C21635019ez componentsManager;
    public C21626919dg homePageViewModel;
    public ActivityResultListener mActivityResultListener;
    public C1BQH mTabChangeManager;
    public C1899930zQq mainLifecycleRegistryWrapper;
    public volatile Resources resourcesWrapper;
    public AbstractC21647719h2 stateManager;
    public C21634019ep mainActivityChain = new C21634019ep();
    public C1220930hlg mViewInflaterOpt = null;
    public C21634619ev mMotionFilter = new C21634619ev();
    public boolean mIsFirstVisible = true;
    public boolean hasPreloadComment = false;
    public boolean hasShowComment = false;
    public long lastFeedTime = 0;
    public long lastAction = 0;
    public boolean jumpFilter = false;
    public Set<IMotionEventFilterDispatcher> motionEventDispatchers = null;
    public boolean needFixResource = true;

    public static void com_ss_android_ugc_aweme_main_MainActivity_2005473642_com_ss_android_ugc_aweme_base_activity_AmeSSActivity_onRequestPermissionsResult_super(AmeSSActivity ameSSActivity, int i, String[] strArr, int[] iArr) {
        if (HeliosOptimize.shouldSkip(102611, ameSSActivity)) {
            super.onRequestPermissionsResult(i, strArr, iArr);
            return;
        }
        Object[] objArr = {Integer.valueOf(i), strArr, iArr};
        if (HeliosOptimize.shouldSkip(102611, ameSSActivity, objArr)) {
            super.onRequestPermissionsResult(i, strArr, iArr);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I[Ljava/lang/String;[I)V");
        extraInfo.setHashTokenValue(2005473642);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102611, "com/ss/android/ugc/aweme/base/activity/AmeSSActivity", "onRequestPermissionsResult", ameSSActivity, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    public static /* synthetic */ void lambda$logColdStartForJingxuan$11() {
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        boolean zPush = SceneContextTracker.push(this, "attachBaseContext", "activity");
        com_ss_android_ugc_aweme_main_MainActivity_fork_by_sceneContext_attachBaseContext(context);
        SceneContextTracker.pop(zPush);
    }

    public void com_ss_android_ugc_aweme_main_MainActivity_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        com_ss_android_ugc_aweme_main_MainActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(this, i, i2, intent);
    }

    public boolean com_ss_android_ugc_aweme_main_MainActivity_fork_by_sceneContext_onKeyDown(int i, KeyEvent keyEvent) {
        return com_ss_android_ugc_aweme_main_MainActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_main_MainActivity_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dispatchTouchEvent(this, motionEvent);
    }

    public int getThemeResId() {
        return R.style.__res_0x7f1200b1;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public boolean isRegisterEventBus() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        com_ss_android_ugc_aweme_main_MainActivity_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_ss_android_ugc_aweme_main_MainActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Subscribe
    public void onEvent(C1223420hph c1223420hph) {
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        boolean zPush = SceneContextTracker.push(this, "onKeyDown", "activity");
        boolean zCom_ss_android_ugc_aweme_main_MainActivity_fork_by_sceneContext_onKeyDown = com_ss_android_ugc_aweme_main_MainActivity_fork_by_sceneContext_onKeyDown(i, keyEvent);
        SceneContextTracker.pop(zPush);
        return zCom_ss_android_ugc_aweme_main_MainActivity_fork_by_sceneContext_onKeyDown;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        boolean zPush = SceneContextTracker.push(this, "onKeyUp", "activity");
        boolean zCom_ss_android_ugc_aweme_main_MainActivity_fork_by_sceneContext_onKeyUp = com_ss_android_ugc_aweme_main_MainActivity_fork_by_sceneContext_onKeyUp(i, keyEvent);
        SceneContextTracker.pop(zPush);
        return zCom_ss_android_ugc_aweme_main_MainActivity_fork_by_sceneContext_onKeyUp;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        com_ss_android_ugc_aweme_main_MainActivity_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onRequestPermissionsResultForActivity(this, i, strArr, iArr);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        com_ss_android_ugc_aweme_main_MainActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Subscribe
    public void onScrollToDetailEvent(C1404830mYI c1404830mYI) {
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        com_ss_android_ugc_aweme_main_MainActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_ss_android_ugc_aweme_main_MainActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        com_ss_android_ugc_aweme_main_MainActivity_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onWindowFocusChanged(this, z);
    }

    public void superFinish() {
        super.finish();
    }

    @Override // X.InterfaceC1005800cAh
    public boolean isUnderRecommendFeed() {
        return isUnderRecommendFeed(true);
    }

    static {
        C1027220cjF.LIZIZ().registerABSDKSettings();
    }

    private void bindAbility() {
        C788130Up6.LIZ.getClass();
        C788130Up6.LJ(InterfaceC1005800cAh.class, this, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$initWithPushParamsManager$7() {
        IPushParamsManager iPushParamsManagerLJI = PushParamsManager.LJI();
        iPushParamsManagerLJI.LIZ(this);
        C21633819en.LIZIZ(this, iPushParamsManagerLJI);
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$initWithPushParamsManager$8() {
        IPushParamsManager iPushParamsManagerLJI = PushParamsManager.LJI();
        iPushParamsManagerLJI.LIZ(this);
        C21633819en.LIZIZ(this, iPushParamsManagerLJI);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$onCreate$1() {
        if (!isViewValid()) {
            return 0;
        }
        C0L5J.LIZ(this);
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$onCreate$2() {
        if (!isViewValid()) {
            return null;
        }
        C0L5J.LIZ(this);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$onCreate$3() {
        if (!isViewValid()) {
            return 0;
        }
        C0L5J.LIZ(this);
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$onCreate$4() {
        if (!isViewValid()) {
            return null;
        }
        C0L5J.LIZ(this);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object lambda$onCreate$5() {
        C501150JeI.LIZ(this).LIZ();
        return null;
    }

    public static /* synthetic */ Object lambda$onCreate$6() {
        GoldenHouse.LIZ().init();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$onResume$9() {
        C21635019ez c21635019ez = this.componentsManager;
        if (c21635019ez != null) {
            c21635019ez.LJI(State.ON_RESUME, null, null);
        }
        return Unit.INSTANCE;
    }

    private void logColdStartForJingxuan() {
        AwemePaasTargetUtilsKt.call(new AObjectS135S0000000_44(15));
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        AssetManager assetManagerLIZIZ = C1220930hlg.LIZIZ(this.mViewInflaterOpt);
        if (assetManagerLIZIZ != null) {
            return assetManagerLIZIZ;
        }
        return super.getAssets();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme themeLJ = C1220930hlg.LJ(this.mViewInflaterOpt);
        if (themeLJ != null) {
            return themeLJ;
        }
        return super.getTheme();
    }

    @Override // com.bytedance.jedi.arch.ViewModelFactoryOwner
    public C0BMU getViewModelFactory() {
        return new C0BMU();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public void setStatusBarColor() {
        C21635019ez c21635019ez = this.componentsManager;
        if (c21635019ez != null) {
            c21635019ez.LJI(State.ON_SET_STATUS_BAR_COLOR, null, null);
        }
    }

    private void initWithPushParamsManager() {
        if (NunkiOptAB.LIZ()) {
            NunkiKt.LIZIZ("enable_push_params_manager_degrade", new AObjectS522S0100000_44(this, 35));
        } else {
            C1233220i5V.LIZIZ("enable_push_params_manager_degrade", new AObjectS522S0100000_44(this, 30));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object lambda$onCreate$0() {
        Intrinsics.checkNotNullParameter(this, "activity");
        setTheme(R.style.__res_0x7f12055f);
        getWindow().setBackgroundDrawableResource(R.color.__res_0x7f060007);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(getWindow(), ViewCompat.MEASURED_STATE_MASK);
        return null;
    }

    private void releaseFeedCallbackLock() {
        if (this.homePageViewModel != null) {
            FeedCacheLoader.LIZ.getClass();
            if (FeedCacheLoader.LJIIJ()) {
                C1020520cYR.LIZ(this.homePageViewModel.c);
            }
        }
    }

    private void startInflaterOpt() {
        if (this.mViewInflaterOpt != null) {
            return;
        }
        this.mViewInflaterOpt = C1220930hlg.LJIIJ(1, true, new InterfaceC1220940hlh() { // from class: X.19eo
            @Override // X.InterfaceC1220940hlh
            public final Context LIZIZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1220940hlh
            public final LayoutInflater LIZ() {
                return this.LIZ.getLayoutInflater();
            }

            @Override // X.InterfaceC1220940hlh
            public final Resources LIZJ() {
                return super/*androidx.appcompat.app.AppCompatActivity*/.getResources();
            }

            @Override // X.InterfaceC1220940hlh
            public final Resources.Theme LIZLLL() {
                return super/*android.app.Activity*/.getTheme();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public void finish() {
        InterfaceC1303380juf interfaceC1303380juf;
        C21635019ez c21635019ez = this.componentsManager;
        if (c21635019ez != null && (interfaceC1303380juf = (InterfaceC1303380juf) c21635019ez.LJII("MAFinishComponent")) != null) {
            interfaceC1303380juf.LJJJJL(new C1303370jue(this));
        } else {
            superFinish();
        }
    }

    public C858760Xfj getAdapter() {
        C788130Up6.LIZ.getClass();
        return ((IScrollSwitchAbility) C788130Up6.LJFF(IScrollSwitchAbility.class, this)).getAdapter();
    }

    @Override // com.ss.android.ugc.aweme.main.IMainActivity
    public Fragment getCurFragment() {
        if (getTabChangeManager() == null) {
            return null;
        }
        return getTabChangeManager().getCurFragment();
    }

    public Fragment getCurrentFeedRecommendFragment() {
        if (getCurFragment() instanceof InterfaceC2209291BSa) {
            IMFPageAbility.LLZ.getClass();
            C1B2O c1b2o = (C1B2O) IMFPageAbility.Companion.LIZ(this);
            if (c1b2o instanceof C20234413zf) {
                return c1b2o;
            }
            return null;
        }
        return null;
    }

    public IFeedViewHolder getCurrentViewHolder() {
        C788130Up6.LIZ.getClass();
        C0UWR c0uwr = (C0UWR) C788130Up6.LJFF(C0UWR.class, this);
        if (c0uwr != null) {
            return c0uwr.getCurrentViewHolder();
        }
        return null;
    }

    @Override // X.C0LNI
    public InterfaceC1296730jjw getHelper() {
        C788130Up6.LIZ.getClass();
        IScrollSwitchAbility iScrollSwitchAbility = (IScrollSwitchAbility) C788130Up6.LJFF(IScrollSwitchAbility.class, this);
        if (iScrollSwitchAbility != null) {
            return iScrollSwitchAbility.Es0();
        }
        return null;
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        if (this.mainLifecycleRegistryWrapper == null) {
            synchronized (this) {
                if (this.mainLifecycleRegistryWrapper == null) {
                    this.mainLifecycleRegistryWrapper = new C1899930zQq(this);
                }
            }
        }
        return this.mainLifecycleRegistryWrapper;
    }

    @Override // X.InterfaceC1005800cAh
    public Aweme getRecommendTabCurrentAweme() {
        IFeedViewHolder currentViewHolder;
        if (isUnderRecommendFeed() && (currentViewHolder = getCurrentViewHolder()) != null) {
            return currentViewHolder.getAweme();
        }
        return null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources aResources = getAResources();
        if (((Number) NightModeColorAbnormalFixSettings.LIZ.getValue()).intValue() == 1) {
            fixResourceColorBug(aResources);
        }
        return aResources;
    }

    public C1BQH getTabChangeManager() {
        if (((Boolean) MATabManagerInstanceSetting.LIZ.getValue()).booleanValue()) {
            if (this.mTabChangeManager == null) {
                this.mTabChangeManager = C0M1D.LIZ(this);
            }
            return this.mTabChangeManager;
        }
        return C0M1D.LIZ(this);
    }

    public ScrollableViewPager getViewPager() {
        C788130Up6.LIZ.getClass();
        IScrollSwitchAbility iScrollSwitchAbility = (IScrollSwitchAbility) C788130Up6.LJFF(IScrollSwitchAbility.class, this);
        if (iScrollSwitchAbility != null) {
            return iScrollSwitchAbility.getViewPager();
        }
        return null;
    }

    public boolean hasDialogShowing() {
        if (isUnderRecommendFeed()) {
            C788130Up6.LIZ.getClass();
            C0XS2 c0xs2 = (C0XS2) C788130Up6.LJFF(C0XS2.class, this);
            if (c0xs2 != null) {
                return c0xs2.hasDialogShowing();
            }
            return false;
        }
        return false;
    }

    public String leftPageNameInMain() {
        if (getViewPager() == null) {
            return "";
        }
        return C2209211BRs.LIZ(this).d.LJI(r2.getCurrentItem() - 1);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        InterfaceC21634519eu interfaceC21634519eu = (InterfaceC21634519eu) this.componentsManager.LJII("MABackPressComponent");
        if (interfaceC21634519eu == null) {
            return;
        }
        interfaceC21634519eu.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.main.IMainActivity
    public boolean onFeedPage() {
        IMFPageAbility iMFPageAbility;
        if (!(getTabChangeManager().getCurFragment() instanceof InterfaceC2209291BSa) || (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) == null || !iMFPageAbility.onFeedPage()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public void onNightModeChanged() {
        C21635019ez c21635019ez = this.componentsManager;
        if (c21635019ez != null) {
            c21635019ez.LJI(State.ON_NIGHT_MODE_CHANGED, null, null);
        }
        C788130Up6.LIZ.getClass();
        InterfaceC21634219er interfaceC21634219er = (InterfaceC21634219er) C788130Up6.LJFF(InterfaceC21634219er.class, this);
        if (interfaceC21634219er != null) {
            interfaceC21634219er.onNightModeChanged();
        }
    }

    @Override // androidx.activity.ComponentActivity
    public Object onRetainCustomNonConfigurationInstance() {
        Object objOnRetainCustomNonConfigurationInstance = super.onRetainCustomNonConfigurationInstance();
        C21635019ez c21635019ez = this.componentsManager;
        if (c21635019ez != null) {
            c21635019ez.LJI(State.ON_RETAIN_CUSTOM_NON_CONFIGURATION_INSTANCE, null, new C21634419et(getChangingConfigurations()));
        }
        return objOnRetainCustomNonConfigurationInstance;
    }

    private Resources getAResources() {
        final Resources resourcesLIZLLL = C1220930hlg.LIZLLL(this.mViewInflaterOpt);
        if (resourcesLIZLLL == null) {
            resourcesLIZLLL = super.getResources();
        }
        if (C1276040jCZ.LIZ != 1 || ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS135S0000000_44(14))).booleanValue()) {
            return resourcesLIZLLL;
        }
        Resources resources = this.resourcesWrapper;
        if (resources == null || resourcesLIZLLL != this.cacheResources) {
            Resources resources2 = new Resources(resourcesLIZLLL) { // from class: X.1IIP
                public final Resources LIZ;

                @Override // android.content.res.Resources
                public final Configuration getConfiguration() {
                    return this.LIZ.getConfiguration();
                }

                @Override // android.content.res.Resources
                public final DisplayMetrics getDisplayMetrics() {
                    return this.LIZ.getDisplayMetrics();
                }

                @Override // android.content.res.Resources
                public final XmlResourceParser getAnimation(int i) {
                    return this.LIZ.getAnimation(i);
                }

                @Override // android.content.res.Resources
                public final boolean getBoolean(int i) {
                    return this.LIZ.getBoolean(i);
                }

                @Override // android.content.res.Resources
                public final int getColor(int i) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZ, i);
                }

                @Override // android.content.res.Resources
                public final ColorStateList getColorStateList(int i) {
                    return this.LIZ.getColorStateList(i);
                }

                @Override // android.content.res.Resources
                public final float getDimension(int i) {
                    return this.LIZ.getDimension(i);
                }

                @Override // android.content.res.Resources
                public final int getDimensionPixelOffset(int i) {
                    return this.LIZ.getDimensionPixelOffset(i);
                }

                @Override // android.content.res.Resources
                public final int getDimensionPixelSize(int i) {
                    return this.LIZ.getDimensionPixelSize(i);
                }

                @Override // android.content.res.Resources
                public final int[] getIntArray(int i) {
                    return this.LIZ.getIntArray(i);
                }

                @Override // android.content.res.Resources
                public final int getInteger(int i) {
                    return this.LIZ.getInteger(i);
                }

                @Override // android.content.res.Resources
                public final XmlResourceParser getLayout(int i) {
                    return this.LIZ.getLayout(i);
                }

                @Override // android.content.res.Resources
                public final Movie getMovie(int i) {
                    return this.LIZ.getMovie(i);
                }

                @Override // android.content.res.Resources
                public final String getResourceEntryName(int i) {
                    return this.LIZ.getResourceEntryName(i);
                }

                @Override // android.content.res.Resources
                public final String getResourceName(int i) {
                    return this.LIZ.getResourceName(i);
                }

                @Override // android.content.res.Resources
                public final String getResourcePackageName(int i) {
                    return this.LIZ.getResourcePackageName(i);
                }

                @Override // android.content.res.Resources
                public final String getResourceTypeName(int i) {
                    return this.LIZ.getResourceTypeName(i);
                }

                @Override // android.content.res.Resources
                public final String getString(int i) {
                    return this.LIZ.getString(i);
                }

                @Override // android.content.res.Resources
                public final String[] getStringArray(int i) {
                    return this.LIZ.getStringArray(i);
                }

                @Override // android.content.res.Resources
                public final CharSequence getText(int i) {
                    return this.LIZ.getText(i);
                }

                @Override // android.content.res.Resources
                public final CharSequence[] getTextArray(int i) {
                    return this.LIZ.getTextArray(i);
                }

                @Override // android.content.res.Resources
                public final XmlResourceParser getXml(int i) {
                    return this.LIZ.getXml(i);
                }

                @Override // android.content.res.Resources
                public final TypedArray obtainTypedArray(int i) {
                    return this.LIZ.obtainTypedArray(i);
                }

                @Override // android.content.res.Resources
                public final InputStream openRawResource(int i) {
                    return this.LIZ.openRawResource(i);
                }

                @Override // android.content.res.Resources
                public final AssetFileDescriptor openRawResourceFd(int i) {
                    return this.LIZ.openRawResourceFd(i);
                }

                @Override // android.content.res.Resources
                public final Drawable getDrawable(int i) throws Resources.NotFoundException {
                    Drawable drawable = this.LIZ.getDrawable(i);
                    C1276110jCg.LIZ(drawable, i, this);
                    return drawable;
                }

                {
                    super(resourcesLIZLLL.getAssets(), resourcesLIZLLL.getDisplayMetrics(), resourcesLIZLLL.getConfiguration());
                    this.LIZ = resourcesLIZLLL;
                }

                @Override // android.content.res.Resources
                public final CharSequence getQuantityText(int i, int i2) {
                    return this.LIZ.getQuantityText(i, i2);
                }

                @Override // android.content.res.Resources
                public final TypedArray obtainAttributes(AttributeSet attributeSet, int[] iArr) {
                    return this.LIZ.obtainAttributes(attributeSet, iArr);
                }

                @Override // android.content.res.Resources
                public final void parseBundleExtras(XmlResourceParser xmlResourceParser, Bundle bundle) throws XmlPullParserException, IOException {
                    this.LIZ.parseBundleExtras(xmlResourceParser, bundle);
                }

                @Override // android.content.res.Resources
                public final Drawable getDrawableForDensity(int i, int i2) throws Resources.NotFoundException {
                    Drawable drawableForDensity = this.LIZ.getDrawableForDensity(i, i2);
                    C1276110jCg.LIZ(drawableForDensity, i, this);
                    return drawableForDensity;
                }

                @Override // android.content.res.Resources
                public final String getQuantityString(int i, int i2) {
                    return this.LIZ.getQuantityString(i, i2);
                }

                @Override // android.content.res.Resources
                public final String getString(int i, Object... objArr) {
                    return this.LIZ.getString(i, objArr);
                }

                @Override // android.content.res.Resources
                public final CharSequence getText(int i, CharSequence charSequence) {
                    return this.LIZ.getText(i, charSequence);
                }

                @Override // android.content.res.Resources
                public final InputStream openRawResource(int i, TypedValue typedValue) {
                    return this.LIZ.openRawResource(i, typedValue);
                }

                @Override // android.content.res.Resources
                public final Drawable getDrawable(int i, Resources.Theme theme) throws Resources.NotFoundException {
                    Drawable drawable = this.LIZ.getDrawable(i, theme);
                    C1276110jCg.LIZ(drawable, i, this);
                    return drawable;
                }

                @Override // android.content.res.Resources
                public final void updateConfiguration(Configuration configuration, DisplayMetrics displayMetrics) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        super.updateConfiguration(configuration, displayMetrics);
                    } else {
                        TiktokSkinHelper.supportResUpdateConfig(configuration);
                        super.updateConfiguration(configuration, displayMetrics);
                        if (Build.VERSION.SDK_INT >= 26) {
                            TiktokSkinHelper.flush(this);
                        }
                        ActivityLancet.lastHasUpdateResourcesRef = null;
                        ActivityLancet.lastActivityCls = null;
                    }
                    Resources resources3 = this.LIZ;
                    if (resources3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(resources3, configuration, displayMetrics);
                    }
                }

                @Override // android.content.res.Resources
                public final float getFraction(int i, int i2, int i3) {
                    return this.LIZ.getFraction(i, i2, i3);
                }

                @Override // android.content.res.Resources
                public final int getIdentifier(String str, String str2, String str3) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.LIZ, str, str2, str3);
                }

                @Override // android.content.res.Resources
                public final String getQuantityString(int i, int i2, Object... objArr) {
                    return this.LIZ.getQuantityString(i, i2, objArr);
                }

                @Override // android.content.res.Resources
                public final void getValue(String str, TypedValue typedValue, boolean z) throws Resources.NotFoundException {
                    this.LIZ.getValue(str, typedValue, z);
                }

                @Override // android.content.res.Resources
                public final void parseBundleExtra(String str, AttributeSet attributeSet, Bundle bundle) throws XmlPullParserException {
                    this.LIZ.parseBundleExtra(str, attributeSet, bundle);
                }

                @Override // android.content.res.Resources
                public final void getValue(int i, TypedValue typedValue, boolean z) throws Resources.NotFoundException {
                    this.LIZ.getValue(i, typedValue, z);
                }

                @Override // android.content.res.Resources
                public final Drawable getDrawableForDensity(int i, int i2, Resources.Theme theme) {
                    Drawable drawableForDensity = this.LIZ.getDrawableForDensity(i, i2, theme);
                    C1276110jCg.LIZ(drawableForDensity, i, this);
                    return drawableForDensity;
                }

                @Override // android.content.res.Resources
                public final void getValueForDensity(int i, int i2, TypedValue typedValue, boolean z) throws Resources.NotFoundException {
                    this.LIZ.getValueForDensity(i, i2, typedValue, z);
                }
            };
            this.resourcesWrapper = resources2;
            this.cacheResources = resourcesLIZLLL;
            return resources2;
        }
        return resources;
    }

    private boolean isRecommendOnTop() {
        if (this.stateManager == null || !TextUtils.equals("HOME", getTabChangeManager().sc()) || !this.stateManager.isCurrentPager("page_feed")) {
            return false;
        }
        AbstractC21647719h2 abstractC21647719h2 = this.stateManager;
        if (abstractC21647719h2.il1(abstractC21647719h2.al1()) != 0) {
            return false;
        }
        return true;
    }

    public static /* synthetic */ void lambda$logColdStartForJingxuan$10() {
        ((IAwemeJingxuanService) ServiceManager.get().getService(IAwemeJingxuanService.class)).LJIIJ("ui_init");
        ((IAwemeJingxuanService) ServiceManager.get().getService(IAwemeJingxuanService.class)).LJI();
    }

    public void com_ss_android_ugc_aweme_main_MainActivity__onStart$___twin___() {
        this.needFixResource = true;
        BlockCheckServiceImpl.LJI().LIZLLL(true);
        C822060W6n.LIZIZ = true;
        C21635019ez c21635019ez = this.componentsManager;
        if (c21635019ez != null) {
            c21635019ez.LJI(State.BEFORE_SUPER_ON_START, null, null);
        }
        super.onStart();
        C21635019ez c21635019ez2 = this.componentsManager;
        if (c21635019ez2 != null) {
            c21635019ez2.LJI(State.ON_START, null, null);
        }
    }

    public void com_ss_android_ugc_aweme_main_MainActivity__onStop$___twin___() {
        BlockCheckServiceImpl.LJI().LIZLLL(false);
        C822060W6n.LIZIZ = true;
        C21635019ez c21635019ez = this.componentsManager;
        if (c21635019ez != null) {
            c21635019ez.LJI(State.BEFORE_SUPER_ON_STOP, null, null);
        }
        super.onStop();
        C997103oM.LIZ.LJ = false;
        IMainActivityEventService.CC.get().LIZIZ();
        boolean z = JankDataManager.LJFF;
        C819780Vz3.LIZ().getClass();
        C21635019ez c21635019ez2 = this.componentsManager;
        if (c21635019ez2 != null) {
            c21635019ez2.LJI(State.ON_STOP, null, null);
        }
    }

    public void logMainOnCreate() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1259950imc c1259950imc = C997103oM.LIZ;
        if (c1259950imc.LJIIL == 0) {
            c1259950imc.LJIIL = jCurrentTimeMillis;
        }
        c1259950imc.LJIILIIL = jCurrentTimeMillis;
        c1259950imc.LJI("cold_boot_application_to_main", true);
        c1259950imc.LIZLLL("cold_boot_main_create_duration", true);
        c1259950imc.LIZLLL("feed_main_to_feed_request", false);
        C1241500iIr.LJ("cold_boot_application_to_main");
        C1241500iIr.LIZIZ("feed_main_to_feed_request");
        Lego.INSTANCE.bootReset();
        SlowLaunchTracer slowLaunchTracer = SlowLaunchTracer.LIZIZ;
        slowLaunchTracer.LIZIZ();
        slowLaunchTracer.LIZJ("cold_boot_main_create_duration");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
        if (((Boolean) InputStageOptAB.LIZ.getValue()).booleanValue() && C14RR.LIZ == 0) {
            C14RR.LIZ = 1;
            LegoExecutor.INSTANCE.getLegoHandler().post(new ARunnableS377S0100000_41(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 14));
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        getWindow().setSoftInputMode(Integer.valueOf(getWindow().getAttributes().softInputMode & ReportExperiment.MASK_REPORT).intValue() | 3);
        setTargetPage();
        sendSearchBackToFeedMobEventByPage();
        this.needFixResource = true;
        super.onRestart();
    }

    private void setTargetPage() {
        IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
        if (iMFPageAbility != null) {
            if (iMFPageAbility.onFeedPage()) {
                SearchBackToFeedManager.LIZ = 0;
            }
            AbstractC21647719h2.w.getClass();
            if (C565630M0g.LIZ(this).isCurrentPager("page_profile")) {
                SearchBackToFeedManager.LIZ = 2;
            }
            if (iMFPageAbility.mM()) {
                SearchBackToFeedManager.LIZ = 3;
            }
            if (iMFPageAbility.z70()) {
                SearchBackToFeedManager.LIZ = 1;
            }
            if (iMFPageAbility.F80()) {
                SearchBackToFeedManager.LIZ = 4;
            }
        }
    }

    @Override // X.C0QLV
    public InterfaceC1017790cU2 getInflater() {
        if (this.asyncInflater == null) {
            if ((((Number) StrongGcInflaterOpt.LIZ.getValue()).intValue() & 2) == 2) {
                StrongGcAsyncInflater strongGcAsyncInflater = new StrongGcAsyncInflater(this);
                long jLongValue = Long.valueOf(StrongGcInflaterGcTime.LIZ()).longValue();
                if (jLongValue < 0) {
                    strongGcAsyncInflater.c = 2147483647L;
                } else {
                    strongGcAsyncInflater.c = jLongValue;
                }
                this.asyncInflater = strongGcAsyncInflater;
            } else if (CathyOptV1.LIZ()) {
                this.asyncInflater = new C1181510gk6(this) { // from class: X.0hl9
                    public WeakReference<Context> e;

                    {
                        super(this);
                        SystemClock.uptimeMillis();
                        this.e = new WeakReference<>(CathyInitTask.a.LIZJ(this));
                    }

                    @Override // X.C1180380giH
                    public final View LJII(Context context, int i, ViewGroup viewGroup, boolean z) {
                        if (this.e.get() == null || (this.e.get() != null && this.e.get() == this.a)) {
                            SystemClock.uptimeMillis();
                            this.e = new WeakReference<>(CathyInitTask.a.LIZJ(this.a));
                        }
                        WeakReference<Context> weakReference = this.e;
                        if (weakReference != null && weakReference.get() != null) {
                            context = this.e.get();
                        }
                        View view = C2234501CQz.LIZIZ(context, i, viewGroup, z, -1);
                        Activity activity = this.a;
                        if (activity instanceof Activity) {
                            Field field = C02XH.LIZ;
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            C02XH.LIZIZ(activity, view);
                        }
                        Activity activity2 = this.a;
                        if (view != null && view.getContext() != activity2) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("asyncInflater cathyCheckFail, view = ");
                            sb.append(view);
                            sb.append(", originContext = ");
                            sb.append(activity2);
                            ALog.e("Cathy", StringBuilderCache.release(sb), new Throwable());
                        }
                        return view;
                    }
                };
            } else if (C237500p8.LIZ) {
                this.asyncInflater = new C1181510gk6(this);
            } else {
                this.asyncInflater = C19512111Fk.LIZIZ.getMainActivityProfileAsyncInflater(this);
            }
            if (this.asyncInflater == null) {
                this.asyncInflater = new C1181490gk4(this);
            }
        }
        return this.asyncInflater;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (this.componentsManager == null) {
            super.onDestroy();
            return;
        }
        if (SettingsManager.getInstance().getBooleanValue("fix_main_immersionbar_leak", true)) {
            ImmersionBar.with(this).destroy();
        }
        C1220930hlg.LJIIJJI(this.mViewInflaterOpt);
        this.componentsManager.LJI(State.BEFORE_SUPER_ON_DESTROY, null, null);
        super.onDestroy();
        SplashAdServices.LJFF().LIZIZ(this);
        this.componentsManager.LJI(State.ON_DESTROY, null, null);
        EzHomePage.INSTANCE.clearMainActivityLifecycleOwner(this);
        this.componentsManager.getClass();
        C788130Up6.LIZ.getClass();
        C788130Up6.LJIIJJI(this);
        this.componentsManager.LIZLLL();
        C21634019ep c21634019ep = this.mainActivityChain;
        ((ArrayList) c21634019ep.LIZ).clear();
        ((ArrayList) c21634019ep.LIZJ).clear();
        FamiliarTabService.INSTANCE.cachePreloadService().LIZLLL();
        MAGroupPreloadManager.LIZJ.LIZJ();
        this.mTabChangeManager = null;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        C21635019ez c21635019ez = this.componentsManager;
        if (c21635019ez != null) {
            c21635019ez.LJI(State.BEFORE_SUPER_ON_PAUSE, null, null);
        }
        overridePendingTransition(0, 0);
        boolean z = JankDataManager.LJFF;
        C819780Vz3.LIZ().getClass();
        C997103oM.LIZ.LJ = false;
        IMainActivityEventService.CC.get().LIZIZ();
        super.onPause();
        SplashAdServices.getSplashServiceV2().onActivityPause(this);
        if (!C826310WMw.LIZIZ && C1232530i4O.LIZ()) {
            AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS183S0000000_20(2));
            C826310WMw.LIZIZ = true;
        }
        FeedCacheLoader.LIZ.getClass();
        FeedCacheLoader.LJIILIIL();
        GlobalAcViewModelImpl.LJIIJJI().LJII();
        releaseFeedCallbackLock();
        DefaultMainFlavorService.LJIILIIL().LIZJ(this);
        C21635019ez c21635019ez2 = this.componentsManager;
        if (c21635019ez2 != null) {
            c21635019ez2.LJI(State.ON_PAUSE, null, null);
        }
    }

    private void sendSearchBackToFeedMobEventByPage() {
        IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
        if (iMFPageAbility != null) {
            Aweme aweme = iMFPageAbility.getAweme();
            if (aweme != null && aweme.getGroupIdForMob() != null) {
                String string = ((AbstractCollection) SearchBackToFeedManager.LIZIZ.getValue()).toString();
                String str = SearchBackToFeedManager.LIZJ;
                int i = SearchBackToFeedManager.LIZ;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i == 4) {
                                    sendSearchBackToFeedMobEvent("homepage_life", aweme.getGroupIdForMob(), string, str);
                                }
                            } else {
                                sendSearchBackToFeedMobEvent("homepage_follow", aweme.getGroupIdForMob(), string, str);
                            }
                        } else {
                            sendSearchBackToFeedMobEvent("others_homepage", "", string, str);
                        }
                    } else {
                        sendSearchBackToFeedMobEvent("homepage_fresh", aweme.getGroupIdForMob(), string, str);
                    }
                } else {
                    sendSearchBackToFeedMobEvent("homepage_hot", aweme.getGroupIdForMob(), string, str);
                }
            } else {
                return;
            }
        }
        Lazy lazy = SearchBackToFeedManager.LIZIZ;
        if (true ^ ((HashSet) lazy.getValue()).isEmpty()) {
            try {
                new HashSet((LinkedHashSet) lazy.getValue());
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.f.sea226", "cle", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        ((HashSet) SearchBackToFeedManager.LIZIZ.getValue()).clear();
    }

    public void com_ss_android_ugc_aweme_main_MainActivity__onResume$___twin___() {
        IMainActivityEventService.CC.get().LIZ();
        SlowLaunchTracer slowLaunchTracer = SlowLaunchTracer.LIZIZ;
        slowLaunchTracer.LJ("cold_boot_main_create_to_resume");
        slowLaunchTracer.LIZJ("cold_boot_main_resume_duration");
        C21635019ez c21635019ez = this.componentsManager;
        if (c21635019ez != null) {
            c21635019ez.LJI(State.BEFORE_SUPER_ON_RESUME, null, null);
        }
        ToolsLogUtil.LIZ("ProcessPublish tryProcessPublish onResume");
        super.onResume();
        SplashAdServices.getSplashServiceV2().onActivityResume(this);
        if (((Boolean) MAOnResumeComponentDelayExp.LIZ.getValue()).booleanValue() && this.mIsFirstVisible) {
            TetrisExecutor tetrisExecutor = TetrisExecutor.LIZ;
            AObjectS522S0100000_44 aObjectS522S0100000_44 = new AObjectS522S0100000_44(this, 29);
            tetrisExecutor.getClass();
            TetrisExecutor.LIZJ("ma_onresume_component", aObjectS522S0100000_44, false);
        } else {
            C21635019ez c21635019ez2 = this.componentsManager;
            if (c21635019ez2 != null) {
                c21635019ez2.LJI(State.ON_RESUME, null, null);
            }
        }
        PoiServiceImpl.LLJJJJLIIL().LLJI();
        IMainActivityEventService.CC.get().LIZJ();
        slowLaunchTracer.LJ("cold_boot_main_resume_duration");
        if (this.mIsFirstVisible) {
            LegoPreloadManager.handlePreload("mainactivity_onresume");
        }
        if (this.motionEventDispatchers == null) {
            this.motionEventDispatchers = ServiceManager.get().getServices(IMotionEventFilterDispatcher.class);
        }
    }

    @Override // X.InterfaceC1005800cAh
    public void callSuperOnCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.activity.IActivityResult
    public void setActivityResultListener(ActivityResultListener activityResultListener) {
        this.mActivityResultListener = activityResultListener;
    }

    private void handleLaunchParams(Intent intent) {
    }

    public void com_ss_android_ugc_aweme_main_MainActivity_fork_by_sceneContext_attachBaseContext(Context context) {
        super.attachBaseContext(context);
        C1238510iE2.LIZIZ();
    }

    @Override // android.view.ContextThemeWrapper
    public void setTheme(Resources.Theme theme) {
        super.setTheme(theme);
        C1220930hlg.LJIIIZ(this.mViewInflaterOpt);
    }

    public static void com_ss_android_ugc_aweme_main_MainActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(MainActivity mainActivity) {
        com_ss_android_ugc_aweme_main_MainActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(mainActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(mainActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mai.mai17", "com_ss_android_ugc_aweme_main_MainActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_ss_android_ugc_aweme_main_MainActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(MainActivity mainActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(mainActivity);
        mainActivity.com_ss_android_ugc_aweme_main_MainActivity__onResume$___twin___();
    }

    public static void com_ss_android_ugc_aweme_main_MainActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(MainActivity mainActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(mainActivity);
        mainActivity.com_ss_android_ugc_aweme_main_MainActivity__onStart$___twin___();
    }

    private void enterLiveRoom(String str) {
        try {
            SmartRouter.buildRoute(this, O.C("sslocal://webcast_room/?", str)).open();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.mai17", "enlivro", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static /* synthetic */ CallResult lambda$getAResources$15(CallScope callScope) {
        callScope.on(1, new AObjectS47S0000000_44(13));
        return callScope.onDefault(new AObjectS47S0000000_44(14));
    }

    public static /* synthetic */ CallResult lambda$logColdStartForJingxuan$12(CallScope callScope) {
        callScope.on(4, new ARunnableS166S0000000_44(1));
        return callScope.onDefault(new ARunnableS166S0000000_44(2));
    }

    @Override // X.InterfaceC1005800cAh
    public boolean isUnderRecommendFeed(boolean z) {
        if (z) {
            if (getCurrentFeedRecommendFragment() != null) {
                return true;
            }
            return false;
        }
        IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
        if (iMFPageAbility != null && iMFPageAbility.HE(false)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC320010CZo
    public void onDrawFirstFrame(Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(this, "activity");
        if (map != null) {
            String strLIZ = C1147900frt.LIZ(this, "page_feed");
            if (strLIZ == null) {
                strLIZ = "";
            }
            map.put("landing_tab", strLIZ);
        }
    }

    @Subscribe
    public void onEvent(SearchResultDeepLinkReturnEvent searchResultDeepLinkReturnEvent) {
        SearchDeepLinkReturnHelper searchDeepLinkReturnHelper = SearchDeepLinkReturnHelper.INSTANCE;
        searchDeepLinkReturnHelper.mobSearchResultDeepLinkReturn(null, searchResultDeepLinkReturnEvent.LIZ, "create", searchResultDeepLinkReturnEvent);
        searchDeepLinkReturnHelper.getClass();
        EventBusWrapper.removeStickyEvent(searchResultDeepLinkReturnEvent);
    }

    @Override // X.C0XIN
    public void registerActivityOnKeyDownListener(InterfaceC714370RtQ interfaceC714370RtQ) {
        C0XIN c0xin = (C0XIN) this.componentsManager.LJII("MAKeyDownComponent");
        if (c0xin == null) {
            return;
        }
        c0xin.registerActivityOnKeyDownListener(interfaceC714370RtQ);
    }

    @Override // X.InterfaceC1345630l0o
    public void registerActivityOnKeyLongPressListener(InterfaceC1303320juZ interfaceC1303320juZ) {
        InterfaceC1345630l0o interfaceC1345630l0o = (InterfaceC1345630l0o) this.componentsManager.LJII("MAKeyLongPressComponent");
        if (interfaceC1345630l0o == null) {
            return;
        }
        interfaceC1345630l0o.registerActivityOnKeyLongPressListener(interfaceC1303320juZ);
    }

    @Override // X.InterfaceC1345640l0p
    public void registerActivityOnKeyUpListener(InterfaceC1303350juc interfaceC1303350juc) {
        InterfaceC1345640l0p interfaceC1345640l0p = (InterfaceC1345640l0p) this.componentsManager.LJII("MAKeyUpComponent");
        if (interfaceC1345640l0p == null) {
            return;
        }
        interfaceC1345640l0p.registerActivityOnKeyUpListener(interfaceC1303350juc);
    }

    @Override // X.C0XIN
    public void unRegisterActivityOnKeyDownListener(InterfaceC714370RtQ interfaceC714370RtQ) {
        C0XIN c0xin = (C0XIN) this.componentsManager.LJII("MAKeyDownComponent");
        if (c0xin == null) {
            return;
        }
        c0xin.unRegisterActivityOnKeyDownListener(interfaceC714370RtQ);
    }

    @Override // X.InterfaceC1345630l0o
    public void unRegisterActivityOnKeyLongPressListener(InterfaceC1303320juZ interfaceC1303320juZ) {
        InterfaceC1345630l0o interfaceC1345630l0o = (InterfaceC1345630l0o) this.componentsManager.LJII("MAKeyLongPressComponent");
        if (interfaceC1345630l0o == null) {
            return;
        }
        interfaceC1345630l0o.unRegisterActivityOnKeyLongPressListener(interfaceC1303320juZ);
    }

    @Override // X.InterfaceC1345640l0p
    public void unRegisterActivityOnKeyUpListener(InterfaceC1303350juc interfaceC1303350juc) {
        InterfaceC1345640l0p interfaceC1345640l0p = (InterfaceC1345640l0p) this.componentsManager.LJII("MAKeyUpComponent");
        if (interfaceC1345640l0p == null) {
            return;
        }
        interfaceC1345640l0p.unRegisterActivityOnKeyUpListener(interfaceC1303350juc);
    }

    public static void com_ss_android_ugc_aweme_main_MainActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(MainActivity mainActivity) {
        mainActivity.com_ss_android_ugc_aweme_main_MainActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(mainActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mai.mai17", "com_ss_android_ugc_aweme_main_MainActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void com_ss_android_ugc_aweme_main_MainActivity__onWindowFocusChanged$___twin___(boolean z) {
        super.onWindowFocusChanged(z);
        if (this.mIsFirstVisible) {
            LegoPreloadManager.handlePreload("mainactivity_window_focus");
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onWindowFocusChanged_hasFocus", z);
        C21635019ez c21635019ez = this.componentsManager;
        if (c21635019ez != null) {
            c21635019ez.LJI(State.ON_WINDOW_FOCUS_CHANGED, bundle, null);
        }
        if (z && this.mIsFirstVisible) {
            C21635019ez c21635019ez2 = this.componentsManager;
            if (c21635019ez2 != null) {
                c21635019ez2.LJI(State.ON_WINDOW_FOCUS_CHANGED_FIRST_VISIBLE, bundle, null);
            }
            this.mIsFirstVisible = false;
        }
        C21635019ez c21635019ez3 = this.componentsManager;
        if (c21635019ez3 != null) {
            c21635019ez3.LJI(State.ON_WINDOW_FOCUS_CHANGED_END, bundle, null);
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if ("layout_inflater".equals(str) && !isFinishing() && C1220930hlg.LJI(this.mViewInflaterOpt)) {
            if (getBaseContext() != null) {
                LayoutInflater layoutInflaterLIZJ = this.mViewInflaterOpt.LIZJ(this, "main");
                if (layoutInflaterLIZJ != null) {
                    return layoutInflaterLIZJ;
                }
            } else {
                throw new IllegalStateException("System services not available to Activities before onCreate()");
            }
        }
        return super.getSystemService(str);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        C21635019ez c21635019ez = this.componentsManager;
        if (c21635019ez != null) {
            c21635019ez.LJI(State.BEFORE_ON_CONFIGURATION_CHANGED, null, new C1302550jtK(configuration));
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_main_MainActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged(this, configuration);
        C1220930hlg.LJIIIIZZ(this.mViewInflaterOpt);
        C21635019ez c21635019ez2 = this.componentsManager;
        if (c21635019ez2 != null) {
            c21635019ez2.LJI(State.ON_CONFIGURATION_CHANGED, null, new C1302550jtK(configuration));
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        if (!c19512111Fk.getAccountService().LJ()) {
            C21635019ez c21635019ez = this.componentsManager;
            if (c21635019ez != null) {
                c21635019ez.LJI(State.ON_RESTORE_INSTANCE_STATE, bundle, null);
                return;
            }
            return;
        }
        c19512111Fk.getAccountService().LIZJ();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle != null) {
            bundle.putBoolean("is_main_activity_relaunch", true);
        }
        if (((Boolean) MainSaveInstanceOptAB.LIZ.getValue()).booleanValue() && C02V0.LIZ(this)) {
            return;
        }
        super.onSaveInstanceState(bundle);
        C21635019ez c21635019ez = this.componentsManager;
        if (c21635019ez != null) {
            c21635019ez.LJI(State.ON_SAVE_INSTANCE_STATE, bundle, null);
        }
    }

    private void enterAuthPage(Intent intent) {
        if (intent != null && intent.getExtras() != null && intent.getExtras().containsKey("openplatform_after_switch_account")) {
            try {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this, "aweme://authorizedy/");
                smartRouteBuildRoute.withParam(intent.getExtras());
                smartRouteBuildRoute.open();
                if (!"pc_auth".equals(intent.getExtras().getString("source"))) {
                    finish();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.mai17", "enaut1pag", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    private final boolean filterMoveEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int iLIZLLL = InputIntercpetDurationAB.LIZ().LIZLLL();
        if (action == 0 && InputIntercpetDurationAB.LIZ().LIZJ()) {
            this.jumpFilter = !isRecommendOnTop();
        }
        if (this.jumpFilter) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (iLIZLLL == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (action == 2 && jCurrentTimeMillis - this.lastAction < InputIntercpetDurationAB.LIZIZ()) {
                return true;
            }
            this.lastAction = jCurrentTimeMillis;
        } else if (iLIZLLL == 1) {
            if (action == 2) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                long j = this.lastAction;
                if (j > 0 && jCurrentTimeMillis2 - j < InputIntercpetDurationAB.LIZIZ()) {
                    return true;
                }
                this.lastAction = jCurrentTimeMillis2;
            } else {
                this.lastAction = 0L;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    private void fixResourceColorBug(Resources resources) {
        int i;
        if (!this.needFixResource) {
            IMFlavorService.LIZ.getClass();
            IMFlavorService value = IMFlavorService.Companion.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            if (!value.LJFF()) {
                return;
            }
        }
        if (TiktokSkinHelper.isNightMode()) {
            i = -419430401;
        } else {
            i = -15329245;
        }
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.TextPrimary) != i) {
                this.needFixResource = false;
                TiktokSkinHelper.supportResourceNightMode(resources, true);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.mai17", "fixResourceColorBug", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("MainActivityColor", "fixResourceColorBug error", e);
        }
    }

    private boolean isSearchIntercepted(Intent intent) {
        String aid;
        if (!DeviceUtils.isMiui()) {
            return false;
        }
        if (intent != null && intent.getAction() != null && !intent.getAction().equals("android.intent.action.SEARCH")) {
            return false;
        }
        C21626919dg c21626919dgLIZ = C0M4G.LIZ(this);
        String eventType = c21626919dgLIZ.getEventType();
        Aweme aweme = c21626919dgLIZ.i;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = "";
        }
        ISearchService.Companion companion = ISearchService.LIZ;
        companion.getClass();
        ISearchTvSelectionService iSearchTvSelectionServiceK = ISearchService.Companion.LIZ(companion).k();
        if (iSearchTvSelectionServiceK == null || !iSearchTvSelectionServiceK.interceptSearchIntentAndJump(intent, this, eventType, aid, "graphic_detail")) {
            return false;
        }
        return true;
    }

    public boolean com_ss_android_ugc_aweme_main_MainActivity__dispatchTouchEvent$___twin___(MotionEvent motionEvent) {
        long j = C200060139j.LIZJ;
        if (j > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - this.lastFeedTime >= j) {
                SmartOHRService smartOHRService = C1212510hY6.LIZ;
                C1212510hY6.LIZIZ.feedMotionEvent(motionEvent);
                if (motionEvent.getAction() == 1) {
                    this.lastFeedTime = jElapsedRealtime;
                }
            } else {
                SmartOHRService smartOHRService2 = C1212510hY6.LIZ;
                C1212510hY6.LIZIZ.LIZIZ(motionEvent);
            }
        }
        C21634619ev c21634619ev = this.mMotionFilter;
        if (c21634619ev.LIZ) {
            if (c21634619ev.LIZ(motionEvent)) {
                return true;
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        C1270090j2y c1270090j2y = InputIntercpetDurationAB.LIZ;
        if (InputIntercpetDurationAB.LJII) {
            return filterMoveEvent(motionEvent);
        }
        Set<IMotionEventFilterDispatcher> set = this.motionEventDispatchers;
        if (set != null && set.size() > 0) {
            for (IMotionEventFilterDispatcher iMotionEventFilterDispatcher : this.motionEventDispatchers) {
                if (iMotionEventFilterDispatcher != null && iMotionEventFilterDispatcher.dispatchTouchEvent(motionEvent)) {
                    return true;
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // X.InterfaceC21599019Yb
    public boolean preloadView(String str) {
        if ("click".equals(str)) {
            if (this.hasShowComment) {
                return false;
            }
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJLIIL(this, str);
            this.hasShowComment = true;
            this.hasPreloadComment = true;
            return true;
        }
        if ("page_selected".equals(str)) {
            if (this.hasPreloadComment) {
                return false;
            }
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJLIIL(this, str);
            this.hasPreloadComment = true;
            return true;
        }
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LJLIIL(this, str);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Bundle extras;
        super.onNewIntent(intent);
        if (!((Boolean) RefreshOnNewIntentAB.LIZ.getValue()).booleanValue() && C1238570iE8.LIZ(intent)) {
            Intent intent2 = getIntent();
            Lazy lazy = RestoreProblemAB.LIZ;
            if (intent2 != null && (extras = intent2.getExtras()) != null && extras.containsKey("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB") && ((Boolean) RestoreProblemAB.LIZ.getValue()).booleanValue()) {
                intent2.removeExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB");
            }
            C21634019ep c21634019ep = this.mainActivityChain;
            c21634019ep.getClass();
            Intrinsics.checkNotNullParameter(intent, "intent");
            Iterator it = ((ArrayList) c21634019ep.LIZIZ).iterator();
            while (it.hasNext() && !((InterfaceC21634319es) it.next()).onNewIntent(intent)) {
            }
            return;
        }
        intent.putExtra("onNewIntent", true);
        setIntent(intent);
        Intent intent3 = getIntent();
        C21635019ez c21635019ez = this.componentsManager;
        if (c21635019ez != null) {
            c21635019ez.LJI(State.ON_NEW_INTNET, null, null);
        }
        C21634019ep c21634019ep2 = this.mainActivityChain;
        c21634019ep2.getClass();
        Intrinsics.checkNotNullParameter(intent3, "intent");
        Iterator it2 = ((ArrayList) c21634019ep2.LIZ).iterator();
        while (it2.hasNext() && !((InterfaceC21634319es) it2.next()).onNewIntent(intent3)) {
        }
    }

    public void com_ss_android_ugc_aweme_main_MainActivity__onCreate$___twin___(Bundle bundle) {
        Bundle bundle2;
        View view;
        Window window;
        Bundle bundle3 = bundle;
        C1276040jCZ.LIZ(this);
        if (C00FR.LIZ && (window = getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        }
        if (PreinstallUtils.LIZIZ(this)) {
            super.onCreate(bundle3);
            PreinstallUtils.LIZJ(this);
            finish();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
            return;
        }
        C034S c034s = C034S.LIZIZ;
        if (c034s.LIZ()) {
            super.onCreate(bundle3);
            c034s.LIZIZ(this);
            finish();
            return;
        }
        DefaultMainFlavorService.LJIILIIL().LJI(this);
        handleLaunchParams(getIntent());
        LegoPreloadManager.handlePreload("mainactivity_oncreate");
        if (bundle3 != null) {
            if (((Boolean) MainACReconstructionMonitorExp.LIZ.getValue()).booleanValue()) {
                TrackerAttributionWrapper.LIZLLL("main_activity_reconstruction", "com.ss.android.ugc.aweme.main.MainActivity", "com.ss.android.ugc.aweme.main.MainActivity", "com_ss_android_ugc_aweme_main_MainActivity__onCreate$___twin___", "(Landroid/os/Bundle;)V", "0");
            }
            if (bundle3.getBoolean("is_main_activity_relaunch")) {
                BootHomeStyleService.LIZ.getClass();
                BootHomeStyleService.Companion.LIZ().LIZIZ();
            }
        }
        EzHomePage.INSTANCE.setMainActivityLifecycleOwner(this);
        logMainOnCreate();
        logColdStartForJingxuan();
        if (C19512111Fk.LIZIZ.getAccountService().LJIILJJIL(this)) {
            bundle3 = null;
        } else if (bundle3 != null && IPadMultiScreenDelegate.INSTANCE.LIZ()) {
            ALog.i(TAG, "savedInstanceState=" + bundle3.get("android:fragments") + Constants.ACCEPT_TIME_SEPARATOR_SP + bundle3.get("android:support:fragments"));
            C21634119eq.LIZ(bundle3);
        }
        if (!firstCreate) {
            MAGroupPreloadManager.LIZJ.LIZJ();
        }
        TetrisExecutor tetrisExecutor = TetrisExecutor.LIZ;
        Set<String> set = (Set) ComponentDegradeConfigExp.LIZJ.getValue();
        tetrisExecutor.getClass();
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        TetrisExecutor.LJIIIIZZ = set;
        List<BaseComponentGroup<? extends ViewModel>> listLIZIZ = MAGroupPreloadManager.LIZJ.LIZIZ();
        C789840Urr.LIZ(listLIZIZ);
        this.componentsManager = new C21635019ez(listLIZIZ);
        int i = 0;
        firstCreate = false;
        long jUptimeMillis = SystemClock.uptimeMillis();
        bindAbility();
        this.componentsManager.LIZJ(this, "MainActivity");
        this.componentsManager.LIZIZ = HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getComponentLogger();
        if (bundle3 == null) {
            bundle2 = new Bundle();
        } else {
            bundle2 = bundle3;
        }
        bundle2.putLong("onCreateStart", jUptimeMillis);
        if (bundle3 != null) {
            bundle2.putBoolean("savedInstanceState_exist", true);
        }
        this.componentsManager.LJI(State.BEFORE_SUPER_ON_CREATE, bundle2, null);
        AbstractC21647719h2.w.getClass();
        this.stateManager = C565630M0g.LIZ(this);
        this.homePageViewModel = C0M4G.LIZ(this);
        HomePageDiffAbilityDefaultImpl.LJJIJIIJIL().LJJIJ(new AObjectS522S0100000_44(this, 32));
        C1259950imc c1259950imc = C997103oM.LIZ;
        c1259950imc.LIZLLL("method_main_super_duration", false);
        super.onCreate(bundle3);
        startInflaterOpt();
        c1259950imc.LJI("method_main_super_duration", false);
        Lazy lazy = MainActivityStatusBarChangeSettings.LIZ;
        if (!(!((Boolean) lazy.getValue()).booleanValue())) {
            if (NunkiOptAB.LIZ()) {
                NunkiKt.LIZIZ("enable_status_bar_transparent_delay_set", new AObjectS522S0100000_44(this, 33));
            } else {
                C1233220i5V.LIZIZ("enable_status_bar_transparent_delay_set", new AObjectS522S0100000_44(this, 34));
            }
        }
        AnonymousClass0362.LIZ().attachActivityToGlobalAcViewModel(this);
        C501150JeI.LIZ(this);
        if (NPreCreateAB.LIZ() && NPreCreateV2AB.LIZLLL()) {
            view = AbsGlobalNitaView.getReuseViewWithActvity$default((AbsGlobalNitaView) Nita.INSTANCE.getNitaView("MainHomeNitaView"), R.layout.__res_0x7f0d1533, this, false, 4, null);
        } else {
            view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CActivityMain.class)).getView(this, R.layout.__res_0x7f0d1533);
            Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, view);
        c1259950imc.LJI("method_main_set_content_view_duration", false);
        if (!((Boolean) lazy.getValue()).booleanValue()) {
            if (NunkiOptAB.LIZ()) {
                NunkiKt.LIZIZ("enable_status_bar_transparent_delay_set", new AObjectS522S0100000_44(this, 36));
            } else {
                C1233220i5V.LIZIZ("enable_status_bar_transparent_delay_set", new AObjectS522S0100000_44(this, 37));
            }
        }
        if (!SurfaceSnapShotService.INSTANCE.isV3Enable()) {
            HomePageDiffAbilityDefaultImpl.LJJIJIIJIL().LJIIIIZZ(this, new AObjectS522S0100000_44(this, 28));
        }
        LocalTest.get().getInnerLabService(IResumePlayService.class);
        Intent intent = getIntent();
        ExploreServiceImpl.LJIIJ().LIZLLL(intent);
        SplashAdServices.LJFF().LJ(this);
        initWithPushParamsManager();
        Context context = getApplicationContext();
        Intrinsics.checkNotNullParameter(context, "context");
        AccountService.LIZLLL().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.0j0h
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "AccountRegister";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i2, boolean z, int i3, User user) {
                C1D5T.LIZ("onAccountChange", true);
                MonitorUtils.monitorStatusRate("aweme_long_connection_progress", 4, null);
            }
        });
        HomePageBusinessKt.LIZ();
        DefaultMainFlavorService.LJIILIIL().LIZ();
        DefaultMainFlavorService.LJIILIIL().LJII(this);
        this.componentsManager.LJI(State.ON_CREATE, bundle3, null);
        C21634019ep c21634019ep = this.mainActivityChain;
        C21635019ez componentsManager = this.componentsManager;
        c21634019ep.getClass();
        Intrinsics.checkNotNullParameter(componentsManager, "componentsManager");
        String[] strArr = {"MARecordSceneComponent", "MAOpenPlatformCompoent", "MAEventBusComponent", "MAPushComponent", "MAIMComponent", "MAPublishComponent", "MADataCenterComponent", "MAVenusComponent", "MAStateManagerComponent", "IndependentTaskComponent"};
        for (int i2 = 0; i2 < 10; i2++) {
            C0O4J c0o4jLJII = componentsManager.LJII(strArr[i2]);
            if (c0o4jLJII != null) {
                ((ArrayList) c21634019ep.LIZ).add(c0o4jLJII);
            }
        }
        C0O4J c0o4jLJII2 = componentsManager.LJII(new String[]{"IndependentTaskComponent"}[0]);
        if (c0o4jLJII2 != null) {
            ((ArrayList) c21634019ep.LIZIZ).add(c0o4jLJII2);
        }
        String[] strArr2 = {"MAFriendComponent", "MARecordSceneComponent", "MARequestPermissionsComponent"};
        do {
            C0O4J c0o4jLJII3 = componentsManager.LJII(strArr2[i]);
            if (c0o4jLJII3 != null) {
                ((ArrayList) c21634019ep.LIZJ).add(c0o4jLJII3);
            }
            i++;
        } while (i < 3);
        C19512111Fk.LIZIZ.getAccountService().LJIIIZ();
        if (intent != null && intent.getExtras() != null && intent.getExtras().containsKey("after_switch_account_next_enter_live_room_uri")) {
            enterLiveRoom(intent.getExtras().getString("after_switch_account_next_enter_live_room_uri"));
            intent.getExtras().remove("after_switch_account_next_enter_live_room_uri");
        }
        enterAuthPage(intent);
        Task.callInBackground(new ACallableS226S0000000_44(1));
        C1259950imc c1259950imc2 = C997103oM.LIZ;
        c1259950imc2.LJI("cold_boot_main_create_duration", true);
        c1259950imc2.LIZLLL("cold_boot_main_create_to_resume", true);
        PerfServiceImpl.LIZ().createOrGetRoutePageReport("main", this);
        ((IFlamePendant) ServiceManager.get().getService(IFlamePendant.class)).show();
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            CrashlyticsWrapper.log(TAG, "Teen mode is open, but something wrong, try restart app to fix this");
            ComplianceServiceProvider.teenModeService().mobIllegalMainActivityInTeenMode();
            ComplianceServiceProvider.teenModeService().restartApp();
            finish();
        } else if (ComplianceServiceProvider.businessService().isGuestMode()) {
            CrashlyticsWrapper.log(TAG, "Basic mode is open, but something wrong, try restart app to fix this");
            ComplianceServiceProvider.businessService().openGuestMode();
            finish();
        }
        HomePageDiffAbilityDefaultImpl.LJJIJIIJIL().LJII(this);
        this.mMotionFilter.LIZIZ(this, "main");
        if (!((Boolean) RegisterTimeFixExperiment.LIZ.getValue()).booleanValue()) {
            Lazy<Keva> lazy2 = RecommendFeedDonationProvider.LIZLLL;
            if (((Boolean) XiaoyiRecommendDonationExperiment.LIZ.getValue()).booleanValue()) {
                DonationCenterImpl donationCenterImpl = DonationCenterImpl.a;
                DonationCenterImpl.LJFF(new RecommendFeedDonationProvider());
            }
            OftenWatchDonationProvider oftenWatchDonationProvider = OftenWatchDonationProvider.LIZ;
            if (((Boolean) XiaoyiOftenWatchDonationExperiment.LIZ.getValue()).booleanValue()) {
                DonationCenterImpl donationCenterImpl2 = DonationCenterImpl.a;
                DonationCenterImpl.LJFF(OftenWatchDonationProvider.LIZ);
            }
        }
        Lazy<Keva> lazy3 = FamiliarDonationProviderImpl.LIZ;
        if (((Boolean) XiaoyiFamiliarDonationExperiment.LIZ.getValue()).booleanValue()) {
            DonationCenterImpl donationCenterImpl3 = DonationCenterImpl.a;
            DonationCenterImpl.LJFF(new FamiliarDonationProviderImpl());
        }
        Lazy lazy4 = BlackScreenDetector.LIZ;
        if (((Boolean) BlackScreenDetectorEnable.LIZ.getValue()).booleanValue() && PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            ((Handler) BlackScreenDetector.LIZ.getValue()).postDelayed(BlackScreenDetector.LIZIZ, ABManager.getInstance().getIntValue(true, "black_screen_detector_delay_time", 31744, 10) * 1000);
        }
        SlowLaunchTracer slowLaunchTracer = SlowLaunchTracer.LIZIZ;
        slowLaunchTracer.LJ("cold_boot_main_create_duration");
        slowLaunchTracer.LIZJ("cold_boot_main_create_to_resume");
    }

    public void onPublishServiceConnected(String str, Object obj) {
        C997103oM.LIZ.LJ = false;
    }

    public boolean superOnKeyDown(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public boolean superOnKeyLongPress(int i, KeyEvent keyEvent) {
        return super.onKeyLongPress(i, keyEvent);
    }

    public boolean superOnKeyUp(int i, KeyEvent keyEvent) {
        return super.onKeyUp(i, keyEvent);
    }

    public static void com_ss_android_ugc_aweme_main_MainActivity_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onWindowFocusChanged(MainActivity mainActivity, boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        com_ss_android_ugc_aweme_main_MainActivity_com_ss_android_ugc_aweme_lancet_ActivityLancet_onWindowFocusChanged(mainActivity, z);
    }

    public static boolean com_ss_android_ugc_aweme_main_MainActivity_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dispatchTouchEvent(MainActivity mainActivity, MotionEvent motionEvent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return mainActivity.com_ss_android_ugc_aweme_main_MainActivity__dispatchTouchEvent$___twin___(motionEvent);
        }
        boolean zCom_ss_android_ugc_aweme_main_MainActivity__dispatchTouchEvent$___twin___ = mainActivity.com_ss_android_ugc_aweme_main_MainActivity__dispatchTouchEvent$___twin___(motionEvent);
        OperateMonitor.LIZJ(motionEvent);
        return zCom_ss_android_ugc_aweme_main_MainActivity__dispatchTouchEvent$___twin___;
    }

    public boolean com_ss_android_ugc_aweme_main_MainActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        InterfaceC1303290juW interfaceC1303290juW;
        C21635019ez c21635019ez = this.componentsManager;
        if (c21635019ez == null || (interfaceC1303290juW = (InterfaceC1303290juW) c21635019ez.LJII("MAKeyDownComponent")) == null) {
            return false;
        }
        return interfaceC1303290juW.LJJLIIIJJI(i, keyEvent, new C1303300juX(this));
    }

    public boolean com_ss_android_ugc_aweme_main_MainActivity_fork_by_sceneContext_onKeyUp(int i, KeyEvent keyEvent) {
        InterfaceC1303360jud interfaceC1303360jud;
        C21635019ez c21635019ez = this.componentsManager;
        if (c21635019ez == null || (interfaceC1303360jud = (InterfaceC1303360jud) c21635019ez.LJII("MAKeyUpComponent")) == null) {
            return false;
        }
        return interfaceC1303360jud.LJZI(i, keyEvent, new C1303340jub(this));
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        InterfaceC1303330jua interfaceC1303330jua = (InterfaceC1303330jua) this.componentsManager.LJII("MAKeyLongPressComponent");
        if (interfaceC1303330jua == null) {
            return false;
        }
        return interfaceC1303330jua.LL(i, keyEvent, new C1303310juY(this));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i) {
        if (isSearchIntercepted(intent)) {
            return;
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_main_MainActivity_com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(this, intent, i);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_main_MainActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged(AmeSSActivity ameSSActivity, Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(ameSSActivity, configuration);
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.mai17", "INVOKESPECIAL_com_ss_android_ugc_aweme_main_MainActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    public static void com_ss_android_ugc_aweme_main_MainActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(MainActivity mainActivity, Bundle bundle) {
        String name = mainActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(mainActivity.getSupportFragmentManager());
        }
        mainActivity.com_ss_android_ugc_aweme_main_MainActivity__onCreate$___twin___(bundle);
    }

    public static void com_ss_android_ugc_aweme_main_MainActivity_com_ss_android_ugc_aweme_lancet_ActivityLancet_onWindowFocusChanged(MainActivity mainActivity, boolean z) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            mainActivity.com_ss_android_ugc_aweme_main_MainActivity__onWindowFocusChanged$___twin___(z);
            return;
        }
        if (mainActivity instanceof Activity) {
            if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
                VideoBrightHelper.getInstance().recoverSystemAdjust(mainActivity, z);
            }
            MLCommonService.instance().onWindowFocusChanged(mainActivity, z);
            SplashAdServices.getSplashServiceV2().onWindowFocusChanged(mainActivity, z);
        }
        mainActivity.com_ss_android_ugc_aweme_main_MainActivity__onWindowFocusChanged$___twin___(z);
    }

    @Override // X.InterfaceC1005800cAh
    public void callSuperOnActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper
    public void onApplyThemeResource(Resources.Theme theme, int i, boolean z) {
        super.onApplyThemeResource(theme, i, z);
        C1220930hlg.LJII(this.mViewInflaterOpt);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        if (isSearchIntercepted(intent)) {
            return;
        }
        super.startActivityForResult(intent, i, bundle);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_main_MainActivity_com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(AmeSSActivity ameSSActivity, Intent intent, int i) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.startActivityForResult(intent, i);
            return;
        }
        if (C0J1W.LIZ) {
            ScenePageContainerNew.tryActiveSceneDialogSupplementAbility(intent, ameSSActivity);
        } else {
            ScenePageContainer.tryActiveSceneDialogSupplementAbility(intent, ameSSActivity);
        }
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.LIZLLL(ameSSActivity, intent);
        }
        super.startActivityForResult(intent, i);
    }

    public static boolean com_ss_android_ugc_aweme_main_MainActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(MainActivity mainActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), mainActivity.getClass().getName(), null);
        }
        return mainActivity.com_ss_android_ugc_aweme_main_MainActivity__onKeyDown$___twin___(i, keyEvent);
    }

    public void com_ss_android_ugc_aweme_main_MainActivity__onRequestPermissionsResult$___twin___(int i, String[] permissions, int[] iArr) {
        com_ss_android_ugc_aweme_main_MainActivity_2005473642_com_ss_android_ugc_aweme_base_activity_AmeSSActivity_onRequestPermissionsResult_super(this, i, permissions, iArr);
        C454070HkY.LIZ().onRequestPermissionResult(i, permissions, iArr);
        if (iArr.length == 0) {
            return;
        }
        C21634019ep c21634019ep = this.mainActivityChain;
        c21634019ep.getClass();
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Iterator it = ((ArrayList) c21634019ep.LIZJ).iterator();
        while (it.hasNext() && !((InterfaceC1145560fo7) it.next()).onRequestPermissionsResult(i, permissions, iArr)) {
        }
    }

    public void com_ss_android_ugc_aweme_main_MainActivity__onActivityResult$___twin___(int i, int i2, Intent intent) {
        Bundle bundle = new Bundle();
        bundle.putInt("onActivityResult_requestCode", i);
        bundle.putInt("onActivityResult_resultCode", i2);
        C21635019ez c21635019ez = this.componentsManager;
        if (c21635019ez != null) {
            c21635019ez.LJI(State.ON_ACTIVITY_RESULT, bundle, new C1345620l0n(intent));
        }
        C788130Up6.LIZ.getClass();
        InterfaceC21634219er interfaceC21634219er = (InterfaceC21634219er) C788130Up6.LJFF(InterfaceC21634219er.class, this);
        if (interfaceC21634219er != null) {
            interfaceC21634219er.onActivityResult(i, i2, intent);
        }
        ActivityResultListener activityResultListener = this.mActivityResultListener;
        if (activityResultListener != null) {
            activityResultListener.onActivityResult(i, i2, intent);
        }
        Fragment curFragment = getCurFragment();
        if (curFragment != null && MainActivityTabServiceImpl.LJI().U(this)) {
            curFragment.onActivityResult(i, i2, intent);
        }
        ViewWindowManager.dispatchActivityResult(this, i, i2, intent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.bytedance.common.utility.ICustomToast
    public void showCustomToast(int i, String str, int i2, int i3) {
        showCustomToast(str, i2, i3);
    }

    public static void com_ss_android_ugc_aweme_main_MainActivity_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onRequestPermissionsResultForActivity(MainActivity mainActivity, int i, String[] strArr, int[] iArr) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-activity");
        }
        mainActivity.com_ss_android_ugc_aweme_main_MainActivity__onRequestPermissionsResult$___twin___(i, strArr, iArr);
    }

    public static void com_ss_android_ugc_aweme_main_MainActivity_com_ss_android_ugc_aweme_lancet_OnActivityResultLancet_onActivityResult(MainActivity mainActivity, int i, int i2, Intent intent) {
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(mainActivity.getClass().getSimpleName());
        }
        mainActivity.com_ss_android_ugc_aweme_main_MainActivity__onActivityResult$___twin___(i, i2, intent);
    }

    private void sendSearchBackToFeedMobEvent(String str, String str2, String str3, String str4) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        eventMapBuilderNewBuilder.appendParam("search_id_list", str3);
        eventMapBuilderNewBuilder.appendParam("last_page", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_back_to_feed", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.main.MainActivity", "com.ss.android.ugc.aweme.main.MainActivity", "sendSearchBackToFeedMobEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
