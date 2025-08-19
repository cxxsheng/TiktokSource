package com.ss.android.ugc.aweme.application.base;

import X.AnonymousClass1164;
import X.C1027220cjF;
import X.C1239200iF9;
import X.C19512111Fk;
import X.C2264311DdC;
import X.C2397141Ilx;
import X.C3152013z;
import X.InterfaceC1239690iFw;
import android.os.Build;
import com.bytedance.android.formatapi.service.IFormatOuterService;
import com.bytedance.android.formatimpl.service.FormatOuterService;
import com.bytedance.android.ug.expore.widget.WidgetServiceImpl;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.legoimpl.AppLogOptABStoreTask;
import com.ss.android.legoimpl.AppLogReportInterceptorTask;
import com.ss.android.legoimpl.AutoBootOptTask;
import com.ss.android.legoimpl.AutoBootPreloadSoTask;
import com.ss.android.legoimpl.BaselineSwitchTask;
import com.ss.android.legoimpl.BulletPreloadTask;
import com.ss.android.legoimpl.CloseFrescoDelayWriteDiskTask;
import com.ss.android.legoimpl.CollectCIInfoJobTask;
import com.ss.android.legoimpl.FrescoMonitorLazyInitTask;
import com.ss.android.legoimpl.InitDownloadCacheTask;
import com.ss.android.legoimpl.InteractiveSdkBootFinishTask;
import com.ss.android.legoimpl.LaunchSoLoadMonitorUploadTask;
import com.ss.android.legoimpl.ListenSceneUpdateTask;
import com.ss.android.legoimpl.LuckySdkBootFinishTask;
import com.ss.android.legoimpl.NoticeCacheSyncTask;
import com.ss.android.legoimpl.PrefetchJobTask;
import com.ss.android.legoimpl.PreloadSoTask;
import com.ss.android.legoimpl.ProcessBindCoreBootFinishTask;
import com.ss.android.legoimpl.SifAdInitTask;
import com.ss.android.legoimpl.SocialPromotionInitTask;
import com.ss.android.legoimpl.ThreadBootFinishOptTask;
import com.ss.android.legoimpl.UpdateBTMSettingsTask;
import com.ss.android.legoimpl.UpdateDidConfigTask;
import com.ss.android.sdk.app.FetchPreciseTask;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.LauncherTaskService;
import com.ss.android.ugc.aweme.ad.runtime.lego.BDASdkRuntimeInitTask;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.application.AppTask;
import com.ss.android.ugc.aweme.application.BootFinishArrangeProvider;
import com.ss.android.ugc.aweme.application.MutableTaskList;
import com.ss.android.ugc.aweme.auto.boot.AutoBootTaskOptAB;
import com.ss.android.ugc.aweme.c2page.api.IC2LaunchInitService;
import com.ss.android.ugc.aweme.c2page.impl.service.C2LaunchInitServiceImpl;
import com.ss.android.ugc.aweme.c2page.impl.task.C2LaunchAppBackgroundPreloadTask;
import com.ss.android.ugc.aweme.c2page.impl.task.C2LaunchIdlePreloadTask;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.covode.CovodeMethodRecordInit;
import com.ss.android.ugc.aweme.crossplatform.base.SystemPrintHookTask;
import com.ss.android.ugc.aweme.degrade.experiment.AwemeLiveDegradeAB;
import com.ss.android.ugc.aweme.device.DeviceInfoReportTask;
import com.ss.android.ugc.aweme.dsp.IDspHelper;
import com.ss.android.ugc.aweme.dsp.download.ClearDownloadCacheInitTask;
import com.ss.android.ugc.aweme.experiment.BlockReliefTaskOptAB;
import com.ss.android.ugc.aweme.experiment.BootFinishOptReplaceAB;
import com.ss.android.ugc.aweme.experiment.FollowLongLinkOpt;
import com.ss.android.ugc.aweme.experiment.FrescoInitOpt;
import com.ss.android.ugc.aweme.experiment.HybridMonitorInitOptExperiment;
import com.ss.android.ugc.aweme.experiment.KevaDisablePreloadAB;
import com.ss.android.ugc.aweme.experiment.LiveAdvancedInitOpt;
import com.ss.android.ugc.aweme.experiment.ToolPreLoadBeauty;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.frontier.ws.WsMessageServiceImpl;
import com.ss.android.ugc.aweme.frontier.ws.settins.WsConnectCostOpAb;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.FeedbackToolInitTask;
import com.ss.android.ugc.aweme.legoImp.service.AOTOptimizeService;
import com.ss.android.ugc.aweme.legoImp.task.ABRetrieveTask;
import com.ss.android.ugc.aweme.legoImp.task.AVPushInitTask;
import com.ss.android.ugc.aweme.legoImp.task.ActivityRecordTask;
import com.ss.android.ugc.aweme.legoImp.task.AdjustAppThreadPoolTask;
import com.ss.android.ugc.aweme.legoImp.task.AlogNativeCacheTask;
import com.ss.android.ugc.aweme.legoImp.task.AntispamApiUploadTask;
import com.ss.android.ugc.aweme.legoImp.task.AppThemeStatisticsTask;
import com.ss.android.ugc.aweme.legoImp.task.ApplogLaunchCacheTask;
import com.ss.android.ugc.aweme.legoImp.task.AwemeCloudInitTask;
import com.ss.android.ugc.aweme.legoImp.task.AwemeOOMCountTask;
import com.ss.android.ugc.aweme.legoImp.task.BDXBridgeInitTask;
import com.ss.android.ugc.aweme.legoImp.task.BDXBridgePreloadTask;
import com.ss.android.ugc.aweme.legoImp.task.BDXWebViewPreloadTask;
import com.ss.android.ugc.aweme.legoImp.task.BackgroundStartStatistics;
import com.ss.android.ugc.aweme.legoImp.task.BootFinishDisableProfileTask;
import com.ss.android.ugc.aweme.legoImp.task.BroadcastReceiverOptTask;
import com.ss.android.ugc.aweme.legoImp.task.ByteSyncInitTask;
import com.ss.android.ugc.aweme.legoImp.task.CJHandoverTask;
import com.ss.android.ugc.aweme.legoImp.task.CJPayInitTask;
import com.ss.android.ugc.aweme.legoImp.task.CampaignTaskInitTask;
import com.ss.android.ugc.aweme.legoImp.task.CertSdkInitTask;
import com.ss.android.ugc.aweme.legoImp.task.CheckNoticeTask;
import com.ss.android.ugc.aweme.legoImp.task.ClearDiskBundleTask;
import com.ss.android.ugc.aweme.legoImp.task.CovodeCollectTask;
import com.ss.android.ugc.aweme.legoImp.task.DanmakuPreloadTask;
import com.ss.android.ugc.aweme.legoImp.task.EcomSearchBoostTask;
import com.ss.android.ugc.aweme.legoImp.task.EventBusMonitorTask;
import com.ss.android.ugc.aweme.legoImp.task.ExceptionOptTask;
import com.ss.android.ugc.aweme.legoImp.task.ExitReasonTask;
import com.ss.android.ugc.aweme.legoImp.task.ExposeExperimentVidInfoTask;
import com.ss.android.ugc.aweme.legoImp.task.FdSanFatalSwitchTask;
import com.ss.android.ugc.aweme.legoImp.task.FetchBeautyMeAccountStatusTask;
import com.ss.android.ugc.aweme.legoImp.task.FindPlayerSoPathTask;
import com.ss.android.ugc.aweme.legoImp.task.FormatLiveResLoadTask;
import com.ss.android.ugc.aweme.legoImp.task.FrescoStorePictureCacheDirTask;
import com.ss.android.ugc.aweme.legoImp.task.FrontFetchFeedCacheTask;
import com.ss.android.ugc.aweme.legoImp.task.HangoutInitTask;
import com.ss.android.ugc.aweme.legoImp.task.HomeOperationPreloadTask;
import com.ss.android.ugc.aweme.legoImp.task.HomePageLayoutPreloadTask;
import com.ss.android.ugc.aweme.legoImp.task.HookActivityTaskManagerTask;
import com.ss.android.ugc.aweme.legoImp.task.InitECWidgetTask;
import com.ss.android.ugc.aweme.legoImp.task.InitLowMemOptTask;
import com.ss.android.ugc.aweme.legoImp.task.InitMusicServiceTask;
import com.ss.android.ugc.aweme.legoImp.task.InitPreloadTask;
import com.ss.android.ugc.aweme.legoImp.task.JatoBootFinishTask;
import com.ss.android.ugc.aweme.legoImp.task.JatoInitTask;
import com.ss.android.ugc.aweme.legoImp.task.JemallocTcacheTask;
import com.ss.android.ugc.aweme.legoImp.task.JsBridge2InitTask;
import com.ss.android.ugc.aweme.legoImp.task.KevaMemoryReleaseTask;
import com.ss.android.ugc.aweme.legoImp.task.LaunchABMonitorTask;
import com.ss.android.ugc.aweme.legoImp.task.LiveDynamicPreloadResourceTask;
import com.ss.android.ugc.aweme.legoImp.task.LiveGiftAssetInitTask;
import com.ss.android.ugc.aweme.legoImp.task.LiveLaunchInitTask;
import com.ss.android.ugc.aweme.legoImp.task.LoadKevaRepoTask;
import com.ss.android.ugc.aweme.legoImp.task.LocalLifeInitTask;
import com.ss.android.ugc.aweme.legoImp.task.MemoryDegradationTask;
import com.ss.android.ugc.aweme.legoImp.task.MiniAppInitTask;
import com.ss.android.ugc.aweme.legoImp.task.MiuiAntiBurnOptTask;
import com.ss.android.ugc.aweme.legoImp.task.NativeBitmapTask;
import com.ss.android.ugc.aweme.legoImp.task.NetworkRestrictionTask;
import com.ss.android.ugc.aweme.legoImp.task.OpenPlatformControlInitTask;
import com.ss.android.ugc.aweme.legoImp.task.PGODumpTask;
import com.ss.android.ugc.aweme.legoImp.task.PauseDrawTask;
import com.ss.android.ugc.aweme.legoImp.task.PermissionMobTask;
import com.ss.android.ugc.aweme.legoImp.task.PhoneLayoutInflaterLeakProtectTask;
import com.ss.android.ugc.aweme.legoImp.task.PreLoadClassTask;
import com.ss.android.ugc.aweme.legoImp.task.PreLoadSplashAwemeTask;
import com.ss.android.ugc.aweme.legoImp.task.PreloadControlTask;
import com.ss.android.ugc.aweme.legoImp.task.PreloadResCleanerTask;
import com.ss.android.ugc.aweme.legoImp.task.ProfileSideBarRegistryDelayTask;
import com.ss.android.ugc.aweme.legoImp.task.PythiaPolicyTask;
import com.ss.android.ugc.aweme.legoImp.task.ReceiverLeakFixTask;
import com.ss.android.ugc.aweme.legoImp.task.RecoveryDex2oatTask;
import com.ss.android.ugc.aweme.legoImp.task.RegisterASMMonitorTask;
import com.ss.android.ugc.aweme.legoImp.task.RenderThreadPrepareTreeOptTask;
import com.ss.android.ugc.aweme.legoImp.task.ReplayTask;
import com.ss.android.ugc.aweme.legoImp.task.ReportXTask;
import com.ss.android.ugc.aweme.legoImp.task.ScudoTsdTask;
import com.ss.android.ugc.aweme.legoImp.task.SearchABPreloadTask;
import com.ss.android.ugc.aweme.legoImp.task.SecurityTask;
import com.ss.android.ugc.aweme.legoImp.task.SetAppTrackTask;
import com.ss.android.ugc.aweme.legoImp.task.SettingsFusingFakeExceptionUploadTask;
import com.ss.android.ugc.aweme.legoImp.task.ShoppingInitTask;
import com.ss.android.ugc.aweme.legoImp.task.ShoppingWidgetPreLoadTask;
import com.ss.android.ugc.aweme.legoImp.task.SmartRoutePreloadTask;
import com.ss.android.ugc.aweme.legoImp.task.SnapBoostTask;
import com.ss.android.ugc.aweme.legoImp.task.SnapBoostWithProfileEditorTask;
import com.ss.android.ugc.aweme.legoImp.task.StickerKevaInitTask;
import com.ss.android.ugc.aweme.legoImp.task.StorageTask;
import com.ss.android.ugc.aweme.legoImp.task.SystemNotifyFeedRestoreTask;
import com.ss.android.ugc.aweme.legoImp.task.TeenPluginInitTask;
import com.ss.android.ugc.aweme.legoImp.task.TimonPostTask;
import com.ss.android.ugc.aweme.legoImp.task.UnConsumedFeedOptTask;
import com.ss.android.ugc.aweme.legoImp.task.WXPayInitTask;
import com.ss.android.ugc.aweme.legoImp.task.WarlockSdkInitTask;
import com.ss.android.ugc.aweme.legoImp.task.WaterMarkDownloadTask;
import com.ss.android.ugc.aweme.legoImp.task.WebViewAsyncInitTask;
import com.ss.android.ugc.aweme.legoImp.task.XSpaceInitTask;
import com.ss.android.ugc.aweme.legoImp.task.allProcessTask.HackActivityThreadH;
import com.ss.android.ugc.aweme.legoImp.task.allProcessTask.HybridMultiMonitorInit;
import com.ss.android.ugc.aweme.legoImp.task.allProcessTask.InitDeviceKit;
import com.ss.android.ugc.aweme.legoImp.task.block.BlockCheckTask;
import com.ss.android.ugc.aweme.legoImp.task.crash.FeedRestoreTask;
import com.ss.android.ugc.aweme.legoImp.task.jarvis.expmap.watcher.LoadWatcherTask;
import com.ss.android.ugc.aweme.legoImp.task.kmp.KmpBootFinishTask;
import com.ss.android.ugc.aweme.legoImp.task.mainProcessTask.ReceiverRegisterHookTask;
import com.ss.android.ugc.aweme.legoImp.task.mainprocess.CleanExpiredPluginTask;
import com.ss.android.ugc.aweme.legoImp.task.memory.MemoryThinTask;
import com.ss.android.ugc.aweme.legoImp.task.memory.hprof.LaunchDumpTask;
import com.ss.android.ugc.aweme.legoImp.task.memory.hprof.LaunchPthreadDumpInitTask;
import com.ss.android.ugc.aweme.legoImp.task.memory.intent.IntentCacheTask;
import com.ss.android.ugc.aweme.legoImp.task.memory.watcher.GcWatcherTask;
import com.ss.android.ugc.aweme.legoImp.task.oom.CrashReportTask;
import com.ss.android.ugc.aweme.legoImp.task.performanceopt.AdjustOomThreholdTask;
import com.ss.android.ugc.aweme.legoImp.task.publishtest.PublishTestSupportTask;
import com.ss.android.ugc.aweme.legoImp.task.scalpel.ScalpelBFFTask;
import com.ss.android.ugc.aweme.legoImp.task.splash.StopUdpCreateFlagFileTask;
import com.ss.android.ugc.aweme.legoImp.task.sweep.SweepTask;
import com.ss.android.ugc.aweme.legoImp.task.ttwebview.TTWebWarmUpTask;
import com.ss.android.ugc.aweme.legoImp.task.wrapper.InitServiceTask;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.location.BootStatusMonitor;
import com.ss.android.ugc.aweme.location.locate.ColdBootLocateManager;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pangolin.api.IPangolinAdHostService;
import com.ss.android.ugc.aweme.pangolin.api.PangolinAdHostServiceDowngrade;
import com.ss.android.ugc.aweme.pendant.UGPendantServiceInitTask;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.qss.DeviceInfoInitTask;
import com.ss.android.ugc.aweme.requesttask.background.DownloadVideoCachePluginTask;
import com.ss.android.ugc.aweme.requesttask.idle.GeckoCustomizeRequest;
import com.ss.android.ugc.aweme.requesttask.idle.GeckoGlobalInitTask;
import com.ss.android.ugc.aweme.requesttask.idle.GeckoSettingsTask;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.FlashMobFeedExperiment;
import com.ss.android.ugc.aweme.settings.PreloadInitTimeSettings;
import com.ss.android.ugc.aweme.tasks.SharePolicyManagerTask;
import com.ss.android.ugc.aweme.video.peak.PeriodSegmentTask;
import com.ss.android.ugc.aweme.xiaoyi.HuaweiAgConnectInitTask;
import com.ss.android.ugc.aweme.xiaoyi.experiment.DonationSDKInitOpt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class AwemeBootFinishTaskProvider implements InterfaceC1239690iFw {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(460));

    public final BootFinishArrangeProvider LIZIZ() {
        return (BootFinishArrangeProvider) this.LIZ.getValue();
    }

    @Override // X.InterfaceC1239690iFw
    public final List<LegoComponent> attachBaseContextAfterTasks() {
        BootFinishArrangeProvider bootFinishArrangeProviderLIZIZ = LIZIZ();
        Intrinsics.checkNotNullExpressionValue(bootFinishArrangeProviderLIZIZ, "<get-interceptor>(...)");
        return new MutableTaskList(bootFinishArrangeProviderLIZIZ);
    }

    @Override // X.InterfaceC1239690iFw
    public final List<LegoComponent> onCreateEndTasks() {
        BootFinishArrangeProvider bootFinishArrangeProviderLIZIZ = LIZIZ();
        Intrinsics.checkNotNullExpressionValue(bootFinishArrangeProviderLIZIZ, "<get-interceptor>(...)");
        return new MutableTaskList(bootFinishArrangeProviderLIZIZ);
    }

    @Override // X.InterfaceC1239690iFw
    public final List<LegoComponent> attachBaseContextTasks() {
        BootFinishArrangeProvider bootFinishArrangeProviderLIZIZ = LIZIZ();
        Intrinsics.checkNotNullExpressionValue(bootFinishArrangeProviderLIZIZ, "<get-interceptor>(...)");
        MutableTaskList mutableTaskList = new MutableTaskList(bootFinishArrangeProviderLIZIZ);
        mutableTaskList.add(new GeckoSettingsTask());
        mutableTaskList.add(new AppLogReportInterceptorTask());
        mutableTaskList.add(new FrescoMonitorLazyInitTask());
        mutableTaskList.add(new CollectCIInfoJobTask());
        mutableTaskList.add(new FetchBeautyMeAccountStatusTask());
        if (ToolUtils.isMainProcess(ApplicationHolder.getApplication())) {
            LegoTask mallLynxCardPreloadTask = CommerceService.createICommerceServicebyMonsterPlugin(false).getMallLynxCardPreloadTask();
            if (mallLynxCardPreloadTask != null) {
                mutableTaskList.add(mallLynxCardPreloadTask);
            }
            LegoTask pushCouponWhenExistsTask = CommerceService.createICommerceServicebyMonsterPlugin(false).getPushCouponWhenExistsTask();
            if (pushCouponWhenExistsTask != null) {
                mutableTaskList.add(pushCouponWhenExistsTask);
            }
        }
        mutableTaskList.add(new LaunchDumpTask());
        mutableTaskList.add(new LaunchPthreadDumpInitTask());
        mutableTaskList.add(new PeriodSegmentTask());
        mutableTaskList.add(new AdjustAppThreadPoolTask());
        mutableTaskList.add(new InitDownloadCacheTask());
        mutableTaskList.add(new UpdateDidConfigTask());
        mutableTaskList.add(new CertSdkInitTask());
        mutableTaskList.add(new ScalpelBFFTask());
        mutableTaskList.add(new PreloadSoTask());
        mutableTaskList.add(new AutoBootPreloadSoTask());
        mutableTaskList.add(new NoticeCacheSyncTask());
        mutableTaskList.add(new UnConsumedFeedOptTask());
        mutableTaskList.add(new ABRetrieveTask());
        mutableTaskList.add(new InitECWidgetTask());
        mutableTaskList.add(new CleanExpiredPluginTask());
        mutableTaskList.add(new BootFinishDisableProfileTask());
        mutableTaskList.add(new FindPlayerSoPathTask());
        return mutableTaskList;
    }

    @Override // X.InterfaceC1239690iFw
    public final List<LegoComponent> onCreateBeforeTasks() {
        LiveGiftAssetInitTask liveGiftAssetInitTaskLLLLLILLIL;
        BootFinishArrangeProvider bootFinishArrangeProviderLIZIZ = LIZIZ();
        Intrinsics.checkNotNullExpressionValue(bootFinishArrangeProviderLIZIZ, "<get-interceptor>(...)");
        MutableTaskList mutableTaskList = new MutableTaskList(bootFinishArrangeProviderLIZIZ);
        if (((Number) ToolPreLoadBeauty.LIZ.getValue()).intValue() == 3 && ToolUtils.isMainProcess(ApplicationHolder.getApplication())) {
            IExternalService.Companion.onPostLoaded(new ALambdaS896S0100000_12(mutableTaskList, 134));
        }
        if (ABManager.getInstance().getBooleanValue(true, "sticker_boot_init", 31744, true) && FlashMobFeedExperiment.enable()) {
            mutableTaskList.add(new StickerKevaInitTask());
        }
        LegoComponent arscTask = OldPluginService.createIPluginServicebyMonsterPlugin(false).getArscTask();
        if (arscTask != null) {
            mutableTaskList.add(arscTask);
        }
        mutableTaskList.add(new CovodeMethodRecordInit(AppContextManager.INSTANCE.getApplicationContext()));
        mutableTaskList.add(new PrefetchJobTask());
        mutableTaskList.add(new ExceptionOptTask());
        mutableTaskList.add(new LaunchSoLoadMonitorUploadTask());
        mutableTaskList.add(new AVPushInitTask());
        if (ToolUtils.isMainProcess(ApplicationHolder.getApplication())) {
            mutableTaskList.add(new ColdBootLocateManager.LaunchLocateTask(true));
        }
        Iterator<T> it = ComplianceServiceProvider.parentalService().createAppLaunchLegoTask().iterator();
        while (it.hasNext()) {
            mutableTaskList.add(it.next());
        }
        mutableTaskList.add(new GeckoCustomizeRequest());
        mutableTaskList.add(new ListenSceneUpdateTask());
        mutableTaskList.add(new GeckoGlobalInitTask());
        mutableTaskList.add(new JsBridge2InitTask(WorkType.BOOT_FINISH));
        mutableTaskList.add(new BDXBridgeInitTask());
        mutableTaskList.add(new BDXBridgePreloadTask());
        mutableTaskList.add(new BroadcastReceiverOptTask());
        mutableTaskList.add(new FdSanFatalSwitchTask());
        mutableTaskList.add(new CovodeCollectTask());
        mutableTaskList.add(new HackActivityThreadH());
        mutableTaskList.add(new ReceiverRegisterHookTask());
        mutableTaskList.add(new ThreadBootFinishOptTask());
        mutableTaskList.add(new ExitReasonTask());
        mutableTaskList.add(new PreloadControlTask());
        mutableTaskList.add(new InitLowMemOptTask());
        mutableTaskList.targetAdd(AppTask.TRAFFIC_DETERIORATION_TASK, AFLambdaS325S0000000_27.get$arr$(461));
        mutableTaskList.targetAdd(AppTask.SPLASH_DOWNLOAD_OR_REQUEST_NON_UI_TASK, AFLambdaS325S0000000_27.get$arr$(462));
        mutableTaskList.add(new UGPendantServiceInitTask());
        mutableTaskList.add(new CampaignTaskInitTask());
        mutableTaskList.add(new PreLoadClassTask());
        mutableTaskList.add(new BackgroundStartStatistics());
        mutableTaskList.add(new PGODumpTask());
        mutableTaskList.add(new PreLoadSplashAwemeTask());
        mutableTaskList.add(new ReceiverLeakFixTask());
        mutableTaskList.add(new FeedRestoreTask());
        mutableTaskList.add(new HomeOperationPreloadTask());
        mutableTaskList.add(new InteractiveSdkBootFinishTask());
        mutableTaskList.add(new FrontFetchFeedCacheTask());
        mutableTaskList.add(new HomePageLayoutPreloadTask());
        mutableTaskList.add(new LuckySdkBootFinishTask());
        mutableTaskList.add(new ApplogLaunchCacheTask());
        mutableTaskList.add(new IntentCacheTask());
        LegoTask mallColdStartTask = C1027220cjF.LIZIZ().getMallColdStartTask();
        if (mallColdStartTask != null) {
            mutableTaskList.add(mallColdStartTask);
        }
        mutableTaskList.add(new ProfileSideBarRegistryDelayTask());
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && (liveGiftAssetInitTaskLLLLLILLIL = iLiveOuterServiceLLLLLLIL.LLLLLILLIL()) != null) {
            mutableTaskList.add(liveGiftAssetInitTaskLLLLLILLIL);
        }
        return mutableTaskList;
    }

    @Override // X.InterfaceC1239690iFw
    public final List<LegoComponent> onCreateAfterTasks() {
        IC2LaunchInitService iC2LaunchInitServiceLIZLLL;
        IC2LaunchInitService iC2LaunchInitServiceLIZLLL2;
        C2LaunchAppBackgroundPreloadTask c2LaunchAppBackgroundPreloadTaskLIZIZ;
        C2LaunchIdlePreloadTask c2LaunchIdlePreloadTaskLIZJ;
        BootFinishArrangeProvider bootFinishArrangeProviderLIZIZ = LIZIZ();
        Intrinsics.checkNotNullExpressionValue(bootFinishArrangeProviderLIZIZ, "<get-interceptor>(...)");
        MutableTaskList mutableTaskList = new MutableTaskList(bootFinishArrangeProviderLIZIZ);
        mutableTaskList.add(new DeviceInfoInitTask());
        mutableTaskList.add(new CloseFrescoDelayWriteDiskTask());
        mutableTaskList.add(new StopUdpCreateFlagFileTask());
        mutableTaskList.add(new InitMusicServiceTask());
        mutableTaskList.add(new SnapBoostTask());
        mutableTaskList.add(new EcomSearchBoostTask());
        mutableTaskList.add(new CJPayInitTask());
        mutableTaskList.add(new JatoInitTask());
        mutableTaskList.add(new PublishTestSupportTask());
        mutableTaskList.add(new WebViewAsyncInitTask());
        mutableTaskList.targetAdd(AppTask.TT_WEB_WARM_UP_TASK, (AwemeBootFinishTaskProvider$onCreateAfterTasks$1$1) new Function0<LegoComponent>() { // from class: com.ss.android.ugc.aweme.application.base.AwemeBootFinishTaskProvider$onCreateAfterTasks$1$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ LegoComponent invoke() {
                return new TTWebWarmUpTask();
            }
        });
        mutableTaskList.add(new FeedbackToolInitTask());
        if (HybridMonitorInitOptExperiment.LIZ() != 3 && HybridMonitorInitOptExperiment.LIZ() == 1) {
            mutableTaskList.add(new HybridMultiMonitorInit(WorkType.BOOT_FINISH));
        }
        mutableTaskList.targetAdd(AppTask.CAST_UI_INIT_TASK, AFLambdaS321S0000000_23.get$arr$(148));
        mutableTaskList.add(new PermissionMobTask());
        if (!StringsKt__StringsKt.contains$default((CharSequence) AppContextManager.INSTANCE.getChannel(), (CharSequence) "gray", false, 2, (Object) null)) {
            mutableTaskList.add(new EventBusMonitorTask(WorkType.BOOT_FINISH));
        }
        mutableTaskList.add(new AppLogOptABStoreTask());
        mutableTaskList.add(new LaunchABMonitorTask());
        if (!((Boolean) DonationSDKInitOpt.LIZ.getValue()).booleanValue()) {
            mutableTaskList.add(new HuaweiAgConnectInitTask());
        }
        if (((Boolean) AutoBootTaskOptAB.LIZ.getValue()).booleanValue()) {
            mutableTaskList.add(new AutoBootOptTask());
        }
        mutableTaskList.add(new ProcessBindCoreBootFinishTask());
        mutableTaskList.add(SharePolicyManagerTask.a);
        mutableTaskList.add(new SocialPromotionInitTask());
        if (FrescoInitOpt.LIZ()) {
            mutableTaskList.add(new FrescoStorePictureCacheDirTask());
        }
        if (KevaDisablePreloadAB.LIZ()) {
            mutableTaskList.add(new LoadKevaRepoTask());
        }
        if (!((Boolean) BlockReliefTaskOptAB.LIZ.getValue()).booleanValue()) {
            mutableTaskList.add(new BlockCheckTask());
        }
        LegoTask legoTaskCanBeSearchedByPhoneNumberTask = AnonymousClass1164.LIZIZ.LJIIJJI().LJIIIIZZ().canBeSearchedByPhoneNumberTask();
        if (legoTaskCanBeSearchedByPhoneNumberTask != null) {
            mutableTaskList.add(legoTaskCanBeSearchedByPhoneNumberTask);
        }
        mutableTaskList.add(WidgetServiceImpl.LJIILJJIL().LJIIIIZZ());
        mutableTaskList.add(WidgetServiceImpl.LJIILJJIL().LJIIJJI());
        mutableTaskList.add(new UpdateBTMSettingsTask());
        mutableTaskList.add(new BaselineSwitchTask());
        mutableTaskList.add(new SweepTask());
        mutableTaskList.add(new CJHandoverTask());
        mutableTaskList.add(new RecoveryDex2oatTask());
        Runnable runnable = new Runnable() { // from class: X.0IHD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (C0IHC.LIZ != null) {
                    CrashlyticsWrapper.logCustom("class_not_found_message_handler", null);
                    CrashlyticsWrapper.logException(C0IHC.LIZ);
                    ExceptionMonitor.ensureNotReachHere(C0IHC.LIZ, "class_not_found_message_handler");
                    C0IHC.LIZ = null;
                }
            }
        };
        WorkType workType = WorkType.APP_BACKGROUND;
        mutableTaskList.add(new InitServiceTask(runnable, 233832311, workType));
        if (((Boolean) BootFinishOptReplaceAB.LIZJ.getValue()).booleanValue()) {
            mutableTaskList.add(new CheckNoticeTask(workType));
        }
        if (((Boolean) BootFinishOptReplaceAB.LJI.getValue()).booleanValue()) {
            mutableTaskList.add(new ReportXTask(workType));
        }
        mutableTaskList.add(new ClearDiskBundleTask());
        mutableTaskList.add(new SnapBoostWithProfileEditorTask());
        mutableTaskList.add(BootStatusMonitor.LIZ);
        mutableTaskList.add(new AwemeOOMCountTask());
        mutableTaskList.add(new MemoryThinTask());
        mutableTaskList.add(new SettingsFusingFakeExceptionUploadTask());
        mutableTaskList.add(new RegisterASMMonitorTask());
        mutableTaskList.add(new InitPreloadTask());
        mutableTaskList.add(new NetworkRestrictionTask());
        mutableTaskList.add(new PauseDrawTask());
        mutableTaskList.add(new HangoutInitTask());
        mutableTaskList.add(IPadCommonServiceDelegate.INSTANCE.LJJIIZI());
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IC2LaunchInitService.class, false);
        if (serviceFromMap != null) {
            iC2LaunchInitServiceLIZLLL = (IC2LaunchInitService) serviceFromMap;
        } else {
            iC2LaunchInitServiceLIZLLL = C2LaunchInitServiceImpl.LIZLLL();
        }
        if (iC2LaunchInitServiceLIZLLL != null && (c2LaunchIdlePreloadTaskLIZJ = iC2LaunchInitServiceLIZLLL.LIZJ()) != null) {
            mutableTaskList.add(c2LaunchIdlePreloadTaskLIZJ);
        }
        Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(IC2LaunchInitService.class, false);
        if (serviceFromMap2 != null) {
            iC2LaunchInitServiceLIZLLL2 = (IC2LaunchInitService) serviceFromMap2;
        } else {
            iC2LaunchInitServiceLIZLLL2 = C2LaunchInitServiceImpl.LIZLLL();
        }
        if (iC2LaunchInitServiceLIZLLL2 != null && (c2LaunchAppBackgroundPreloadTaskLIZIZ = iC2LaunchInitServiceLIZLLL2.LIZIZ()) != null) {
            mutableTaskList.add(c2LaunchAppBackgroundPreloadTaskLIZIZ);
        }
        mutableTaskList.add(new SmartRoutePreloadTask());
        LegoTask legoTaskProvideDeeplinkActivityReplaceTask = DeepLinkServiceImpl.LIZ().provideDeeplinkActivityReplaceTask();
        if (legoTaskProvideDeeplinkActivityReplaceTask != null) {
            mutableTaskList.add(legoTaskProvideDeeplinkActivityReplaceTask);
        }
        mutableTaskList.add(new InitDeviceKit());
        mutableTaskList.add(new SearchABPreloadTask());
        return mutableTaskList;
    }

    @Override // X.InterfaceC1239690iFw
    public final List<LegoComponent> onCreateTasks() {
        IPangolinAdHostService iPangolinAdHostServiceLIZIZ;
        LegoTask legouDownloadTask;
        ClearDownloadCacheInitTask clearDownloadCacheInitTaskLJFF;
        LegoTask mixedMallConfigPreloadTask;
        BootFinishArrangeProvider bootFinishArrangeProviderLIZIZ = LIZIZ();
        Intrinsics.checkNotNullExpressionValue(bootFinishArrangeProviderLIZIZ, "<get-interceptor>(...)");
        MutableTaskList mutableTaskList = new MutableTaskList(bootFinishArrangeProviderLIZIZ);
        int i = 0;
        if (((Number) ToolPreLoadBeauty.LIZ.getValue()).intValue() == 2) {
            IExternalService.Companion.onPostLoaded(new ALambdaS896S0100000_12(mutableTaskList, 135));
        }
        mutableTaskList.add(new TimonPostTask());
        mutableTaskList.add(new BDASdkRuntimeInitTask());
        if (((Boolean) DonationSDKInitOpt.LIZ.getValue()).booleanValue()) {
            mutableTaskList.add(new HuaweiAgConnectInitTask());
        }
        if (((Boolean) PreloadInitTimeSettings.LIZ.getValue()).booleanValue()) {
            mutableTaskList.add(new BulletPreloadTask());
        }
        mutableTaskList.add(new LiveLaunchInitTask(true));
        mutableTaskList.add(new AOTOptimizeService());
        mutableTaskList.add(new MiniAppInitTask());
        mutableTaskList.add(new AwemeCloudInitTask());
        mutableTaskList.add(new MiuiAntiBurnOptTask());
        if (!((Boolean) BootFinishOptReplaceAB.LIZJ.getValue()).booleanValue()) {
            mutableTaskList.add(new CheckNoticeTask(WorkType.BOOT_FINISH));
        }
        if (!WsConnectCostOpAb.INSTANCE.enableAddTaskAdvance()) {
            mutableTaskList.add(WsMessageServiceImpl.createWsMessageServicebyMonsterPlugin(false).getWebSocketTask());
        }
        mutableTaskList.add(new WXPayInitTask());
        mutableTaskList.add(new SetAppTrackTask());
        if (LiveAdvancedInitOpt.LIZ()) {
            mutableTaskList.add(LiveOuterService.LLLLLLIL().LLLJ());
        }
        if (C1239200iF9.LJIIIZ == null) {
            C1239200iF9.LJIIIZ = LiveOuterService.LLLLLLIL().LJLLJ();
        }
        mutableTaskList.add(C1239200iF9.LJIIIZ);
        mutableTaskList.add(C19512111Fk.LIZIZ.getPreloadProfileClass());
        mutableTaskList.add(new XSpaceInitTask());
        mutableTaskList.add(new DeviceInfoReportTask());
        if (!((Boolean) BootFinishOptReplaceAB.LJI.getValue()).booleanValue()) {
            mutableTaskList.add(new ReportXTask(WorkType.BOOT_FINISH));
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 28) {
            mutableTaskList.add(new PreloadResCleanerTask());
        }
        mutableTaskList.add(new SystemPrintHookTask());
        mutableTaskList.add(new StorageTask());
        mutableTaskList.add(new ByteSyncInitTask());
        if (i2 > 30) {
            mutableTaskList.add(new AdjustOomThreholdTask());
        }
        mutableTaskList.add(new ShoppingInitTask());
        mutableTaskList.add(new LocalLifeInitTask());
        mutableTaskList.targetAdd(AppTask.E_IM_SERVICE_INIT_TASK, AFLambdaS311S0000000_14.get$arr$(505));
        mutableTaskList.targetAdd(AppTask.INIT_WIDGET_TASK, AFLambdaS323S0000000_25.get$arr$(158));
        mutableTaskList.add(new ShoppingWidgetPreLoadTask());
        mutableTaskList.add(new MemoryDegradationTask());
        mutableTaskList.add(new DownloadVideoCachePluginTask());
        mutableTaskList.add(IPadCommonServiceDelegate.INSTANCE.LJIILLIIL());
        mutableTaskList.add(new JatoBootFinishTask());
        mutableTaskList.add(new JemallocTcacheTask());
        mutableTaskList.add(new ScudoTsdTask());
        mutableTaskList.add(new RenderThreadPrepareTreeOptTask());
        mutableTaskList.add(new SifAdInitTask());
        mutableTaskList.targetAdd(AppTask.REWARDED_AD_SDK_INIT_PROXY_TASK_BOOT_FINISH, AFLambdaS325S0000000_27.get$arr$(464));
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPangolinAdHostService.class, false);
        if (serviceFromMap != null) {
            iPangolinAdHostServiceLIZIZ = (IPangolinAdHostService) serviceFromMap;
        } else {
            iPangolinAdHostServiceLIZIZ = PangolinAdHostServiceDowngrade.LIZIZ();
        }
        if (iPangolinAdHostServiceLIZIZ != null) {
            iPangolinAdHostServiceLIZIZ.LIZ();
        }
        Iterator<T> it = C2264311DdC.LIZIZ.LJIILIIL().createAppLaunchBootFinishTask().iterator();
        while (it.hasNext()) {
            mutableTaskList.add(it.next());
        }
        Iterator<T> it2 = RelationService.INSTANCE.createAppLaunchBootFinishTask().iterator();
        while (it2.hasNext()) {
            mutableTaskList.add(it2.next());
        }
        Iterator<T> it3 = RelationService.INSTANCE.createAppLaunchLegoTasks().iterator();
        while (it3.hasNext()) {
            mutableTaskList.add(it3.next());
        }
        try {
            if (IExternalService.Companion.getOrNull() != null) {
                mutableTaskList.add(new WaterMarkDownloadTask());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.app24.ba.awe75", "octas", "java/lang/Throwable", ProfileManager.VERSION);
        }
        mutableTaskList.add(LargeFontModeService.LIZ().getSystemFontScaleTask());
        mutableTaskList.add(new ExposeExperimentVidInfoTask());
        mutableTaskList.add(new AppThemeStatisticsTask());
        mutableTaskList.add(new NativeBitmapTask());
        mutableTaskList.add(ComplianceServiceProvider.businessService().provideSyncPrivacySettingTask());
        mutableTaskList.add(new TeenPluginInitTask());
        LegoTask legoTaskLJZL = ISearchService.Companion.LIZ(ISearchService.LIZ).LJZL();
        if (legoTaskLJZL != null) {
            mutableTaskList.add(legoTaskLJZL);
        }
        mutableTaskList.targetAdd(AppTask.WARLOCK_SDK_INIT_TASK, (AwemeBootFinishTaskProvider$onCreateTasks$1$13) new Function0<LegoComponent>() { // from class: com.ss.android.ugc.aweme.application.base.AwemeBootFinishTaskProvider$onCreateTasks$1$13
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ LegoComponent invoke() {
                return new WarlockSdkInitTask();
            }
        });
        mutableTaskList.targetAdd(AppTask.RX_SCHEDULER_PURGE_OPTIMIZE_TASK, AFLambdaS325S0000000_27.get$arr$(463));
        if (!AwemeLiveDegradeAB.LIZ("live_task_degrade")) {
            mutableTaskList.add(LiveOuterService.LLLLLLIL().LLLIIL());
        }
        if (Build.VERSION.SDK_INT > 29) {
            mutableTaskList.add(new HookActivityTaskManagerTask());
        }
        mutableTaskList.add(new GcWatcherTask());
        mutableTaskList.add(new LoadWatcherTask());
        mutableTaskList.add(new PhoneLayoutInflaterLeakProtectTask());
        if (C1239200iF9.LIZLLL == null) {
            C1239200iF9.LIZLLL = new FetchPreciseTask();
        }
        mutableTaskList.add(C1239200iF9.LIZLLL);
        if (ToolUtils.isMainProcess(ApplicationHolder.getApplication()) && (mixedMallConfigPreloadTask = CommerceService.createICommerceServicebyMonsterPlugin(false).getMixedMallConfigPreloadTask()) != null) {
            mutableTaskList.add(mixedMallConfigPreloadTask);
        }
        mutableTaskList.add(new AlogNativeCacheTask());
        mutableTaskList.add(new DanmakuPreloadTask());
        mutableTaskList.add(new KevaMemoryReleaseTask());
        mutableTaskList.add(new SystemNotifyFeedRestoreTask());
        if (ToolUtils.isMainProcess(ApplicationHolder.getApplication())) {
            mutableTaskList.add(new ColdBootLocateManager.LaunchLocateTask(false));
        }
        mutableTaskList.add(new ReplayTask());
        mutableTaskList.add(new CrashReportTask());
        mutableTaskList.add(SecurityTask.a);
        mutableTaskList.add(new AntispamApiUploadTask());
        mutableTaskList.add(LauncherTaskService.LJIIIIZZ().LJ());
        if (((Boolean) C3152013z.LIZ.getValue()).booleanValue()) {
            mutableTaskList.add(new ActivityRecordTask(i));
        }
        if (((Number) FollowLongLinkOpt.LIZ.getValue()).intValue() == 2) {
            mutableTaskList.add(C2397141Ilx.LIZIZ.LJIILIIL());
        }
        mutableTaskList.add(new BDXWebViewPreloadTask());
        mutableTaskList.add(new OpenPlatformControlInitTask());
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IDspHelper iDspHelper = (IDspHelper) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IDspHelper.class));
        if (iDspHelper != null && (clearDownloadCacheInitTaskLJFF = iDspHelper.LJFF()) != null) {
            mutableTaskList.add(clearDownloadCacheInitTaskLJFF);
        }
        mutableTaskList.add(new LiveDynamicPreloadResourceTask());
        ServiceManager serviceManager2 = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager2, "get(...)");
        ICommerceService iCommerceService = (ICommerceService) ServiceManagerExt.getOrNull(serviceManager2, Reflection.getOrCreateKotlinClass(ICommerceService.class));
        if (iCommerceService != null && (legouDownloadTask = iCommerceService.getLegouDownloadTask()) != null) {
            mutableTaskList.add(legouDownloadTask);
        }
        mutableTaskList.add(PhotosService.LIZIZ.LJJLIIIIJ());
        mutableTaskList.add(new PythiaPolicyTask());
        mutableTaskList.add(new KmpBootFinishTask());
        IFormatOuterService iFormatOuterServiceLJIIIIZZ = FormatOuterService.LJIIIIZZ();
        if (iFormatOuterServiceLJIIIIZZ != null && iFormatOuterServiceLJIIIIZZ.LJII()) {
            mutableTaskList.add(new FormatLiveResLoadTask());
        }
        return mutableTaskList;
    }
}
