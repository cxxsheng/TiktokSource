package com.ss.android.ugc.aweme.application.base;

import X.C01DQ;
import X.C01EN;
import X.C038D;
import X.C1239200iF9;
import X.C2319031FjG;
import X.C334601Bl;
import X.C372601Qb;
import X.C372801Qd;
import X.C385001Uv;
import X.InterfaceC1239690iFw;
import X.RunnableC1232490i4K;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import androidx.appcompat.app.AppCompatDelegate;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.common.SplashAdAsyncTask;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.legoimpl.BackgroundCpuMonitorTask;
import com.ss.android.legoimpl.BusinessToolsTask;
import com.ss.android.legoimpl.FlowerInitTask;
import com.ss.android.legoimpl.InitDebugBox;
import com.ss.android.legoimpl.InitDownloadMonitorTask;
import com.ss.android.legoimpl.LuckyDogMainTask;
import com.ss.android.legoimpl.NewUserTask;
import com.ss.android.legoimpl.OptPreloadServiceTask;
import com.ss.android.legoimpl.PermissionTask;
import com.ss.android.legoimpl.ProcessMonitorTask;
import com.ss.android.legoimpl.StoragePolicyTask;
import com.ss.android.ugc.aweme.account.experiment.XTTTokenPreInitExperiment;
import com.ss.android.ugc.aweme.analysis.ALogTask;
import com.ss.android.ugc.aweme.app.application.task.TokenSdkPreInitTask;
import com.ss.android.ugc.aweme.application.AppArrangeProvider;
import com.ss.android.ugc.aweme.application.AppTask;
import com.ss.android.ugc.aweme.application.MutableTaskList;
import com.ss.android.ugc.aweme.common.net.NetworkReceiver;
import com.ss.android.ugc.aweme.discover.extensions.LegoTaskProvider;
import com.ss.android.ugc.aweme.experiment.AnrBacktroundTaskOpt;
import com.ss.android.ugc.aweme.experiment.AnrMainThreadOpt;
import com.ss.android.ugc.aweme.experiment.AnrNoOdexOpt;
import com.ss.android.ugc.aweme.experiment.AppLogInitOptAB;
import com.ss.android.ugc.aweme.experiment.BlockReliefTaskOptAB;
import com.ss.android.ugc.aweme.experiment.EnableFrescoLazyExperiment;
import com.ss.android.ugc.aweme.experiment.FeedPreloadRequestBusinessOptAB;
import com.ss.android.ugc.aweme.experiment.FeedPreloadRequestLinkOptAB;
import com.ss.android.ugc.aweme.experiment.HomeTabTaskOptAB;
import com.ss.android.ugc.aweme.experiment.HybridMonitorInitOptExperiment;
import com.ss.android.ugc.aweme.experiment.IMColdLaunchExperiment;
import com.ss.android.ugc.aweme.experiment.InitPushEnsureOptExperiment;
import com.ss.android.ugc.aweme.experiment.LaunchConfigTaskOptExperiment;
import com.ss.android.ugc.aweme.experiment.LaunchConfigTaskOptExperiment3030;
import com.ss.android.ugc.aweme.experiment.MainLegoTaskOptSplitReversalExp;
import com.ss.android.ugc.aweme.experiment.PreloadConfigLoaderAdjustExperiment;
import com.ss.android.ugc.aweme.experiment.PushInitTaskOptAB;
import com.ss.android.ugc.aweme.feed.cache.RegisterFeedCacheInterceptorTask;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.WsMessageServiceImpl;
import com.ss.android.ugc.aweme.frontier.ws.settins.WsConnectCostOpAb;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachServiceImpl;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB;
import com.ss.android.ugc.aweme.init.runnable.ExternalServiceInitRunnable;
import com.ss.android.ugc.aweme.init.runnable.MusicIncrementColdStartTimesRunnable;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.lancet.PlayFlowLancet;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.task.ABCacheOptInitTask;
import com.ss.android.ugc.aweme.legoImp.task.AbObjectStopTask;
import com.ss.android.ugc.aweme.legoImp.task.AddTagTask;
import com.ss.android.ugc.aweme.legoImp.task.AnrOptTask;
import com.ss.android.ugc.aweme.legoImp.task.ApkFileURLHandlerOptTask;
import com.ss.android.ugc.aweme.legoImp.task.ApplogUserTask;
import com.ss.android.ugc.aweme.legoImp.task.ArtMProtectOptTask;
import com.ss.android.ugc.aweme.legoImp.task.ArtMutexOptTask;
import com.ss.android.ugc.aweme.legoImp.task.ArtQuickToInterpreterBridgeOptTask;
import com.ss.android.ugc.aweme.legoImp.task.AsyncStackTask;
import com.ss.android.ugc.aweme.legoImp.task.BPEAPreloadTask;
import com.ss.android.ugc.aweme.legoImp.task.BPEATask;
import com.ss.android.ugc.aweme.legoImp.task.CJUIInitTask;
import com.ss.android.ugc.aweme.legoImp.task.CleanCacheTask;
import com.ss.android.ugc.aweme.legoImp.task.CoffeeTask;
import com.ss.android.ugc.aweme.legoImp.task.ColdBootABRepoOptTask;
import com.ss.android.ugc.aweme.legoImp.task.ColdBootLocateManagerTask;
import com.ss.android.ugc.aweme.legoImp.task.CoroutineOptTask;
import com.ss.android.ugc.aweme.legoImp.task.DecorViewDebugTask;
import com.ss.android.ugc.aweme.legoImp.task.DexSqliteAtraceOptTask;
import com.ss.android.ugc.aweme.legoImp.task.DialogBootFinishTask;
import com.ss.android.ugc.aweme.legoImp.task.DisableDex2oatTask;
import com.ss.android.ugc.aweme.legoImp.task.DiskTracingTask;
import com.ss.android.ugc.aweme.legoImp.task.DynamicPerformanceManagerTask;
import com.ss.android.ugc.aweme.legoImp.task.EventBusMonitorTask;
import com.ss.android.ugc.aweme.legoImp.task.ExperienceKitInitTask;
import com.ss.android.ugc.aweme.legoImp.task.FeedCacheOptTask;
import com.ss.android.ugc.aweme.legoImp.task.FetchCombineSettingsTask;
import com.ss.android.ugc.aweme.legoImp.task.FixOppoMTKArcDispatcherTask;
import com.ss.android.ugc.aweme.legoImp.task.GCOptTask;
import com.ss.android.ugc.aweme.legoImp.task.GCThreadPrioOptWhenBlockGCTask;
import com.ss.android.ugc.aweme.legoImp.task.GcThreadTask;
import com.ss.android.ugc.aweme.legoImp.task.GcVisitReferenceOpt;
import com.ss.android.ugc.aweme.legoImp.task.GetUidOptTask;
import com.ss.android.ugc.aweme.legoImp.task.HeilosInvokeOptTask;
import com.ss.android.ugc.aweme.legoImp.task.HighRefreshRateOptTask;
import com.ss.android.ugc.aweme.legoImp.task.HomeShotIconTask;
import com.ss.android.ugc.aweme.legoImp.task.HomeTabTask;
import com.ss.android.ugc.aweme.legoImp.task.HookActivityManagerTask;
import com.ss.android.ugc.aweme.legoImp.task.HprofCatcherForCrashTask;
import com.ss.android.ugc.aweme.legoImp.task.HuaweiDropFrameOptTask;
import com.ss.android.ugc.aweme.legoImp.task.IndexServiceRouterTask;
import com.ss.android.ugc.aweme.legoImp.task.InitAVModule;
import com.ss.android.ugc.aweme.legoImp.task.InitCovodeTask;
import com.ss.android.ugc.aweme.legoImp.task.InitFramework;
import com.ss.android.ugc.aweme.legoImp.task.InitLoadingTask;
import com.ss.android.ugc.aweme.legoImp.task.InitLottieOptTask;
import com.ss.android.ugc.aweme.legoImp.task.InitPushCallbackTask;
import com.ss.android.ugc.aweme.legoImp.task.InitPushOnApplicationTask$Companion$getDelegateTask$1;
import com.ss.android.ugc.aweme.legoImp.task.InitReparoTask;
import com.ss.android.ugc.aweme.legoImp.task.InitRulerHardCodeTask;
import com.ss.android.ugc.aweme.legoImp.task.InitRulerTask;
import com.ss.android.ugc.aweme.legoImp.task.InitTaskManager;
import com.ss.android.ugc.aweme.legoImp.task.IntertrustInitTask;
import com.ss.android.ugc.aweme.legoImp.task.JatoAssetManagerOptTask;
import com.ss.android.ugc.aweme.legoImp.task.JatoCommonBackgroundTask;
import com.ss.android.ugc.aweme.legoImp.task.JatoOptBackgroundTask;
import com.ss.android.ugc.aweme.legoImp.task.JatoOptSubProcessTask;
import com.ss.android.ugc.aweme.legoImp.task.JatoOptTask;
import com.ss.android.ugc.aweme.legoImp.task.JemallocOptimizerTask;
import com.ss.android.ugc.aweme.legoImp.task.JitBuildGraphOptTask;
import com.ss.android.ugc.aweme.legoImp.task.JitCacheOptTask;
import com.ss.android.ugc.aweme.legoImp.task.JitCodeCacheMProtectOptTask;
import com.ss.android.ugc.aweme.legoImp.task.JitCompileSaveFileOptTask;
import com.ss.android.ugc.aweme.legoImp.task.JniFastNativeTask;
import com.ss.android.ugc.aweme.legoImp.task.JsBridge2InitTask;
import com.ss.android.ugc.aweme.legoImp.task.JsonElementOptTask;
import com.ss.android.ugc.aweme.legoImp.task.LandingPathCutHookIntentTask;
import com.ss.android.ugc.aweme.legoImp.task.LandingPathCutOnCreateTask;
import com.ss.android.ugc.aweme.legoImp.task.LandingPathCutOnNewIntentListenerTask;
import com.ss.android.ugc.aweme.legoImp.task.LinkerCfiOptTask;
import com.ss.android.ugc.aweme.legoImp.task.LinkerMProtectOptTask;
import com.ss.android.ugc.aweme.legoImp.task.LoadApplogEventSamplingTask;
import com.ss.android.ugc.aweme.legoImp.task.LoadApplogFilterTask;
import com.ss.android.ugc.aweme.legoImp.task.LogLargeObjectOptTask;
import com.ss.android.ugc.aweme.legoImp.task.LooperClearCallingIdOptTask;
import com.ss.android.ugc.aweme.legoImp.task.LowMemStartOptimizeTask;
import com.ss.android.ugc.aweme.legoImp.task.LowMemoryOptTask;
import com.ss.android.ugc.aweme.legoImp.task.MainThreadOptTask;
import com.ss.android.ugc.aweme.legoImp.task.MainThreadPoolOptTask;
import com.ss.android.ugc.aweme.legoImp.task.MaydayInitTask;
import com.ss.android.ugc.aweme.legoImp.task.MemOptTask;
import com.ss.android.ugc.aweme.legoImp.task.MemoryLeakFixTask;
import com.ss.android.ugc.aweme.legoImp.task.MigrationTask;
import com.ss.android.ugc.aweme.legoImp.task.MofidyLockMaxSpinsTask;
import com.ss.android.ugc.aweme.legoImp.task.NativeLibraryPreloadTask;
import com.ss.android.ugc.aweme.legoImp.task.NativeMutexSpinOptTask;
import com.ss.android.ugc.aweme.legoImp.task.NoABTask;
import com.ss.android.ugc.aweme.legoImp.task.OptEventBusTask;
import com.ss.android.ugc.aweme.legoImp.task.OsFixTask;
import com.ss.android.ugc.aweme.legoImp.task.PIMutexOptTask;
import com.ss.android.ugc.aweme.legoImp.task.PitayaProxyInitTask;
import com.ss.android.ugc.aweme.legoImp.task.PizzaBootFinishTask;
import com.ss.android.ugc.aweme.legoImp.task.PlayerAndViewOptTask;
import com.ss.android.ugc.aweme.legoImp.task.PlayerSettingCenterPreInitTask;
import com.ss.android.ugc.aweme.legoImp.task.PluginDexOatOptTask;
import com.ss.android.ugc.aweme.legoImp.task.PluginExpiredCleanupTask;
import com.ss.android.ugc.aweme.legoImp.task.PopViewConfigTask;
import com.ss.android.ugc.aweme.legoImp.task.PopViewManagerInitTask;
import com.ss.android.ugc.aweme.legoImp.task.PostStartupMethodOptTask;
import com.ss.android.ugc.aweme.legoImp.task.PreloadCaseFormatTask;
import com.ss.android.ugc.aweme.legoImp.task.PreloadConfigLoaderOnAttachTask;
import com.ss.android.ugc.aweme.legoImp.task.PreloadInstanceForAllProcessTask;
import com.ss.android.ugc.aweme.legoImp.task.PreloadResTask;
import com.ss.android.ugc.aweme.legoImp.task.PreloadTypefaceTask;
import com.ss.android.ugc.aweme.legoImp.task.PreloadWireFieldNoEnumClassTask;
import com.ss.android.ugc.aweme.legoImp.task.PushProcessKillerTask;
import com.ss.android.ugc.aweme.legoImp.task.RegisterConfigurationCallbacksTask;
import com.ss.android.ugc.aweme.legoImp.task.RenderD128OptTask;
import com.ss.android.ugc.aweme.legoImp.task.RenderThreadDrawPathOptTask;
import com.ss.android.ugc.aweme.legoImp.task.RenderThreadPinImagesOptTask;
import com.ss.android.ugc.aweme.legoImp.task.RenderThreadRenderNodeMemoryTask;
import com.ss.android.ugc.aweme.legoImp.task.RenderThreadResourceCacheOptTask;
import com.ss.android.ugc.aweme.legoImp.task.RenderThreadSkipDrawOptTask;
import com.ss.android.ugc.aweme.legoImp.task.ResIdentifierOptTask;
import com.ss.android.ugc.aweme.legoImp.task.RouteMonitorInitTask;
import com.ss.android.ugc.aweme.legoImp.task.RunnableMonitorTask;
import com.ss.android.ugc.aweme.legoImp.task.SceneContextTask;
import com.ss.android.ugc.aweme.legoImp.task.SeemplogOptTask;
import com.ss.android.ugc.aweme.legoImp.task.SettingsReaderInitTask;
import com.ss.android.ugc.aweme.legoImp.task.SignalStackClassDexCacheOptTask;
import com.ss.android.ugc.aweme.legoImp.task.SkyEyeTask;
import com.ss.android.ugc.aweme.legoImp.task.SmartJemallocOptimizer;
import com.ss.android.ugc.aweme.legoImp.task.SonicBootFinishTask;
import com.ss.android.ugc.aweme.legoImp.task.SubProcessKillerTask;
import com.ss.android.ugc.aweme.legoImp.task.SysOptimizerBootFinishTask;
import com.ss.android.ugc.aweme.legoImp.task.SysOptimizerTask;
import com.ss.android.ugc.aweme.legoImp.task.SystemRecordChannelTask;
import com.ss.android.ugc.aweme.legoImp.task.TeaThreadSchedOptTask;
import com.ss.android.ugc.aweme.legoImp.task.ThreadPoolInjectTask;
import com.ss.android.ugc.aweme.legoImp.task.ThreadPrioCtrlTask;
import com.ss.android.ugc.aweme.legoImp.task.TimeManagerTask;
import com.ss.android.ugc.aweme.legoImp.task.TimonTask;
import com.ss.android.ugc.aweme.legoImp.task.UGGeneralInitTask;
import com.ss.android.ugc.aweme.legoImp.task.UGUndertakeFrameLauncherTask;
import com.ss.android.ugc.aweme.legoImp.task.VMShrinkTask;
import com.ss.android.ugc.aweme.legoImp.task.WebViewGpuCacheCompatTask;
import com.ss.android.ugc.aweme.legoImp.task.YoungGcOptTask;
import com.ss.android.ugc.aweme.legoImp.task.ZipCrcOptTask;
import com.ss.android.ugc.aweme.legoImp.task.allProcessTask.ApmInit;
import com.ss.android.ugc.aweme.legoImp.task.allProcessTask.CommandListenerTask;
import com.ss.android.ugc.aweme.legoImp.task.allProcessTask.HybridMultiMonitorInit;
import com.ss.android.ugc.aweme.legoImp.task.allProcessTask.InitAwemeRuntime;
import com.ss.android.ugc.aweme.legoImp.task.allProcessTask.InitDownloadComponentTask;
import com.ss.android.ugc.aweme.legoImp.task.allProcessTask.InitDownloadComponentTaskEarly;
import com.ss.android.ugc.aweme.legoImp.task.allProcessTask.InitGodzilla;
import com.ss.android.ugc.aweme.legoImp.task.allProcessTask.InitQuotaTask;
import com.ss.android.ugc.aweme.legoImp.task.allProcessTask.InitWebViewClientHookCallback;
import com.ss.android.ugc.aweme.legoImp.task.allProcessTask.MiraHookTask;
import com.ss.android.ugc.aweme.legoImp.task.allProcessTask.MiraPluginServiceStartTask;
import com.ss.android.ugc.aweme.legoImp.task.allProcessTask.NetworkUtilsTask;
import com.ss.android.ugc.aweme.legoImp.task.allProcessTask.RejectedExecutionHandler;
import com.ss.android.ugc.aweme.legoImp.task.block.BlockCheckTask;
import com.ss.android.ugc.aweme.legoImp.task.crash.CrashSdkAsyncAttachUserDataTask;
import com.ss.android.ugc.aweme.legoImp.task.crash.CrashSdkAsyncInitTask;
import com.ss.android.ugc.aweme.legoImp.task.im.IMInitTask;
import com.ss.android.ugc.aweme.legoImp.task.jarvis.JarvisCleanerTask;
import com.ss.android.ugc.aweme.legoImp.task.mainProcessTask.AccountAsyncInitTask;
import com.ss.android.ugc.aweme.legoImp.task.mainProcessTask.AccountInitializerTask;
import com.ss.android.ugc.aweme.legoImp.task.mainProcessTask.InitCrashFixTask;
import com.ss.android.ugc.aweme.legoImp.task.mainProcessTask.InitSpiTask;
import com.ss.android.ugc.aweme.legoImp.task.mainProcessTask.InitTascoMonitor;
import com.ss.android.ugc.aweme.legoImp.task.mainProcessTask.InitTeenAntiAddictionCacheTask;
import com.ss.android.ugc.aweme.legoImp.task.mainProcessTask.LockOptTask;
import com.ss.android.ugc.aweme.legoImp.task.mainProcessTask.PlayerKitInitTask;
import com.ss.android.ugc.aweme.legoImp.task.mainProcessTask.QInitTask;
import com.ss.android.ugc.aweme.legoImp.task.mainProcessTask.VerifyCodeInitTask;
import com.ss.android.ugc.aweme.legoImp.task.main_push.InitPushTask;
import com.ss.android.ugc.aweme.legoImp.task.memory.JavaAllocInitTask;
import com.ss.android.ugc.aweme.legoImp.task.memory.gc.GCCallbackReporterTask;
import com.ss.android.ugc.aweme.legoImp.task.memory.hprof.LikoInitTask;
import com.ss.android.ugc.aweme.legoImp.task.memory.lightleak.ViewInfoMonitorTask;
import com.ss.android.ugc.aweme.legoImp.task.memory.memoryx.MemoryxTask;
import com.ss.android.ugc.aweme.legoImp.task.miniAppProcessTask.FixMiniAppCrashTask;
import com.ss.android.ugc.aweme.legoImp.task.performanceopt.HeapLargeObjectExclusionTask;
import com.ss.android.ugc.aweme.legoImp.task.performanceopt.ModifyRenderPipelineTypeTask;
import com.ss.android.ugc.aweme.legoImp.task.performanceopt.OppoFixInflateErrorTask;
import com.ss.android.ugc.aweme.legoImp.task.shop.ECSdkPreInitTask;
import com.ss.android.ugc.aweme.legoImp.task.wrapper.InitServiceGroupTask;
import com.ss.android.ugc.aweme.legoImp.task.wrapper.InitServiceTask;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.main.smartclient.SmartClientPreInitTask;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.net.partner.CommonParamsReplenishHandler;
import com.ss.android.ugc.aweme.nunki.DegradeOverTimeEnforceRunTask;
import com.ss.android.ugc.aweme.power.monitor.PowerMonitorTask;
import com.ss.android.ugc.aweme.push.downgrade.NotifyPushStatusTask;
import com.ss.android.ugc.aweme.qss.QssInitTask;
import com.ss.android.ugc.aweme.requesttask.idle.SecSdkRequest;
import com.ss.android.ugc.aweme.service.PerfServiceImpl;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.aweme.webview.Target28WebviewFixMainProcessTask;
import com.ss.android.ugc.aweme.webview.Target28WebviewFixOtherProcessTask;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.ALambdaS500S0200000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class AwemeAppTaskProvider implements InterfaceC1239690iFw {
    public final long LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(431));

    public final AppArrangeProvider LIZIZ() {
        return (AppArrangeProvider) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1239690iFw
    public final List<LegoComponent> onCreateEndTasks() {
        if (PushInitTaskOptAB.LIZ()) {
            AppArrangeProvider appArrangeProviderLIZIZ = LIZIZ();
            Intrinsics.checkNotNullExpressionValue(appArrangeProviderLIZIZ, "<get-interceptor>(...)");
            MutableTaskList mutableTaskList = new MutableTaskList(appArrangeProviderLIZIZ);
            WorkType type = WorkType.MAIN;
            Intrinsics.checkNotNullParameter(type, "type");
            mutableTaskList.add(new InitPushOnApplicationTask$Companion$getDelegateTask$1(type));
            return mutableTaskList;
        }
        return null;
    }

    @Override // X.InterfaceC1239690iFw
    public final List<LegoComponent> attachBaseContextAfterTasks() {
        AppArrangeProvider appArrangeProviderLIZIZ = LIZIZ();
        Intrinsics.checkNotNullExpressionValue(appArrangeProviderLIZIZ, "<get-interceptor>(...)");
        MutableTaskList mutableTaskList = new MutableTaskList(appArrangeProviderLIZIZ);
        mutableTaskList.add(new PlayerSettingCenterPreInitTask());
        mutableTaskList.add(new InitSpiTask());
        mutableTaskList.add(new InitServiceTask(new RunnableC1232490i4K(), 233832311, null, 4));
        if (((Number) PreloadConfigLoaderAdjustExperiment.LIZ.getValue()).intValue() == 0) {
            mutableTaskList.add(new PreloadConfigLoaderOnAttachTask());
        }
        mutableTaskList.add(new PreloadWireFieldNoEnumClassTask());
        mutableTaskList.add(new BPEAPreloadTask());
        mutableTaskList.add(new GCOptTask());
        mutableTaskList.add(new PermissionTask());
        mutableTaskList.targetCall(AppTask.HOME_TAB_TASK_OPT_BLOCK, (AnonymousClass1) new Function1<List<LegoComponent>, Boolean>() { // from class: com.ss.android.ugc.aweme.application.base.AwemeAppTaskProvider.attachBaseContextAfterTasks.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(List<LegoComponent> list) {
                List<LegoComponent> t2 = list;
                Intrinsics.checkNotNullParameter(t2, "t");
                if (((Boolean) HomeTabTaskOptAB.LIZ.getValue()).booleanValue()) {
                    t2.add(new HomeTabTask());
                }
                return Boolean.TRUE;
            }
        });
        mutableTaskList.targetCall(AppTask.SHARE_PREFERENCE_PRELOAD_BLOCK, AFLambdaS385S0000000_27.get$arr$(35));
        mutableTaskList.add(new InitGodzilla());
        if (!C01DQ.LIZ || ((Boolean) MainLegoTaskOptSplitReversalExp.LIZIZ.getValue()).booleanValue()) {
            mutableTaskList.add(new ThreadPoolInjectTask());
        }
        mutableTaskList.add(new LowMemStartOptimizeTask());
        mutableTaskList.add(new OptPreloadServiceTask());
        if (((Boolean) InitDownloadComponentTaskEarly.LIZ.getValue()).booleanValue()) {
            mutableTaskList.add(new InitDownloadComponentTask());
        }
        mutableTaskList.add(new InitDownloadMonitorTask());
        mutableTaskList.targetAdd(AppTask.SEND_UDP_ADDRESS_REQUEST_TASK, AFLambdaS323S0000000_25.get$arr$(153));
        if (!((Boolean) LaunchConfigTaskOptExperiment.LIZJ.getValue()).booleanValue()) {
            mutableTaskList.add(new MainThreadPoolOptTask());
        }
        mutableTaskList.add(new ApkFileURLHandlerOptTask());
        mutableTaskList.add(new LoadApplogFilterTask());
        mutableTaskList.add(new LoadApplogEventSamplingTask());
        mutableTaskList.targetAdd(AppTask.MIRA_PLUGIN_SERVICE_INIT_TASK, new ALambdaS858S0100000_27(this, 133));
        mutableTaskList.add(new ResIdentifierOptTask());
        if (EnableFrescoLazyExperiment.LIZ() == 3) {
            mutableTaskList.add(C1239200iF9.LIZ());
        }
        mutableTaskList.add(new InitPushCallbackTask());
        if (PushInitTaskOptAB.LIZ()) {
            WorkType type = WorkType.BACKGROUND;
            Intrinsics.checkNotNullParameter(type, "type");
            mutableTaskList.add(new InitPushOnApplicationTask$Companion$getDelegateTask$1(type));
        }
        mutableTaskList.add(new SceneContextTask());
        return mutableTaskList;
    }

    @Override // X.InterfaceC1239690iFw
    public final List<LegoComponent> attachBaseContextTasks() {
        AppArrangeProvider appArrangeProviderLIZIZ = LIZIZ();
        Intrinsics.checkNotNullExpressionValue(appArrangeProviderLIZIZ, "<get-interceptor>(...)");
        MutableTaskList mutableTaskList = new MutableTaskList(appArrangeProviderLIZIZ);
        if (Build.VERSION.SDK_INT >= 26) {
            mutableTaskList.add(new ModifyRenderPipelineTypeTask());
        }
        mutableTaskList.add(new DisableDex2oatTask());
        mutableTaskList.targetAdd(AppTask.SCALPEL_SLOW_LAUNCH_TASK, AFLambdaS325S0000000_27.get$arr$(429));
        mutableTaskList.add(new InitReparoTask());
        mutableTaskList.add(new ColdBootABRepoOptTask());
        mutableTaskList.add(new JatoOptTask());
        mutableTaskList.add(new JatoOptBackgroundTask());
        mutableTaskList.add(new CoffeeTask());
        mutableTaskList.add(new QssInitTask());
        mutableTaskList.add(new HeilosInvokeOptTask());
        mutableTaskList.add(new JsonElementOptTask());
        mutableTaskList.add(new ArtQuickToInterpreterBridgeOptTask());
        mutableTaskList.add(new YoungGcOptTask());
        mutableTaskList.add(new GcVisitReferenceOpt());
        mutableTaskList.add(new DexSqliteAtraceOptTask());
        mutableTaskList.add(new SignalStackClassDexCacheOptTask());
        mutableTaskList.add(new ArtMutexOptTask());
        mutableTaskList.add(new JitBuildGraphOptTask());
        mutableTaskList.add(new PostStartupMethodOptTask());
        mutableTaskList.add(new RenderThreadPinImagesOptTask());
        mutableTaskList.add(new JatoAssetManagerOptTask());
        mutableTaskList.add(new RenderThreadResourceCacheOptTask());
        mutableTaskList.add(new RenderThreadDrawPathOptTask());
        mutableTaskList.add(new JitCompileSaveFileOptTask());
        mutableTaskList.add(new JatoOptSubProcessTask());
        mutableTaskList.add(new HeapLargeObjectExclusionTask());
        mutableTaskList.add(new Target28WebviewFixMainProcessTask());
        mutableTaskList.add(new Target28WebviewFixOtherProcessTask());
        mutableTaskList.add(new InitCrashFixTask());
        mutableTaskList.targetAdd(AppTask.PLAYER_SOURCE_PRELOAD_TASK, AFLambdaS306S0000000_10.get$arr$(157));
        mutableTaskList.targetAdd(AppTask.TT_NET_SO_PRELOAD_TASK, AFLambdaS325S0000000_27.get$arr$(430));
        mutableTaskList.add(new InitServiceTask(new Runnable() { // from class: X.0iiB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SystemClock.elapsedRealtime();
                C1257210iiC.LIZIZ = SystemClock.uptimeMillis();
                if (C1257210iiC.LIZ < 0) {
                    C1257210iiC.LIZ = SystemClock.elapsedRealtime();
                }
                C1257210iiC.LIZJ = System.currentTimeMillis();
            }
        }, 233832311, null, 4));
        if (!C01DQ.LIZ || ((Boolean) MainLegoTaskOptSplitReversalExp.LIZIZ.getValue()).booleanValue()) {
            mutableTaskList.add(new InitTascoMonitor());
        }
        mutableTaskList.add(new InitServiceTask(new Runnable() { // from class: X.0IHB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (Build.BRAND.toLowerCase().contains("oppo") || Build.MODEL.toLowerCase().contains("oppo")) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.awemepushlib.di.ies.MessageHandler");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fix.cla15", "trlocla", "java/lang/Throwable", ProfileManager.VERSION);
                        C0IHC.LIZ = th;
                    }
                }
            }
        }, 233832311, null, 4));
        mutableTaskList.add(new RejectedExecutionHandler());
        if (((Number) PreloadConfigLoaderAdjustExperiment.LIZ.getValue()).intValue() == 1) {
            mutableTaskList.add(new PreloadConfigLoaderOnAttachTask());
        }
        if (!((Boolean) AnrNoOdexOpt.LIZ.getValue()).booleanValue()) {
            mutableTaskList.add(new AddTagTask());
        }
        mutableTaskList.targetCall(AppTask.FRESCO_TASK, AFLambdaS385S0000000_27.get$arr$(36));
        mutableTaskList.add(new PowerMonitorTask());
        return mutableTaskList;
    }

    @Override // X.InterfaceC1239690iFw
    public final List<LegoComponent> onCreateAfterTasks() {
        AppArrangeProvider appArrangeProviderLIZIZ = LIZIZ();
        Intrinsics.checkNotNullExpressionValue(appArrangeProviderLIZIZ, "<get-interceptor>(...)");
        MutableTaskList mutableTaskList = new MutableTaskList(appArrangeProviderLIZIZ);
        mutableTaskList.add(new PitayaProxyInitTask());
        mutableTaskList.add(new SmartClientPreInitTask());
        mutableTaskList.add(new FetchCombineSettingsTask());
        mutableTaskList.add(new InitServiceTask(new Runnable() { // from class: X.0Htc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PerfServiceImpl.LIZ().getPushProcessLaunch().enableIntercept();
            }
        }, 0, null, 6));
        mutableTaskList.add(new CJUIInitTask(null));
        mutableTaskList.add(new MusicIncrementColdStartTimesRunnable());
        mutableTaskList.add(new InitAwemeRuntime());
        mutableTaskList.add(new ApmInit());
        mutableTaskList.add(new JavaAllocInitTask());
        mutableTaskList.add(new InitWebViewClientHookCallback());
        mutableTaskList.add(new GCCallbackReporterTask());
        mutableTaskList.add(new IntertrustInitTask());
        mutableTaskList.add(new ExperienceKitInitTask());
        mutableTaskList.add(new HomeShotIconTask());
        mutableTaskList.add(new InitLottieOptTask());
        Runnable runnable = new Runnable() { // from class: X.0H1N
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r4v0, types: [X.0H1O] */
            @Override // java.lang.Runnable
            public final void run() {
                ?? r4 = new Object() { // from class: X.0H1O
                    public final List<BroadcastReceiver> LIZ = new ArrayList();

                    public final void LIZ(Context context, BroadcastReceiver broadcastReceiver, String[] strArr) {
                        ((ArrayList) this.LIZ).add(broadcastReceiver);
                        IntentFilter intentFilter = new IntentFilter();
                        for (String str : strArr) {
                            intentFilter.addAction(str);
                        }
                        ToolUtils.isHuaweiDevice();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, broadcastReceiver, intentFilter);
                    }
                };
                Application application = ApplicationHolder.getApplication();
                if (application != null) {
                    r4.LIZ(application, new NetworkReceiver(), new String[]{"android.net.conn.CONNECTIVITY_CHANGE"});
                    r4.LIZ(application, new BroadcastReceiver() { // from class: X.0Gzg
                        public AsyncContext _async_context;

                        @Override // android.content.BroadcastReceiver
                        public final void onReceive(Context context, Intent intent) {
                            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                            try {
                                LIZ(context, intent);
                            } finally {
                                CallbackContextCarrier.restore(zReplay);
                            }
                        }

                        public static void LIZ(Context context, Intent intent) {
                            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                            LocationManagerLancet.dealWithLocationEnableChanged(intent);
                            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                PlayerJatoHelper.onReceiverReceive();
                            }
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(intent, "intent");
                            boolean z = true;
                            boolean z2 = false;
                            if (Intrinsics.areEqual(intent.getAction(), "android.intent.action.HEADSET_PLUG")) {
                                int intExtra = intent.getIntExtra("state", 0);
                                if (intExtra != 0) {
                                    if (intExtra == 1) {
                                        EventBusWrapper.post(new Object(z) { // from class: X.01Iz
                                            public final boolean LIZ;

                                            public final Object[] LIZ() {
                                                return new Object[]{Boolean.valueOf(this.LIZ)};
                                            }

                                            public final boolean equals(Object obj) {
                                                if (this == obj) {
                                                    return true;
                                                }
                                                if (obj instanceof C354201Iz) {
                                                    return CheckNpe.checkEqual(((C354201Iz) obj).LIZ(), LIZ());
                                                }
                                                return false;
                                            }

                                            public final int hashCode() {
                                                return Objects.hash(LIZ());
                                            }

                                            public final String toString() {
                                                return CheckNpe.toStringFormat("EarPluginEvent:%s", LIZ());
                                            }

                                            {
                                                this.LIZ = z;
                                            }
                                        });
                                        return;
                                    }
                                    return;
                                }
                                EventBusWrapper.post(new Object(z2) { // from class: X.01Iz
                                    public final boolean LIZ;

                                    public final Object[] LIZ() {
                                        return new Object[]{Boolean.valueOf(this.LIZ)};
                                    }

                                    public final boolean equals(Object obj) {
                                        if (this == obj) {
                                            return true;
                                        }
                                        if (obj instanceof C354201Iz) {
                                            return CheckNpe.checkEqual(((C354201Iz) obj).LIZ(), LIZ());
                                        }
                                        return false;
                                    }

                                    public final int hashCode() {
                                        return Objects.hash(LIZ());
                                    }

                                    public final String toString() {
                                        return CheckNpe.toStringFormat("EarPluginEvent:%s", LIZ());
                                    }

                                    {
                                        this.LIZ = z2;
                                    }
                                });
                                return;
                            }
                            if (!Intrinsics.areEqual(intent.getAction(), "android.intent.action.HEADSET_PLUG")) {
                                return;
                            }
                            int intExtra2 = intent.getIntExtra("android.bluetooth.adapter.extra.CONNECTION_STATE", 0);
                            if (intExtra2 != 0) {
                                if (intExtra2 != 2) {
                                    return;
                                }
                                EventBusWrapper.post(new Object(z) { // from class: X.01Iz
                                    public final boolean LIZ;

                                    public final Object[] LIZ() {
                                        return new Object[]{Boolean.valueOf(this.LIZ)};
                                    }

                                    public final boolean equals(Object obj) {
                                        if (this == obj) {
                                            return true;
                                        }
                                        if (obj instanceof C354201Iz) {
                                            return CheckNpe.checkEqual(((C354201Iz) obj).LIZ(), LIZ());
                                        }
                                        return false;
                                    }

                                    public final int hashCode() {
                                        return Objects.hash(LIZ());
                                    }

                                    public final String toString() {
                                        return CheckNpe.toStringFormat("EarPluginEvent:%s", LIZ());
                                    }

                                    {
                                        this.LIZ = z;
                                    }
                                });
                                return;
                            }
                            EventBusWrapper.post(new Object(z2) { // from class: X.01Iz
                                public final boolean LIZ;

                                public final Object[] LIZ() {
                                    return new Object[]{Boolean.valueOf(this.LIZ)};
                                }

                                public final boolean equals(Object obj) {
                                    if (this == obj) {
                                        return true;
                                    }
                                    if (obj instanceof C354201Iz) {
                                        return CheckNpe.checkEqual(((C354201Iz) obj).LIZ(), LIZ());
                                    }
                                    return false;
                                }

                                public final int hashCode() {
                                    return Objects.hash(LIZ());
                                }

                                public final String toString() {
                                    return CheckNpe.toStringFormat("EarPluginEvent:%s", LIZ());
                                }

                                {
                                    this.LIZ = z2;
                                }
                            });
                        }
                    }, new String[]{"android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED", "android.intent.action.HEADSET_PLUG"});
                }
            }
        };
        WorkType workType = WorkType.BACKGROUND;
        mutableTaskList.add(new InitServiceTask(runnable, 233832311, workType));
        if (MsgReachFrameConfigAB.LIZ()) {
            mutableTaskList.add(MsgReachServiceImpl.LIZ().LJI());
        }
        if (C01DQ.LIZ) {
            mutableTaskList.add(new InitServiceTask(new Runnable() { // from class: X.0Dih
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C350980Dif.LIZ.getClass();
                    C350980Dif.LIZIZ = false;
                }
            }, 233832311, workType));
            mutableTaskList.add(new InitServiceGroupTask(new Runnable[]{new Runnable() { // from class: X.0ihi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AppCompatDelegate.setCompatVectorFromResourcesEnabled(true);
                }
            }, new Runnable() { // from class: X.0H1M
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (AppContextManager.INSTANCE.isPreinstall()) {
                        Application application = ApplicationHolder.getApplication();
                        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: X.0Gyz
                            public AsyncContext _async_context;

                            @Override // android.content.BroadcastReceiver
                            public final void onReceive(Context context, Intent intent) {
                                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                try {
                                    LIZ(intent);
                                } finally {
                                    CallbackContextCarrier.restore(zReplay);
                                }
                            }

                            public static void LIZ(Intent intent) {
                                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                    PlayerJatoHelper.onReceiverReceive();
                                }
                                TransmitHandler transmitHandler = new TransmitHandler();
                                QmiHandler.setName2(transmitHandler, "PreinstallUtils$KillApplicationReceiver_com_ss_android_ugc_aweme_preinstall_PreinstallUtils$KillApplicationReceiver__onReceive$___twin____mExitHandler");
                                transmitHandler.post(new Runnable() { // from class: X.0Gz0
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
                                    }
                                });
                            }
                        };
                        IntentFilter intentFilter = new IntentFilter();
                        intentFilter.addAction("com.ss.android.ugc.aweme.preinstall_api.com.ss.android.newmedia.killApplication");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(application, broadcastReceiver, intentFilter);
                    }
                }
            }}, 233832311, 4));
        } else {
            mutableTaskList.add(new InitServiceGroupTask(new Runnable[]{new Runnable() { // from class: X.0Dih
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C350980Dif.LIZ.getClass();
                    C350980Dif.LIZIZ = false;
                }
            }, new Runnable() { // from class: X.0ihi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AppCompatDelegate.setCompatVectorFromResourcesEnabled(true);
                }
            }, new Runnable() { // from class: X.0H1M
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (AppContextManager.INSTANCE.isPreinstall()) {
                        Application application = ApplicationHolder.getApplication();
                        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: X.0Gyz
                            public AsyncContext _async_context;

                            @Override // android.content.BroadcastReceiver
                            public final void onReceive(Context context, Intent intent) {
                                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                try {
                                    LIZ(intent);
                                } finally {
                                    CallbackContextCarrier.restore(zReplay);
                                }
                            }

                            public static void LIZ(Intent intent) {
                                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                    PlayerJatoHelper.onReceiverReceive();
                                }
                                TransmitHandler transmitHandler = new TransmitHandler();
                                QmiHandler.setName2(transmitHandler, "PreinstallUtils$KillApplicationReceiver_com_ss_android_ugc_aweme_preinstall_PreinstallUtils$KillApplicationReceiver__onReceive$___twin____mExitHandler");
                                transmitHandler.post(new Runnable() { // from class: X.0Gz0
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
                                    }
                                });
                            }
                        };
                        IntentFilter intentFilter = new IntentFilter();
                        intentFilter.addAction("com.ss.android.ugc.aweme.preinstall_api.com.ss.android.newmedia.killApplication");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(application, broadcastReceiver, intentFilter);
                    }
                }
            }}, 233832311, 4));
        }
        mutableTaskList.add(new ProcessMonitorTask());
        mutableTaskList.add(new PlayFlowLancet.PlayFlowTask());
        mutableTaskList.targetAdd(AppTask.LYNX_ENV_INIT_TASK, AFLambdaS325S0000000_27.get$arr$(432));
        mutableTaskList.targetAdd(AppTask.LYNX_SERVICE_INIT_TASK, AFLambdaS325S0000000_27.get$arr$(433));
        mutableTaskList.add(new LikoInitTask());
        mutableTaskList.add(new ViewInfoMonitorTask());
        mutableTaskList.add(new JarvisCleanerTask());
        mutableTaskList.add(new MemoryLeakFixTask());
        mutableTaskList.targetAdd(AppTask.INIT_SPLASH_AD_TASK, AFLambdaS323S0000000_25.get$arr$(154));
        mutableTaskList.targetCall(AppTask.ECMall_TAB_KIT_OPT_TASK, new ALambdaS500S0200000_27(this, mutableTaskList, 10));
        mutableTaskList.targetAdd(AppTask.FEED_PRELOAD_CHECK_TASK, AFLambdaS325S0000000_27.get$arr$(434));
        if (HybridMonitorInitOptExperiment.LIZ() != 3 && HybridMonitorInitOptExperiment.LIZ() != 1) {
            mutableTaskList.add(new HybridMultiMonitorInit(workType));
        }
        LegoTaskProvider.LIZ.getClass();
        List<LegoTaskProvider> list = C038D.LIZIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((LegoTaskProvider) it.next()).LIZ());
        }
        mutableTaskList.addAll(CollectionsKt___CollectionsKt.filterNotNull(arrayList));
        mutableTaskList.add(new SecSdkRequest());
        if (StringsKt__StringsKt.contains$default((CharSequence) AppContextManager.INSTANCE.getChannel(), (CharSequence) "gray", false, 2, (Object) null)) {
            mutableTaskList.add(new EventBusMonitorTask(WorkType.BACKGROUND));
        }
        mutableTaskList.add(new GcThreadTask());
        mutableTaskList.add(new BackgroundCpuMonitorTask());
        mutableTaskList.targetAdd(AppTask.ADD_NITA_VIEW_RUNNABLE, AFLambdaS325S0000000_27.get$arr$(435));
        mutableTaskList.add(new LandingPathCutHookIntentTask());
        mutableTaskList.add(new LandingPathCutOnNewIntentListenerTask());
        mutableTaskList.add(new HighRefreshRateOptTask());
        mutableTaskList.add(new HuaweiDropFrameOptTask());
        mutableTaskList.add(new SeemplogOptTask());
        mutableTaskList.add(new RenderThreadSkipDrawOptTask());
        if (((Boolean) BlockReliefTaskOptAB.LIZ.getValue()).booleanValue()) {
            mutableTaskList.add(new BlockCheckTask());
        }
        return mutableTaskList;
    }

    @Override // X.InterfaceC1239690iFw
    public final List<LegoComponent> onCreateBeforeTasks() {
        SplashAdAsyncTask splashAdAsyncTaskLJIILJJIL;
        AppArrangeProvider appArrangeProviderLIZIZ = LIZIZ();
        Intrinsics.checkNotNullExpressionValue(appArrangeProviderLIZIZ, "<get-interceptor>(...)");
        MutableTaskList mutableTaskList = new MutableTaskList(appArrangeProviderLIZIZ);
        mutableTaskList.add(new PlayerAndViewOptTask());
        mutableTaskList.add(new LandingPathCutOnCreateTask());
        if ((AppLogInitOptAB.LIZ() & 1) > 0) {
            mutableTaskList.targetAdd(AppTask.INIT_APPLOG_TASK, AFLambdaS325S0000000_27.get$arr$(440));
        }
        if (C334601Bl.LIZ.getValue().intValue() == C334601Bl.LIZIZ) {
            if (C1239200iF9.LJIIIIZZ == null) {
                C1239200iF9.LJIIIIZZ = new PlayerKitInitTask();
            }
            mutableTaskList.add(C1239200iF9.LJIIIIZZ);
        }
        if (EnableFrescoLazyExperiment.LIZ() == 4) {
            mutableTaskList.add(C1239200iF9.LIZ());
        }
        mutableTaskList.add(new ALogTask());
        mutableTaskList.add(new CrashSdkAsyncAttachUserDataTask());
        IMColdLaunchExperiment iMColdLaunchExperiment = IMColdLaunchExperiment.INSTANCE;
        if (iMColdLaunchExperiment.optImTask()) {
            mutableTaskList.add(new CrashSdkAsyncInitTask());
            mutableTaskList.add(new IMInitTask());
        }
        if (WsConnectCostOpAb.INSTANCE.enableAddTaskAdvance()) {
            mutableTaskList.add(WsMessageServiceImpl.createWsMessageServicebyMonsterPlugin(false).getWebSocketTask());
        }
        mutableTaskList.targetCall(AppTask.COLD_BOOT_LIGHT_LOCATE_BLOCK, AFLambdaS385S0000000_27.get$arr$(40));
        mutableTaskList.targetAdd(AppTask.EC_SDK_PRE_INIT_TASK, (AnonymousClass3) new Function0<LegoComponent>() { // from class: com.ss.android.ugc.aweme.application.base.AwemeAppTaskProvider.onCreateBeforeTasks.3
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ LegoComponent invoke() {
                return new ECSdkPreInitTask();
            }
        });
        mutableTaskList.targetAdd(AppTask.LIVE_LAUNCH_INIT_TASK, AFLambdaS325S0000000_27.get$arr$(448));
        mutableTaskList.add(new AsyncStackTask());
        if (!C01DQ.LIZ) {
            mutableTaskList.add(new InitServiceTask(new ExternalServiceInitRunnable(), 233832311, null, 4));
        }
        mutableTaskList.add(new NoABTask());
        mutableTaskList.add(new RouteMonitorInitTask(this.LIZ));
        mutableTaskList.add(new FeedCacheOptTask());
        mutableTaskList.add(new RunnableMonitorTask());
        if (C1239200iF9.LJII == null) {
            C1239200iF9.LJII = new MiraHookTask();
        }
        mutableTaskList.add(C1239200iF9.LJII);
        mutableTaskList.add(new HookActivityManagerTask());
        if ((AppLogInitOptAB.LIZ() & 2) > 0) {
            mutableTaskList.targetAdd(AppTask.INIT_APPLOG_TASK, AFLambdaS325S0000000_27.get$arr$(449));
        }
        mutableTaskList.add(new InitLoadingTask());
        mutableTaskList.add(new PreloadResTask());
        mutableTaskList.add(new SubProcessKillerTask());
        mutableTaskList.add(new SonicBootFinishTask());
        mutableTaskList.add(new RenderThreadRenderNodeMemoryTask());
        mutableTaskList.add(new PushProcessKillerTask());
        if ((C01EN.LIZ & 1) != 0) {
            mutableTaskList.add(new OppoFixInflateErrorTask());
        }
        mutableTaskList.targetCall(AppTask.MAIN_ACTIVITY_PRELOAD_BLOCK, AFLambdaS385S0000000_27.get$arr$(41));
        if (!((Boolean) LaunchConfigTaskOptExperiment.LJ.getValue()).booleanValue()) {
            mutableTaskList.add(new ColdBootLocateManagerTask());
        }
        mutableTaskList.targetAdd(AppTask.AB_TEST_SDK_INIT_TASK, AFLambdaS325S0000000_27.get$arr$(450));
        mutableTaskList.targetAdd(AppTask.SPLASH_AD_MANAGER_DEPEND_PRELOAD_TASK, AFLambdaS325S0000000_27.get$arr$(451));
        mutableTaskList.targetAdd(AppTask.NUNKI_TASK, AFLambdaS325S0000000_27.get$arr$(452));
        mutableTaskList.add(new DegradeOverTimeEnforceRunTask());
        mutableTaskList.add(new MigrationTask());
        mutableTaskList.add(new StoragePolicyTask());
        mutableTaskList.add(new QInitTask());
        mutableTaskList.targetCall(AppTask.INIT_SKIN_TASK, AFLambdaS385S0000000_27.get$arr$(37));
        mutableTaskList.targetCall(AppTask.HOME_TAB_TASK_OPT_BLOCK, (AnonymousClass11) new Function1<List<LegoComponent>, Boolean>() { // from class: com.ss.android.ugc.aweme.application.base.AwemeAppTaskProvider.onCreateBeforeTasks.11
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(List<LegoComponent> list) {
                List<LegoComponent> t2 = list;
                Intrinsics.checkNotNullParameter(t2, "t");
                if (!((Boolean) HomeTabTaskOptAB.LIZ.getValue()).booleanValue()) {
                    t2.add(new HomeTabTask());
                }
                return Boolean.TRUE;
            }
        });
        mutableTaskList.targetAdd(AppTask.HOME_SIDE_BAR_DATA_INIT_TASK, AFLambdaS306S0000000_10.get$arr$(158));
        mutableTaskList.targetAdd(AppTask.APP_LOG_SET_PRE_INSTALL_CALLBACK_RUNNABLE, AFLambdaS325S0000000_27.get$arr$(436));
        mutableTaskList.targetAdd(AppTask.FAST_EVENT_BUS_CONFIG_TASK, AFLambdaS325S0000000_27.get$arr$(437));
        mutableTaskList.targetAdd(AppTask.SCALPEL_CONFIG_INIT_TASK, AFLambdaS325S0000000_27.get$arr$(438));
        mutableTaskList.add(new NotifyPushStatusTask());
        mutableTaskList.add(new VerifyCodeInitTask());
        if (!((Boolean) AnrBacktroundTaskOpt.LIZ.getValue()).booleanValue()) {
            mutableTaskList.add(new AnrOptTask());
        }
        if (((Boolean) AnrMainThreadOpt.LIZ.getValue()).booleanValue()) {
            mutableTaskList.add(new MainThreadOptTask());
        }
        mutableTaskList.add(new ArtMProtectOptTask());
        mutableTaskList.add(new LooperClearCallingIdOptTask());
        mutableTaskList.add(new JitCodeCacheMProtectOptTask());
        mutableTaskList.add(new GetUidOptTask());
        mutableTaskList.add(new ZipCrcOptTask());
        mutableTaskList.add(new RenderD128OptTask());
        mutableTaskList.add(new TeaThreadSchedOptTask());
        mutableTaskList.add(new JitCacheOptTask());
        mutableTaskList.add(new PluginDexOatOptTask());
        mutableTaskList.targetAdd(AppTask.NATIVE_LIBRARY_PRELOAD_TASK, (AnonymousClass16) new Function0<LegoComponent>() { // from class: com.ss.android.ugc.aweme.application.base.AwemeAppTaskProvider.onCreateBeforeTasks.16
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ LegoComponent invoke() {
                return new NativeLibraryPreloadTask();
            }
        });
        mutableTaskList.add(new LinkerMProtectOptTask());
        mutableTaskList.add(new CleanCacheTask());
        mutableTaskList.add(new ThreadPrioCtrlTask());
        mutableTaskList.add(new GCThreadPrioOptWhenBlockGCTask());
        mutableTaskList.add(new PIMutexOptTask());
        mutableTaskList.add(new LinkerCfiOptTask());
        mutableTaskList.add(new AbObjectStopTask());
        mutableTaskList.add(new AccountInitializerTask());
        mutableTaskList.targetAdd(AppTask.SPLASH_AD_MANAGER_PRELOAD_TASK, AFLambdaS325S0000000_27.get$arr$(439));
        mutableTaskList.add(new AccountAsyncInitTask());
        mutableTaskList.add(new InitTeenAntiAddictionCacheTask());
        List<LegoTask> listCreateAppLaunchLegoTask = MuteModeService.LIZIZ.createAppLaunchLegoTask();
        if (!listCreateAppLaunchLegoTask.isEmpty()) {
            mutableTaskList.addAll(listCreateAppLaunchLegoTask);
        }
        mutableTaskList.add(new LockOptTask());
        if (!C2319031FjG.LJ() && !C385001Uv.LJ("ab_repo_cold_boot").LIZ("system_record_channel_lazy_enable", "com/ss/android/ugc/aweme/experiment/SystemRecordChannelExperiment", "ExpGroup1", false)) {
            mutableTaskList.add(new SystemRecordChannelTask());
        }
        mutableTaskList.targetCall(AppTask.FRESCO_TASK, AFLambdaS385S0000000_27.get$arr$(38));
        mutableTaskList.add(new JsBridge2InitTask(WorkType.MAIN));
        if (C1239200iF9.LIZIZ == null) {
            C1239200iF9.LIZIZ = new BusinessToolsTask();
        }
        mutableTaskList.add(C1239200iF9.LIZIZ);
        mutableTaskList.add(new PreloadCaseFormatTask());
        mutableTaskList.targetAdd(AppTask.INIT_RULER_HARD_CODE_TASK, (AnonymousClass20) new Function0<LegoComponent>() { // from class: com.ss.android.ugc.aweme.application.base.AwemeAppTaskProvider.onCreateBeforeTasks.20
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ LegoComponent invoke() {
                return new InitRulerHardCodeTask();
            }
        });
        mutableTaskList.targetAdd(AppTask.TIMON_BASIC_TASK, AFLambdaS325S0000000_27.get$arr$(441));
        mutableTaskList.add(new DiskTracingTask());
        mutableTaskList.add(new PluginExpiredCleanupTask());
        mutableTaskList.add(new TimonTask());
        mutableTaskList.add(new InitRulerTask());
        mutableTaskList.add(new SkyEyeTask());
        mutableTaskList.add(new BPEATask());
        if (!iMColdLaunchExperiment.optImTask()) {
            mutableTaskList.add(new CrashSdkAsyncInitTask());
            mutableTaskList.add(new IMInitTask());
        }
        mutableTaskList.add(new SettingsReaderInitTask());
        mutableTaskList.add(new RegisterConfigurationCallbacksTask());
        mutableTaskList.add(new PreloadInstanceForAllProcessTask());
        mutableTaskList.add(new SysOptimizerTask());
        mutableTaskList.add(new SysOptimizerBootFinishTask());
        mutableTaskList.add(new MemOptTask());
        mutableTaskList.add(new DynamicPerformanceManagerTask());
        mutableTaskList.add(new JemallocOptimizerTask());
        mutableTaskList.add(new SmartJemallocOptimizer());
        mutableTaskList.add(new OsFixTask());
        mutableTaskList.add(new VMShrinkTask());
        mutableTaskList.add(new WebViewGpuCacheCompatTask());
        mutableTaskList.add(new InitFramework());
        mutableTaskList.add(new InitCovodeTask());
        mutableTaskList.add(new InitTaskManager());
        mutableTaskList.add(new ApplogUserTask());
        mutableTaskList.add(new MofidyLockMaxSpinsTask());
        mutableTaskList.add(new JniFastNativeTask());
        mutableTaskList.add(new JatoCommonBackgroundTask());
        if (!((Boolean) LaunchConfigTaskOptExperiment3030.LIZLLL.getValue()).booleanValue()) {
            if (C1239200iF9.LJ == null) {
                C1239200iF9.LJ = new IndexServiceRouterTask();
            }
            mutableTaskList.add(C1239200iF9.LJ);
        }
        mutableTaskList.targetAdd(AppTask.PRELOAD_INSTANCE_TASK, AFLambdaS325S0000000_27.get$arr$(442));
        if (!PushInitTaskOptAB.LIZ() && InitPushEnsureOptExperiment.LIZ() == 1) {
            mutableTaskList.add(C1239200iF9.LIZIZ());
        }
        mutableTaskList.add(new InitAVModule(0));
        mutableTaskList.add(new NewUserTask());
        if (!((Boolean) LaunchConfigTaskOptExperiment.LIZLLL.getValue()).booleanValue()) {
            mutableTaskList.add(new NetworkUtilsTask());
            mutableTaskList.add(new CommandListenerTask());
        }
        mutableTaskList.add(new InitDebugBox());
        Object hunterDevtoolInitTask = ((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).getHunterDevtoolInitTask();
        if ((hunterDevtoolInitTask instanceof LegoTask) && hunterDevtoolInitTask != null) {
            mutableTaskList.add(hunterDevtoolInitTask);
        }
        mutableTaskList.add(new MiraPluginServiceStartTask());
        mutableTaskList.add(new UGGeneralInitTask());
        mutableTaskList.add(new FixMiniAppCrashTask());
        mutableTaskList.add(new InitQuotaTask());
        if (((Number) XTTTokenPreInitExperiment.LIZIZ.getValue()).intValue() > 0) {
            mutableTaskList.add(new TokenSdkPreInitTask());
        }
        mutableTaskList.targetAdd(AppTask.TT_NET_WRAP_TASK, AFLambdaS325S0000000_27.get$arr$(443));
        mutableTaskList.add(new ABCacheOptInitTask());
        mutableTaskList.add(new PopViewConfigTask());
        mutableTaskList.add(new PopViewManagerInitTask());
        mutableTaskList.add(new TimeManagerTask());
        mutableTaskList.add(new PreloadTypefaceTask());
        mutableTaskList.add(new UGUndertakeFrameLauncherTask());
        mutableTaskList.targetAdd(AppTask.UG_DESKTOP_APP_LAUNCHER_OPT_TASK, AFLambdaS323S0000000_25.get$arr$(155));
        mutableTaskList.targetCall(AppTask.COMMUNITY_SMART_CLIENT_INIT_TASK, AFLambdaS385S0000000_27.get$arr$(39));
        mutableTaskList.targetAdd(AppTask.MATERIAL_SCHEMA_LAUNCHER_TASK, AFLambdaS323S0000000_25.get$arr$(156));
        mutableTaskList.targetAdd(AppTask.FIX_OPPO_MTK_ARC_DISPATCHER_TASK, (AnonymousClass29) new Function0<LegoComponent>() { // from class: com.ss.android.ugc.aweme.application.base.AwemeAppTaskProvider.onCreateBeforeTasks.29
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ LegoComponent invoke() {
                return new FixOppoMTKArcDispatcherTask();
            }
        });
        mutableTaskList.targetAdd(AppTask.MAY_DAY_INIT_TASK, (AnonymousClass30) new Function0<LegoComponent>() { // from class: com.ss.android.ugc.aweme.application.base.AwemeAppTaskProvider.onCreateBeforeTasks.30
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ LegoComponent invoke() {
                return new MaydayInitTask();
            }
        });
        if (!PushInitTaskOptAB.LIZ() && InitPushEnsureOptExperiment.LIZ() != 1) {
            mutableTaskList.add(C1239200iF9.LIZIZ());
        }
        if (C1239200iF9.LJI == null) {
            C1239200iF9.LJI = new InitPushTask();
        }
        mutableTaskList.add(C1239200iF9.LJI);
        mutableTaskList.add(new CoroutineOptTask());
        mutableTaskList.targetAdd(AppTask.SCALPEL_TASK, AFLambdaS325S0000000_27.get$arr$(444));
        mutableTaskList.add(new LowMemoryOptTask());
        mutableTaskList.add(new MemoryxTask());
        mutableTaskList.targetAdd(AppTask.LUCKY_DOG_REGISTER_TASK, AFLambdaS325S0000000_27.get$arr$(445));
        C372801Qd c372801Qd = C372601Qb.LIZIZ;
        if (c372801Qd == null) {
            c372801Qd = C372601Qb.LIZ;
        }
        if (c372801Qd.LIZ()) {
            mutableTaskList.add(new LuckyDogMainTask());
        }
        mutableTaskList.add(new FlowerInitTask());
        mutableTaskList.add(new OptEventBusTask());
        if (!((Boolean) LaunchConfigTaskOptExperiment.LJIIIIZZ.getValue()).booleanValue()) {
            mutableTaskList.add(new RegisterFeedCacheInterceptorTask());
        }
        mutableTaskList.add(new PizzaBootFinishTask());
        mutableTaskList.add(new DialogBootFinishTask());
        mutableTaskList.add(new LogLargeObjectOptTask());
        mutableTaskList.add(new DecorViewDebugTask());
        mutableTaskList.add(new HprofCatcherForCrashTask());
        mutableTaskList.add(new NativeMutexSpinOptTask());
        if (FeedPreloadRequestLinkOptAB.LIZ(1)) {
            CommonParamsReplenishHandler.LIZ.getClass();
            CommonParamsReplenishHandler.LIZIZ = true;
            FeedPreloadRequestBusinessOptAB feedPreloadRequestBusinessOptAB = FeedPreloadRequestBusinessOptAB.LIZ;
            if (FeedPreloadRequestBusinessOptAB.LIZ(1)) {
                FeedPreloadRequestBusinessOptAB.LIZJ = true;
                mutableTaskList.targetAdd(AppTask.PRELOAD_FEED_PARAMS_TASK, AFLambdaS325S0000000_27.get$arr$(446));
            }
            mutableTaskList.targetAdd(AppTask.PRELOAD_FEED_REQUEST_TASK, AFLambdaS325S0000000_27.get$arr$(447));
        }
        if (ToolUtils.isMainProcess(ApplicationHolder.getApplication()) && (splashAdAsyncTaskLJIILJJIL = SplashAdServices.LJFF().LJIILJJIL()) != null) {
            mutableTaskList.add(splashAdAsyncTaskLJIILJJIL);
        }
        return mutableTaskList;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x04c1  */
    @Override // X.InterfaceC1239690iFw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.lego.LegoComponent> onCreateTasks() {
        /*
            Method dump skipped, instructions count: 1281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.application.base.AwemeAppTaskProvider.onCreateTasks():java.util.List");
    }

    public AwemeAppTaskProvider(long j) {
        this.LIZ = j;
    }
}
