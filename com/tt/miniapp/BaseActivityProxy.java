package com.tt.miniapp;

import X.C0DST;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.bdp.app.miniapp.launchcache.MiniAppPkgCleaner;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.language.LanguageUtils;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonEntity;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.appbase.service.protocol.shortcut.ShortcutService;
import com.bytedance.bdp.appbase.util.MiniAppSchemaParseHelper;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.backuppage.BdpBackupPageService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.AppbrandConstant;
import com.tt.miniapp.ad.context.AdContextService;
import com.tt.miniapp.ad.manager.MiniAppAdManager;
import com.tt.miniapp.backuppage.BackupPageActivity;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.AudioStatus;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.database.usagerecord.UsageRecordInfo;
import com.tt.miniapp.dialog.LoadHelper;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.event.ad.AdEventHelper;
import com.tt.miniapp.event.external.search.SearchEventHelper;
import com.tt.miniapp.event.origin.OriginHelper;
import com.tt.miniapp.favorite.FavoriteGuideWidgetService;
import com.tt.miniapp.game.DiversionTool;
import com.tt.miniapp.guide.RevisitGuideService;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.manager.DbManager;
import com.tt.miniapp.mvp.TTAppbrandView;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.preload.PreloadInfoRecorder;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import com.tt.miniapp.service.audiocross.AudioCrossServiceImpl;
import com.tt.miniapp.time.CustomizeTimer;
import com.tt.miniapp.userecord.UsedRecordContextService;
import com.tt.miniapp.view.LaunchLoadingView;
import com.tt.miniapphost.EventHelper;
import com.tt.miniapphost.IActivityProxy;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import com.tt.miniapphost.process.HostProcessBridge;
import com.tt.miniapphost.util.SchemaUtil;
import com.tt.miniapphost.util.TimeMeter;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class BaseActivityProxy implements IActivityProxy, TTAppbrandView, MiniAppAdManager.Callback {
    public MiniAppContext mAppContext;
    public TimeMeter mEntranceClickTimeMeter;
    public long mLaunchDuration;
    public LaunchLoadingView mLaunchLoadingView;
    public TimeMeter mLoadStartTime;
    public TimeMeter mOnActivityStartTime;
    public C0DST sandboxBalloon;
    public CustomizeTimer mLoadingViewShowTimes = new CustomizeTimer();
    public long mMicroAppStartShowTimes = 0;
    public boolean mHasActivityStoped = false;
    public CustomizeTimer mLaunchProfileTime = new CustomizeTimer();
    public boolean isShowingLoadingView = true;
    public boolean mIsActivityRecreate = false;
    public int stay1MinEventTaskId = 0;
    public String shortVideoSchema = null;

    public interface UnSupportCallback {
        void proceed();
    }

    private void notifyLoadProgress(int i) {
    }

    @Override // com.tt.miniapphost.IActivityProxy
    public long getLaunchDuration() {
        return this.mLaunchDuration;
    }

    public MiniAppContext getMiniAppContext() {
        return this.mAppContext;
    }

    @Override // com.tt.miniapp.ad.context.AdContext
    public BdpAppContext getAppContext() {
        return getMiniAppContext();
    }

    public Activity getActivity() {
        return getAppContext().getCurrentActivity();
    }

    public AdContextService getAdContextService() {
        return (AdContextService) getMiniAppContext().getService(AdContextService.class);
    }

    public LaunchScheduler getLaunchScheduler() {
        return (LaunchScheduler) getMiniAppContext().getService(LaunchScheduler.class);
    }

    @Override // com.tt.miniapphost.IActivityProxy
    public void onDestroy() {
        getAppContext().getLog().i("BaseActivityProxy", "#onDestroy");
    }

    @Override // com.tt.miniapphost.IActivityProxy
    public void onPause() {
        getAppContext().getLog().i("BaseActivityProxy", "#onPause");
        ((FavoriteGuideWidgetService) getMiniAppContext().getService(FavoriteGuideWidgetService.class)).dismissAll();
    }

    public void startReportStay1MinEventTask() {
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.runnable(new Runnable() { // from class: com.tt.miniapp.BaseActivityProxy.13
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                InnerEventHelper.mpStay1Min(BaseActivityProxy.this.mAppContext);
                BaseActivityProxy.this.startReportStay1MinEventTask();
            }
        });
        builder.delayedMillis(60000L);
        this.stay1MinEventTaskId = BdpPool.execute(builder.build());
    }

    public Integer getScreenOrientationFromAppConfig() {
        AppConfig appConfigCache = ((AbsPkgSource) getMiniAppContext().getService(AbsPkgSource.class)).getAppConfigCache();
        if (appConfigCache != null) {
            if ("portrait".equals(appConfigCache.getScreenOrientation())) {
                return 0;
            }
            return 1;
        }
        return null;
    }

    public void setActivityTaskDescription() {
        AppInfo appInfo = getMiniAppContext().getAppInfo();
        if (appInfo == null) {
            return;
        }
        String icon = appInfo.getIcon();
        final String appName = appInfo.getAppName();
        if (TextUtils.isEmpty(icon)) {
            setTaskDescription(null, appName);
        } else {
            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).getBitmap(icon, new BdpImageService.GetBitmapListener() { // from class: X.0Irh
                @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService.GetBitmapListener
                public final void consume(String str, Bitmap bitmap) {
                    this.LIZ.lambda$setActivityTaskDescription$0(appName, str, bitmap);
                }
            });
        }
    }

    @Override // com.tt.miniapphost.IActivityProxy
    public void onResume() {
        boolean z;
        getAppContext().getLog().i("BaseActivityProxy", "#onResume");
        ((ShortcutService) getMiniAppContext().getService(ShortcutService.class)).doResumeActivity();
        ForeBackgroundService foreBackgroundService = (ForeBackgroundService) getMiniAppContext().getService(ForeBackgroundService.class);
        AppInfo appInfo = getMiniAppContext().getAppInfo();
        MetaInfo metaInfo = appInfo.getMetaInfo();
        if (metaInfo != null && metaInfo.isSpecial) {
            z = true;
        } else {
            z = false;
        }
        InnerHostProcessBridge.updateJumpList(appInfo.getAppId(), getAppContext().getUniqueId(), true, false, z);
        if (!foreBackgroundService.isBackground()) {
            foreBackgroundService.resumeBackgroundOverLimitTimeStrategy();
            getAppContext().getLog().i("BaseActivityProxy", "#onResume (return: in foreground)");
            ((JsRuntimeService) getMiniAppContext().getService(JsRuntimeService.class)).sendMsgToJsCore("onBackFromFloatPage", "{}");
            return;
        }
        this.mAppContext.dispatchLifecycleEvent(Lifecycle.Event.ON_RESUME);
        foreBackgroundService.enterForeground();
        ((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).onShow();
        ((RevisitGuideService) this.mAppContext.getService(RevisitGuideService.class)).startTime();
        this.mOnActivityStartTime = TimeMeter.newAndStart();
        this.mLoadingViewShowTimes.begin();
        InnerEventHelper.mpEnter(getMiniAppContext());
        if (!this.isShowingLoadingView) {
            HostProcessBridge.onMiniAppStart(appInfo, false, getScreenOrientationFromAppConfig());
            ((UsedRecordContextService) this.mAppContext.getService(UsedRecordContextService.class)).onLaunchFinish(false);
            this.mMicroAppStartShowTimes = System.currentTimeMillis();
        }
        startReportStay1MinEventTask();
        if (appInfo.getSchemeInfo() != null && appInfo.getSchemeInfo().getSandboxMode() && getActivity() != null) {
            if (this.sandboxBalloon == null) {
                this.sandboxBalloon = new C0DST();
            }
            BdpPool.postMain(500L, new Runnable() { // from class: com.tt.miniapp.BaseActivityProxy.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws Resources.NotFoundException {
                    BaseActivityProxy baseActivityProxy = BaseActivityProxy.this;
                    baseActivityProxy.sandboxBalloon.LIZ(baseActivityProxy.getActivity());
                }
            });
        }
    }

    @Override // com.tt.miniapphost.IActivityProxy
    public void onStop() {
        getAppContext().getLog().i("BaseActivityProxy", "#onStop");
        if (((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).isFloatState()) {
            ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).screenStateChange(4);
        } else {
            ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).screenStateChange(5);
        }
        if (((ForeBackgroundService) getMiniAppContext().getService(ForeBackgroundService.class)).isBackground()) {
            getAppContext().getLog().i("BaseActivityProxy", "#onStop (return: in background)");
            return;
        }
        this.mAppContext.dispatchLifecycleEvent(Lifecycle.Event.ON_STOP);
        final int[] iArrEnterBackground = ((ForeBackgroundService) getMiniAppContext().getService(ForeBackgroundService.class)).enterBackground();
        ((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).onHide();
        final int videoAdPlayCount = getAdContextService().getVideoAdPlayCount();
        final int videoAdPlayFinishCount = getAdContextService().getVideoAdPlayFinishCount();
        getAdContextService().initAdCount();
        BdpPool.cancelTask(this.stay1MinEventTaskId);
        Event.Builder builder = Event.builder("mp_exit", getMiniAppContext(), null, null);
        builder.kv("event_source", InnerEventHelper.getCurrentRenderTypeParam(getAppContext()));
        builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: com.tt.miniapp.BaseActivityProxy.3
            @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
            public void lazyParams() {
                ExitReasonEntity exitReason = ((ExitReasonService) BaseActivityProxy.this.getMiniAppContext().getService(ExitReasonService.class)).getExitReason();
                JSONObject jSONObjectSafeToJsonObj = JsonUtils.safeToJsonObj(BaseActivityProxy.this.getAppContext().getAppInfo().getBdpLog());
                kv("block_gid", ((DiversionTool) BaseActivityProxy.this.getMiniAppContext().getService(DiversionTool.class)).getBlockGid());
                kv("page_path", ((MiniAppViewService) BaseActivityProxy.this.getMiniAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPageUrl());
                kv("exit_type", exitReason.getExitReason().getValue());
                kv("sub_exit_type", exitReason.getSubExitReason());
                kv("launch_type", BaseActivityProxy.this.getMiniAppContext().getAppInfo().getLaunchType());
                kv("duration", Long.valueOf(TimeMeter.stop(BaseActivityProxy.this.mOnActivityStartTime)));
                kv("load_state", ((LoadStateManager) BaseActivityProxy.this.getMiniAppContext().getService(LoadStateManager.class)).getLoadState());
                kv("progress", Integer.valueOf(BaseActivityProxy.this.getLaunchScheduler().getLaunchProgress()));
                kv("enter_background_count", Integer.valueOf(iArrEnterBackground[0]));
                kv("last_foreground_duration", Integer.valueOf(iArrEnterBackground[1]));
                kv("bonus_ad_play_cnt", Integer.valueOf(videoAdPlayCount));
                kv("bonus_ad_play_finish_cnt", Integer.valueOf(videoAdPlayFinishCount));
                kv("search_params", BaseActivityProxy.this.getMiniAppContext().getAppInfo().getSchemeInfo().getCustomField("bdp_log"));
                kv("is_warm_boot", Integer.valueOf(BaseActivityProxy.this.getLaunchScheduler().isHotLaunch() ? 1 : 0));
                kv("recent_lcp_duration", Long.valueOf(BaseActivityProxy.this.getLaunchScheduler().getRecentLaunchLcpDuration()));
                kv("is_dynamic_url", jSONObjectSafeToJsonObj.optString("is_dynamic_url"));
                addKVJsonObject(((OriginHelper) BaseActivityProxy.this.getMiniAppContext().getService(OriginHelper.class)).getOriginJson());
                kv("is_outer", SchemaUtil.getIsOuter(BaseActivityProxy.this.getMiniAppContext().getAppInfo().getSchemeInfo()));
            }
        });
        builder.flush();
        AppInfo appInfo = getMiniAppContext().getAppInfo();
        SearchEventHelper.stayPageEvent(this.mAppContext, false);
        AdEventHelper.INSTANCE.stayPageEvent(this.mAppContext.getAppInfo().getSchemeInfo(), this.mMicroAppStartShowTimes);
        this.mHasActivityStoped = true;
        HostProcessBridge.onMiniAppStop(appInfo, false, getScreenOrientationFromAppConfig(), ((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).getStopReason());
        recordMiniAppUsage(appInfo, this.mMicroAppStartShowTimes);
        ((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).setStopReason("");
        ((RevisitGuideService) getMiniAppContext().getService(RevisitGuideService.class)).stopTime();
        AudioStatus audioStatus = new AudioStatus();
        audioStatus.forBackGround = Boolean.TRUE;
        audioStatus.componentId = "background";
        ((AudioCrossServiceImpl) getMiniAppContext().getService(AudioCrossServiceImpl.class)).sendAudioStatus(audioStatus);
        AppBrandMonitor.flush();
        BdpLogger.flush();
    }

    @Override // com.tt.miniapp.mvp.TTAppbrandView
    public void notOnline(ErrorCodeEvent errorCodeEvent) {
        onLaunchFail("not_online", AppbrandConstant.OpenApi.getInst().getAppOfflineUrl(), errorCodeEvent);
    }

    private void runOnUIThreadQuickly(Runnable runnable) {
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onMain();
        builder.head();
        builder.runnable(runnable);
        builder.start();
    }

    @Override // com.tt.miniapp.mvp.TTAppbrandView
    public void forceFallbackToNotOnline(ErrorCodeEvent errorCodeEvent) {
        onLaunchFail("force_fallback_to_not_online", AppbrandConstant.OpenApi.getInst().getSYSTEMDOWN(), errorCodeEvent);
        BdpPool.runOnAsyncIfMain(new Runnable() { // from class: com.tt.miniapp.BaseActivityProxy.10
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (BaseActivityProxy.this.mAppContext.getAppInfo().getAppId() != null) {
                        MiniAppPkgCleaner.cleanMiniAppCache(BaseActivityProxy.this.mAppContext.getApplicationContext(), BaseActivityProxy.this.mAppContext.getAppInfo().getAppId());
                    }
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.BaseActivityProxy$10", "ru", "java/io/IOException", ProfileManager.VERSION);
                    BdpLogger.e("BaseActivityProxy", e);
                }
            }
        });
    }

    public BaseActivityProxy(MiniAppContext miniAppContext) {
        this.mAppContext = miniAppContext;
    }

    private boolean isHandledAppDisablePage(SchemaInfo schemaInfo) {
        Activity activity = getActivity();
        if (activity != null && schemaInfo != null) {
            return ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).handleAppDisablePage(getAppContext(), activity, schemaInfo.toSchema());
        }
        return false;
    }

    private void reportInitResult(SchemaInfo schemaInfo) {
        long totalDuration = ((LoadStateManager) getMiniAppContext().getService(LoadStateManager.class)).getTotalDuration();
        String appId = schemaInfo.getAppId();
        String launchFrom = schemaInfo.getLaunchFrom();
        String scene = schemaInfo.getScene();
        MiniAppSchemaParseHelper.INSTANCE.getClass();
        EventHelper.mpInitResult(schemaInfo, appId, launchFrom, scene, schemaInfo.getCustomField("sub_scene"), totalDuration, "success", "success");
    }

    @Override // com.tt.miniapp.mvp.TTAppbrandView
    public void requestAppInfoSuccess(AppInfo appInfo) {
        Integer numValueOf;
        MetaInfo metaInfo = appInfo.getMetaInfo();
        BdpAppContextLogger log = getMiniAppContext().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#requestAppInfoSuccess fromType=");
        if (metaInfo == null) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(metaInfo.fromType);
        }
        sb.append(numValueOf);
        log.i("BaseActivityProxy", StringBuilderCache.release(sb));
        setActivityTaskDescription();
    }

    private void initMpValOnCreate(LaunchData launchData) {
        this.mIsActivityRecreate = launchData.getFromHistory();
        this.mLaunchProfileTime.begin(launchData.getStartUptime());
        long entranceClickUptime = launchData.getEntranceClickUptime();
        MpTimeLineReporterService mpTimeLineReporterService = (MpTimeLineReporterService) getMiniAppContext().getService(MpTimeLineReporterService.class);
        mpTimeLineReporterService.addPoint("activity_on_create_begin", new Callable<JSONObject>() { // from class: com.tt.miniapp.BaseActivityProxy.1
            @Override // java.util.concurrent.Callable
            public JSONObject call() {
                MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
                extraBuilder.kv("start_type", Integer.valueOf(BaseActivityProxy.this.mIsActivityRecreate ? 1 : 0));
                return extraBuilder.build();
            }
        });
        mpTimeLineReporterService.addPoint("start_activity", launchData.getStartActivityTs(), launchData.getStartActivityCpuTime(), null);
        mpTimeLineReporterService.onStartActivity();
        PreloadInfoRecorder.updatePreloadRecord(getMiniAppContext(), getLaunchScheduler().getMpOpenSchemaTimeStamp());
        this.mEntranceClickTimeMeter = TimeMeter.newAndStart(entranceClickUptime);
        ((LoadStateManager) getMiniAppContext().getService(LoadStateManager.class)).setLaunchProfileTime(this.mLaunchProfileTime);
        ((LoadStateManager) getMiniAppContext().getService(LoadStateManager.class)).setEntranceClickMeterTime(this.mEntranceClickTimeMeter);
    }

    @Override // com.tt.miniapp.mvp.TTAppbrandView
    public void metaExpired(final ErrorCodeEvent errorCodeEvent) {
        getAppContext().getLog().i("BaseActivityProxy", "#metaExpired");
        InnerEventHelper.mpLoadResult(getMiniAppContext(), errorCodeEvent, TimeMeter.stop(this.mLoadStartTime), "qr_code_expired", this.mLaunchProfileTime.getTime(), TimeMeter.stop(this.mEntranceClickTimeMeter), this.mHasActivityStoped, this.mIsActivityRecreate);
        SearchEventHelper.loadDetailEvent(this.mAppContext, false, false, TimeMeter.stop(this.mLoadStartTime), 0, SearchEventHelper.failReasonClient("qr_code_expired"));
        MiniAppContext miniAppContext = this.mAppContext;
        ErrorCode.META meta = ErrorCode.META.QRCODE_EXPIRED;
        LoadHelper.monitorErrorEvent(miniAppContext, meta.getCode(), meta.getDesc());
        runOnUIThreadQuickly(new Runnable() { // from class: com.tt.miniapp.BaseActivityProxy.9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LoadHelper.handleMiniProcessFail(BaseActivityProxy.this.getMiniAppContext(), errorCodeEvent);
            }
        });
    }

    @Override // com.tt.miniapp.mvp.TTAppbrandView
    public void mismatchHost(ErrorCodeEvent errorCodeEvent) {
        getAppContext().getLog().e("BaseActivityProxy", "#mismatchHost");
        InnerEventHelper.mpLoadResult(getMiniAppContext(), errorCodeEvent, TimeMeter.stop(this.mLoadStartTime), "mismatch_host", this.mLaunchProfileTime.getTime(), TimeMeter.stop(this.mEntranceClickTimeMeter), this.mHasActivityStoped, this.mIsActivityRecreate);
        MiniAppContext miniAppContext = this.mAppContext;
        ErrorCode.META meta = ErrorCode.META.HOST_MISMATCH;
        LoadHelper.monitorErrorEvent(miniAppContext, meta.getCode(), meta.getDesc());
        showUnSupportView(getMiniAppContext().getAppInfo().getSchemeInfo().toSchema(), new UnSupportCallback() { // from class: com.tt.miniapp.BaseActivityProxy.8
            @Override // com.tt.miniapp.BaseActivityProxy.UnSupportCallback
            public void proceed() {
                if (BaseActivityProxy.this.getActivity() != null) {
                    ((LaunchScheduler) BaseActivityProxy.this.getMiniAppContext().getService(LaunchScheduler.class)).tryFinishApp(1000, ExitReason.LAUNCH_ERROR, "mismatch_host");
                }
            }
        });
    }

    @Override // com.tt.miniapp.mvp.TTAppbrandView
    public void noPermission(final ErrorCodeEvent errorCodeEvent) {
        getAppContext().getLog().e("BaseActivityProxy", "#noPermission");
        InnerEventHelper.mpLoadResult(getMiniAppContext(), errorCodeEvent, TimeMeter.stop(this.mLoadStartTime), "no_permission", this.mLaunchProfileTime.getTime(), TimeMeter.stop(this.mEntranceClickTimeMeter), this.mHasActivityStoped, this.mIsActivityRecreate);
        SearchEventHelper.loadDetailEvent(this.mAppContext, false, false, TimeMeter.stop(this.mLoadStartTime), 0, SearchEventHelper.failReasonClient("no_permission"));
        MiniAppContext miniAppContext = this.mAppContext;
        ErrorCode.META meta = ErrorCode.META.PERMISSION_DENY;
        LoadHelper.monitorErrorEvent(miniAppContext, meta.getCode(), meta.getDesc());
        runOnUIThreadQuickly(new Runnable() { // from class: com.tt.miniapp.BaseActivityProxy.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LoadHelper.handleMiniProcessFail(BaseActivityProxy.this.getMiniAppContext(), errorCodeEvent);
            }
        });
    }

    @Override // com.tt.miniapp.mvp.TTAppbrandView
    public void showNotSupportView(ErrorCodeEvent errorCodeEvent) {
        getAppContext().getLog().e("BaseActivityProxy", "#showNotSupportView");
        InnerEventHelper.mpLoadResult(getMiniAppContext(), errorCodeEvent, TimeMeter.stop(this.mLoadStartTime), "old_js_sdk", this.mLaunchProfileTime.getTime(), TimeMeter.stop(this.mEntranceClickTimeMeter), this.mHasActivityStoped, this.mIsActivityRecreate);
        AppInfo appInfo = getMiniAppContext().getAppInfo();
        SearchEventHelper.loadDetailEvent(this.mAppContext, false, false, TimeMeter.stop(this.mLoadStartTime), 0, SearchEventHelper.failReasonClient("old_js_sdk"));
        MiniAppContext miniAppContext = this.mAppContext;
        ErrorCode.META meta = ErrorCode.META.JSON_ERROR;
        LoadHelper.monitorErrorEvent(miniAppContext, meta.getCode(), meta.getDesc());
        SchemaInfo schemeInfo = appInfo.getSchemeInfo();
        if (this.mAppContext.getAppInfo().isLiveInteractTool()) {
            LoadHelper.handleMiniProcessFail(this.mAppContext, errorCodeEvent, true);
        } else {
            showUnSupportView(schemeInfo.toSchema(), new UnSupportCallback() { // from class: com.tt.miniapp.BaseActivityProxy.7
                @Override // com.tt.miniapp.BaseActivityProxy.UnSupportCallback
                public void proceed() {
                    if (BaseActivityProxy.this.getActivity() != null) {
                        ((LaunchScheduler) BaseActivityProxy.this.getMiniAppContext().getService(LaunchScheduler.class)).tryFinishApp(1000, ExitReason.LAUNCH_ERROR, "unsupported");
                    }
                }
            });
        }
    }

    @Override // com.tt.miniapp.mvp.TTAppbrandView
    public void miniAppDownloadInstallFail(ErrorCodeEvent errorCodeEvent) {
        BdpAppContextLogger log = this.mAppContext.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#miniAppDownloadInstallFail errCode=");
        sb.append(errorCodeEvent.getCode());
        sb.append(" errMsg=");
        sb.append(errorCodeEvent.getDetailMsg());
        log.e("BaseActivityProxy", StringBuilderCache.release(sb), new Throwable("stack"));
        updateProgressTv(8, 0);
        InnerEventHelper.mpLoadResult(getMiniAppContext(), errorCodeEvent, TimeMeter.stop(this.mLoadStartTime), "download_fail", this.mLaunchProfileTime.getTime(), TimeMeter.stop(this.mEntranceClickTimeMeter), this.mHasActivityStoped, this.mIsActivityRecreate);
        if (!isHandledAppDisablePage(getMiniAppContext().getAppInfo().getSchemeInfo())) {
            LoadHelper.handleMiniProcessFail(getMiniAppContext(), errorCodeEvent);
        } else {
            if (getActivity() == null) {
                return;
            }
            ((LaunchScheduler) getMiniAppContext().getService(LaunchScheduler.class)).tryFinishApp(1000, ExitReason.LAUNCH_ERROR, "download pkg fail");
        }
    }

    @Override // com.tt.miniapp.mvp.TTAppbrandView
    public void requestAppInfoFail(final ErrorCodeEvent errorCodeEvent) {
        BdpAppContextLogger log = this.mAppContext.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#requestAppInfoFail errCode=");
        sb.append(errorCodeEvent.getCode());
        sb.append(" errMsg=");
        sb.append(errorCodeEvent.getDetailMsg());
        log.e("BaseActivityProxy", StringBuilderCache.release(sb), new Throwable("stack"));
        InnerEventHelper.mpLoadResult(getMiniAppContext(), errorCodeEvent, TimeMeter.stop(this.mLoadStartTime), "meta_request_fail", this.mLaunchProfileTime.getTime(), TimeMeter.stop(this.mEntranceClickTimeMeter), this.mHasActivityStoped, this.mIsActivityRecreate);
        SearchEventHelper.loadDetailEvent(this.mAppContext, false, false, TimeMeter.stop(this.mLoadStartTime), 0, SearchEventHelper.failReasonClient("meta_request_fail"));
        if (!isHandledAppDisablePage(getMiniAppContext().getAppInfo().getSchemeInfo())) {
            runOnUIThreadQuickly(new Runnable() { // from class: com.tt.miniapp.BaseActivityProxy.12
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LoadHelper.handleMiniProcessFail(BaseActivityProxy.this.getMiniAppContext(), errorCodeEvent);
                }
            });
        } else {
            if (getActivity() == null) {
                return;
            }
            ((LaunchScheduler) getMiniAppContext().getService(LaunchScheduler.class)).tryFinishApp(1000, ExitReason.LAUNCH_ERROR, "request meta fail");
        }
    }

    private void setTaskDescription(final Bitmap bitmap, final String str) {
        BdpPool.runOnMain(getAppContext(), new Runnable() { // from class: com.tt.miniapp.BaseActivityProxy.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ActivityManager.TaskDescription taskDescription;
                if (bitmap == null) {
                    taskDescription = new ActivityManager.TaskDescription(str);
                } else {
                    taskDescription = new ActivityManager.TaskDescription(str, bitmap);
                }
                Activity currentActivity = BaseActivityProxy.this.getAppContext().getCurrentActivity();
                if (currentActivity != null) {
                    currentActivity.setTaskDescription(taskDescription);
                }
            }
        });
    }

    public void updateProgressTv(int i, int i2) {
        if (this.isShowingLoadingView && i == 0) {
            notifyLoadProgress(i2);
        }
    }

    public static void recordMiniAppUsage(final AppInfo appInfo, final long j) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("BaseActivityProxy", "appid = ", appInfo.getAppId(), "starttime = ", Long.valueOf(j));
        }
        BdpPool.postIOQuickly(new Runnable() { // from class: com.tt.miniapp.BaseActivityProxy.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                String customField;
                if (BdpBaseApp.getApplication() == null) {
                    BdpLogger.e("BaseActivityProxy", "recordMiniappUsage context == null");
                    return;
                }
                if (TextUtils.isEmpty(appInfo.getAppId())) {
                    return;
                }
                UsageRecordInfo usageRecordInfo = new UsageRecordInfo();
                usageRecordInfo.appID = appInfo.getAppId();
                usageRecordInfo.scene = appInfo.getScene();
                MiniAppSchemaParseHelper miniAppSchemaParseHelper = MiniAppSchemaParseHelper.INSTANCE;
                SchemaInfo schemeInfo = appInfo.getSchemeInfo();
                miniAppSchemaParseHelper.getClass();
                if (schemeInfo != null) {
                    customField = schemeInfo.getCustomField("sub_scene");
                } else {
                    customField = null;
                }
                usageRecordInfo.subScene = customField;
                long jCurrentTimeMillis = 0;
                if (j != 0) {
                    jCurrentTimeMillis = System.currentTimeMillis() - j;
                }
                usageRecordInfo.duration = Long.valueOf(jCurrentTimeMillis);
                usageRecordInfo.startTime = Long.valueOf(j);
                DbManager.getInstance().mUsageRecordDao.insert(usageRecordInfo);
            }
        });
    }

    @Override // com.tt.miniapphost.IActivityProxy
    public void onCreate(SchemaInfo schemaInfo, LaunchData launchData) {
        BdpAppContextLogger log = this.mAppContext.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onCreate showLoading=");
        sb.append(this.isShowingLoadingView);
        log.i("BaseActivityProxy", StringBuilderCache.release(sb));
        this.mLoadStartTime = TimeMeter.newAndStart();
        ((LoadStateManager) getMiniAppContext().getService(LoadStateManager.class)).setLoadStartTime(this.mLoadStartTime);
        initMpValOnCreate(launchData);
        reportInitResult(schemaInfo);
    }

    @Override // com.tt.miniapphost.IActivityProxy
    public void onStartActivityForResult(Intent intent, int i) {
        BdpAppContextLogger log = getAppContext().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onStartActivityForResult requestCode=");
        sb.append(i);
        sb.append(" intent=");
        sb.append(intent);
        log.i("BaseActivityProxy", StringBuilderCache.release(sb));
        ((ForeBackgroundService) getMiniAppContext().getService(ForeBackgroundService.class)).pauseBackgroundOverLimitTimeStrategy();
    }

    private void showUnSupportView(String str, UnSupportCallback unSupportCallback) {
        Activity activity = getActivity();
        if (activity == null || TextUtils.isEmpty(str) || !((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).handleAppDisablePage(getAppContext(), activity, str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://developer.toutiao.com/unsupported?");
            sb.append(LanguageUtils.appendLanguageQueryParam(BdpBaseApp.getApplication()));
            String strRelease = StringBuilderCache.release(sb);
            Intent intent = new Intent(activity, (Class<?>) BackupPageActivity.class);
            intent.putExtra("key_unique_id", this.mAppContext.getUniqueId());
            intent.putExtra("key_url", strRelease);
            if (activity != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
            }
        }
        unSupportCallback.proceed();
    }

    public void initForShortVideo(Intent intent, MetaInfo metaInfo) {
        String str = this.shortVideoSchema;
        if (str != null) {
            intent.putExtra("key_schema", str);
            return;
        }
        if (metaInfo != null) {
            StringBuilder sb = new StringBuilder();
            try {
                sb.append("appId=");
                sb.append(metaInfo.appId);
                sb.append("&scene=");
                sb.append(BuiltinFetcher.BUILTIN_DIR);
                JSONArray jSONArray = metaInfo.category;
                if (jSONArray != null && jSONArray.length() != 0) {
                    sb.append("&industry=");
                    sb.append(URLEncoder.encode(jSONArray.toString(), "UTF-8"));
                }
                sb.append("&isShortVideoIndustry=");
                sb.append(metaInfo.isShortVideoIndustry);
                sb.append("&aid=");
                sb.append(((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getAppId());
                if (metaInfo.versionState() != 0) {
                    sb.append("&version_state=");
                    sb.append(metaInfo.versionState());
                }
                sb.append("&isHighRisk=");
                sb.append(metaInfo.isVideoIndustryHighRisk);
                sb.append("&groupId=");
                sb.append(metaInfo.ttId);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.BaseActivityProxy", "initForShortVideo", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("BaseActivityProxy", e);
            }
            String string = sb.toString();
            this.shortVideoSchema = string;
            intent.putExtra("key_schema", string);
        }
    }

    @Override // com.tt.miniapp.mvp.TTAppbrandView
    public void offline(ErrorCodeEvent errorCodeEvent, MetaInfo metaInfo) {
        getAppContext().getLog().e("BaseActivityProxy", "#offline");
        AppInfo appInfo = getMiniAppContext().getAppInfo();
        InnerEventHelper.mpLoadResult(getMiniAppContext(), errorCodeEvent, TimeMeter.stop(this.mLoadStartTime), "mp_offline", this.mLaunchProfileTime.getTime(), TimeMeter.stop(this.mEntranceClickTimeMeter), this.mHasActivityStoped, this.mIsActivityRecreate);
        SearchEventHelper.loadDetailEvent(this.mAppContext, false, false, TimeMeter.stop(this.mLoadStartTime), 0, SearchEventHelper.failReasonClient("mp_offline"));
        MiniAppContext miniAppContext = this.mAppContext;
        ErrorCode.META meta = ErrorCode.META.OFFLINE;
        LoadHelper.monitorErrorEvent(miniAppContext, meta.getCode(), meta.getDesc());
        if (this.mAppContext.getAppInfo().isLiveInteractTool()) {
            LoadHelper.handleMiniProcessFail(this.mAppContext, errorCodeEvent, true);
            return;
        }
        Activity activity = getActivity();
        if (activity != null) {
            SchemaInfo schemeInfo = appInfo.getSchemeInfo();
            if (!isHandledAppDisablePage(schemeInfo)) {
                if (!((BdpBackupPageService) BdpManager.getInst().getService(BdpBackupPageService.class)).jumpToBackupPage(schemeInfo, ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle())) {
                    Intent intent = new Intent(activity, (Class<?>) BackupPageActivity.class);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(AppbrandConstant.OpenApi.getInst().getOFFLINE_URL());
                    sb.append("?");
                    sb.append(LanguageUtils.appendLanguageQueryParam(BdpBaseApp.getApplication()));
                    intent.putExtra("key_url", StringBuilderCache.release(sb));
                    intent.putExtra("key_unique_id", this.mAppContext.getUniqueId());
                    initForShortVideo(intent, metaInfo);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                    return;
                }
                ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).tryFinishApp(1000, ExitReason.LAUNCH_ERROR, BuiltinFetcher.BUILTIN_DIR);
                return;
            }
            ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).tryFinishApp(1000, ExitReason.LAUNCH_ERROR, BuiltinFetcher.BUILTIN_DIR);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setActivityTaskDescription$0(String str, String str2, Bitmap bitmap) {
        setTaskDescription(bitmap, str);
    }

    @Override // com.tt.miniapphost.IActivityProxy
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("BaseActivityProxy", "requestCode", Integer.valueOf(i));
        }
        BdpLogger.logOrToast("BaseActivityProxy", "please use AuthorizeManager.requestSystemPermission()");
    }

    private void onLaunchFail(String str, String str2, final ErrorCodeEvent errorCodeEvent) {
        BdpAppContextLogger log = getAppContext().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onLaunchFail type=");
        sb.append(str);
        sb.append(" backupHintUrl=");
        sb.append(str2);
        sb.append(" errCode=");
        sb.append(errorCodeEvent.getCode());
        sb.append(" errDesc=");
        sb.append(errorCodeEvent.getDetailMsg());
        log.e("BaseActivityProxy", StringBuilderCache.release(sb));
        InnerEventHelper.mpLoadResult(getMiniAppContext(), errorCodeEvent, TimeMeter.stop(this.mLoadStartTime), str, this.mLaunchProfileTime.getTime(), TimeMeter.stop(this.mEntranceClickTimeMeter), this.mHasActivityStoped, this.mIsActivityRecreate);
        SearchEventHelper.loadDetailEvent(this.mAppContext, false, false, TimeMeter.stop(this.mLoadStartTime), 0, SearchEventHelper.failReasonClient(str));
        LoadHelper.monitorErrorEvent(this.mAppContext, errorCodeEvent.getOldCode(), errorCodeEvent.getDetailMsg());
        if (!TextUtils.isEmpty(str2) && !this.mAppContext.getAppInfo().isLiveInteractTool()) {
            Activity activity = getActivity();
            if (activity == null) {
                return;
            }
            if (!isHandledAppDisablePage(getMiniAppContext().getAppInfo().getSchemeInfo())) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str2);
                sb2.append("?");
                sb2.append(LanguageUtils.appendLanguageQueryParam(BdpBaseApp.getApplication()));
                String strRelease = StringBuilderCache.release(sb2);
                Intent intent = new Intent(activity, (Class<?>) BackupPageActivity.class);
                intent.putExtra("key_unique_id", this.mAppContext.getUniqueId());
                intent.putExtra("key_url", strRelease);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
            }
            ((LaunchScheduler) getMiniAppContext().getService(LaunchScheduler.class)).tryFinishApp(1000, ExitReason.LAUNCH_ERROR, str);
            return;
        }
        runOnUIThreadQuickly(new Runnable() { // from class: com.tt.miniapp.BaseActivityProxy.11
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LoadHelper.handleMiniProcessFail(BaseActivityProxy.this.getMiniAppContext(), errorCodeEvent);
            }
        });
    }
}
