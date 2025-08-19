package com.bytedance.bdp.app.miniapp.business.launch.contextservice;

import X.AbstractRunnableC482130Ioi;
import X.C0IXY;
import X.C477680IhX;
import X.C481740Io5;
import X.C481760Io7;
import X.C481820IoD;
import X.C481920IoN;
import X.C481930IoO;
import X.C481940IoP;
import X.C481950IoQ;
import X.C481960IoR;
import X.C481970IoS;
import X.C481980IoT;
import X.C481990IoU;
import X.C482010IoW;
import X.C482140Ioj;
import Y.AObjectS20S0000000_11;
import Y.AObjectS493S0100000_11;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.apiimpl.checkers.JsbSafeChecker;
import com.bytedance.bdp.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.lifecycle.contextservice.LifeCycleManager;
import com.bytedance.bdp.app.miniapp.business.net.cookie.MiniAppCookieJar;
import com.bytedance.bdp.app.miniapp.business.regulus.RegulusManager;
import com.bytedance.bdp.app.miniapp.business.security.SecurityCheckService;
import com.bytedance.bdp.app.miniapp.cloudsync.MiniAppCloudSync;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.core.MiniAppContextCreator;
import com.bytedance.bdp.app.miniapp.pkg.app.MetaInvalidEvent;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.appbase.service.protocol.file.FileService;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.appbase.service.protocol.permission.BdpApiPermissionService;
import com.bytedance.bdp.appbase.service.protocol.permission.PermissionUtils;
import com.bytedance.bdp.appbase.service.protocol.storage.StorageService;
import com.bytedance.bdp.appbase.settings.BdpSdkSettingsOptV1AB;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpLocalSettingsService;
import com.bytedance.bdp.bdpbase.event.BdpPreloadTimelineUtil;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.unisus.uniservice.cloud.UnisusCloudSyncService;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.SafeBundle;
import com.tt.miniapp.MiniAppBaseInit;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.cpu.JatoController;
import com.tt.miniapp.debug.PerformanceService;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.dialog.LoadHelper;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.favorite.FavoriteGuideWidgetService;
import com.tt.miniapp.game.DiversionTool;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.listener.OnRequestPermissionResultListener;
import com.tt.miniapp.monitor.DeviceMonitorService;
import com.tt.miniapp.monitor.WebViewBlankDetector;
import com.tt.miniapp.mvp.TTAppbrandView;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppView;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.preload.BdpTopApiOptPreloader;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.PerfCollector;
import com.tt.miniapp.report.pagetimeline.RouteType;
import com.tt.miniapp.report.timeline.TimelineEventHelper;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapp.view.webcore.WebViewWarmUpHelper;
import com.tt.miniapphost.process.HostProcessBridge;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class LaunchScheduler extends ContextService<MiniAppContext> {
    public volatile int a;
    public final AppLaunchScheduler b;
    public boolean c;
    public boolean d;
    public final C482140Ioj e;
    public C0IXY f;
    public String g;
    public OnRequestPermissionResultListener h;
    public long i;
    public long j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public WebViewBlankDetector f7416m;
    public BdpAppStatusListener mAppStatusListener;
    public final C481740Io5 mLaunchProgress;
    public TTAppbrandView mRealView;
    public String n;
    public SafeBundle o;
    public long p;

    public void unbind() {
        this.mAppStatusListener = null;
    }

    public String getColdRouteId() {
        return this.n;
    }

    public long getFirstPageDomReadyTimestamp() {
        return this.j;
    }

    public SafeBundle getLaunchBundleData() {
        return this.o;
    }

    public long getMpOpenSchemaTimeStamp() {
        return this.i;
    }

    public long getRecentLaunchLcpDuration() {
        return this.p;
    }

    public String getStartMode() {
        return this.g;
    }

    public C0IXY getStartPageVerifyResult() {
        return this.f;
    }

    public boolean isDOMReady() {
        return this.c;
    }

    public boolean isEnvironmentReady() {
        return this.k;
    }

    public boolean isHotLaunch() {
        return this.l;
    }

    public boolean isAtLeastLaunching() {
        if (this.a >= 1) {
            return true;
        }
        return false;
    }

    public void onMainJsLoaded() {
        this.mLaunchProgress.LIZ(C481760Io7.LJII);
    }

    public void onTemplateLoaded() {
        this.mLaunchProgress.LIZ(C481760Io7.LJ);
    }

    public int getLaunchProgress() {
        int i;
        C481740Io5 c481740Io5 = this.mLaunchProgress;
        synchronized (c481740Io5) {
            i = c481740Io5.c;
        }
        return i;
    }

    public SchemaInfo getLaunchSchema() {
        return getAppContext().getAppInfo().getSchemeInfo();
    }

    public void notifyAppHide() {
        BdpAppStatusListener bdpAppStatusListener = this.mAppStatusListener;
        if (bdpAppStatusListener == null) {
            return;
        }
        bdpAppStatusListener.onCustomEvent("key_app_on_hide", null);
    }

    public void notifyAppShow() {
        BdpAppStatusListener bdpAppStatusListener = this.mAppStatusListener;
        if (bdpAppStatusListener == null) {
            return;
        }
        bdpAppStatusListener.onCustomEvent("key_app_on_show", null);
    }

    public void notifyUpdateSnapShot() {
        BdpAppStatusListener bdpAppStatusListener = this.mAppStatusListener;
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onCustomEvent("update_snap_shot", null);
        }
    }

    public void removeLoadingWithAnimator() {
        this.e.LIZJ(new AbstractRunnableC482130Ioi() { // from class: X.0IoC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.e.stopListenLaunchStatus();
                this.e.mRealView.loadSkeletonSuccess();
            }

            {
                super("load_skeleton_success", "bind_view");
            }
        });
    }

    public void updateInstallSuccess() {
        this.mLaunchProgress.LIZ(C481760Io7.LJI);
        this.e.LIZIZ("pkg_install_success");
    }

    public boolean handleFallback() {
        SchemaInfo launchSchema;
        if (this.mAppStatusListener != null && (launchSchema = getLaunchSchema()) != null) {
            return this.mAppStatusListener.onAppFallback(launchSchema.toSchema());
        }
        return false;
    }

    public void onFirstMeaningfulPaint() {
        getAppContext().getLog().i("LaunchScheduler", "#onFMP");
        this.e.LIZJ(new AbstractRunnableC482130Ioi() { // from class: X.0IoK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.e.mRealView.onFirstMeaningfulPaint();
            }

            {
                super("first_meaningful_paint", "start_launch");
            }
        });
    }

    public void stopListenLaunchStatus() {
        C481740Io5 c481740Io5 = this.mLaunchProgress;
        synchronized (c481740Io5) {
            c481740Io5.e = true;
            if (c481740Io5.a != null) {
                QmiHandler.removeCallbacksAndMessages2(c481740Io5.a, null);
                c481740Io5.d = null;
            }
        }
    }

    public void tryFinishApp() {
        tryFinishApp(202);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.util.ArrayMap<java.lang.String, java.lang.Long> getDurationForOpen() {
        /*
            r10 = this;
            X.0Io5 r7 = r10.mLaunchProgress
            r7.getClass()
            android.util.ArrayMap r6 = new android.util.ArrayMap
            r6.<init>()
            long r1 = r7.g
            r8 = 0
            int r0 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r0 <= 0) goto L36
            r5 = 0
        L13:
            X.0IoD[] r1 = r7.f
            int r0 = r1.length
            if (r5 >= r0) goto L36
            r4 = r1[r5]
            boolean r0 = r4.LIZLLL
            if (r0 == 0) goto L33
            long r2 = r4.LJ
            int r0 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r0 <= 0) goto L33
            long r0 = r7.g
            long r2 = r2 - r0
        L27:
            java.lang.String r1 = r4.LIZJ
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(r6, r1, r0)
            int r5 = r5 + 1
            goto L13
        L33:
            r2 = -1
            goto L27
        L36:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler.getDurationForOpen():android.util.ArrayMap");
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        BdpLogger.i("LaunchScheduler", "onDestroy");
        stopListenLaunchStatus();
        if (this.h != null) {
            BdpLogger.i("LaunchScheduler", "remove permission listener");
            ((BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class)).removePermissionResultListener(this.h);
        }
        WebViewBlankDetector webViewBlankDetector = this.f7416m;
        if (webViewBlankDetector != null) {
            webViewBlankDetector.cleanDetectedRecord();
        }
    }

    public void onRenderViewReady() {
        this.b.LIZIZ().markTaskDone("render_view_ready");
        this.mLaunchProgress.LIZ(C481760Io7.LJIIIIZZ);
        ((SecurityCheckService) BdpManager.getInst().getService(SecurityCheckService.class)).onRenderViewReady(getAppContext());
    }

    public void onEnvironmentReady() {
        LaunchInfo bindLaunchInfo;
        getAppContext().getLog().i("LaunchScheduler", "#onEnvironmentReady");
        if (BdpTrace.ENABLE && DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onEnvironmentReady:");
            sb.append(BdpTrace.getTraceString());
            BdpLogger.d("important_key_log", StringBuilderCache.release(sb));
        }
        final boolean mIsRemoteDebug = ((RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class)).getMIsRemoteDebug();
        this.k = true;
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId != null && (bindLaunchInfo = MiniAppLaunchInfoPool.getBindLaunchInfo(appId)) != null) {
            bindLaunchInfo.envReady(getAppContext().getAppInfo().getVersionCode());
        }
        this.e.LIZJ(new AbstractRunnableC482130Ioi() { // from class: X.0IoH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.f.mRealView.onEnvironmentReady(mIsRemoteDebug);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("show_environment_ready", "start_launch");
            }
        });
    }

    public void setHotLaunch(boolean z) {
        this.l = z;
    }

    public void setStartPageVerifyResult(C0IXY c0ixy) {
        this.f = c0ixy;
    }

    public void markTaskDone(String str) {
        this.e.LIZIZ(str);
    }

    public void postRun(AbstractRunnableC482130Ioi abstractRunnableC482130Ioi) {
        this.e.LIZJ(abstractRunnableC482130Ioi);
    }

    public void screenStateChange(int i) {
        BdpAppStatusListener bdpAppStatusListener = this.mAppStatusListener;
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onScreenStateChange(i);
        }
    }

    public void tryFinishApp(int i) {
        tryFinishApp(i, null, null);
    }

    public void waitRun(AbstractRunnableC482130Ioi abstractRunnableC482130Ioi) {
        this.e.LJ(abstractRunnableC482130Ioi);
    }

    public void forceFallbackToNotOnline(ErrorCodeEvent errorCodeEvent) {
        this.e.LJ(new C481970IoS(this, errorCodeEvent));
    }

    public void metaExpired(ErrorCodeEvent errorCodeEvent) {
        this.e.LJ(new C481920IoN(this, errorCodeEvent));
    }

    public void mismatchHost(ErrorCodeEvent errorCodeEvent) {
        this.e.LJ(new C481960IoR(this, errorCodeEvent));
    }

    public void noPermission(ErrorCodeEvent errorCodeEvent) {
        this.e.LJ(new C481980IoT(this, errorCodeEvent));
    }

    public void notOnline(ErrorCodeEvent errorCodeEvent) {
        this.e.LJ(new C481930IoO(this, errorCodeEvent));
    }

    public void showNotSupportView(ErrorCodeEvent errorCodeEvent) {
        this.e.LJ(new C481950IoQ(this, errorCodeEvent));
    }

    public void updateStartLaunchStatus(final boolean z) {
        this.e.LIZJ(new AbstractRunnableC482130Ioi() { // from class: X.0IoG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.f.mRealView.onStartLaunch(z);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("start_launch", "bind_view");
            }
        });
    }

    public void enableUpdateSnapShot(boolean z) {
        if (this.mAppStatusListener == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("key_enable_snap_shot", z);
        this.mAppStatusListener.onCustomEvent("enable_snap_shot", bundle);
    }

    public void onJsSdkLoaded(int i) {
        if (i == 1) {
            this.mLaunchProgress.LIZ(C481760Io7.LIZJ);
        } else {
            if (i != 2) {
                return;
            }
            this.mLaunchProgress.LIZ(C481760Io7.LIZLLL);
        }
    }

    public void postError(final String str) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("LaunchScheduler", str);
        }
        this.e.LIZJ(new AbstractRunnableC482130Ioi() { // from class: X.0Io9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.f.mRealView.postError(new ErrorCodeEvent(C0IZS.d, str, null, null));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("post_error", "bind_view");
            }
        });
    }

    public void setLightStatusBar(boolean z) {
        if (this.mAppStatusListener == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("key_enable_light_status_bar", z);
        this.mAppStatusListener.onCustomEvent("enable_light_status_bar", bundle);
    }

    public void setSavedScreenOrientation(int i) {
        if (this.mAppStatusListener == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("key_screen_orientation", i);
        this.mAppStatusListener.onCustomEvent("update_screen_orientation", bundle);
    }

    public LaunchScheduler(MiniAppContext miniAppContext) {
        super(miniAppContext);
        this.b = new AppLaunchScheduler(getAppContext());
        this.c = false;
        this.d = false;
        this.e = new C482140Ioj(getAppContext());
        this.g = "";
        this.i = -1L;
        this.j = -1L;
        this.k = false;
        this.l = false;
        this.n = "";
        this.p = 0L;
        this.mLaunchProgress = new C481740Io5();
    }

    public final void LIZ(ErrorCodeEvent errorCodeEvent) {
        BdpAppContextLogger log = getAppContext().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#requestAppInfoFail code=");
        sb.append(errorCodeEvent.getCode());
        sb.append(" msg=");
        sb.append(errorCodeEvent.getDetailMsg());
        log.e("LaunchScheduler", StringBuilderCache.release(sb));
        this.e.LJ(new C481940IoP(this, errorCodeEvent));
    }

    public void onFirstScreenPaint(final long j) {
        C481740Io5 c481740Io5 = this.mLaunchProgress;
        int i = C481760Io7.LJIIJJI;
        synchronized (c481740Io5) {
            c481740Io5.LIZ(i);
            C481820IoD c481820IoD = c481740Io5.f[i];
            long j2 = c481820IoD.LJ;
            if (j2 > 0) {
                c481820IoD.LJ = j2 + j;
            }
        }
        this.e.LIZJ(new AbstractRunnableC482130Ioi() { // from class: X.0IoJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.f.mRealView.onFirstScreenPaint(j);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("first_screen_paint", "start_launch");
            }
        });
    }

    public void requestAppInfoSuccess(final AppInfo appInfo) {
        this.mLaunchProgress.LIZ(C481760Io7.LJFF);
        this.e.LIZJ(new AbstractRunnableC482130Ioi() { // from class: X.0IoE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.f.mRealView.requestAppInfoSuccess(appInfo);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("request_meta_success", "start_launch");
            }
        });
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.trace("pre_hot");
        builder.nonCancel();
        builder.runnable(new Runnable() { // from class: X.0IoB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((PathService) this.a.getAppContext().getService(PathService.class)).preHot();
                ((FileService) this.a.getAppContext().getService(FileService.class)).allocUserDirSpace(0L);
            }
        });
        builder.start();
    }

    public final void updateMiniAppLaunchConfig(LaunchData launchData) {
        MiniAppLaunchConfig miniAppLaunchConfigConvert;
        if (launchData != null && (miniAppLaunchConfigConvert = MiniAppLaunchConfig.convert(launchData.bundleData)) != null) {
            ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).setMiniAppLaunchConfig(miniAppLaunchConfigConvert);
        } else {
            ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).setMiniAppLaunchConfig(MiniAppLaunchConfig.DEFAULT);
        }
        this.e.LIZJ(new AbstractRunnableC482130Ioi() { // from class: X.0IoL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.e.mRealView.onUpdateMiniAppLaunchConfig();
            }

            {
                super("update_launch_config", "start_launch");
            }
        });
    }

    public void beforeBackGround(int i) {
        BdpAppContextLogger log = getAppContext().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#beforeBackGround exitType=");
        sb.append(i);
        log.i("LaunchScheduler", StringBuilderCache.release(sb));
        ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getAnchorView().dismissBeforeExit(i);
        ((FavoriteGuideWidgetService) getAppContext().getService(FavoriteGuideWidgetService.class)).dismissAll();
        ((FavoriteGuideWidgetService) getAppContext().getService(FavoriteGuideWidgetService.class)).dismissAll();
    }

    public void onRenderProcessGone(Boolean bool) {
        if (!this.d) {
            if (isAtLeastLaunching()) {
                this.e.LIZJ(new AbstractRunnableC482130Ioi() { // from class: X.0Io8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LoadHelper.handleMiniProcessFail(this.e.getAppContext(), new ErrorCodeEvent(ErrorCode.WEBVIEW.ON_RENDER_PROCESS_GONE, "", null, null));
                    }

                    {
                        super("render_process_gone", "bind_view");
                    }
                });
            } else {
                MiniAppContext appContext = getAppContext();
                if (bool == null) {
                    ErrorCode.WEBVIEW webview = ErrorCode.WEBVIEW.ON_RENDER_PROCESS_GONE;
                    LoadHelper.monitorErrorEvent(appContext, webview.getCode(), webview.getDesc());
                } else {
                    ErrorCode.WEBVIEW webview2 = ErrorCode.WEBVIEW.ON_RENDER_PROCESS_GONE;
                    String code = webview2.getCode();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(webview2.getDesc());
                    sb.append(", didCrash: ");
                    sb.append(bool);
                    LoadHelper.monitorErrorEvent(appContext, code, StringBuilderCache.release(sb));
                }
                ProcessUtils.killCurrentMiniAppProcess();
                AppContextManager.finishAppContext(appContext, CameraPositionSearchWaitTime.DEFAULT);
            }
            this.d = true;
        }
    }

    public void onDOMReady(String pageUrl) {
        if (!this.c) {
            MpTimeLineReporterService mpTimeLineReporterService = (MpTimeLineReporterService) getAppContext().getService(MpTimeLineReporterService.class);
            mpTimeLineReporterService.onDomReady();
            this.mLaunchProgress.LIZ(C481760Io7.LJIIIZ);
            if (!"host".equals(getStartMode())) {
                BdpTask.Builder builder = new BdpTask.Builder();
                builder.runnable(new Runnable() { // from class: X.0Ips
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        PreloadEntryType.ReadyNextContext readyNextContext = PreloadEntryType.ReadyNextContext.INSTANCE;
                        String strCreatePreloadId = BdpPreloadTimelineUtil.createPreloadId(readyNextContext);
                        BdpPreloadTimelineUtil.preStartReadyNextContext(strCreatePreloadId);
                        Lazy<MiniAppContextCreator> lazy = MiniAppContextCreator.LIZ;
                        AppContextManager.preloadContext(C482860Ipt.LIZ(), strCreatePreloadId, readyNextContext.name, null);
                    }
                });
                builder.delayedMillis(PageSessionHandleDelay.DEFAULT);
                builder.start();
            }
            mpTimeLineReporterService.addPoint("dom_ready");
            ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getMiniAppView().showSplashAdIfCan();
            this.c = true;
        }
        AppLaunchScheduler appLaunchScheduler = this.b;
        appLaunchScheduler.getClass();
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        BdpAppContextLogger log = appLaunchScheduler.LIZ.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onDomReady pageUrl=");
        sb.append(pageUrl);
        log.i("AbsLaunchScheduler", StringBuilderCache.release(sb));
        ((AbsPkgSource) appLaunchScheduler.LIZ.getService(AbsPkgSource.class)).checkAppConfigPreloadRule(pageUrl);
        this.e.LIZJ(new AbstractRunnableC482130Ioi() { // from class: X.0IoF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.e.mRealView.onDOMReady();
            }

            {
                super("dom_ready", "start_launch");
            }
        });
    }

    public void startUpError(ErrorCodeEvent errorCodeEvent) {
        MiniAppMetaInfo miniAppMetaInfo;
        if (handleFallback()) {
            BdpLogger.e("LaunchScheduler", "requestMetaFailed: already fallback");
            return;
        }
        ErrorCode errorCode = errorCodeEvent.errorCode;
        if (errorCode == ErrorCode.META.INVALID_JS_SDK) {
            showNotSupportView(errorCodeEvent);
            return;
        }
        if (errorCode == ErrorCode.META.OFFLINE) {
            if (errorCodeEvent instanceof MetaInvalidEvent) {
                miniAppMetaInfo = ((MetaInvalidEvent) errorCodeEvent).metaInfo;
            } else {
                miniAppMetaInfo = null;
            }
            offline(errorCodeEvent, miniAppMetaInfo);
            return;
        }
        if (errorCode == ErrorCode.META.PERMISSION_DENY) {
            noPermission(errorCodeEvent);
            return;
        }
        if (errorCode == ErrorCode.META.HOST_MISMATCH) {
            mismatchHost(errorCodeEvent);
            return;
        }
        if (errorCode == ErrorCode.META.QRCODE_EXPIRED) {
            metaExpired(errorCodeEvent);
            return;
        }
        if (errorCode == ErrorCode.META.NOT_ONLINE) {
            notOnline(errorCodeEvent);
            return;
        }
        if (errorCode == ErrorCode.META.PARSE_DOWNLOAD_INFO_FAIL) {
            LIZ(errorCodeEvent);
            return;
        }
        if (errorCode == ErrorCode.META.FORCE_FALLBACK_TO_NOT_ONLINE) {
            forceFallbackToNotOnline(errorCodeEvent);
            return;
        }
        if (errorCode instanceof ErrorCode.META) {
            LIZ(errorCodeEvent);
            return;
        }
        BdpAppContextLogger log = getAppContext().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#miniAppDownloadInstallFail errCode=");
        sb.append(errorCodeEvent.errorCode);
        sb.append(" errMsg=");
        sb.append(errorCodeEvent.getDetailMsg());
        log.e("LaunchScheduler", StringBuilderCache.release(sb));
        this.e.LJ(new C482010IoW(this, errorCodeEvent));
    }

    public void onWebFirstInputDelay(long j, boolean z) {
        TTAppbrandView tTAppbrandView = this.mRealView;
        if (tTAppbrandView != null) {
            tTAppbrandView.onWebFirstInputDelay(j, z);
        }
    }

    public void onWebTimeToInteractive(long j, boolean z) {
        TTAppbrandView tTAppbrandView = this.mRealView;
        if (tTAppbrandView != null) {
            tTAppbrandView.onWebTimeToInteractive(j, z);
        }
    }

    public void onWebTotalBlockTime(long j, boolean z) {
        TTAppbrandView tTAppbrandView = this.mRealView;
        if (tTAppbrandView != null) {
            tTAppbrandView.onWebTotalBlockTime(j, z);
        }
    }

    public void bindView(final TTAppbrandView tTAppbrandView, final BdpAppStatusListener bdpAppStatusListener) {
        this.e.LIZJ(new AbstractRunnableC482130Ioi() { // from class: X.0Io6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BdpAppContextLogger log = this.g.getAppContext().getLog();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#bindView view=");
                sb.append(tTAppbrandView);
                log.i("LaunchScheduler", StringBuilderCache.release(sb));
                C481740Io5 c481740Io5 = this.g.mLaunchProgress;
                TTAppbrandView tTAppbrandView2 = tTAppbrandView;
                synchronized (c481740Io5) {
                    if (!c481740Io5.e && c481740Io5.a == null) {
                        c481740Io5.d = tTAppbrandView2;
                        BdpHandler bdpHandler = new BdpHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), c481740Io5);
                        QmiHandler.setName2(bdpHandler, "LaunchProgress_start_mHandler");
                        c481740Io5.a = bdpHandler;
                        c481740Io5.a.sendEmptyMessageDelayed(1001, 40L);
                    }
                }
                LaunchScheduler launchScheduler = this.g;
                launchScheduler.mRealView = tTAppbrandView;
                launchScheduler.mAppStatusListener = bdpAppStatusListener;
                ((MpTimeLineReporterService) launchScheduler.getAppContext().getService(MpTimeLineReporterService.class)).onActivityCreated();
            }
        });
    }

    public void offline(ErrorCodeEvent errorCodeEvent, MetaInfo metaInfo) {
        this.e.LJ(new C481990IoU(this, errorCodeEvent, metaInfo));
    }

    public void detectBlankView(AppbrandSinglePage appbrandSinglePage, boolean z) {
        if (this.f7416m == null) {
            this.f7416m = new WebViewBlankDetector();
        }
        this.f7416m.detectTopView(getAppContext(), appbrandSinglePage, this.k, this.l, z);
    }

    public void setFirstPageDomReadyTimestamp(long j, String str) {
        String str2;
        C0IXY startPageVerifyResult = getStartPageVerifyResult();
        if (startPageVerifyResult == null) {
            str2 = null;
        } else {
            str2 = startPageVerifyResult.LIZIZ;
        }
        if (this.j < 0 && TextUtils.equals(str, str2)) {
            this.j = j;
        }
    }

    public void enableContainerDrag(boolean z, boolean z2) {
        boolean z3;
        if (this.mAppStatusListener == null) {
            return;
        }
        boolean zIsFloatState = ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).isFloatState();
        Bundle bundle = new Bundle();
        if (z && !zIsFloatState) {
            z3 = true;
        } else {
            z3 = false;
        }
        bundle.putBoolean("key_enable_container_drag", z3);
        bundle.putBoolean("key_enable_full_screen_slide", z2);
        this.mAppStatusListener.onCustomEvent("enable_container_drag", bundle);
    }

    public void onFirstContentfulPaint(final long j, final boolean z) {
        C481740Io5 c481740Io5 = this.mLaunchProgress;
        int i = C481760Io7.LJIIJ;
        synchronized (c481740Io5) {
            c481740Io5.LIZ(i);
            C481820IoD c481820IoD = c481740Io5.f[i];
            long j2 = c481820IoD.LJ;
            if (j2 > 0) {
                c481820IoD.LJ = j2 + j;
            }
        }
        this.e.LIZJ(new AbstractRunnableC482130Ioi() { // from class: X.0IoI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.g.mRealView.onFirstContentfulPaint(j, z);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("first_contentful_paint", "start_launch");
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void stateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            notifyAppShow();
            UnisusCloudSyncService.RequestType requestType = UnisusCloudSyncService.RequestType.OPTIONAL;
            MiniAppCloudSync miniAppCloudSync = MiniAppCloudSync.INSTANCE;
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            MiniAppCloudSync.LJII(requestType, "appActive", true, -1);
            return;
        }
        if (event != Lifecycle.Event.ON_STOP) {
            return;
        }
        notifyAppHide();
        MiniAppSettingsHelper.updateSettings("activity_stop", false, true, BdpSdkSettingsOptV1AB.LIZ("upt_app_from_activity_stop"));
        UnisusCloudSyncService.RequestType requestType2 = UnisusCloudSyncService.RequestType.OPTIONAL;
        MiniAppCloudSync miniAppCloudSync2 = MiniAppCloudSync.INSTANCE;
        Intrinsics.checkNotNullParameter(requestType2, "requestType");
        MiniAppCloudSync.LJII(requestType2, "activity_stop", true, -1);
    }

    public synchronized boolean restartOnNewIntent(SchemaInfo schemaInfo, LaunchData launchData) {
        BdpAppContextLogger log = getAppContext().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#restartOnNewIntent schema=");
        sb.append(schemaInfo);
        log.i("LaunchScheduler", StringBuilderCache.release(sb));
        if (schemaInfo.isPreviewVersion()) {
            schemaInfo.setPushDebug(launchData.bundleData.getBoolean("isPushDebug", Boolean.FALSE));
        }
        updateMiniAppLaunchConfig(launchData);
        getAppContext().setSchemaInfo(schemaInfo);
        ((DiversionTool) getAppContext().getService(DiversionTool.class)).refreshData(getAppContext().getAppInfo());
        InnerEventHelper.mpSchemaAssess(getAppContext(), schemaInfo);
        MiniAppContext appContext = getAppContext();
        AppLaunchScheduler appLaunchScheduler = this.b;
        AppInfo appInfo = appContext.getAppInfo();
        if (appInfo == null) {
            appLaunchScheduler.getClass();
        } else {
            appLaunchScheduler.LIZJ().delayTask("addToRecentApps", new ALambdaS842S0100000_11(appInfo, 31));
        }
        this.b.LJIIL(schemaInfo, launchData);
        return true;
    }

    public void tryFinishApp(final int i, final ExitReason exitReason, final String str) {
        BdpPool.runOnMain(new Runnable() { // from class: X.0IoA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.d.beforeBackGround(i);
                if (exitReason != null) {
                    ((ExitReasonService) this.d.getAppContext().getService(ExitReasonService.class)).setExitReason(exitReason, str);
                }
                BdpAppStatusListener bdpAppStatusListener = this.d.mAppStatusListener;
                if (bdpAppStatusListener != null) {
                    bdpAppStatusListener.onAppExit(i);
                }
            }
        });
    }

    public boolean startLaunch(final SchemaInfo schemaInfo, LaunchData launchData, String str) {
        RouteType routeType;
        String str2;
        MiniAppFileDao fileDao;
        synchronized (this) {
            if (this.a > 0) {
                return false;
            }
            this.o = launchData.bundleData;
            this.n = launchData.routeId;
            this.a = 1;
            if (schemaInfo.isPreviewVersion()) {
                schemaInfo.setPushDebug(launchData.bundleData.getBoolean("isPushDebug", Boolean.FALSE));
            }
            BdpAppContextLogger log = getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#startLaunch (UniqueId:");
            sb.append(getAppContext().getUniqueId());
            sb.append(" from=");
            sb.append(str);
            sb.append(" schema=");
            sb.append(schemaInfo);
            log.i("LaunchScheduler", StringBuilderCache.release(sb));
            getAppContext().setSchemaInfo(schemaInfo);
            ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).bindBaseBundle();
            updateMiniAppLaunchConfig(launchData);
            long startTimestamp = launchData.getStartTimestamp();
            if (startTimestamp > 0) {
                ((PerformanceService) getAppContext().getService(PerformanceService.class)).getOrCreateTimingObj("clickApp").setStartTime(startTimestamp);
            }
            this.g = launchData.getStartMode();
            this.i = launchData.getStartTimestamp();
            boolean fromHistory = launchData.getFromHistory();
            PageTimeline pageTimeline = (PageTimeline) getAppContext().getService(PageTimeline.class);
            if (fromHistory) {
                routeType = RouteType.History.INSTANCE;
            } else {
                routeType = RouteType.ColdBoot.INSTANCE;
            }
            pageTimeline.startUpRouteEnv(routeType, launchData, schemaInfo, str);
            BdpPreloadTimelineUtil.sdkInitUsed(MiniAppBaseInit.getBaseInitPreloadId(), launchData.routeId);
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.trace("pre_hot_cp_sp");
            builder.nonCancel();
            builder.runnable(new Runnable() { // from class: X.0JNp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    JatoController.exeOnLaunch(this.b.getAppContext());
                    ((StorageService) this.b.getAppContext().getService(StorageService.class)).preHotStorage(StorageService.StorageType.Developer);
                    MiniAppCookieJar miniAppCookieJarWith = MiniAppCookieJar.Companion.with(this.b.getAppContext());
                    if (miniAppCookieJarWith != null) {
                        miniAppCookieJarWith.LIZIZ().getClass();
                        BdpLogger.i("MiniAppCookieStore", "preHotCookie");
                        Character[] chArr = C1280670jK2.LIZ;
                    }
                    if (JatoController.enableLaunchSceneBlockGc()) {
                        JatoController.startBlockGcForLaunch();
                        ((LaunchTaskOptService) this.b.getAppContext().getService(LaunchTaskOptService.class)).delayTask("stopBlockGcForLaunch", new AObjectS20S0000000_11(0));
                    }
                    HostProcessBridge.getUserInfo(this.b.getAppContext().getAppInfo().getAppId());
                    BdpTopApiOptPreloader.preloadClassesBySchemaInfo(this.b.getAppContext(), schemaInfo);
                    C488940Izh.LIZ.preload();
                    ((BdpApiPermissionService) PermissionUtils.LIZ.getValue()).preload();
                    JsbSafeChecker.Companion.LIZ(schemaInfo);
                }
            });
            builder.start();
            if (launchData.isCloudCleanPkg() && (fileDao = MiniAppSources.getFileDao(MiniAppSources.getFileDaoCacheId(schemaInfo))) != null) {
                fileDao.metaInfo.LJJIII = false;
            }
            AppLaunchScheduler appLaunchScheduler = this.b;
            String str3 = launchData.routeId;
            if (schemaInfo.isAnnieApp()) {
                appLaunchScheduler.LJFF(schemaInfo, str3);
            } else {
                appLaunchScheduler.LJI(schemaInfo, str3);
            }
            MiniAppVersionHelper miniAppVersionHelper = MiniAppVersionHelper.INSTANCE;
            AObjectS493S0100000_11 aObjectS493S0100000_11 = new AObjectS493S0100000_11(this, 0);
            miniAppVersionHelper.getClass();
            MiniAppVersionHelper.LIZIZ(schemaInfo, aObjectS493S0100000_11);
            ((LifeCycleManager) getAppContext().getService(LifeCycleManager.class)).notifyAppInfoInited();
            ((DeviceMonitorService) getAppContext().getService(DeviceMonitorService.class)).start();
            getAppContext().getService(PerfCollector.class);
            if (this.h == null) {
                BdpLogger.i("LaunchScheduler", "add permission listener");
                this.h = new OnRequestPermissionResultListener(getAppContext());
                ((BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class)).addPermissionResultListener(this.h);
            }
            long startUptime = launchData.getStartUptime();
            this.mLaunchProgress.g = startUptime;
            TimelineEventHelper timelineEventHelper = TimelineEventHelper.INSTANCE;
            MiniAppContext appContext = getAppContext();
            if (this.b.LJ() == null) {
                str2 = "micro_app";
            } else {
                str2 = "plugin_app";
            }
            timelineEventHelper.tlOpenSchema(appContext, str2, this.i, startUptime);
            InnerEventHelper.mpSchemaAssess(getAppContext(), schemaInfo);
            if (DebugUtil.DEBUG) {
                ((BdpLocalSettingsService) BdpManager.getInst().getService(BdpLocalSettingsService.class)).tipIfNotPreload(getAppContext().getCurrentActivity(), schemaInfo);
            }
            getAppContext().getLog().i("LaunchScheduler", "#startLaunch (finish)");
            this.a = 2;
            return true;
        }
    }

    public void onLargestContentfulPaint(long j, final boolean z, String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2;
        AppbrandSinglePage currentPage;
        String pageUrl;
        TTAppbrandView tTAppbrandView = this.mRealView;
        if (tTAppbrandView != null) {
            tTAppbrandView.onLargestContentfulPaint(j, z, str, jSONObject);
            if (z && ProcessUtils.isMiniAppProcess() && WebViewWarmUpHelper.getWarmupType() == 2) {
                InnerHostProcessBridge.notifyWarmUpWebView(2);
            }
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.onCPU();
            builder.nonCancel();
            builder.runnable(new Runnable() { // from class: X.0IYN
                @Override // java.lang.Runnable
                public final void run() {
                    AppbrandSinglePage currentPage2;
                    LaunchScheduler launchScheduler = this.a;
                    boolean z2 = z;
                    AppbrandViewWindowBase topNormalViewWindow = ((MiniAppViewService) launchScheduler.getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
                    if (topNormalViewWindow != null && (currentPage2 = topNormalViewWindow.getCurrentPage()) != null) {
                        ((SecurityCheckService) BdpManager.getInst().getService(SecurityCheckService.class)).requestSecurityRules(launchScheduler.getAppContext(), currentPage2, z2, true);
                    }
                }
            });
            builder.start();
            MiniAppView miniAppView = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getMiniAppView();
            miniAppView.setEnableSnapshot(true);
            miniAppView.updateSnapShot();
            long j2 = 0;
            if (this.p == 0) {
                long j3 = j - this.i;
                if (j3 > 0) {
                    j2 = j3;
                }
                this.p = j2;
            }
            if (z) {
                C477680IhX c477680IhX = RegulusManager.LIZ;
                RegulusManager.LIZLLL(getAppContext());
            }
            String appId = getAppContext().getAppInfo().getAppId();
            AppbrandViewWindowBase topNormalViewWindow = miniAppView.getViewWindowRoot().getTopNormalViewWindow();
            if (topNormalViewWindow != null) {
                currentPage = topNormalViewWindow.getCurrentPage();
            } else {
                currentPage = null;
            }
            String str2 = "";
            if (currentPage == null) {
                pageUrl = "";
            } else {
                pageUrl = currentPage.getPageUrl();
            }
            if (RegulusManager.LIZIZ().LIZ && RegulusManager.LIZIZ.get() == 1) {
                if (appId == null) {
                    appId = "";
                }
                RegulusManager.Timing timing = RegulusManager.Timing.LCP;
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("mpId", appId);
                if (pageUrl != null) {
                    str2 = pageUrl;
                }
                jSONObject3.put("pageUrl", str2);
                jSONObject3.put("isFirstPage", z);
                RegulusManager.LJI(appId, timing, jSONObject3);
            }
        }
        AppConfig appConfigCache = ((AbsPkgSource) getAppContext().getService(AbsPkgSource.class)).getAppConfigCache();
        if (appConfigCache != null && (jSONObject2 = appConfigCache.LIZJ().LIZ) != null && jSONObject2.length() != 0) {
            Event.Builder builder2 = Event.builder("mp_referrer_policy", getAppContext(), null, null);
            builder2.kv("policy", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            builder2.kv("apiName", "app.referrerPolicy");
            builder2.flush();
        }
    }
}
