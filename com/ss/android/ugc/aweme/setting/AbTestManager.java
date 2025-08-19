package com.ss.android.ugc.aweme.setting;

import X.C01CF;
import X.C01EI;
import X.C01EJ;
import X.C01EN;
import X.C01EP;
import X.C01EQ;
import X.C01ER;
import X.C01ES;
import X.C01ET;
import X.C01EU;
import X.C01GV;
import X.C01HS;
import X.C01K1;
import X.C01Y7;
import X.C02U1;
import X.C0HMP;
import X.C0HUB;
import X.C1233220i5V;
import X.C1234640i7n;
import X.C1237460iCL;
import X.C1237890iD2;
import X.C1238760iER;
import X.C1249440iVf;
import X.C1258100ijd;
import X.C1259050ilA;
import X.C1270130j32;
import X.C1273990j9G;
import X.C1275360jBT;
import X.C1275370jBU;
import X.C1275470jBe;
import X.C1275600jBr;
import X.C1275800jCB;
import X.C1285280jRT;
import X.C1285320jRX;
import X.C1294060jfd;
import X.C1863950yUo;
import X.C20451514ta;
import X.C21685819nB;
import X.C2250271Cve;
import X.C342401El;
import X.C343101Es;
import X.C343201Et;
import X.C346801Gd;
import X.C352301Ig;
import X.C352501Ii;
import X.C363101Mk;
import X.C367101Ny;
import X.C383301Ue;
import X.C403900Flp;
import X.C440540H9d;
import X.C459780Htl;
import X.C464040I1n;
import X.C464310I2o;
import X.C468170IHk;
import X.C473320IaV;
import X.C539101wg;
import X.C598202Ev;
import X.C610602Jp;
import X.C699102hO;
import X.C777750UWc;
import X.C777760UWd;
import X.C800630VMc;
import X.C822110W6s;
import X.C826720WOl;
import Y.AContinuationS268S0000000_23;
import Y.AContinuationS269S0000000_27;
import android.content.Context;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakContainer;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.im.core.api.exp.IMServiceInitOptAB;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.AwemeSplashRealtimeAb;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.EnableAddLoadMaskOnResumeOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.EnableFeedCacheOnLiteDowngradeOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.EnableNormalSplashVideoPrerender;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.EnableSplashDowngradeOnProcessOnlyOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.EnableSplashMaskHideOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.EnableSplashNpthTag;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.RealtimeSplashRequestPreloadOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.RemoveSplashAdBridgeCreateAB;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdANRDetectOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdBlockBrandExperiment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdBlockNotMainExperiment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdCachePickOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdDataDecodeOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdDowngradeOptExperiment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdDowngradeRadicalDelay;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdDowngradeRadicalOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdEntryPreCheckExperiment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdHotStartActivityCreateAB;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdJXExperiment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdRequestThreadAb;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAdServicesControlExperiment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashAwemeCacheLockOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashTraceParamsLogExtraOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.StopPlayOnSkipOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.TopViewInsertFrameOpt;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.TopViewInsertFrameOptV2;
import com.bytedance.ies.ugc.aweme.network.zstd.ZstdDictUpdateTask;
import com.bytedance.ies.ugc.nunki.pythia.MainPerfLevelExp;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.IMPushCatOptExp;
import com.ss.android.ugc.aweme.ab.ABLSExpGroupList;
import com.ss.android.ugc.aweme.ab.ABLSExpInterceptOpt;
import com.ss.android.ugc.aweme.ab.ABLSExpIsDefaultGroupEnable;
import com.ss.android.ugc.aweme.ab.ABLSExpIsUpdateGroupSettings;
import com.ss.android.ugc.aweme.ab.BsonAbOpt;
import com.ss.android.ugc.aweme.ab.DebugDirtyDraw;
import com.ss.android.ugc.aweme.ab.DispatcherLancetExp;
import com.ss.android.ugc.aweme.ab.DyliteUserHostAbiHelperAB;
import com.ss.android.ugc.aweme.ab.IMMessageModelTimeOut;
import com.ss.android.ugc.aweme.ab.ImPushEnterRemovePreloadExp;
import com.ss.android.ugc.aweme.ab.KevaOptAB;
import com.ss.android.ugc.aweme.ab.ThreadPoolConfig;
import com.ss.android.ugc.aweme.ab.TopViewPreRenderOpt;
import com.ss.android.ugc.aweme.ab_launch_snapshot.core.ABLSController;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.experiment.PassportErrorInterceptRefactorExp;
import com.ss.android.ugc.aweme.account.experiment.XTTTokenPreInitExperiment;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelperSettings;
import com.ss.android.ugc.aweme.ad.base.log.EnableAdALogDebug2Info;
import com.ss.android.ugc.aweme.ad.base.log.EnableAdALogQueueOpt;
import com.ss.android.ugc.aweme.ad.base.log.EnableAdALogThreadDisable;
import com.ss.android.ugc.aweme.awemepaas_adapt.douyin.DefaultMainFlavorService;
import com.ss.android.ugc.aweme.commercialize.ab.EnableAwesomeSplashAdCacheAB;
import com.ss.android.ugc.aweme.commercialize.service.preload.FeedAdComponentPreloadPositionThreshold;
import com.ss.android.ugc.aweme.commercialize.setting.AppLinkEnableInitOptimizeV2;
import com.ss.android.ugc.aweme.commercialize.setting.AppLinkEnableRetrofitInitOptimize;
import com.ss.android.ugc.aweme.degrade.experiment.AwemeLiveDegradeAB;
import com.ss.android.ugc.aweme.degrade.experiment.LiveDegradeConfig;
import com.ss.android.ugc.aweme.experiment.AbMockGsonOptExperiment;
import com.ss.android.ugc.aweme.experiment.AdaptiveDisableDex2oatExp;
import com.ss.android.ugc.aweme.experiment.ApmTrafficOptAB;
import com.ss.android.ugc.aweme.experiment.AppLogInitOptAB;
import com.ss.android.ugc.aweme.experiment.AppLogMonitorOptExperiment;
import com.ss.android.ugc.aweme.experiment.ApplogDelayFilterLoadOptExperiment;
import com.ss.android.ugc.aweme.experiment.ApplogPreFilterOptExperiment;
import com.ss.android.ugc.aweme.experiment.BigObjectMemoryOptV1AB;
import com.ss.android.ugc.aweme.experiment.BypassHiddenApiOptExperiment;
import com.ss.android.ugc.aweme.experiment.ClassDefCacheHostOptAB;
import com.ss.android.ugc.aweme.experiment.ClassVisibleInitializedMaxExperiment;
import com.ss.android.ugc.aweme.experiment.ClassVisibleInitializedOptExperiment;
import com.ss.android.ugc.aweme.experiment.ClassVisibleInitializedUseMembarrierExperiment;
import com.ss.android.ugc.aweme.experiment.ColdBootLightLocateFixOptAB;
import com.ss.android.ugc.aweme.experiment.ColdBootLightLocateInMainOptAB;
import com.ss.android.ugc.aweme.experiment.ColdBootLightLocateOptAB;
import com.ss.android.ugc.aweme.experiment.ColdBootLightLocateOptimizeOptAB;
import com.ss.android.ugc.aweme.experiment.ColdCacheLaunchOptAB;
import com.ss.android.ugc.aweme.experiment.ConfigCenterRepoOptExperiment;
import com.ss.android.ugc.aweme.experiment.DisableDex2oatExperiment;
import com.ss.android.ugc.aweme.experiment.ExecOptExperiment;
import com.ss.android.ugc.aweme.experiment.ExposeKeyOptExperiment;
import com.ss.android.ugc.aweme.experiment.FeedCacheDelayOnSplashOpt;
import com.ss.android.ugc.aweme.experiment.FeedComponentSizeReportAB;
import com.ss.android.ugc.aweme.experiment.FeedPreloadRequestLinkOptAB;
import com.ss.android.ugc.aweme.experiment.FileExistMethodOptExperiment;
import com.ss.android.ugc.aweme.experiment.GsonOptV2AB;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.HFreqLooperOpt4AB;
import com.ss.android.ugc.aweme.experiment.HFreqPrinterOptAB;
import com.ss.android.ugc.aweme.experiment.HeilosInvokeOptExperiment;
import com.ss.android.ugc.aweme.experiment.IEShoppingServiceExperiment;
import com.ss.android.ugc.aweme.experiment.IMColdLaunchExperiment;
import com.ss.android.ugc.aweme.experiment.IMInitOptAB;
import com.ss.android.ugc.aweme.experiment.InitOnApplicationOptExperiment;
import com.ss.android.ugc.aweme.experiment.JitCodeCacheExpandOptExperiment;
import com.ss.android.ugc.aweme.experiment.JitCompilerDebugInfoExperiment;
import com.ss.android.ugc.aweme.experiment.JitCompilerInlineMaxlineExperiment;
import com.ss.android.ugc.aweme.experiment.JitCompilerUExperiment;
import com.ss.android.ugc.aweme.experiment.JitOptAB;
import com.ss.android.ugc.aweme.experiment.JitSmallPatternOptExperiment;
import com.ss.android.ugc.aweme.experiment.KevaEraseOptExperiment;
import com.ss.android.ugc.aweme.experiment.LaunchABMonitorRate;
import com.ss.android.ugc.aweme.experiment.LaunchLoadingAnimExperiment;
import com.ss.android.ugc.aweme.experiment.LiveInitOptNewAB;
import com.ss.android.ugc.aweme.experiment.LivePreloadAdvanceExperiment;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.experiment.LockOptSoAB;
import com.ss.android.ugc.aweme.experiment.MalloptCallOptimizerExperiment;
import com.ss.android.ugc.aweme.experiment.OptDownloadCacheAB;
import com.ss.android.ugc.aweme.experiment.OptKevaObtainAB;
import com.ss.android.ugc.aweme.experiment.OptPreloadConfigsAB;
import com.ss.android.ugc.aweme.experiment.PluginDexImageOptAB;
import com.ss.android.ugc.aweme.experiment.PosionDeadObjectOptExperiment;
import com.ss.android.ugc.aweme.experiment.PushDetailOptAB;
import com.ss.android.ugc.aweme.experiment.ReDexClinitStringAb;
import com.ss.android.ugc.aweme.experiment.RealtimeSplashRequestEnsureParams;
import com.ss.android.ugc.aweme.experiment.RedexLambdaCovCodeExperiment;
import com.ss.android.ugc.aweme.experiment.RemoveGcWaitingBlockExperiment;
import com.ss.android.ugc.aweme.experiment.RequestControllerOptExperiment;
import com.ss.android.ugc.aweme.experiment.ScalpelBFFluencyProbeExperiment;
import com.ss.android.ugc.aweme.experiment.ScalpelProbeExperiment;
import com.ss.android.ugc.aweme.experiment.SharePreferencePreloadDelayExperiment;
import com.ss.android.ugc.aweme.experiment.SonicGsonOptExperiment;
import com.ss.android.ugc.aweme.experiment.ThreadOptAB;
import com.ss.android.ugc.aweme.experiment.ViewDrawChildOptExp;
import com.ss.android.ugc.aweme.experiment.ViewPagerSyncFrameStateOptExpWhitelist;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheRefactorAB;
import com.ss.android.ugc.aweme.feed.experiment.FirstFeedCancelDrawAB;
import com.ss.android.ugc.aweme.feed.experiment.FirstFeedCancelDrawMaxTime;
import com.ss.android.ugc.aweme.feed.experiment.FirstFeedCancelOneDrawAB;
import com.ss.android.ugc.aweme.feed.experiment.GoneViewOnDemandInitExperiment;
import com.ss.android.ugc.aweme.feed.experiment.GoneViewOnDemandX2CExperiment;
import com.ss.android.ugc.aweme.feed.experiment.GoneViewReportExperiment;
import com.ss.android.ugc.aweme.feed.experiment.LaunchLoadingNoCreateAB;
import com.ss.android.ugc.aweme.feed.experiment.LaunchNoLoadingAnimExperiment;
import com.ss.android.ugc.aweme.feed.experiment.LaunchNoLoadingAnimTime;
import com.ss.android.ugc.aweme.feed.experiment.SplashAdVideoTagOptExperiment;
import com.ss.android.ugc.aweme.fps.DropFrameDowngradeSettings;
import com.ss.android.ugc.aweme.fps.DropFrameForceCollectSettings;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.experiment.GoneViewOnDemandExperiment;
import com.ss.android.ugc.aweme.homepage.experiment.GoneViewOnDemandTwoExperiment;
import com.ss.android.ugc.aweme.keva.KevaPreloadHolder;
import com.ss.android.ugc.aweme.lancet.ExcludeSoLoadLancet;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.lego.experiment.CpuMonitorExperiment;
import com.ss.android.ugc.aweme.lego.experiment.DynamicConditionEnable;
import com.ss.android.ugc.aweme.lego.experiment.EnvDetectWindow;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import com.ss.android.ugc.aweme.lego.experiment.EnvRunningCosts;
import com.ss.android.ugc.aweme.lego.experiment.ExecutionActivityHigh0;
import com.ss.android.ugc.aweme.lego.experiment.ExecutionActivityHigh1;
import com.ss.android.ugc.aweme.lego.experiment.ExecutionApplicationHigh0;
import com.ss.android.ugc.aweme.lego.experiment.ExecutionApplicationHigh1;
import com.ss.android.ugc.aweme.lego.experiment.ExecutionFirstFrameHigh0;
import com.ss.android.ugc.aweme.lego.experiment.ExecutionFirstFrameHigh1;
import com.ss.android.ugc.aweme.lego.experiment.ExecutionHigh0Init;
import com.ss.android.ugc.aweme.lego.experiment.ExecutionHigh1Init;
import com.ss.android.ugc.aweme.lego.experiment.ExecutionNormalDefaultInit;
import com.ss.android.ugc.aweme.lego.experiment.ExecutionNormalLowInit;
import com.ss.android.ugc.aweme.lego.experiment.ExecutionRecordPageEnter;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageExposeDelay;
import com.ss.android.ugc.aweme.lego.experiment.LandingPagePathCutAB;
import com.ss.android.ugc.aweme.lego.experiment.LandingPagePathCutAdjust15;
import com.ss.android.ugc.aweme.lego.experiment.LandingPagePathCutAdjust15SendAdvance;
import com.ss.android.ugc.aweme.lego.experiment.LandingPagePathCutCloseInterceptTime;
import com.ss.android.ugc.aweme.lego.experiment.LandingPagePathCutCommandBackgroundList;
import com.ss.android.ugc.aweme.lego.experiment.LandingPagePathCutCommandExposureList;
import com.ss.android.ugc.aweme.lego.experiment.LandingPagePathCutCommandList;
import com.ss.android.ugc.aweme.lego.experiment.LandingPagePathCutCommandListV2;
import com.ss.android.ugc.aweme.lego.experiment.LandingPagePathCutGetMsgTimes;
import com.ss.android.ugc.aweme.lego.experiment.LegoAppBackgroundBufferTime;
import com.ss.android.ugc.aweme.lego.experiment.LegoCommitOptExperiment;
import com.ss.android.ugc.aweme.lego.experiment.LegoCommitOptSceneExperiment;
import com.ss.android.ugc.aweme.lego.experiment.LegoDataCacheEnable;
import com.ss.android.ugc.aweme.lego.experiment.LegoHandlerReuseHandlerThread;
import com.ss.android.ugc.aweme.lego.experiment.PScoreCpuMonitorForTaskDegrade;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.lego.experiment.PathCutCommandListDynamic;
import com.ss.android.ugc.aweme.lego.experiment.ReportBlackList;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.lego.experiment.ReportWhiteList;
import com.ss.android.ugc.aweme.lego.experiment.ResourceExtraExperiment;
import com.ss.android.ugc.aweme.lego.experiment.ResourceExtraLock;
import com.ss.android.ugc.aweme.lego.experiment.ResourceExtraThreadDynamicConfig;
import com.ss.android.ugc.aweme.lego.experiment.ResourceExtraThreadMonitorEnable;
import com.ss.android.ugc.aweme.lego.experiment.ResourceExtraTimeoutExperiment;
import com.ss.android.ugc.aweme.lego.experiment.RunnableSessionExperiment;
import com.ss.android.ugc.aweme.lego.experiment.RunnableSessionLevelLimit;
import com.ss.android.ugc.aweme.lego.experiment.TaskScheduleExperiment;
import com.ss.android.ugc.aweme.lego.experiment.TaskScheduleNormalDefaultSessionStrategy;
import com.ss.android.ugc.aweme.lego.experiment.TaskScheduleNormalHighType0SessionStrategy;
import com.ss.android.ugc.aweme.lego.experiment.TaskScheduleNormalHighType1SessionStrategy;
import com.ss.android.ugc.aweme.lego.experiment.TaskScheduleNormalLowSessionStrategy;
import com.ss.android.ugc.aweme.lego.experiment.TaskScheduleOnlyInMainProcess;
import com.ss.android.ugc.aweme.lego.experiment.TaskScheduleOptExperiment;
import com.ss.android.ugc.aweme.lego.experiment.TaskScheduleOptExperimentUrgencyEnable;
import com.ss.android.ugc.aweme.lego.experiment.TaskSchedulePageSessionStrategy;
import com.ss.android.ugc.aweme.lego.preload.LegoPreloadConfigManager;
import com.ss.android.ugc.aweme.legoImp.task.GCOptTask;
import com.ss.android.ugc.aweme.legoImp.task.GcThreadTask;
import com.ss.android.ugc.aweme.legoImp.task.JatoAssetManagerOptTask;
import com.ss.android.ugc.aweme.legoImp.task.JemallocTcacheTask;
import com.ss.android.ugc.aweme.legoImp.task.RenderThreadSkipDrawOptTask;
import com.ss.android.ugc.aweme.legoImp.task.ScudoTsdTask;
import com.ss.android.ugc.aweme.legoImp.task.TTWebViewSettingsConfig;
import com.ss.android.ugc.aweme.legoImp.task.performanceopt.HeapLargeObjectExclusionTask;
import com.ss.android.ugc.aweme.legoImp.task.wrapper.InitServiceTask;
import com.ss.android.ugc.aweme.legou.biz.api.quality.LegouExperimentServiceDefault;
import com.ss.android.ugc.aweme.network.experiment.NetworkThreadPoolExperiment;
import com.ss.android.ugc.aweme.nunki.LegoInflateFixDegradeAB;
import com.ss.android.ugc.aweme.nunki.LynxInitDegradeAB;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.nunki.TTWebViewInitDegradeAB;
import com.ss.android.ugc.aweme.player.ab.PlayerLaunchOpt;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import com.ss.android.ugc.aweme.service.ILiveActiveInfoService;
import com.ss.android.ugc.aweme.service.PerfServiceImpl;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaMemoryOptAB;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.setting.SettingRetryPolicy;
import com.ss.android.ugc.aweme.setting.api.ABApi;
import com.ss.android.ugc.aweme.setting.model.MigrateABTestModel;
import com.ss.android.ugc.aweme.settings.SlowLaunchMonitorConfig;
import com.ss.android.ugc.aweme.settings.SweepCrashSettings;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.VideoBitRateABManager;
import com.ss.android.ugc.aweme.video.local.PlayerSettingConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.NimbleWorker;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes21.dex */
public class AbTestManager implements SettingRetryPolicy.OnSettingRetryListener, IAbTestManager {
    public static volatile AbTestManager sInstance;
    public WeakContainer<IAbTestDataListener> mListeners = new WeakContainer<>();

    public interface BindPhone {
    }

    public boolean isChallengeToHashTag() {
        return true;
    }

    private void updateABSettings() throws JSONException {
        AbTestManagerHelper.initPushAccountService();
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "enable_push_initialize_optimize", 31744, false);
        Keva repo = Keva.getRepo("ab_repo_cold_boot");
        repo.storeBoolean("enable_push_initialize_optimize", booleanValue);
        ExcludeSoLoadLancet.ExcludeSoLoadExperiment.CC.update();
        repo.storeInt("key_ttffmpeg_ab", ABManager.getInstance().getIntValue(true, "ttffmpeg_ab_experiment", 31744, 0));
        repo.storeInt("optimize_user_service", ABManager.getInstance().getIntValue(true, "optimize_user_service_option", 31744, 0));
        repo.storeBoolean("mira_ensure_hook", ABManager.getInstance().getBooleanValue(true, "mira_ensure_hook", 31744, true));
        repo.storeBoolean("MIRA_RELEASE_BUILD_OPT", ABManager.getInstance().getBooleanValue(true, "mira_release_build_opt_ab", 31744, false));
        repo.storeBoolean("enable_delete_mira", ABManager.getInstance().getBooleanValue(true, "mira_delete_native_enable", 31744, true));
        repo.erase("key_ttnet_init_inadvance");
        repo.storeInt("key_cronetopt_option", ABManager.getInstance().getIntValue(true, "optimize_cronet_init", 31744, 1));
        repo.storeBoolean("feed_okhttp_enable", ABManager.getInstance().getBooleanValue(true, "first_feed_okhttp_enable", 31744, false));
        repo.storeBoolean("key_npth_init_sync", ABManager.getInstance().getBooleanValue(true, "is_npth_init_sync", 31744, true));
        repo.storeBoolean("key_horae_enable", ABManager.getInstance().getBooleanValue(true, "is_horae_enable", 31744, true));
        repo.storeBoolean("key_horae_barrier_enable", ABManager.getInstance().getBooleanValue(true, "apply_danger_barrier", 31744, false));
        repo.storeBoolean("network_protocol_interceptor_enable", ABManager.getInstance().getBooleanValue(true, "protocol_interceptor_feedback", 31744, false));
        repo.storeInt("BG_TASK_OPT", ABManager.getInstance().getIntValue(true, "bg_task_opt_ab", 31744, 0));
        repo.storeInt("VivoJankOptAB", ABManager.getInstance().getIntValue(true, "vivo_jank_opt_v2", 31744, 0));
        repo.storeInt("KEY_REGISTER_DEX_OPT_AB", ABManager.getInstance().getIntValue(true, "plugin_class_opt", 31744, 0));
        repo.storeInt("KEY_REGISTER_DEX_OPT_V2", ABManager.getInstance().getIntValue(true, "register_dex_file_opt_v2", 31744, 0));
        repo.storeInt("register_dex_v3", ABManager.getInstance().getIntValue(true, "register_dex_v3", 31744, 0));
        repo.storeStringArray("KEY_REGISTER_DEX_FILTER_AB", (String[]) ABManager.getInstance().getValueSafely(true, "register_dex_filter_list", 31744, C363101Mk.LIZIZ));
        repo.storeInt("key_resource_cloud_enable_flag", ABManager.getInstance().getIntValue(true, "resource_cloud_experiment", 31744, 0));
        repo.storeInt("key_resource_monitor_enable_flag", ABManager.getInstance().getIntValue(true, "resource_monitor_experiment", 31744, 0));
        repo.storeBoolean("key_safemode_clean_cache_config", ABManager.getInstance().getBooleanValue(true, "safemode_clean_cache_config", 31744, false));
        C01CF.LIZJ();
        Lazy lazy = BigObjectMemoryOptV1AB.LIZIZ;
        repo.storeBoolean("key_opt_safe_mode_memory", ((C403900Flp) lazy.getValue()).LIZIZ());
        repo.storeLong("key_safe_mode_check_state_delay", ((C403900Flp) lazy.getValue()).LIZJ());
        repo.storeBoolean("feed_okhttp_httpdns_enable", ABManager.getInstance().getBooleanValue(true, "feed_okhttp_httpdns_enable", 31744, true));
        repo.storeBoolean("LogcatOptimizeAB", ABManager.getInstance().getBooleanValue(true, "logcat_optimize_ab", 31744, false));
        repo.storeInt("OBJ_MEMORY_OPT_AB", ABManager.getInstance().getIntValue(true, "obj_memory_opt_ab", 31744, 0));
        repo.storeInt("MEM_OPT_TRIM_THRESHOLD", ABManager.getInstance().getIntValue(true, "mem_opt_trim_threshold", 31744, 99999));
        repo.storeInt("RenderThreadPriority", ABManager.getInstance().getIntValue(true, "renderthread_priority", 31744, com.vivo.push.BuildConfig.VERSION_CODE));
        repo.storeInt("RenderScheduleConfig", ABManager.getInstance().getIntValue(true, "render_schedule_priority_config", 31744, 0));
        repo.storeInt("MainScheduleConfig", ABManager.getInstance().getIntValue(true, "schedule_priority_task_config", 31744, 0));
        repo.storeInt("OBJ_CACHE_POOL_SIZE_AB", ABManager.getInstance().getIntValue(true, "obj_cache_pool_size_ab", 31744, 6405));
        Lazy lazy2 = KevaOptAB.LIZ;
        KevaOptAB.LIZ(ABManager.getInstance().getIntValue(true, "keva_opt_ab", 31744, 0));
        repo.storeInt("KEY_FAST_EVENTBUS_V2_MODE", ABManager.getInstance().getIntValue(true, "fast_event_bus_v2", 31744, 0));
        repo.storeInt("COLD_BOOT_SCENE_CONFIG", ABManager.getInstance().getIntValue(true, "cold_main_thread_config", 31744, com.vivo.push.BuildConfig.VERSION_CODE));
        repo.storeInt("key_pss_memory_degradation_size", ABManager.getInstance().getIntValue(true, "pss_memory_degradation", 31744, 0));
        repo.storeInt("key_java_memory_degradation_size", ABManager.getInstance().getIntValue(true, "java_memory_degradation", 31744, 0));
        repo.storeInt("key_native_memory_degradation_size", ABManager.getInstance().getIntValue(true, "native_memory_degradation", 31744, 0));
        repo.storeInt("key_gl_memory_degradation_size", ABManager.getInstance().getIntValue(true, "gl_memory_degradation", 31744, 0));
        repo.storeBoolean("key_jatoxl_opt_enable", ABManager.getInstance().getBooleanValue(true, "jatoxl_opt_enable", 31744, true));
        repo.storeInt("key_jato_scheduler_flags", ABManager.getInstance().getIntValue(true, "jato_scheduler_flags", 31744, 1));
        repo.storeInt("jato_gles_init_opt_ab", ABManager.getInstance().getIntValue(true, "jato_gles_init_opt_ab", 31744, 0));
        repo.storeBoolean("key_jato_disable_class_verify_opt", ABManager.getInstance().getBooleanValue(true, "jato_disable_class_verify_opt", 31744, false));
        repo.storeBoolean("key_boot_disable_classVerify", ABManager.getInstance().getBooleanValue(true, "JatoBootDisableClassVerify", 31744, false));
        repo.storeBoolean("phoenix_process_read_opt", ABManager.getInstance().getBooleanValue(true, "phoenix_process_read_opt", 31744, false));
        repo.storeInt(LegoCommitOptExperiment.REPO_LEGO_COMMIT_OPT, ABManager.getInstance().getIntValue(true, "lego_component_commit_opt", 31744, 0));
        C343201Et.LIZIZ(repo);
        repo.storeInt("repo_live_advanced_init_opt", ABManager.getInstance().getIntValue(true, "live_advanced_init_opt", 31744, 0));
        repo.storeBoolean("KEY_GSON_MONITOR", ABManager.getInstance().getBooleanValue(true, "gson_monitor_config", 31744, false));
        repo.storeInt("GSON_MAIN_THREAD_CONFIG", ABManager.getInstance().getIntValue(true, "gson_main_cost_threshold", 31744, 5));
        repo.storeInt("GSON_SUB_THREAD_CONFIG", ABManager.getInstance().getIntValue(true, "gson_sub_thread_cost_threshold", 31744, 30));
        repo.storeInt("GSON_INNER_OPT", ABManager.getInstance().getIntValue(true, "gson_inner_opt_config", 31744, 0));
        repo.storeInt("JSON_OPT", ABManager.getInstance().getIntValue(true, "json_opt_ab", 31744, 0));
        repo.storeBoolean("cold_boot_player_kit_init_task_async_v2", ABManager.getInstance().getBooleanValue(true, "cold_boot_player_kit_init_task_async_v2", 31744, true));
        C01GV.LIZ();
        repo.storeInt("repo_boot_finish_opt_replace", ABManager.getInstance().getIntValue(true, "boot_finish_task_replace_v1", 31744, 0));
        repo.storeInt("repo_lego_preload_switch", ABManager.getInstance().getIntValue(true, "lego_preload_switch", 31744, UserPublishActiveness.INVALID_VALUE));
        repo.storeBoolean("repo_init_cukaie_opt", ABManager.getInstance().getBooleanValue(true, "init_cukaie_opt", 31744, false));
        repo.storeBoolean("no_network_opt", ABManager.getInstance().getBooleanValue(true, "no_network_opt", 31744, false));
        repo.storeInt("key_log_alloc_opt", ABManager.getInstance().getIntValue(true, "log_alloc_opt", 31744, 0));
        repo.storeInt("art_mutex_futex_spin_opt", ABManager.getInstance().getIntValue(true, "art_mutex_futex_spin_opt", 31744, 0));
        repo.storeInt("ssa_redundant_phi_Opt", ABManager.getInstance().getIntValue(true, "ssa_redundant_phi_Opt", 31744, 0));
        repo.storeInt("remove_post_startup_method_opt", ABManager.getInstance().getIntValue(true, "remove_post_startup_method_opt", 31744, 0));
        repo.storeInt("enlarge_profile_file_opt", ABManager.getInstance().getIntValue(true, "enlarge_profile_file_opt", 31744, 0));
        repo.storeInt("disable_art_quick_to_interpreter_bridge", ABManager.getInstance().getIntValue(true, "disable_art_quick_to_interpreter_bridge", 31744, 0));
        repo.storeInt("nterp_get_shorty_opt", ABManager.getInstance().getIntValue(true, "nterp_get_shorty_opt", 31744, 0));
        repo.storeInt("art_cha_opt", ABManager.getInstance().getIntValue(true, "art_cha_opt", 31744, 0));
        repo.storeInt("non_moving_space_mprotect_opt", ABManager.getInstance().getIntValue(true, "non_moving_space_mprotect_opt", 31744, 0));
        repo.storeDouble("art_young_gc_opt", ABManager.getInstance().getDoubleValue(true, "art_young_gc_opt", 31744, 0.0d));
        repo.storeInt("gc_visit_reference_opt", ABManager.getInstance().getIntValue(true, "gc_visit_reference_opt", 31744, 0));
        repo.storeInt("dex_type_lookup_table_opt", ABManager.getInstance().getIntValue(true, "dex_type_lookup_table_opt", 31744, 0));
        repo.storeInt("sqlite_unix_file_control", ABManager.getInstance().getIntValue(true, "sqlite_unix_file_control", 31744, 0));
        repo.storeInt("art_atrace_enabled_opt", ABManager.getInstance().getIntValue(true, "art_atrace_enabled_opt", 31744, 0));
        repo.storeInt("signal_stack_madvise_opt", ABManager.getInstance().getIntValue(true, "signal_stack_madvise_opt", 31744, 0));
        repo.storeInt("class_dexcache_preload_opt", ABManager.getInstance().getIntValue(true, "class_dexcache_preload_opt", 31744, 0));
        repo.storeInt("render_thread_pin_images_opt", ABManager.getInstance().getIntValue(true, "render_thread_pin_images_opt", 31744, 0));
        repo.storeInt("render_thread_resource_cache_opt", ABManager.getInstance().getIntValue(true, "render_thread_resource_cache_opt", 31744, 0));
        repo.storeInt("media_codec_buffer_queue_opt", ABManager.getInstance().getIntValue(true, "media_codec_buffer_queue_opt", 31744, 0));
        repo.storeInt("render_thread_draw_path_opt", ABManager.getInstance().getIntValue(true, "render_thread_draw_path_opt", 31744, 0));
        repo.storeInt("render_thread_add_draw_op_opt", ABManager.getInstance().getIntValue(true, "render_thread_add_draw_op_opt", 31744, 0));
        repo.storeInt("render_thread_async_frame_callback_opt", ABManager.getInstance().getIntValue(true, "render_thread_async_frame_callback_opt", 31744, 0));
        repo.storeInt("render_thread_prepare_tree_opt", ABManager.getInstance().getIntValue(true, "render_thread_prepare_tree_opt", 31744, 0));
        repo.storeInt("render_node_memory_opt", ABManager.getInstance().getIntValue(true, "render_node_memory_opt", 31744, 0));
        JemallocTcacheTask.LIZ(repo);
        ScudoTsdTask.LIZ(repo);
        repo.storeInt("huawei_empty_frame_opt", ABManager.getInstance().getIntValue(true, "huawei_empty_frame_opt", 31744, 0));
        JatoAssetManagerOptTask.LIZ(repo);
        repo.storeInt("seemp_log_opt", ABManager.getInstance().getIntValue(true, "seemp_log_opt", 31744, 0));
        GcThreadTask.LIZ(repo);
        RenderThreadSkipDrawOptTask.LIZ(repo);
        GCOptTask.LIZ(repo);
        repo.storeInt("high_refresh_rate_opt", ABManager.getInstance().getIntValue(true, "high_refresh_rate_opt", 31744, 0));
        repo.storeInt("fix_get_matrix_crash", ABManager.getInstance().getIntValue(true, "fix_get_matrix_crash", 31744, 0));
        repo.storeLong("jit_compile_file_save_opt", ABManager.getInstance().getLongValue(true, "jit_compile_file_save_opt", 31744, 0L));
        repo.storeInt("art_plugin_dex_opt", ABManager.getInstance().getIntValue(true, "art_plugin_dex_opt", 31744, 0));
        repo.storeInt("art_plugin_oat_opt", ABManager.getInstance().getIntValue(true, "art_plugin_oat_opt", 31744, 0));
        C342401El.LIZ(repo);
        C800630VMc.LIZ.getClass();
        C800630VMc.LIZ();
        ColdBootLightLocateOptAB.LIZIZ();
        ColdBootLightLocateFixOptAB.LIZ();
        ColdBootLightLocateInMainOptAB.LIZ();
        ColdBootLightLocateOptimizeOptAB.LIZIZ();
        C01ET.LIZIZ();
        OptKevaObtainAB.LIZ();
        C0HMP.LIZ();
        GsonReflectExperiment.INSTANCE.update();
        AdaptiveDisableDex2oatExp.LIZLLL();
        KevaPreloadHolder.updateAbSettings();
        BsonAbOpt.LIZ();
        InitOnApplicationOptExperiment.LIZIZ();
        C699102hO.LIZ();
        C346801Gd.LIZIZ();
        C0HUB.LIZ();
        repo.storeInt("prefetcher_cold_start", ABManager.getInstance().getIntValue(true, "prefetcher_cold_start", 31744, 0));
        repo.storeInt("account_init_opt", ABManager.getInstance().getIntValue(true, "account_init_opt_v1", 31744, 0));
        repo.storeBoolean("key_mira_classloader_opt_enable", ABManager.getInstance().getBooleanValue(true, "mira_classloader_opt_enable", 31744, true));
        repo.storeInt("KEY_BG_TASK_OPT", ABManager.getInstance().getIntValue(true, "scroll_bg_task_opt", 31744, 0));
        repo.storeInt("KEY_SCROLL_BG_TASK_DELAY_TIME", ABManager.getInstance().getIntValue(true, "scroll_bg_task_delay_time", 31744, 600));
        JitOptAB.LIZ();
        HFreqPrinterOptAB.LIZ(repo);
        HFreqLooperOpt4AB.LIZJ(repo);
        LockOptSoAB.LIZ();
        ThreadOptAB.LIZ();
        ExecOptExperiment.LIZ();
        SonicGsonOptExperiment.LIZIZ();
        ApplogDelayFilterLoadOptExperiment.LIZ();
        ApplogPreFilterOptExperiment.LIZ();
        HeilosInvokeOptExperiment.LIZ();
        AppLogMonitorOptExperiment.LIZ();
        KevaEraseOptExperiment.LIZ();
        ConfigCenterRepoOptExperiment.LIZ();
        AbMockGsonOptExperiment.LIZ();
        PerfServiceImpl.LIZ().getDeviceTypeInfo().updateDeviceTypeInfo();
        FeedComponentSizeReportAB.LIZ();
        RequestControllerOptExperiment.LIZ();
        C01EI.LIZ();
        ExposeKeyOptExperiment.LIZ();
        repo.storeBoolean("player_ab_resource_opt", ABManager.getInstance().getBooleanValue(true, "player_ab_resource_opt", 31744, false));
        C01Y7.LIZ(repo);
        C01EU.LIZ(repo);
        LaunchLoadingAnimExperiment.LIZ();
        LaunchNoLoadingAnimExperiment.LIZ();
        LaunchNoLoadingAnimTime.LIZ();
        LaunchLoadingNoCreateAB.LIZ();
        FirstFeedCancelDrawAB.LIZ();
        FirstFeedCancelDrawMaxTime.LIZ();
        FirstFeedCancelOneDrawAB.LIZ();
        SharePreferencePreloadDelayExperiment.LIZ();
        GoneViewOnDemandInitExperiment.LIZ();
        GoneViewOnDemandExperiment.LIZ();
        GoneViewOnDemandTwoExperiment.LIZ();
        GoneViewOnDemandX2CExperiment.LIZ();
        C367101Ny.LIZ();
        GoneViewReportExperiment.LIZ();
        IEShoppingServiceExperiment.LIZ();
        C1275470jBe c1275470jBe = (C1275470jBe) SettingsManager.getInstance().getValueSafely("bdp_miniapp_ab_test", C1275470jBe.class, null);
        if (c1275470jBe != null) {
            repo.storeBoolean("ttwebview_alog_cache_switch", c1275470jBe.LIZ);
            repo.storeBoolean("ttwebview_sandbox_log_switch", c1275470jBe.LIZIZ);
        }
        repo.storeInt("repo_enable_fresco_lazy", ABManager.getInstance().getIntValue(true, "enable_fresco_lazy", 31744, 0));
        repo.storeInt("repo_enable_fresco_lazy_in_landing_pay", ABManager.getInstance().getIntValue(true, "enable_fresco_lazy_in_landing_pay", 31744, 0));
        repo.storeInt("key_init_push_ensure_opt", ABManager.getInstance().getIntValue(true, "init_push_ensure_opt", 31744, 0));
        repo.storeBoolean("repo_enable_vboost_config_lazy", ABManager.getInstance().getBooleanValue(true, "enable_vboost_config_lazy", 31744, false));
        repo.storeBoolean("key_enable_safemode_config_lazy", ABManager.getInstance().getBooleanValue(true, "enable_safemode_config_lazy", 31744, false));
        repo.storeBoolean("frankie_init_opt_enable", ABManager.getInstance().getBooleanValue(true, "frankie_init_opt_ab", 31744, false));
        repo.storeBoolean("key_open_thread_create_hook_plugin", ABManager.getInstance().getBooleanValue(true, "open_thread_plugin", 31744, false));
        repo.storeStringArray("key_process_thread_trim", C468170IHk.LIZ());
        repo.storeStringArray("key_log_type_list", C1234640i7n.LIZIZ());
        repo.storeBoolean("key_mobile_flow_boot_finish", ABManager.getInstance().getBooleanValue(true, "enable_mobile_flow_boot_finish", 31744, false));
        repo.storeInt("key_lock_opt_asset", ABManager.getInstance().getIntValue(true, "lock_opt_asset", 31744, 0));
        repo.storeInt("key_delay_ab", ABManager.getInstance().getIntValue(true, "NpthCollectOptAB", 31744, 0));
        repo.storeInt("gson_optimize_threshold", ABManager.getInstance().getIntValue(true, "GsonReportAB", 31744, 0));
        repo.storeInt("BOOLEAN_LOCK_OPT", ABManager.getInstance().getIntValue(true, "boolean_lock_opt", 31744, 0));
        repo.storeBoolean("key_teen_plugin_async_load_ab", ABManager.getInstance().getBooleanValue(true, "teen_plugin_async_load", 31744, true));
        repo.storeInt("key_anr_collect_interval_ab", ABManager.getInstance().getIntValue(true, "NpthANRCollectOpt", 31744, LivePhotoEditExperiments.DEFAULT));
        repo.storeBoolean("applog_lancet_servicemanager_ab", ABManager.getInstance().getBooleanValue(true, "ApplogLancetServiceManagerAb", 31744, false));
        repo.storeInt("key_preload_config_adjust", ABManager.getInstance().getIntValue(true, "preload_config_adjust", 31744, 0));
        repo.storeBoolean("key_live_push_land_preload_opt", ABManager.getInstance().getBooleanValue(true, "live_push_land_preload_opt_switch", 31744, false));
        repo.storeBoolean("key_deep_link_push_land_preload_opt", ABManager.getInstance().getBooleanValue(true, "deep_link_push_land_preload_opt_switch", 31744, false));
        repo.storeInt("key_init_applog_opt", ABManager.getInstance().getIntValue(true, "init_applog_opt", 31744, 0));
        repo.storeInt("key_hybrid_monitor_init_opt", ABManager.getInstance().getIntValue(true, "hybrid_monitor_init_opt", 31744, 0));
        repo.storeBoolean("key_mf_push_component_remove_ab", ABManager.getInstance().getBooleanValue(true, "im_remove_push_component", 31744, true));
        C822110W6s.LIZ();
        C1238760iER.LIZ();
        repo.storeInt("key_main_thread_looper_printer", ABManager.getInstance().getIntValue(true, "main_thread_looper_printer", 31744, 0));
        IMColdLaunchExperiment.INSTANCE.updateKeva(repo);
        C1863950yUo.LIZ(repo);
        XTTTokenPreInitExperiment.LIZ(repo);
        PassportErrorInterceptRefactorExp.LIZIZ(repo);
        repo.storeInt("io_pool_size_repo", SettingsManager.getInstance().getIntValue("io_thread_pool_size_opt", 0));
        repo.storeBoolean("key_apm_disk_monitor", ABManager.getInstance().getBooleanValue(true, "apm_disk_monitor", 31744, true));
        repo.storeInt("repo_splash_ad_manager_preload_order", ABManager.getInstance().getIntValue(true, "splash_ad_manager_preload_order", 31744, 1));
        repo.storeBoolean("enable_action_mask_record_opt", ABManager.getInstance().getBooleanValue(true, "enable_action_mask_record_opt", 31744, true));
        repo.storeInt("repo_disable_log_report", ABManager.getInstance().getIntValue(true, "splash_disable_log_report", 31744, 0));
        repo.storeInt("key_ad_download_check_install_canceled", ABManager.getInstance().getIntValue(true, "ad_download_check_install_canceled_ab", 31744, 0));
        repo.storeBoolean("enable_preload_timon", ABManager.getInstance().getBooleanValue(true, "enable_preload_timon", 31744, false));
        repo.storeBoolean("repo_weak_net_ability", ABManager.getInstance().getBooleanValue(true, "weak_net_ability", 31744, false));
        repo.storeBoolean("key_anr_opt_ab", ABManager.getInstance().getBooleanValue(true, "NpthAnrOptlAB", 31744, false));
        repo.storeBoolean("key_dump_stack_opt_ab", ABManager.getInstance().getBooleanValue(true, "NpthDumpStackOptlAB", 31744, false));
        repo.storeBoolean("key_splash_lifecycle_opt", ABManager.getInstance().getBooleanValue(true, "splash_lifecycle_opt_ab", 31744, true));
        repo.storeBoolean("key_broadcast_method_ab", ABManager.getInstance().getBooleanValue(true, "BroadcastMethodOptAB", 31744, false));
        repo.storeInt("key_java_alloc_monitor_open", ABManager.getInstance().getIntValue(true, "java_alloc_monitor_open", 31744, 0));
        repo.storeBoolean("key_java_alloc_monitor_report_rig", ABManager.getInstance().getBooleanValue(true, "java_alloc_monitor_report_rig", 31744, false));
        repo.storeInt("res_preload_opt_1_key", ABManager.getInstance().getIntValue(true, "res_preload_opt_1", 31744, 0));
        repo.storeInt("exception_opt_ab_key", ABManager.getInstance().getIntValue(true, "exception_opt_ab", 31744, 0));
        repo.storeBoolean("home_tab_task_opt", ABManager.getInstance().getBooleanValue(true, "home_tab_task_opt", 31744, false));
        repo.storeInt("ab_json_opt", ABManager.getInstance().getIntValue(true, "ab_json_opt", 31744, 0));
        repo.storeInt("work_thread_apm_npth_key", ABManager.getInstance().getIntValue(true, "work_thread_apm_npth", 31744, 0));
        repo.storeInt("feed_sync_frame_state_ab", ABManager.getInstance().getIntValue(true, "feed_sync_frame_state_opt_exp", 31744, 0));
        repo.storeStringSet("feed_sync_frame_state_whitelist_ab", (Set) ABManager.getInstance().getValueSafely(true, "feed_sync_frame_state_opt_exp_whitelist", 31744, Set.class, ViewPagerSyncFrameStateOptExpWhitelist.LIZ));
        repo.storeInt("feed_sync_frame_state_ab_2", ABManager.getInstance().getIntValue(true, "feed_sync_frame_state_opt_exp_2", 31744, 0));
        C01EN.LIZ();
        C440540H9d.LIZ();
        C01CF.LJ(repo);
        C01CF.LIZLLL();
        ThreadPoolConfig.LIZ();
        Set<String> set = C1237890iD2.LIZ;
        C1237890iD2.LIZJ();
        C459780Htl.LIZIZ();
        DyliteUserHostAbiHelperAB.LIZ();
        PluginDexImageOptAB.LIZIZ();
        C01ES.LIZ();
        PosionDeadObjectOptExperiment.LIZ(repo);
        MalloptCallOptimizerExperiment.LIZ(repo);
        JitCompilerInlineMaxlineExperiment.LIZ(repo);
        RemoveGcWaitingBlockExperiment.LIZ(repo);
        JitCompilerDebugInfoExperiment.LIZ(repo);
        BypassHiddenApiOptExperiment.LIZ(repo);
        C1258100ijd.LIZ(repo);
        FileExistMethodOptExperiment.LIZ(repo);
        JitCodeCacheExpandOptExperiment.LIZ(repo);
        JitCompilerUExperiment.LIZ(repo);
        JitSmallPatternOptExperiment.LIZ(repo);
        ClassVisibleInitializedOptExperiment.LIZ(repo);
        DebugDirtyDraw.LIZ();
        ClassVisibleInitializedMaxExperiment.LIZ(repo);
        ClassVisibleInitializedUseMembarrierExperiment.LIZ(repo);
        C464310I2o.LIZJ();
        C1275360jBT.LIZ.getClass();
        C1275600jBr.LIZIZ(C1275360jBT.LIZIZ(), C1275360jBT.LIZ());
        C1275370jBU.LIZ.getClass();
        C473320IaV.LIZ(C1275370jBU.LIZIZ(), AppContextManager.INSTANCE.getApplicationContext(), C1275370jBU.LIZ());
        DisableDex2oatExperiment.LIZ();
        ReDexClinitStringAb.INSTANCE.update();
        C01EJ.LIZ();
        SlowLaunchMonitorConfig.LIZIZ();
        C777760UWd.LIZIZ();
        C777750UWc.LIZIZ();
        C343101Es.LIZ();
        C383301Ue.LIZ();
        ScalpelProbeExperiment.LIZ();
        ScalpelBFFluencyProbeExperiment.LIZ();
        C1273990j9G.LIZ();
        NetworkThreadPoolExperiment.LIZIZ();
        TTWebViewInitDegradeAB.LIZ();
        LegoInflateFixDegradeAB.LIZ();
        LynxInitDegradeAB.LIZ();
        CpuMonitorExperiment.INSTANCE.updateConfig();
        C539101wg.LIZ();
        repo.storeLong(ExecutionApplicationHigh0.REPO_EXECUTION_APPLICATION_HIGH_0, ABManager.getInstance().getLongValue(true, "lego_execution_application_high_0", 31744, 0L));
        repo.storeLong(ExecutionApplicationHigh1.REPO_EXECUTION_APPLICATION_HIGH_1, ABManager.getInstance().getLongValue(true, "lego_execution_application_high_1", 31744, 0L));
        repo.storeLong(ExecutionActivityHigh0.REPO_EXECUTION_ACTIVITY_HIGH_0, ABManager.getInstance().getLongValue(true, "lego_execution_activity_high_0", 31744, 0L));
        repo.storeLong(ExecutionActivityHigh1.REPO_EXECUTION_ACTIVITY_HIGH_1, ABManager.getInstance().getLongValue(true, "lego_execution_activity_high_1", 31744, 0L));
        repo.storeLong(ExecutionFirstFrameHigh0.REPO_EXECUTION_FIRST_FRAME_HIGH_0, ABManager.getInstance().getLongValue(true, "lego_execution_first_frame_high_0", 31744, 0L));
        repo.storeLong(ExecutionFirstFrameHigh1.REPO_EXECUTION_FIRST_FRAME_HIGH_1, ABManager.getInstance().getLongValue(true, "lego_execution_first_frame_high_1", 31744, 0L));
        repo.storeLong(ExecutionHigh1Init.REPO_EXECUTION_HIGH1_INIT, ABManager.getInstance().getLongValue(true, "lego_execution_high1_init", 31744, 0L));
        repo.storeLong(ExecutionHigh0Init.REPO_EXECUTION_HIGH0_INIT, ABManager.getInstance().getLongValue(true, "lego_execution_high0_init", 31744, 0L));
        repo.storeLong(ExecutionNormalDefaultInit.REPO_EXECUTION_NORMAL_DEFAULT_INIT, ABManager.getInstance().getLongValue(true, "lego_execution_normal_default_init", 31744, 0L));
        repo.storeLong(ExecutionNormalLowInit.REPO_EXECUTION_NORMAL_LOW_INIT, ABManager.getInstance().getLongValue(true, "lego_execution_normal_low_init", 31744, 0L));
        repo.storeLong(EnvExperiment.REPO_ENV_EXPERIMENT_VALUE, ABManager.getInstance().getLongValue(true, "lego_env_experiment", 31744, 0L));
        repo.storeLong(ExecutionRecordPageEnter.REPO_EXECUTION_RECORD_PAGE_ENTER, ABManager.getInstance().getLongValue(true, "lego_execution_record_page_enter", 31744, 0L));
        repo.storeBoolean("key_anr_apm_disk_collection_opt", ABManager.getInstance().getBooleanValue(true, "ApmDiskCollectionExperiment", 31744, false));
        repo.storeBoolean("key_anr_apm_compile_opt", ABManager.getInstance().getBooleanValue(true, "ApmCompileExperiment", 31744, false));
        repo.storeBoolean("key_crash_collect_opt", ABManager.getInstance().getBooleanValue(true, "CrashCollectOptExperiment", 31744, false));
        repo.storeBoolean("key_npth30_andoir14_anr_opt", ABManager.getInstance().getBooleanValue(true, "ANRAndroid14NpthOptAB", 31744, false));
        repo.storeInt("key_anr_reduce_pressure_opt", ABManager.getInstance().getIntValue(true, "AnrReducedPressureOpt", 31744, -1));
        repo.storeInt("key_anr_reduce_pressure_for_alog_opt", ABManager.getInstance().getIntValue(true, "AnrReducedPressureForALogOpt", 31744, -1));
        repo.storeInt("key_anr_perflock_opt", ABManager.getInstance().getIntValue(true, "AnrPerfLockOpt", 31744, -1));
        repo.storeInt("key_crash_anr_report_opt", ABManager.getInstance().getIntValue(true, "NpthCrashAnrReportExperiment", 31744, -1));
        repo.storeBoolean("key_anr_npth_looper_monitor_opt", ABManager.getInstance().getBooleanValue(true, "NpthLooperMonitorExperiment", 31744, false));
        repo.storeBoolean("key_anr_npth_profiler_opt", ABManager.getInstance().getBooleanValue(true, "NpthAnrProfilerExperiment", 31744, true));
        repo.storeBoolean("key_anr_background_opt", ABManager.getInstance().getBooleanValue(true, "AnrBacktroundTaskOpt", 31744, false));
        repo.storeBoolean("key_anr_no_odex_opt", ABManager.getInstance().getBooleanValue(true, "AnrNoOdexOpt", 31744, false));
        repo.storeInt("key_anr_alog_long_message_opt", ABManager.getInstance().getIntValue(true, "AnrAlogLongMessageOpt", 31744, -1));
        repo.storeBoolean("key_anr_32bit_app_opt", ABManager.getInstance().getBooleanValue(true, "App32BitPreloadOpt", 31744, false));
        repo.storeBoolean("key_anr_disable_jit_opt", ABManager.getInstance().getBooleanValue(true, "AnrDisableJitOpt", 31744, false));
        repo.storeBoolean("key_anr_disable_gc_opt", ABManager.getInstance().getBooleanValue(true, "AnrDisableGcOpt", 31744, false));
        repo.storeBoolean("key_anr_main_thread_opt", ABManager.getInstance().getBooleanValue(true, "AnrMainThreadOpt", 31744, false));
        repo.storeBoolean("key_anr_apm_net_monitor_opt", ABManager.getInstance().getBooleanValue(true, "ApmNetMonitorExperiment", 31744, false));
        LivePreloadAdvanceExperiment.LIZ();
        repo.storeInt("oscar_init_opt_exp", ABManager.getInstance().getIntValue(true, "oscar_init_opt_exp", 31744, 0));
        NimbleWorker.executeInBackground((Worker<?>) new Worker() { // from class: X.0i5M
            @Override // com.ss.android.ugc.nimbleworker.Worker
            public final Worker.Result doWork() {
                LegoAppBackgroundBufferTime.INSTANCE.updateConfig();
                LegoHandlerReuseHandlerThread.INSTANCE.update();
                TaskScheduleExperiment.INSTANCE.update();
                TaskScheduleOptExperiment.INSTANCE.updateConfig();
                TaskScheduleOptExperimentUrgencyEnable.INSTANCE.update();
                DynamicConditionEnable.INSTANCE.updateConfig();
                ResourceExtraExperiment.INSTANCE.update();
                ResourceExtraTimeoutExperiment.INSTANCE.update();
                ResourceExtraThreadMonitorEnable.INSTANCE.update();
                ResourceExtraThreadDynamicConfig.INSTANCE.update();
                ResourceExtraLock.INSTANCE.update();
                LegoCommitOptSceneExperiment.INSTANCE.update();
                RunnableSessionExperiment.INSTANCE.updateConfig();
                RunnableSessionLevelLimit.INSTANCE.updateConfig();
                PageSessionHandleDelay.INSTANCE.updateConfig();
                LegoDataCacheEnable.INSTANCE.updateConfig();
                ReportExperiment.INSTANCE.update();
                ReportWhiteList.INSTANCE.update();
                ReportBlackList.INSTANCE.update();
                TaskScheduleNormalHighType1SessionStrategy.INSTANCE.update();
                TaskScheduleNormalHighType0SessionStrategy.INSTANCE.update();
                TaskScheduleNormalDefaultSessionStrategy.INSTANCE.update();
                TaskScheduleNormalLowSessionStrategy.INSTANCE.update();
                TaskSchedulePageSessionStrategy.INSTANCE.update();
                TaskScheduleOnlyInMainProcess.INSTANCE.updateConfig();
                EnvDetectWindow.INSTANCE.update();
                EnvRunningCosts.INSTANCE.update();
                PScoreCpuMonitorForTaskDegrade.INSTANCE.update();
                LandingPageExposeDelay.INSTANCE.update();
                return null;
            }
        }, ResourceType.LOCAL_IO);
        OptPreloadConfigsAB.LIZ();
        ApmTrafficOptAB.LIZIZ();
        LegoPreloadConfigManager.updatePreloadConfig();
        SweepCrashSettings.LIZ();
        NitaMemoryOptAB.update();
        HeapLargeObjectExclusionTask.LIZ(repo);
        C1237460iCL.LIZIZ(repo);
        C1259050ilA.LIZIZ();
        FeedPreloadRequestLinkOptAB.LIZIZ();
        AwemeSplashRealtimeAb.LIZ(repo);
        RealtimeSplashRequestEnsureParams.LIZIZ();
        SplashAdEntryPreCheckExperiment.LIZ(repo);
        RemoveSplashAdBridgeCreateAB.LIZ(repo);
        PushDetailOptAB.LIZ();
        FeedCacheRefactorAB.LIZJ();
        LiveInitOptNewAB.LJII();
        C1275800jCB.LIZ();
        C01EQ.LIZ();
        C20451514ta.LIZ();
        AppLogInitOptAB.LIZJ();
        DefaultMainFlavorService.LJIILIIL().LJFF();
        C01EP.LIZ(repo);
        C01CF.LIZIZ();
        C21685819nB.LJ();
        TTWebViewSettingsConfig.LIZ();
        ILiveActiveInfoService.CC.get().update();
        LaunchABMonitorRate.LIZ();
        MainPerfLevelExp.LIZ();
        LocationStateOptAB.LIZIZ();
        C01ER.LIZ();
        repo.storeInt("key_poi_forest_anr_opt", ABManager.getInstance().getIntValue(true, "poi_forest_anr_opt", 31744, 0));
        FeedAdComponentPreloadPositionThreshold.LIZ();
        EnableSplashDowngradeOnProcessOnlyOpt.LIZ();
        SplashAdBlockBrandExperiment.LIZ(repo);
        SplashAdDowngradeRadicalOpt.LIZ(repo);
        SplashAdDowngradeRadicalDelay.LIZ(repo);
        SplashAwemeCacheLockOpt.LIZ(repo);
        SplashAdVideoTagOptExperiment.LIZ(repo);
        SplashAdBlockNotMainExperiment.LIZ(repo);
        SplashAdCachePickOpt.LIZ();
        EnableFeedCacheOnLiteDowngradeOpt.LIZ();
        RedexLambdaCovCodeExperiment.updateAndLoad(repo);
        SplashAdDowngradeOptExperiment.LIZ(repo);
        SplashAdServicesControlExperiment.LIZ(repo);
        int i = 0;
        while (true) {
            ArrayList<C01K1> arrayList = C01CF.LIZ;
            if (i >= arrayList.size()) {
                break;
            }
            arrayList.get(i).update(repo);
            i++;
        }
        EnableAwesomeSplashAdCacheAB.LIZIZ();
        EnableNormalSplashVideoPrerender.LIZ();
        LandingPagePathCutAB.update();
        LandingPagePathCutGetMsgTimes.update();
        LandingPagePathCutCommandList.update();
        LandingPagePathCutCommandListV2.update();
        PathCutCommandListDynamic.update();
        IMMessageModelTimeOut.LIZIZ();
        ImPushEnterRemovePreloadExp.LIZ();
        IMPushCatOptExp.LIZ();
        LandingPagePathCutCommandBackgroundList.update();
        LandingPagePathCutCommandExposureList.update();
        LandingPagePathCutCloseInterceptTime.update();
        LandingPagePathCutAdjust15.update();
        LandingPagePathCutAdjust15SendAdvance.update();
        TopViewInsertFrameOpt.LIZIZ();
        TopViewInsertFrameOptV2.LIZJ();
        repo.storeInt("key_feed_reduce_render_node", ABManager.getInstance().getIntValue(true, "feed_reduce_render_node", 31744, 0));
        repo.storeInt("ke_feed_reduce_render_node_layout_type_config", ABManager.getInstance().getIntValue(true, "feed_reduce_render_node_layout_type_config", 31744, 0));
        repo.storeInt("token_resolver_init_opt_exp", ABManager.getInstance().getIntValue(true, "token_resolver_init_opt_exp", 31744, 0));
        AdALogHelperSettings.LIZ(repo);
        EnableAdALogQueueOpt.LIZIZ();
        EnableAdALogDebug2Info.LIZ();
        EnableAdALogThreadDisable.LIZ();
        EnableSplashMaskHideOpt.LIZIZ();
        EnableSplashNpthTag.LIZ();
        C01HS.LIZ();
        SplashAdJXExperiment.LIZ(repo);
        ColdCacheLaunchOptAB.LJ();
        IMInitOptAB.LIZIZ();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        repo.storeBoolean("top_tab_title_overlapping_render", ABManager.getInstance().getBooleanValue(true, "top_tab_title_overlapping_render", 31744, false));
        repo.storeString("drop_frame_force_collect_scene", DropFrameForceCollectSettings.LIZIZ());
        repo.storeString("drop_frame_downgrade_scene", DropFrameDowngradeSettings.LIZ());
        SplashAdRequestThreadAb.LIZ(repo);
        AppLinkEnableInitOptimizeV2.LIZ();
        AppLinkEnableRetrofitInitOptimize.LIZ();
        SplashAdHotStartActivityCreateAB.LIZIZ(repo);
        RealtimeSplashRequestPreloadOpt.LIZLLL();
        SplashTraceParamsLogExtraOpt.LIZ();
        SplashAdDataDecodeOpt.LIZIZ();
        C01CF.LJFF();
        TopViewPreRenderOpt.LIZ();
        C1249440iVf.LIZLLL();
        C464040I1n.LIZ();
        StopPlayOnSkipOpt.LIZ();
        SplashAdANRDetectOpt.LIZIZ();
        C2250271Cve.LIZIZ.LJJI();
        FeedCacheDelayOnSplashOpt.LIZJ();
        ClassDefCacheHostOptAB.LIZJ();
        EnableAddLoadMaskOnResumeOpt.LIZ();
        C352501Ii.LIZIZ();
        C352301Ig.LIZ();
        ABLSExpGroupList.LIZ();
        ABLSExpIsDefaultGroupEnable.LIZ();
        DispatcherLancetExp.LIZIZ();
        ViewDrawChildOptExp.LIZ();
        if (ABLSExpIsUpdateGroupSettings.LIZ()) {
            ABLSController.LIZIZ();
        }
        BootHomeStyleService.LIZ.getClass();
        BootHomeStyleService.Companion.LIZ().updateSetting();
        GsonOptV2AB.LIZIZ();
        IMServiceInitOptAB.LJII();
        ABLSExpInterceptOpt.LIZ();
        C598202Ev.LIZJ();
        LegouExperimentServiceDefault.LJIJJ().LJIILLIIL();
        C01CF.LIZ();
        C826720WOl.LIZ(SettingsManager.getInstance().getBooleanValue("enable_safe_view_checker", false));
        saveUseV3Enable();
    }

    public static Context getContext() {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$doAbTestCompleteEvent$2() {
        onAbTestCompleteEventAB();
        return null;
    }

    @Override // com.ss.android.ugc.aweme.setting.SettingRetryPolicy.OnSettingRetryListener, com.ss.android.ugc.aweme.setting.IAbTestManager
    public void reloadData() throws ExecutionException, InterruptedException {
        loadData();
        ExperimentManager.LJ();
    }

    private void prefetchABAsync() {
        Task.callInBackground(new Callable() { // from class: X.0jBh
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.lambda$prefetchABAsync$3();
            }
        });
    }

    public AbTestManager() {
        SettingRetryPolicy.inst().registerRetryPolicy(3, this);
    }

    public static AbTestManager getInstance() {
        if (sInstance == null) {
            synchronized (AbTestManager.class) {
                if (sInstance == null) {
                    sInstance = new AbTestManager();
                }
            }
        }
        return sInstance;
    }

    private void onAbTestCompleteEventAB() {
        onRedPointABEvent();
        DefaultMainFlavorService.LJIILIIL().initNotificationChannel();
        onLegoABEvent();
        onSlowLaunchABEvent();
        onABMockABEvent();
        onBizDegradeABEvent();
        onScreenBurnABEvent();
    }

    private void saveUseV3Enable() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("settings_v3_config", 1).storeBoolean("dy_use_settings_v3_and", SettingsManager.getInstance().getBooleanValue("dy_use_settings_v3_and", true));
    }

    public int getBindPhoneForAweme() {
        MigrateABTestModel.LIZ().getClass();
        return SettingsManager.getInstance().getIntValue("bind_phone_for_post_aweme", 21);
    }

    public int getBindPhoneForIm() {
        MigrateABTestModel.LIZ().getClass();
        return ABManager.getInstance().getIntValue(true, "bind_phone_for_post_im", 31744, 10);
    }

    public Integer getOppoRedPointAppearAgainTimeInterval() {
        MigrateABTestModel.LIZ().getClass();
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "oppo_red_point_appear_again_time_interval", 31744, 0));
    }

    public Integer getOppoRedPointAppearMode() {
        MigrateABTestModel.LIZ().getClass();
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "oppo_red_point_appear_model", 31744, 0));
    }

    public boolean isContainsKeyWithLruEntries() {
        MigrateABTestModel.LIZ().getClass();
        return ABManager.getInstance().getBooleanValue(true, "contains_key_with_lruEntries", 31744, true);
    }

    public boolean isReplaceAwemeCache() {
        MigrateABTestModel.LIZ().getClass();
        return ABManager.getInstance().getBooleanValue(true, "is_replace_aweme_manager_with_lrucache", 31744, true);
    }

    public boolean isStarAtlasCooperationEntryOpen() {
        MigrateABTestModel.LIZ().getClass();
        return ABManager.getInstance().getBooleanValue(true, "star_atlas_cooperation_entry_open", 31744, false);
    }

    public void onABMockABEvent() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("ab_repo_cold_boot", 1).storeInt("abmock_keva_opt_type", ABManager.getInstance().getIntValue(true, "abmock_keva_opt_type", 31744, 0));
    }

    public void onRedPointABEvent() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("ab_repo_cold_boot", 0).storeBoolean("clear_red_point_cost", ABManager.getInstance().getBooleanValue(true, "clear_red_point_cost", 31744, true));
    }

    public void onSlowLaunchABEvent() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("ab_repo_cold_boot", 1).storeBoolean("slow_launch_monitor", ABManager.getInstance().getBooleanValue(true, "slow_launch_monitor", 31744, false));
    }

    private void setPrivateKevaData() {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "use_surface_view", 31744, false)) {
            z = false;
        }
        Object value = PlayerSettingConfig.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((Keva) value).storeBoolean("useSurfaceView", z);
    }

    @Override // com.ss.android.ugc.aweme.setting.IAbTestManager
    public void loadData() {
        C1285320jRX c1285320jRXLIZ = C1285280jRT.LIZ();
        c1285320jRXLIZ.LIZ = "settings_v3_fallback_to_v1";
        ApmAgent.monitorEvent(new C1285280jRT(c1285320jRXLIZ));
        ABApi.LIZ.getClass();
        ABApi value = ABApi.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        value.querySettings().continueWith(new AContinuationS268S0000000_23(0)).continueWith(new AContinuationS269S0000000_27(3), Task.UI_THREAD_EXECUTOR);
    }

    public void onLegoABEvent() {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("ab_repo_cold_boot", 1);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeBoolean("lego_wild_open", ABManager.getInstance().getBooleanValue(true, "lego_wild_open", 31744, false));
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeBoolean("crash_open_record", ABManager.getInstance().getBooleanValue(true, "crash_open_record", 31744, false));
    }

    public void onScreenBurnABEvent() {
        Method method;
        String[] strArrSplit;
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("ab_repo_cold_boot", 0);
        int intValue = ABManager.getInstance().getIntValue(true, "screen_in_burn_v5_adjust_top_tab_gray", 31744, -1);
        int intValue2 = ABManager.getInstance().getIntValue(true, "screen_in_burn_v5_adjust_bottom_tab_gray", 31744, -1);
        int intValue3 = ABManager.getInstance().getIntValue(true, "screen_in_burn_v5_adjust_action_gray", 31744, -1);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeInt("screen_in_burn_v5_top_tab_gray", intValue);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeInt("screen_in_burn_v5_bottom_tab_gray", intValue2);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeInt("screen_in_burn_v5_action_gray", intValue3);
        int intValue4 = ABManager.getInstance().getIntValue(true, "resume_bottom_bar_color", 31744, 0);
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "resume_bottom_bar_color_debug", 31744, false);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeInt("resume_bottom_bar_color", intValue4);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeBoolean("resume_bottom_bar_color_debug", booleanValue);
        String stringValue = ABManager.getInstance().getStringValue(true, "screen_in_burn_v5_oled_auto", 31744, "255#255#230");
        if (stringValue != null && !stringValue.isEmpty() && (method = C02U1.LIZ) != null) {
            try {
                if (((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{"ro.display.screen_type", -1})).intValue() == 1 && (strArrSplit = stringValue.split("#")) != null && strArrSplit.length == 3) {
                    try {
                        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeInt("screen_in_burn_v5_oled_auto_top_gray", Integer.parseInt(strArrSplit[0]));
                        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeInt("screen_in_burn_v5_oled_auto_bottom_gray", Integer.parseInt(strArrSplit[1]));
                        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeInt("screen_in_burn_v5_oled_auto_action_gray", Integer.parseInt(strArrSplit[2]));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.abt1", "oscrbur2abe", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            } catch (IllegalAccessException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pow.uti.pro63", "gint3", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            } catch (IllegalArgumentException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pow.uti.pro63", "gint3", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            } catch (InvocationTargetException e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.pow.uti.pro63", "gint3", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
            }
        }
    }

    public void onBizDegradeABEvent() {
        String[] bizDegradeList;
        String[] degradeToBootFinishTaskList;
        String[] disabledBgTaskList;
        String[] degradeToBootFinishMainTaskList;
        String[] disabledMainTaskList;
        String[] disabledBootFinishTask;
        LiveDegradeConfig liveDegradeConfig;
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("ab_repo_cold_boot", 0);
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "biz_degrade_debug_switch", 31744, false);
        int intValue = ABManager.getInstance().getIntValue(true, "crash_sdk_async_init", 31744, 0);
        if (C1270130j32.LIZ()) {
            C1294060jfd.LIZ.getClass();
            bizDegradeList = new String[]{"enable_hot_spot_bar_degrade", "enable_ug_festival", "enable_adcoin_degrade", "enable_yellowpoint_mob_degrade", "enable_teen_dialog_degrade", "enable_clean_mode_degrade", "enable_safe_view_init_task_degrade", "enable_bootfinish_opt_remove_degrade", "enable_bootfinish_opt_replace_degrade", "enable_liko_task_degrade", "enable_preload_emoji_task_degrade", "enable_preload_instance_task_degrade", "enable_preinstall_channel_task_degrade", "enable_vehook_task_degrade", "enable_poi_card_degrade", "enable_spot_mask_degrade", "enable_vision_search_degrade", "enable_xigua_evening_degrade", "enable_music_creation_guide_degrade", "enable_xground_degrade", "enable_post_time_degrade", "enable_feed_module_bind_degrade", "enable_ug_launcher_toast_degrade", "enable_push_params_manager_degrade", "enable_report_exam_pass_degrade", "enable_scan_to_notice_degrade", "enable_mainpage_corner_view_degrade", "enable_ab_complete_event_degrade", "enable_nita_preload_degrade", "enable_others", "enable_title_shadow_degrade", "enable_setting_request_degrade", "enable_plugin_fetch_degrade"};
        } else {
            bizDegradeList = C1294060jfd.LIZ().getBizDegradeList();
            if (bizDegradeList == null) {
                bizDegradeList = new String[0];
            }
        }
        if (C1270130j32.LIZ()) {
            C1294060jfd.LIZ.getClass();
            degradeToBootFinishTaskList = new String[]{"Target28WebviewFixMainProcessTask", "VerifyCodeInitTask", "LegoFixCommonTask", "WebViewGpuCacheCompatTask", "XRtcFirstInitTask", "TimeManagerTask", "PowerModeTask", "InitCloudMessageTask", "UploadInstallEventTask", "UploadSysStatusTask", "RegisterScreenBroadcastReceiverTask", "TokenSdkTask", "MobileFlowTask", "InitRulerTask", "InitTeenAntiAddictionCacheTask", "DeeplinkPrefetchTask", "VideoRecordInitTask", "PlayFlowTask", "ZstdDictUpdateTask", "SatanInitTask"};
        } else {
            degradeToBootFinishTaskList = C1294060jfd.LIZ().getDegradeToBootFinishTaskList();
            if (degradeToBootFinishTaskList == null) {
                degradeToBootFinishTaskList = new String[0];
            }
        }
        if (C1270130j32.LIZ()) {
            C1294060jfd.LIZ.getClass();
            disabledBgTaskList = new String[]{"ScreenshotManager", "SystemRecordChannelTask", "StoragePolicyTask", "LocalTestInitTask", "PlaySmartVolumeTask", "PreloadABMockV1RepoTask", "LikoInitTask", "VEHookTask", "IntertrustInitTask", "ApplogUserTask", "PreloadCityTask", "SharePreferencePreloadForAllProcessTask", "InitPoiDebugService", "SafeViewInitTask", "IndexServiceRouterTask", "PreloadDmtSecSoTask", "FastEventBusConfigTask", "ApiUserInitTask", "PreloadEmojiTask", "InitCovodeTask", "PreloadFlowerPluginTask", "RunnableMonitorTask", "DeepLinkClassPreloadTask", "LiveAwesomeSplashPreloadJsonTask", "OppoRedPointTask"};
        } else {
            disabledBgTaskList = C1294060jfd.LIZ().getDisabledBgTaskList();
            if (disabledBgTaskList == null) {
                disabledBgTaskList = new String[0];
            }
        }
        if (C1270130j32.LIZ()) {
            C1294060jfd.LIZ.getClass();
            degradeToBootFinishMainTaskList = new String[]{"InitDebugBox"};
        } else {
            degradeToBootFinishMainTaskList = C1294060jfd.LIZ().getDegradeToBootFinishMainTaskList();
            if (degradeToBootFinishMainTaskList == null) {
                degradeToBootFinishMainTaskList = new String[0];
            }
        }
        if (C1270130j32.LIZ()) {
            C1294060jfd.LIZ.getClass();
            disabledMainTaskList = new String[]{"InitDebugBox", "InitAnyDoorService", "MemoryStateTask", "InitTascoMonitor"};
        } else {
            disabledMainTaskList = C1294060jfd.LIZ().getDisabledMainTaskList();
            if (disabledMainTaskList == null) {
                disabledMainTaskList = new String[0];
            }
        }
        if (C1270130j32.LIZ()) {
            C1294060jfd.LIZ.getClass();
            disabledBootFinishTask = new String[]{"PreInitTask", "EnsureBulletTask", "NetworkObserveTask", "BDXBridgePreloadTask", "CovodeCollectTask", "ALogBootFinishTask", "CampaignTaskWhenBootFinish", "MiniAppInitTask", "XSpaceInitTask", "VolumeNoiseRemindTask", "LiveClassPreloadTask", "SnapBoostTask", "BulletPreloadTask", "PoiLynxPreloadTask", "ToastReplaceTask", "PreloadMiniAppPluginTask", "RheaTraceUploadTask", "ChatRoomMessageViewHolderPreloadTask", "PreloadFriendsCountTask", "PrefetchPhoneTask"};
        } else {
            disabledBootFinishTask = C1294060jfd.LIZ().getDisabledBootFinishTask();
            if (disabledBootFinishTask == null) {
                disabledBootFinishTask = new String[0];
            }
        }
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeBoolean("biz_degrade_debug_switch", booleanValue);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeInt("crash_sdk_async_init", intValue);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeStringArray("biz_degrade_list", bizDegradeList);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeStringArray("disabled_bgtask_list", disabledBgTaskList);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeStringArray("degrade_to_bootfinish_task_list", degradeToBootFinishTaskList);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeStringArray("disabled_maintask_list", disabledMainTaskList);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeStringArray("degrade_to_bootfinish_maintask_list", degradeToBootFinishMainTaskList);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeStringArray("disabled_bootfinishtask_list", disabledBootFinishTask);
        LiveDegradeConfig liveDegradeConfig2 = AwemeLiveDegradeAB.LIZ;
        try {
            liveDegradeConfig = (LiveDegradeConfig) ABManager.getInstance().getValueSafely(true, "aweme_live_degrade", 31744, LiveDegradeConfig.class, AwemeLiveDegradeAB.LIZ);
            if (liveDegradeConfig == null) {
                liveDegradeConfig = new LiveDegradeConfig();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.deg.ex.awe95", "glivdegli", "java/lang/Exception", ProfileManager.VERSION);
            liveDegradeConfig = new LiveDegradeConfig();
        }
        String[] liveDegradeList = liveDegradeConfig.getLiveDegradeList();
        Intrinsics.checkNotNull(liveDegradeList);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.storeStringArray("live_degrade_list", liveDegradeList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object lambda$prefetchABAsync$3() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 842
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.AbTestManager.lambda$prefetchABAsync$3():java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$onAbTestCompleteEvent$1(boolean z) throws JSONException {
        doAbTestCompleteEvent(z);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.setting.IAbTestManager
    public void addAbTestDataListener(IAbTestDataListener iAbTestDataListener) {
        this.mListeners.add(iAbTestDataListener);
    }

    @Override // com.ss.android.ugc.aweme.setting.IAbTestManager
    public void removeAbTestDataListener(IAbTestDataListener iAbTestDataListener) {
        this.mListeners.remove(iAbTestDataListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$onAbTestCompleteEvent$0(boolean z) throws JSONException {
        doAbTestCompleteEvent(z);
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.setting.IAbTestManager
    public void onAbTestCompleteEvent(final boolean z) {
        if (NunkiOptAB.LIZ()) {
            NunkiKt.LIZIZ("nunki_abevent_delay", new Function0() { // from class: X.0jBi
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.a.lambda$onAbTestCompleteEvent$0(z);
                }
            });
        } else {
            C1233220i5V.LIZIZ("enable_ab_complete_event_degrade", new Function0() { // from class: X.0jBj
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.a.lambda$onAbTestCompleteEvent$1(z);
                }
            });
        }
    }

    private void doAbTestCompleteEvent(boolean z) throws JSONException {
        SettingRetryPolicy.inst().notifyLoadFinish(3, z);
        if (z) {
            setPrivateKevaData();
            VideoBitRateABManager.f.onABTestValuesMayChangedEvent();
            prefetchABAsync();
            if (!ABManager.getInstance().getBooleanValue(true, "ab_exp_config_opt_enable", 31744, false)) {
                Task.call(new Callable() { // from class: X.0jBg
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return this.a.lambda$doAbTestCompleteEvent$2();
                    }
                }, Task.UI_THREAD_EXECUTOR);
            }
            EventBusWrapper.post(new Object() { // from class: X.0jBm
            });
            AccountProxyService.get().notifyAbRequestReturn();
            CrashlyticsWrapper.log(4, "InterestSelectExperiment", "ab value refresh success,start to notify");
            try {
                Iterator<IAbTestDataListener> it = this.mListeners.iterator();
                while (it.hasNext()) {
                    IAbTestDataListener next = it.next();
                    if (next != null) {
                        next.onChanged();
                    }
                }
            } catch (ConcurrentModificationException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.abt1", "doabtescom10e", "java/util/ConcurrentModificationException", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
            C610602Jp.LIZIZ();
            PlayerLaunchOpt.LIZLLL();
            if (!ABManager.getInstance().getBooleanValue(true, "ab_exp_config_opt_enable", 31744, false)) {
                updateABSettings();
            }
            IExternalService.Companion.getOrDefault().asyncServiceWithOutPanel("AbTestManager", new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.setting.AbTestManager.1
                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public void onLoad(AsyncAVService asyncAVService, long j) {
                }
            });
            Runnable runnable = new Runnable() { // from class: com.ss.android.ugc.aweme.setting.AbTestManager.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    Lego.Transaction transaction = Lego.INSTANCE.transaction();
                    transaction.add((LegoTask) new ZstdDictUpdateTask());
                    transaction.commit();
                }
            };
            if (((Number) OptDownloadCacheAB.LIZ.getValue()).longValue() > -1) {
                Lego.Transaction transaction = Lego.INSTANCE.transaction();
                transaction.add((LegoTask) new InitServiceTask(runnable, 233832311, WorkType.BOOT_FINISH));
                transaction.commit();
                return;
            }
            runnable.run();
        }
    }
}
