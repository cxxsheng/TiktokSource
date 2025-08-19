package com.tt.miniapp.preload;

import X.C0IZX;
import X.C0IZZ;
import android.app.Application;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.SparseArray;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.apipermission.contextservice.ApiPermissionManager;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.business.block.contextservice.BlockPageManager;
import com.bytedance.bdp.app.miniapp.business.debug.contextservice.SwitchManager;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.bdp.app.miniapp.business.lifecycle.contextservice.LifeCycleManager;
import com.bytedance.bdp.app.miniapp.business.net.impl.CpRequestHelper;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.pkg.app.BdpAnnieConfig;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType;
import com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewService;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.cpapi.contextservice.CpApiService;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.launchoption.contextservice.LaunchInfoService;
import com.bytedance.bdp.appbase.location.contextservice.LocationService;
import com.bytedance.bdp.appbase.request.contextservice.CpRequestService;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.appbase.service.protocol.canvas.CanvasServiceCn;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceInfoService;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceService;
import com.bytedance.bdp.appbase.service.protocol.domains.DomainService;
import com.bytedance.bdp.appbase.service.protocol.event.EventReportService;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.appbase.service.protocol.external.LaunchExternalAppService;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.bdp.appbase.service.protocol.file.FileService;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.appbase.service.protocol.identifier.IdentifierService;
import com.bytedance.bdp.appbase.service.protocol.inner.InnerService;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.appbase.service.protocol.permission.PermissionService;
import com.bytedance.bdp.appbase.service.protocol.permission.SafeCheckService;
import com.bytedance.bdp.appbase.service.protocol.request.NetRequestService;
import com.bytedance.bdp.appbase.service.protocol.setting.SettingService;
import com.bytedance.bdp.appbase.service.protocol.shortcut.ShortcutService;
import com.bytedance.bdp.appbase.service.protocol.skeleton.SkeletonService;
import com.bytedance.bdp.appbase.service.protocol.storage.StorageService;
import com.bytedance.bdp.appbase.service.protocol.ui.TabBarService;
import com.bytedance.bdp.appbase.service.protocol.ui.TitleBarService;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.appbase.ui.toast.BdpToastService;
import com.bytedance.bdp.bdpbase.core.BdpApiOptAb;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.event.BdpPreloadTimelineUtil;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ConcaveScreenUtils;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.broadcast.AppbrandBroadcastService;
import com.tt.miniapp.business.ui.BdpTitleBarService;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.bgplay.BackgroundPlayService;
import com.tt.miniapp.debug.PerformanceService;
import com.tt.miniapp.debug.console.ConsoleService;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.event.origin.OriginHelper;
import com.tt.miniapp.extraWeb.control.DebugWebViewControl;
import com.tt.miniapp.game.DiversionTool;
import com.tt.miniapp.guide.RevisitGuideService;
import com.tt.miniapp.jsbridge.JsRuntimeCache;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsbridge.JscCoreService;
import com.tt.miniapp.jsbridge.TMARuntime;
import com.tt.miniapp.keyboarddetect.KeyBoardHeightService;
import com.tt.miniapp.lineup.LineUpService;
import com.tt.miniapp.livecast.MiniAppLiveCastService;
import com.tt.miniapp.manager.InnerDomainPreConnect;
import com.tt.miniapp.manager.basebundle.prettrequest.PreTTRequestManager;
import com.tt.miniapp.manager.basebundle.prettrequest.PrefetchService;
import com.tt.miniapp.monitor.DeviceMonitorService;
import com.tt.miniapp.monitor.performance.MiniAppPerformanceDialog;
import com.tt.miniapp.net.NetBus;
import com.tt.miniapp.net.NetBusFlavor;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.AppbrandViewWindowRoot;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.page.tab.TabBarCache;
import com.tt.miniapp.preload.PreloadManager;
import com.tt.miniapp.preload.PreloadTaskHandler;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.usability.UsabilityReportService;
import com.tt.miniapp.secrecy.MiniAppSecrecyService;
import com.tt.miniapp.secrecy.ui.SecrecyUIHelper;
import com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.storage.Storage;
import com.tt.miniapp.streamloader.FileAccessLogger;
import com.tt.miniapp.video.mdl.TTVideoMDL;
import com.tt.miniapp.view.webcore.WebPageCache;
import com.tt.miniapp.websocket.mgr.SocketManager;
import com.tt.miniapphost.preload.IPreload;
import com.tt.miniapphost.process.HostProcessBridge;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class PreloadManager extends ContextService<MiniAppContext> implements IPreload {
    public static volatile boolean preloadClassDone;
    public int mEnableRuntimeDeterioration;
    public boolean mEnableSubpagePreloadOptimize;
    public final AtomicBoolean mIsAppContextServiceCreated;
    public final SparseArray<View> mPreloadViewMap;
    public long mSubPagePreloadDelay;
    public final ArrayMap<Integer, PreloadSubPageTask> mSubPagePreloadMap;
    public final PreloadTaskHandler mUiPreloadHandler;
    public final PreloadTaskHandler mWorkPreloadHandler;
    public long miniAppViewEndRt;
    public String miniAppViewPreloadId;
    public long miniAppViewStartRt;
    public AppbrandSinglePage preloadedPage;
    public boolean sPreloadEnabled;
    public long singlePageEndRt;
    public String singlePagePreloadId;
    public long singlePageStartRt;

    private boolean isEnableWebViewPreload() {
        return true;
    }

    public boolean enabled() {
        return this.sPreloadEnabled;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        cleanPreloadPage();
    }

    private void preloadRequest() {
        this.mWorkPreloadHandler.post(new PreloadTaskHandler.PreloadTask("preloadRequest") { // from class: com.tt.miniapp.preload.PreloadManager.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                PreloadManager.this.preloadRequestTask();
            }
        });
    }

    public void preloadOnIdle() {
        BdpPool.postMain(new Runnable() { // from class: com.tt.miniapp.preload.PreloadManager.13
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                Looper.myQueue().addIdleHandler(PreloadManager.this.new PreloadHandler());
            }
        });
    }

    private void preloadHostSettings() {
        final BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
        if (bdpHostSettingService != null) {
            BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.preload.PreloadManager.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    bdpHostSettingService.getSettingJson("pre_hot_key");
                }
            });
        }
    }

    @Override // com.tt.miniapphost.preload.IPreload
    public void cleanPreloadPage() {
        final AppbrandSinglePage appbrandSinglePage;
        synchronized (this) {
            appbrandSinglePage = this.preloadedPage;
            this.preloadedPage = null;
        }
        BdpPool.postMain(new Runnable() { // from class: com.tt.miniapp.preload.PreloadManager.11
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AppbrandSinglePage appbrandSinglePage2 = appbrandSinglePage;
                if (appbrandSinglePage2 != null) {
                    appbrandSinglePage2.onDestroy();
                }
            }
        });
        synchronized (this.mSubPagePreloadMap) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_clear(this.mSubPagePreloadMap);
        }
    }

    public void preloadMdl() {
        if (ProcessUtil.isMainProcess(getAppContext().getApplicationContext())) {
            return;
        }
        this.mWorkPreloadHandler.post(new PreloadTaskHandler.PreloadTask("preloadMdl") { // from class: com.tt.miniapp.preload.PreloadManager.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("PreloadManager", "preloadMdl");
                }
                TTVideoMDL.prepare(PreloadManager.this.getAppContext(), true);
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("PreloadManager", "preloadMdl finish");
                }
            }
        });
    }

    public void preloadTarBar() {
        try {
            TabBarCache.preload(getAppContext().getApplicationContext());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.pre1.PreloadManager", "preloadTarBar", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
        }
    }

    public class PreloadHandler implements MessageQueue.IdleHandler {
        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("PreloadManager", "queueIdle preload");
            }
            PreloadEntryType.SubPageWeb subPageWeb = PreloadEntryType.SubPageWeb.INSTANCE;
            final String strCreatePreloadId = BdpPreloadTimelineUtil.createPreloadId(subPageWeb);
            String appId = PreloadManager.this.getAppContext().getAppInfo().getAppId();
            if (TextUtils.isEmpty(appId)) {
                appId = "";
            }
            BdpPreloadTimelineUtil.preStartSubPageWeb(strCreatePreloadId, appId);
            WebPageCache.preloadIdleWeb(strCreatePreloadId, subPageWeb, null);
            BdpPool.postMain(new Runnable() { // from class: com.tt.miniapp.preload.PreloadManager.PreloadHandler.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    PreloadManager.this.buildAppBrandSinglePage(strCreatePreloadId);
                }
            });
            return false;
        }

        public PreloadHandler() {
        }
    }

    public class PreloadSubPageTask {
        public AppbrandSinglePage mPage;

        public void execute() {
            if (PreloadManager.this.isTopView(this.mPage)) {
                PreloadManager.this.preloadOnIdle();
            } else {
                if (!DebugUtil.DEBUGLOG) {
                    return;
                }
                BdpLogger.d("PreloadManager", "page has routed cancel subpage preload");
            }
        }

        public PreloadSubPageTask(AppbrandSinglePage appbrandSinglePage) {
            this.mPage = appbrandSinglePage;
        }
    }

    private void preloadOtherResource() {
        this.mUiPreloadHandler.post(new PreloadTaskHandler.PreloadTask("preloadSecrecyConcave") { // from class: com.tt.miniapp.preload.PreloadManager.7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ConcaveScreenUtils.preload(PreloadManager.this.getAppContext().getApplicationContext());
            }
        });
        this.mUiPreloadHandler.post(new PreloadTaskHandler.PreloadTask("preloadImageService") { // from class: com.tt.miniapp.preload.PreloadManager.8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).preload(PreloadManager.this.getAppContext().getApplicationContext());
            }
        });
        this.mWorkPreloadHandler.post(new PreloadTaskHandler.PreloadTask("preloadCpApiInvokeDeviceInfo") { // from class: com.tt.miniapp.preload.PreloadManager.9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                BdpTopApiOptPreloader.preloadAppContextOnCreate(PreloadManager.this.getAppContext());
                ((DeviceInfoService) PreloadManager.this.getAppContext().getService(DeviceInfoService.class)).getRealtimeDeviceInfo();
                ((DeviceInfoService) PreloadManager.this.getAppContext().getService(DeviceInfoService.class)).getRegularDeviceInfo();
                Storage.preload();
            }
        });
    }

    public void preloadCanvasEngine() {
        if (getAppContext().getAppInfo().isLiveInteractTool()) {
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.onCPU();
            builder.delayedMillis(1000L);
            builder.nonCancel();
            builder.runnable(new Runnable() { // from class: com.tt.miniapp.preload.PreloadManager.15
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    BdpLogger.i("PreloadManager", "preloadCanvasEngine start");
                    ((CanvasServiceCn) PreloadManager.this.getAppContext().getService(CanvasServiceCn.class)).createCanvasEnvSync(new CanvasServiceCn.CanvasCallback() { // from class: com.tt.miniapp.preload.PreloadManager.15.1
                        @Override // com.bytedance.bdp.appbase.service.protocol.canvas.CanvasServiceCn.CanvasCallback
                        public void onFail(Exception exc) {
                            BdpLogger.i("PreloadManager", "preloadCanvasEngine onFail");
                        }

                        @Override // com.bytedance.bdp.appbase.service.protocol.canvas.CanvasServiceCn.CanvasCallback
                        public void onSuccess(CanvasServiceCn.CanvasCallback.EngineType engineType) {
                            BdpLogger.i("PreloadManager", "preloadCanvasEngine onSuccess");
                        }
                    });
                }
            });
            builder.start();
        }
    }

    private void initPreloadSwitch() {
        boolean z;
        boolean z2;
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (hostApplication != null) {
            int iOptInt = 0;
            if (SettingsDAO.getInt(hostApplication, 0, Settings.TT_TMA_SWITCH, Settings.TmaSwitch.PRELOAD_WEBVIEW) == 0) {
                z = true;
            } else {
                z = false;
            }
            this.sPreloadEnabled = z;
            Settings settings = Settings.BDP_PRELOAD_CONFIG;
            if (SettingsDAO.getInt(hostApplication, 1, settings, Settings.BdpPreloadConfig.ENABLE_SUBPAGE_PRELOAD_OPTIMIZE) == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.mEnableSubpagePreloadOptimize = z2;
            if (z2) {
                this.mSubPagePreloadDelay = SettingsDAO.getLong(hostApplication, 1500L, settings, Settings.BdpPreloadConfig.PRELOAD_SUBPAGE_DELAY);
            }
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_runtime_deterioration");
            if (settingJson != null) {
                iOptInt = settingJson.optInt("on_lcp", 0);
            }
            this.mEnableRuntimeDeterioration = iOptInt;
        }
    }

    public void preloadRequestTask() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("PreloadManager", "preloadRequest");
        }
        NetBusFlavor.getInnerDomainList();
        CpRequestHelper.INSTANCE.getInnerDomains();
        CpRequestHelper.LIZIZ.getValue();
        CpRequestHelper.LIZJ.getValue();
        CpRequestHelper.LIZLLL.getValue();
        CpRequestHelper.LJFF.getValue();
        InnerDomainPreConnect.INSTANCE.preConnect();
        PreTTRequestManager.INSTANCE.preload(getAppContext().getApplicationContext());
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("PreloadManager", "preloadRequest finish");
        }
    }

    public final void preCreateLaunchAppContextService() {
        if (!this.mIsAppContextServiceCreated.compareAndSet(false, true)) {
            return;
        }
        MiniAppContext appContext = getAppContext();
        appContext.getService(LaunchScheduler.class);
        appContext.getService(MiniAppStatusService.class);
        appContext.getService(LifeCycleManager.class);
        appContext.getService(AppbrandBroadcastService.class);
        appContext.getService(MpTimeLineReporterService.class);
        appContext.getService(DeviceInfoService.class);
        appContext.getService(MiniAppViewService.class);
        appContext.getService(JsRuntimeService.class);
        appContext.getService(DiversionTool.class);
        appContext.getService(ForeBackgroundService.class);
        appContext.getService(LocationService.class);
        appContext.getService(MiniAppSecrecyService.class);
        appContext.getService(FileAccessLogger.class);
        appContext.getService(LaunchInfoService.class);
        appContext.getService(AuthorizationService.class);
        appContext.getService(BdpTitleBarService.class);
        appContext.getService(SwitchManager.class);
        appContext.getService(BasicUiService.class);
        appContext.getService(BdpToastService.class);
        appContext.getService(PerformanceService.class);
        appContext.getService(UsabilityReportService.class);
        appContext.getService(PageTimeline.class);
        appContext.getService(SkeletonService.class);
        appContext.getService(LoadStateManager.class);
        appContext.getService(AbsPkgSource.class);
        appContext.getService(StorageService.class);
        appContext.getService(RemoteDebugManager.class);
        appContext.getService(JscCoreService.class);
        appContext.getService(LineUpService.class);
        appContext.getService(BlockPageManager.class);
        appContext.getService(SuffixMetaServiceInterface.class);
        appContext.getService(LaunchTaskOptService.class);
        appContext.getService(FileService.class);
        appContext.getService(PathService.class);
        appContext.getService(DeviceMonitorService.class);
        appContext.getService(OriginHelper.class);
        appContext.getService(KeyBoardHeightService.class);
        appContext.getService(CpApiService.class);
        appContext.getService(ExitReasonService.class);
        appContext.getService(ShortcutService.class);
        appContext.getService(RevisitGuideService.class);
        appContext.getService(BackgroundPlayService.class);
        appContext.getService(SafeCheckService.class);
        appContext.getService(PermissionService.class);
        appContext.getService(ApiPermissionManager.class);
        appContext.getService(EventReportService.class);
        appContext.getService(HostInfoService.class);
        appContext.getService(PrefetchService.class);
        appContext.getService(SandboxAppService.class);
        appContext.getService(TTWebViewService.class);
        appContext.getService(LaunchExternalAppService.class);
        appContext.getService(InnerService.class);
        appContext.getService(TitleBarService.class);
        appContext.getService(SettingService.class);
        appContext.getService(DeviceService.class);
        appContext.getService(NativeComponentService.class);
        appContext.getService(WebViewManager.class);
        appContext.getService(SecrecyUIHelper.class);
        appContext.getService(MiniAppLiveCastService.class);
        appContext.getService(ConsoleService.class);
        appContext.getService(DebugWebViewControl.class);
        appContext.getService(MiniAppPerformanceDialog.class);
        appContext.getService(TabBarService.class);
        appContext.getService(IdentifierService.class);
        appContext.getService(DomainService.class);
        appContext.getService(CpRequestService.class);
        appContext.getService(NetRequestService.class);
        appContext.getService(SocketManager.class);
        appContext.getService(NetBus.class);
        appContext.getService(FavoriteService.class);
    }

    private void preloadMiniAppView(final String str) {
        this.mUiPreloadHandler.post(new PreloadTaskHandler.PreloadTask("preloadMiniAppView") { // from class: com.tt.miniapp.preload.PreloadManager.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                PreloadManager.this.realPreloadMiniAppView(str);
            }
        });
    }

    private void preloadOtherView(String str) {
        this.mUiPreloadHandler.post(new PreloadTaskHandler.PreloadTask("preload_tab_bar") { // from class: com.tt.miniapp.preload.PreloadManager.12
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                PreloadManager.this.preloadTarBar();
            }
        });
    }

    private void preloadSinglePage(final String str) {
        this.mUiPreloadHandler.post(new PreloadTaskHandler.PreloadTask("preloadSinglePage") { // from class: com.tt.miniapp.preload.PreloadManager.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                PreloadManager.this.buildAppBrandSinglePage(str);
            }
        });
    }

    private void preloadClass(final String str) {
        if (preloadClassDone) {
            return;
        }
        preloadClassDone = true;
        this.mWorkPreloadHandler.post(new PreloadTaskHandler.PreloadTask("preloadClass") { // from class: com.tt.miniapp.preload.PreloadManager.10
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                PreloadManager.this.preloadClassTask(str);
            }
        });
    }

    private void reportViewPreloadTimeline(final String str) {
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.delayedMillis(5000L);
        builder.runnable(new Runnable() { // from class: com.tt.miniapp.preload.PreloadManager.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                long jMax;
                PreloadManager preloadManager = PreloadManager.this;
                long jMax2 = -1;
                if (preloadManager.miniAppViewStartRt != -1 && preloadManager.miniAppViewEndRt != -1 && !str.isEmpty() && str.equals(PreloadManager.this.miniAppViewPreloadId)) {
                    PreloadManager preloadManager2 = PreloadManager.this;
                    jMax = Math.max(-1L, preloadManager2.miniAppViewEndRt - preloadManager2.miniAppViewStartRt);
                } else {
                    jMax = -1;
                }
                PreloadManager preloadManager3 = PreloadManager.this;
                if (preloadManager3.singlePageStartRt != -1 && preloadManager3.singlePageEndRt != -1 && !str.isEmpty() && str.equals(PreloadManager.this.singlePagePreloadId)) {
                    PreloadManager preloadManager4 = PreloadManager.this;
                    jMax2 = Math.max(-1L, preloadManager4.singlePageEndRt - preloadManager4.singlePageStartRt);
                }
                if (jMax > 0 || jMax2 > 0) {
                    BdpPreloadTimelineUtil.viewCreatedSuc(str, jMax, jMax2);
                }
            }
        });
        builder.start();
    }

    public void executeSubPagePreloadTask(int i) {
        PreloadSubPageTask preloadSubPageTask;
        if (this.mEnableRuntimeDeterioration == 1 || !this.mEnableSubpagePreloadOptimize) {
            return;
        }
        synchronized (this.mSubPagePreloadMap) {
            preloadSubPageTask = (PreloadSubPageTask) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_remove(this.mSubPagePreloadMap, Integer.valueOf(i));
        }
        if (preloadSubPageTask != null) {
            preloadSubPageTask.execute();
        }
    }

    public boolean isTopView(AppbrandSinglePage appbrandSinglePage) {
        AppbrandViewWindowBase topNormalViewWindow;
        AppbrandViewWindowRoot viewWindowRoot = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot();
        if (viewWindowRoot == null || (topNormalViewWindow = viewWindowRoot.getTopNormalViewWindow()) == null || topNormalViewWindow.getCurrentPage() != appbrandSinglePage) {
            return false;
        }
        return true;
    }

    public void realPreloadMiniAppView(String str) {
        this.miniAppViewStartRt = SystemClock.elapsedRealtime();
        ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getMiniAppView().preload();
        this.miniAppViewEndRt = SystemClock.elapsedRealtime();
        this.miniAppViewPreloadId = str;
    }

    public PreloadManager(MiniAppContext miniAppContext) {
        super(miniAppContext);
        this.sPreloadEnabled = true;
        this.mSubPagePreloadDelay = 2000L;
        this.miniAppViewStartRt = -1L;
        this.miniAppViewEndRt = -1L;
        this.miniAppViewPreloadId = "";
        this.singlePageStartRt = -1L;
        this.singlePageEndRt = -1L;
        this.singlePagePreloadId = "";
        this.mIsAppContextServiceCreated = new AtomicBoolean(false);
        this.mPreloadViewMap = new SparseArray<>();
        this.mWorkPreloadHandler = new PreloadTaskHandler(miniAppContext, false);
        this.mUiPreloadHandler = new PreloadTaskHandler(miniAppContext, true);
        this.mSubPagePreloadMap = new ArrayMap<>();
        initPreloadSwitch();
    }

    public void buildAppBrandSinglePage(String str) {
        BdpLogger.i("PreloadManager", "preloadSinglePage");
        if (!isEnableWebViewPreload()) {
            return;
        }
        synchronized (this) {
            if (this.preloadedPage == null) {
                this.singlePageStartRt = SystemClock.elapsedRealtime();
                this.preloadedPage = new AppbrandSinglePage(getAppContext());
                this.singlePageEndRt = SystemClock.elapsedRealtime();
                this.singlePagePreloadId = str;
            }
        }
        BdpLogger.i("PreloadManager", "preloadSinglePage finish");
    }

    public void preloadClassTask(String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("PreloadManager", "preloadClass");
        }
        preloadHostSettings();
        ClassPreloader.preload(getAppContext());
        ClassPreloader.preloadAppBaseModuleClass(getAppContext());
        PreloadFlavor.preloadClass(getAppContext());
        if (BdpApiOptAb.isPreLaunchCtxService()) {
            preCreateLaunchAppContextService();
        } else {
            getAppContext().getService(FileAccessLogger.class);
            getAppContext().getService(LaunchInfoService.class);
            getAppContext().getService(AuthorizationService.class);
        }
        ((CpApiService) getAppContext().getService(CpApiService.class)).getApiRuntime();
        HostProcessBridge.getCacheExposeVidListByIpc();
        if (BdpApiOptAb.isPreAllCtxService()) {
            getAppContext().preloadService();
        }
        ((UsabilityReportService) getAppContext().getService(UsabilityReportService.class)).isEnabled();
        ((SwitchManager) getAppContext().getService(SwitchManager.class)).isVConsoleSwitchOn();
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("PreloadManager", "preloadClass finish");
        }
        BdpPreloadTimelineUtil.preloadClassSuc(str, SystemClock.elapsedRealtime() - jElapsedRealtime);
    }

    public BaseRenderView takeRenderViewOrNull(AppbrandViewWindowBase appbrandViewWindowBase, PageRouteParams pageRouteParams) {
        C0IZX c0izxLIZJ = C0IZZ.LIZJ(pageRouteParams.renderType);
        if (c0izxLIZJ != null) {
            return c0izxLIZJ.LIZIZ(getAppContext(), pageRouteParams, appbrandViewWindowBase.getLoadingViewDelegate());
        }
        return null;
    }

    public void prepareSubPagePreloadTask(final int i, AppbrandSinglePage appbrandSinglePage) {
        if (this.mEnableRuntimeDeterioration == 1) {
            return;
        }
        if (this.mEnableSubpagePreloadOptimize) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("PreloadManager", "hit subPage preload libra test");
            }
            synchronized (this.mSubPagePreloadMap) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.mSubPagePreloadMap, Integer.valueOf(i), new PreloadSubPageTask(appbrandSinglePage));
            }
            BdpPool.postMain(PreloadSubpageService.INSTANCE.getFPDelayTime(getAppContext().getAppInfo().getEntranceForm(), this.mSubPagePreloadDelay), new Runnable() { // from class: com.tt.miniapp.preload.PreloadManager.14
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    PreloadSubPageTask preloadSubPageTask;
                    synchronized (PreloadManager.this.mSubPagePreloadMap) {
                        preloadSubPageTask = (PreloadSubPageTask) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_remove(PreloadManager.this.mSubPagePreloadMap, Integer.valueOf(i));
                    }
                    if (preloadSubPageTask != null) {
                        preloadSubPageTask.execute();
                    }
                }
            });
            return;
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("PreloadManager", "preload subPage on DomReady");
        }
        preloadOnIdle();
    }

    public AppbrandSinglePage takePageOrNull(AppbrandViewWindowBase appbrandViewWindowBase, PageRouteParams pageRouteParams) {
        BaseRenderView baseRenderViewLIZIZ;
        if (pageRouteParams.renderType == RenderType.ANNIE) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("PreloadManager", "takePageOrNull fail renderType is annie");
            }
            return null;
        }
        synchronized (this) {
            if (this.preloadedPage == null) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("PreloadManager", "takePageOrNull fail preloadedPage == null");
                }
                return null;
            }
            C0IZX c0izxLIZJ = C0IZZ.LIZJ(pageRouteParams.renderType);
            if (c0izxLIZJ != null && (baseRenderViewLIZIZ = c0izxLIZJ.LIZIZ(getAppContext(), pageRouteParams, appbrandViewWindowBase.getLoadingViewDelegate())) != null) {
                AppbrandSinglePage appbrandSinglePage = this.preloadedPage;
                this.preloadedPage = null;
                appbrandSinglePage.assignRenderView(baseRenderViewLIZIZ);
                appbrandSinglePage.bindHost(appbrandViewWindowBase, true);
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("PreloadManager", "takePageOrNull success renderType:", baseRenderViewLIZIZ.getRenderType());
                }
                return appbrandSinglePage;
            }
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("PreloadManager", "takePageOrNull fail renderView == null");
            }
            return null;
        }
    }

    private void preloadJsCore(final String str, final PreloadEntryType preloadEntryType, final ExtraParams extraParams) {
        String appID;
        if (DebugUtil.DEBUG) {
            if (extraParams != null) {
                appID = extraParams.getAppID();
            } else {
                appID = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadJsCore: preloadId: ");
            sb.append(str);
            sb.append(" entryType: ");
            sb.append(preloadEntryType);
            sb.append(" appID: ");
            sb.append(appID);
            BdpLogger.i("PreloadManager", StringBuilderCache.release(sb));
        }
        BdpPreloadTimelineUtil.delayFinish(str, 65000L, false);
        AppContextManager.LIZ().map(new ICnCall() { // from class: X.0Isx
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object obj, Flow flow) {
                return PreloadManager.lambda$preloadJsCore$0(str, extraParams, preloadEntryType, (Boolean) obj, flow);
            }
        }).start();
    }

    public AppbrandSinglePage takePage(AppbrandViewWindowBase appbrandViewWindowBase, PageRouteParams pageRouteParams, BaseRenderView baseRenderView) {
        AppbrandSinglePage appbrandSinglePage;
        BdpAppContextLogger log = getAppContext().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#takePage routeId=");
        sb.append(pageRouteParams.routeId);
        sb.append(" pageUrl=");
        sb.append(pageRouteParams.url);
        log.i("PreloadManager", StringBuilderCache.release(sb));
        synchronized (this) {
            appbrandSinglePage = this.preloadedPage;
            this.preloadedPage = null;
        }
        if (appbrandSinglePage == null) {
            appbrandSinglePage = new AppbrandSinglePage(getAppContext());
        }
        if (baseRenderView == null) {
            RenderType renderType = pageRouteParams.renderType;
            Intrinsics.checkNotNullParameter(renderType, "renderType");
            C0IZX c0izx = C0IZZ.LIZ().get(renderType);
            if (c0izx != null) {
                baseRenderView = c0izx.LIZ(getAppContext(), pageRouteParams, appbrandViewWindowBase.getLoadingViewDelegate());
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Renderer type ");
                sb2.append(renderType);
                sb2.append(" has not been registered");
                throw new RuntimeException(StringBuilderCache.release(sb2));
            }
        }
        appbrandSinglePage.assignRenderView(baseRenderView);
        appbrandSinglePage.bindHost(appbrandViewWindowBase, false);
        BdpAppContextLogger log2 = getAppContext().getLog();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("#takePage (success) renderType=");
        sb3.append(baseRenderView.getRenderType());
        log2.i("PreloadManager", StringBuilderCache.release(sb3));
        return appbrandSinglePage;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0043  */
    @Override // com.tt.miniapphost.preload.IPreload
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void preloadOnProcessInit(android.content.ContextWrapper r5, java.lang.String r6, com.bytedance.bdp.bdpbase.event.PreloadEntryType r7, com.bytedance.bdp.bdpbase.core.preload.ExtraParams r8) {
        /*
            r4 = this;
            com.bytedance.bdp.appbase.context.BdpAppContext r3 = r4.getAppContext()
            com.bytedance.bdp.appbase.base.log.BdpAppContextLogger r1 = r3.getLog()
            java.lang.String r0 = "#preloadOnProcessInit"
            java.lang.String r2 = "PreloadManager"
            r1.i(r2, r0)
            boolean r0 = r4.sPreloadEnabled
            if (r0 != 0) goto L1d
            com.bytedance.bdp.appbase.base.log.BdpAppContextLogger r1 = r3.getLog()
            java.lang.String r0 = "#preloadOnProcessInit (return: not enable)"
            r1.i(r2, r0)
            return
        L1d:
            if (r8 == 0) goto L2d
            boolean r0 = com.tt.miniapp.util.ProcessUtils.isMainProcess()
            if (r0 == 0) goto L73
            com.tt.miniapp.PreTaskDefine$MAIN_JSC r0 = com.tt.miniapp.PreTaskDefine.MAIN_JSC.INSTANCE
        L27:
            boolean r0 = com.tt.miniapp.PreloadDegradeStrategy.isTaskEnable(r8, r0)
            if (r0 == 0) goto L30
        L2d:
            r4.preloadJsCore(r6, r7, r8)
        L30:
            com.tt.miniapp.jsbridge.JsRuntimeCache.preloadJsWorker(r6)
            if (r8 == 0) goto L43
            boolean r0 = com.tt.miniapp.util.ProcessUtils.isMainProcess()
            if (r0 == 0) goto L70
            com.tt.miniapp.PreTaskDefine$MAIN_WEB r0 = com.tt.miniapp.PreTaskDefine.MAIN_WEB.INSTANCE
        L3d:
            boolean r0 = com.tt.miniapp.PreloadDegradeStrategy.isTaskEnable(r8, r0)
            if (r0 == 0) goto L47
        L43:
            r0 = 0
            com.tt.miniapp.view.webcore.WebPageCache.preloadIdleWeb(r6, r7, r0)
        L47:
            r4.preloadMiniAppView(r6)
            r4.preloadSinglePage(r6)
            r4.preloadOtherView(r6)
            r4.preloadRequest()
            r4.preloadOtherResource()
            r4.preloadClass(r6)
            com.tt.miniapp.preload.PreloadTaskHandler r0 = r4.mUiPreloadHandler
            r0.start()
            com.tt.miniapp.preload.PreloadTaskHandler r0 = r4.mWorkPreloadHandler
            r0.start()
            com.bytedance.bdp.appbase.base.log.BdpAppContextLogger r1 = r3.getLog()
            java.lang.String r0 = "#preloadOnProcessInit (finish)"
            r1.i(r2, r0)
            r4.reportViewPreloadTimeline(r6)
            return
        L70:
            com.tt.miniapp.PreTaskDefine$CHILD_WEB r0 = com.tt.miniapp.PreTaskDefine.CHILD_WEB.INSTANCE
            goto L3d
        L73:
            com.tt.miniapp.PreTaskDefine$CHILD_JSC r0 = com.tt.miniapp.PreTaskDefine.CHILD_JSC.INSTANCE
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.preload.PreloadManager.preloadOnProcessInit(android.content.ContextWrapper, java.lang.String, com.bytedance.bdp.bdpbase.event.PreloadEntryType, com.bytedance.bdp.bdpbase.core.preload.ExtraParams):void");
    }

    public static Object lambda$preloadJsCore$0(String str, ExtraParams extraParams, PreloadEntryType preloadEntryType, Boolean bool, Flow flow) {
        TMARuntime.JsRuntimeType jsRuntimeType;
        String appID;
        if (bool.booleanValue()) {
            BdpPreloadTimelineUtil.delayFinish(str, 30000L, true);
        }
        if (extraParams != null && ((Boolean) BdpAnnieConfig.LJIILJJIL.getValue()).booleanValue() && (appID = extraParams.getAppID()) != null && JsRuntimeCache.isLynxMergeRuntime(appID)) {
            jsRuntimeType = TMARuntime.JsRuntimeType.MERGELYNX;
        } else {
            jsRuntimeType = null;
        }
        JsRuntimeCache.preloadIdleJsc(str, jsRuntimeType, preloadEntryType);
        return null;
    }
}
