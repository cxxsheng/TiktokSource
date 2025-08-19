package com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice;

import X.C0IZB;
import X.C0IZC;
import X.C0IZD;
import X.C0IZH;
import X.C0IZJ;
import X.C0J9U;
import X.C481550Inm;
import X.C482310Ip0;
import X.C483820IrR;
import X.C484670Iso;
import X.C486640Ivz;
import X.InterfaceC482100Iof;
import X.InterfaceC482120Ioh;
import X.RunnableC485330Its;
import Y.ACallableS3S1000000_11;
import Y.ARunnableS347S0100000_11;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.byted.mgl.minigame.merge.interaction.InteractionGameLaunchScheduler;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICertainCall;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.base.helper.MiniAppVersionHelper;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.app.miniapp.business.autotest.contextservice.AutoTestManager;
import com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.FavoriteGuideWidget;
import com.bytedance.minigame.merge.app.miniapp.business.lifecycle.contextservice.LifeCycleManager;
import com.bytedance.minigame.merge.app.minigame.basic.util.MinigameMemoryDialogManager;
import com.bytedance.minigame.merge.appbase.base.language.LocaleManager;
import com.bytedance.minigame.merge.appbase.base.language.LocaleUtils;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.appbase.core.GameAppInfo;
import com.bytedance.minigame.merge.appbase.history.BdpAppHistoryService;
import com.bytedance.minigame.merge.appbase.interaction.util.InteractionSdkKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.base.file.transfer.WebGLUserDirTransferManager;
import com.minigame.merge.miniapp.debug.PerformanceService;
import com.minigame.merge.miniapp.fold.service.IMglFoldScreenService;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayCardService;
import com.minigame.merge.miniapp.launchschedule.subschedule.MiniGameLaunchScheduler;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastService;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.report.TimeLogger;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.SafeBundle;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.monitor.DeviceMonitorService;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class LaunchScheduler extends ContextService<C484670Iso> {
    public boolean isRenderProcessGone;
    public volatile boolean isRestartReady;
    public BdpAppStatusListener mAppStatusListener;
    public boolean mFirstFrame;
    public SafeBundle mLaunchBundleData;
    public final LaunchProgress mLaunchProgress;
    public LaunchTaskQueue mLaunchTaskQueue;
    public int mProgress;
    public InterfaceC482120Ioh mRealView;
    public String mStartMode;
    public volatile int mState;
    public InterfaceC482100Iof mSubScheduler;
    public String realStartPage;
    public Integer startPageRenderType;

    public void enableHotRestartReady() {
        this.isRestartReady = true;
    }

    public void unbind() {
        this.mAppStatusListener = null;
    }

    public SafeBundle getLaunchBundleData() {
        return this.mLaunchBundleData;
    }

    public String getRealStartPage() {
        return this.realStartPage;
    }

    public String getStartMode() {
        return this.mStartMode;
    }

    public Integer getStartPageRenderType() {
        return this.startPageRenderType;
    }

    public ArrayMap<String, Long> getDurationForOpen() {
        return this.mLaunchProgress.getDurationForOpen();
    }

    public int getLaunchProgress() {
        return this.mLaunchProgress.getProgress();
    }

    public boolean isAtLeastLaunching() {
        if (this.mState >= 1) {
            return true;
        }
        return false;
    }

    public void onJsCoreReady() {
        this.mLaunchProgress.updateStatus(ILaunchStatus.STATUS_LOAD_MAIN_JS_SUCCESS);
    }

    public void onMainJsLoaded() {
        this.mLaunchProgress.updateStatus(ILaunchStatus.STATUS_LOAD_MAIN_JS_SUCCESS);
    }

    public void onRenderViewReady() {
        this.mLaunchProgress.updateStatus(ILaunchStatus.STATUS_LOAD_PAGE_FRAME_JS_SUCCESS);
    }

    public void onTemplateLoaded() {
        this.mLaunchProgress.updateStatus(ILaunchStatus.STATUS_LOAD_TMPLATE_HTML_SUCCESS);
    }

    public void stopListenLaunchStatus() {
        this.mLaunchProgress.stop();
    }

    public void metaExpired() {
        this.mLaunchTaskQueue.waitRun(new DependLaunchTask("meta_expired", "bind_view") { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LaunchScheduler.this.stopListenLaunchStatus();
                C0J9U.LIZLLL(new Runnable() { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.8.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        LaunchScheduler.this.mRealView.metaExpired();
                    }
                }, true);
            }
        });
    }

    public void mismatchHost() {
        this.mLaunchTaskQueue.waitRun(new DependLaunchTask("mismatch_host", "bind_view") { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LaunchScheduler.this.stopListenLaunchStatus();
                C0J9U.LIZLLL(new Runnable() { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.7.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        LaunchScheduler.this.mRealView.mismatchHost();
                    }
                }, true);
            }
        });
    }

    public void noPermission() {
        this.mLaunchTaskQueue.waitRun(new DependLaunchTask("no_permission", "bind_view") { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LaunchScheduler.this.stopListenLaunchStatus();
                C0J9U.LIZLLL(new Runnable() { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.5.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        LaunchScheduler.this.mRealView.noPermission();
                    }
                }, true);
            }
        });
    }

    public void notOnline() {
        this.mLaunchTaskQueue.waitRun(new DependLaunchTask("meta_expired", "bind_view") { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LaunchScheduler.this.stopListenLaunchStatus();
                C0J9U.LIZLLL(new Runnable() { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.9.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        LaunchScheduler.this.mRealView.notOnline();
                    }
                }, true);
            }
        });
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

    public void offline() {
        this.mLaunchTaskQueue.waitRun(new DependLaunchTask(BuiltinFetcher.BUILTIN_DIR, "bind_view") { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LaunchScheduler.this.stopListenLaunchStatus();
                C0J9U.LIZLLL(new Runnable() { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.4.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        LaunchScheduler.this.mRealView.offline();
                    }
                }, true);
            }
        });
    }

    public void showNotSupportView() {
        this.mLaunchTaskQueue.waitRun(new DependLaunchTask("show_not_support_view", "bind_view") { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LaunchScheduler.this.stopListenLaunchStatus();
                C0J9U.LIZLLL(new Runnable() { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.6.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        LaunchScheduler.this.mRealView.showNotSupportView();
                    }
                }, true);
            }
        });
    }

    private void notifyPreloadEmptyProcess() {
        if (!"host".equals(getStartMode())) {
            BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.18
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    C483820IrR.LIZIZ().notifyPreloadEmptyProcess();
                }
            });
        }
    }

    public SchemaInfo getLaunchSchema() {
        GameAppInfo gameAppInfo = getAppContext().e;
        if (gameAppInfo != null) {
            return gameAppInfo.getSchemeInfo();
        }
        return null;
    }

    public boolean handleFallback() {
        SchemaInfo launchSchema;
        if (this.mAppStatusListener != null && (launchSchema = getLaunchSchema()) != null) {
            return this.mAppStatusListener.onAppFallback(launchSchema.toSchema());
        }
        return false;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        AppBrandLogger.i("LaunchScheduler", "onDestroy");
        stopListenLaunchStatus();
        this.mState = 0;
    }

    public void updateInstallSuccess() {
        this.mLaunchProgress.updateStatus(ILaunchStatus.STATUS_PKG_INSTALL_SUCCESS);
        this.mLaunchTaskQueue.postRun(new DependLaunchTask("pkg_head_success", "start_launch") { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.10
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LaunchScheduler.this.mRealView.miniAppInstallSuccess();
            }
        });
    }

    public Chain<MiniAppFileDao> waitMetaResult() {
        InterfaceC482100Iof interfaceC482100Iof = this.mSubScheduler;
        if (interfaceC482100Iof == null) {
            BdpLogger.e("LaunchScheduler", "waitMetaResult: mSubScheduler is null");
            return null;
        }
        return interfaceC482100Iof.waitMetaResult();
    }

    public void onEnvironmentReady() {
        ((TimeLogger) getAppContext().getService(TimeLogger.class)).logTimeDuration("LaunchScheduler_onEnvironmentReady");
        ((AutoTestManager) getAppContext().getService(AutoTestManager.class)).addEvent("onEnvironmentReady");
        this.mLaunchTaskQueue.postRun(new DependLaunchTask("on_environment_ready", "start_launch") { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.13
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LaunchScheduler.this.mRealView.onEnvironmentReady();
            }
        });
    }

    public void onFirstPaint() {
        if (!this.mFirstFrame) {
            ((MpTimeLineReporterService) getAppContext().getService(MpTimeLineReporterService.class)).addPoint("game_first_frame_show", 2);
            notifyPreloadEmptyProcess();
            ((TimeLogger) getAppContext().getService(TimeLogger.class)).stopScheduleFlush();
            this.mFirstFrame = true;
        }
        this.mLaunchTaskQueue.markTaskDone("tmg_first_paint");
    }

    public void updateLaunchBundleData(SafeBundle safeBundle) {
        this.mLaunchBundleData = safeBundle;
    }

    public void onAppConfigDataReady(JSONObject jSONObject) {
        BdpAppStatusListener bdpAppStatusListener = this.mAppStatusListener;
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onAppConfigDataReady(jSONObject);
        }
    }

    public void postRun(DependLaunchTask dependLaunchTask) {
        this.mLaunchTaskQueue.postRun(dependLaunchTask);
    }

    public void setLaunchOpenSchemaTime(long j) {
        this.mLaunchProgress.setOpenSchemaTime(j);
    }

    public void waitRun(DependLaunchTask dependLaunchTask) {
        this.mLaunchTaskQueue.waitRun(dependLaunchTask);
    }

    public void beforeBackGround(int i) {
        ((FavoriteGuideWidget) getAppContext().getService(FavoriteGuideWidget.class)).dismissAllFavoriteGuide();
    }

    public void miniAppDownloadInstallProgress(int i) {
        this.mProgress = i;
        InterfaceC482120Ioh interfaceC482120Ioh = this.mRealView;
        if (interfaceC482120Ioh != null) {
            interfaceC482120Ioh.miniAppDownloadInstallProgress(i);
        }
    }

    public void updateStartLaunchStatus(final boolean z) {
        this.mLaunchTaskQueue.postRun(new DependLaunchTask("start_launch", "bind_view") { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LaunchScheduler.this.mRealView.onStartLaunch(z);
            }
        });
    }

    public LaunchScheduler(C484670Iso c484670Iso) {
        super(c484670Iso);
        this.mProgress = -1;
        this.mLaunchTaskQueue = new LaunchTaskQueue(getAppContext());
        this.startPageRenderType = null;
        this.mStartMode = "";
        this.mLaunchProgress = new LaunchProgress();
    }

    private void reportMpLaunchStart(final SchemaInfo schemaInfo) {
        ((PkgSources) getAppContext().getService(PkgSources.class)).loadMiniGameFileDao().certain(new ICertainCall() { // from class: X.0Iog
            @Override // com.bytedance.bdp.appbase.chain.ICertainCall
            public final Object call(Object obj, Throwable th, Flow flow) {
                return this.LIZ.lambda$reportMpLaunchStart$0(schemaInfo, (MiniAppFileDao) obj, th, flow);
            }
        }).start();
    }

    public void enableUpdateSnapShot(boolean z) {
        if (this.mAppStatusListener == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("key_enable_snap_shot", z);
        this.mAppStatusListener.onCustomEvent("enable_snap_shot", bundle);
    }

    public void onFirstContentfulPaint(final long j) {
        this.mLaunchProgress.updateStatus(ILaunchStatus.STATUS_FIRST_PAGE_RENDER_SUCCESS, j);
        this.mLaunchTaskQueue.postRun(new DependLaunchTask("first_contentful_paint", "start_launch") { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.16
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LaunchScheduler.this.mRealView.onFirstContentfulPaint(j);
            }
        });
    }

    public void onFirstScreenPaint(final long j) {
        this.mLaunchProgress.updateStatus(ILaunchStatus.STATUS_FIRST_SCREEN_PAINT, j);
        this.mLaunchTaskQueue.postRun(new DependLaunchTask("first_screen_paint", "start_launch") { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.17
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LaunchScheduler.this.mRealView.onFirstScreenPaint(j);
            }
        });
    }

    public void postError(final String str) {
        AppBrandLogger.d("LaunchScheduler", str);
        this.mLaunchTaskQueue.postRun(new DependLaunchTask("post_error", "bind_view") { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.22
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LaunchScheduler.this.mRealView.postError(str);
            }
        });
    }

    public void requestAppInfoSuccess(final GameAppInfo gameAppInfo) {
        this.mLaunchProgress.updateStatus(ILaunchStatus.STATUS_META_SUCCESS);
        this.mLaunchTaskQueue.postRun(new DependLaunchTask("request_meta_success", "start_launch") { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LaunchScheduler.this.mRealView.requestAppInfoSuccess(gameAppInfo);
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

    private void handleLaunchExtraBundle(LaunchData launchData) {
        if (launchData != null) {
            updateMiniAppLaunchConfig(launchData);
            String language = launchData.getLanguage();
            if (language != null) {
                LocaleManager.getInst().notifyLangChange(BdpBaseApp.getApplication(), LocaleUtils.string2Locale(language));
            }
            long startTimestamp = launchData.getStartTimestamp();
            if (startTimestamp > 0) {
                ((PerformanceService) getAppContext().getService(PerformanceService.class)).createPerformanceTimingObj("clickApp", startTimestamp, null);
            }
            this.mStartMode = launchData.getStartMode();
        }
    }

    private void updateMiniAppLaunchConfig(LaunchData launchData) {
        MiniAppLaunchConfig miniAppLaunchConfigConvert;
        if (launchData != null && (miniAppLaunchConfigConvert = MiniAppLaunchConfig.convert(launchData.bundleData)) != null) {
            ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).setMiniAppLaunchConfig(miniAppLaunchConfigConvert);
        } else {
            ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).setMiniAppLaunchConfig(MiniAppLaunchConfig.DEFAULT);
        }
        this.mLaunchTaskQueue.postRun(new DependLaunchTask("update_launch_config", "start_launch") { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.20
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LaunchScheduler.this.mRealView.onUpdateMiniAppLaunchConfig();
            }
        });
    }

    public void enableContainerDrag(boolean z) {
        boolean z2;
        if (this.mAppStatusListener == null) {
            return;
        }
        boolean zIsFloatState = ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).isFloatState();
        Bundle bundle = new Bundle();
        if (z && !zIsFloatState) {
            z2 = true;
        } else {
            z2 = false;
        }
        bundle.putBoolean("key_enable_container_drag", z2);
        this.mAppStatusListener.onCustomEvent("enable_container_drag", bundle);
    }

    public void onDOMReady(String str) {
        if (!this.mFirstFrame) {
            ((MpTimeLineReporterService) getAppContext().getService(MpTimeLineReporterService.class)).onDomReady();
            this.mLaunchProgress.updateStatus(ILaunchStatus.STATUS_LOAD_ENTRY_PAGE_SUCCESS);
            notifyPreloadEmptyProcess();
            this.mFirstFrame = true;
        }
        this.mLaunchTaskQueue.postRun(new DependLaunchTask("dom_ready", "start_launch") { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.15
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LaunchScheduler.this.mRealView.onDOMReady();
                ((TimeLogger) LaunchScheduler.this.getAppContext().getService(TimeLogger.class)).stopScheduleFlush();
            }
        });
    }

    public void onJsSdkLoaded(int i) {
        if (i == 1) {
            this.mLaunchProgress.updateStatus(ILaunchStatus.STATUS_LOAD_TMA_CORE_SUCCESS);
        } else if (i == 2) {
            this.mLaunchProgress.updateStatus(ILaunchStatus.STATUS_LOAD_TMG_CORE_SUCCESS);
        } else {
            if (i != 7) {
                return;
            }
            this.mLaunchProgress.updateStatus(ILaunchStatus.STATUS_LOAD_TMG_CORE_SUCCESS);
        }
    }

    public void onRenderProcessGone(Boolean bool) {
        if (!this.isRenderProcessGone) {
            if (isAtLeastLaunching()) {
                this.mLaunchTaskQueue.postRun(new DependLaunchTask("render_process_gone", "bind_view") { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.14
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        C481550Inm.LIZIZ(LaunchScheduler.this.getAppContext(), ErrorCode.WEBVIEW.ON_RENDER_PROCESS_GONE.getCode());
                    }
                });
            } else {
                if (bool == null) {
                    C484670Iso appContext = getAppContext();
                    ErrorCode.WEBVIEW webview = ErrorCode.WEBVIEW.ON_RENDER_PROCESS_GONE;
                    C481550Inm.LIZLLL(appContext, webview.getCode(), webview.getDesc());
                } else {
                    C484670Iso appContext2 = getAppContext();
                    ErrorCode.WEBVIEW webview2 = ErrorCode.WEBVIEW.ON_RENDER_PROCESS_GONE;
                    String code = webview2.getCode();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(webview2.getDesc());
                    sb.append(", didCrash: ");
                    sb.append(bool);
                    C481550Inm.LIZLLL(appContext2, code, StringBuilderCache.release(sb));
                }
                ProcessUtils.killCurrentMiniAppProcess();
            }
            this.isRenderProcessGone = true;
        }
    }

    public void startUpError(ErrorCodeEvent errorCodeEvent) {
        if (handleFallback()) {
            BdpLogger.e("LaunchScheduler", "requestMetaFailed: already fallback");
            return;
        }
        ErrorCode errorCode = errorCodeEvent.errorCode;
        if (errorCode == ErrorCode.META.INVALID_JS_SDK) {
            showNotSupportView();
            return;
        }
        if (errorCode == ErrorCode.META.OFFLINE) {
            offline();
            return;
        }
        if (errorCode == ErrorCode.META.PERMISSION_DENY) {
            noPermission();
            return;
        }
        if (errorCode == ErrorCode.META.HOST_MISMATCH) {
            mismatchHost();
            return;
        }
        if (errorCode == ErrorCode.META.QRCODE_EXPIRED) {
            metaExpired();
            return;
        }
        if (errorCode == ErrorCode.META.NOT_ONLINE) {
            notOnline();
            return;
        }
        ErrorCode.META meta = ErrorCode.META.PARSE_DOWNLOAD_INFO_FAIL;
        if (errorCode == meta) {
            requestAppInfoFail(meta, "subpackage config not exist.");
        } else if (errorCode instanceof ErrorCode.META) {
            requestAppInfoFail(errorCode, Log.getStackTraceString(errorCodeEvent));
        } else {
            miniAppDownloadInstallFail(errorCode, Log.getStackTraceString(errorCodeEvent));
        }
    }

    public void bindView(final InterfaceC482120Ioh interfaceC482120Ioh, final BdpAppStatusListener bdpAppStatusListener) {
        this.mLaunchTaskQueue.postRun(new DependLaunchTask("bind_view") { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.12
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ((TimeLogger) LaunchScheduler.this.getAppContext().getService(TimeLogger.class)).logTimeDuration("LaunchScheduler_bindView");
                LaunchScheduler.this.mLaunchProgress.start(interfaceC482120Ioh);
                LaunchScheduler launchScheduler = LaunchScheduler.this;
                InterfaceC482120Ioh interfaceC482120Ioh2 = interfaceC482120Ioh;
                launchScheduler.mRealView = interfaceC482120Ioh2;
                launchScheduler.mAppStatusListener = bdpAppStatusListener;
                int i = launchScheduler.mProgress;
                if (i >= 0) {
                    interfaceC482120Ioh2.miniAppDownloadInstallProgress(i);
                }
                ((MpTimeLineReporterService) LaunchScheduler.this.getAppContext().getService(MpTimeLineReporterService.class)).onActivityCreated();
            }
        });
    }

    public void setRealStartPage(String str, int i) {
        this.realStartPage = str;
        this.startPageRenderType = Integer.valueOf(i);
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void stateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            notifyAppShow();
        } else {
            if (event != Lifecycle.Event.ON_STOP) {
                return;
            }
            notifyAppHide();
        }
    }

    public void miniAppDownloadInstallFail(final ErrorCode errorCode, final String str) {
        ((TimeLogger) getAppContext().getService(TimeLogger.class)).logError("LaunchScheduler_miniAppDownloadInstallFail");
        if (handleFallback()) {
            BdpLogger.e("LaunchScheduler", "miniAppDownloadInstallFail: already fallback");
        } else {
            this.mLaunchTaskQueue.waitRun(new DependLaunchTask("pkg_download_failed", "bind_view") { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.11
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LaunchScheduler.this.stopListenLaunchStatus();
                    C0J9U.LIZLLL(new Runnable() { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.11.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass11 anonymousClass11 = AnonymousClass11.this;
                            LaunchScheduler.this.mRealView.miniAppDownloadInstallFail(errorCode, str);
                            AnonymousClass11 anonymousClass112 = AnonymousClass11.this;
                            BdpAppStatusListener bdpAppStatusListener = LaunchScheduler.this.mAppStatusListener;
                            if (bdpAppStatusListener != null) {
                                bdpAppStatusListener.onLaunchFinish(errorCode.getMonitorStatus(), str, null);
                            }
                        }
                    }, true);
                }
            });
        }
    }

    public void requestAppInfoFail(final ErrorCode errorCode, final String str) {
        ((TimeLogger) getAppContext().getService(TimeLogger.class)).logError("LaunchScheduler_requestAppInfoFail", errorCode.getCode(), str);
        if (handleFallback()) {
            BdpLogger.e("LaunchScheduler", "requestAppInfoFail: already fallback");
        } else {
            this.mLaunchTaskQueue.waitRun(new DependLaunchTask("request_meta_failed", "bind_view") { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LaunchScheduler.this.stopListenLaunchStatus();
                    C0J9U.LIZLLL(new Runnable() { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.3.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            LaunchScheduler.this.mRealView.requestAppInfoFail(errorCode, str);
                        }
                    }, true);
                }
            });
        }
    }

    public synchronized boolean restartOnNewIntent(SchemaInfo schemaInfo, LaunchData launchData) {
        ((TimeLogger) getAppContext().getService(TimeLogger.class)).logTimeDuration("LaunchSchedulerrestartOnNewIntent");
        String appId = schemaInfo.getAppId();
        String appId2 = getAppContext().e.getAppId();
        if (!TextUtils.equals(appId, appId2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appId not equal ,oldAppId = ");
            sb.append(appId2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("new AppId = ");
            sb2.append(appId);
            AppBrandLogger.e("LaunchScheduler", StringBuilderCache.release(sb), StringBuilderCache.release(sb2));
            C481550Inm.LIZLLL(getAppContext(), "7112", "appId not equal, will restart");
            BdpAppMonitor.flush();
            C483820IrR.LJI(getAppContext().a, appId2, schemaInfo.toSchema());
            ((GameTimeline) getAppContext().getService(GameTimeline.class)).collectEndOfNotReady(launchData.routeId, schemaInfo.getAppId(), "finish old game!");
            tryFinishApp(CameraPositionSearchWaitTime.DEFAULT, ExitReason.LAUNCH_ERROR, "restartOnNewIntent");
            return false;
        }
        if (!this.isRestartReady) {
            AppBrandLogger.e("LaunchScheduler", "onNewIntent fail, first frame not arrived");
            ((TimeLogger) getAppContext().getService(TimeLogger.class)).logTimeDuration("LaunchSchedulerrestartOnNewIntent fail");
            ((GameTimeline) getAppContext().getService(GameTimeline.class)).collectEndOfNotReady(launchData.routeId, schemaInfo.getAppId(), "no first frame!");
            return false;
        }
        updateMiniAppLaunchConfig(launchData);
        SchemaInfo.Builder builder = new SchemaInfo.Builder(schemaInfo);
        builder.customField("bdp_launch_type", "resume");
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild == null) {
            return false;
        }
        getAppContext().setSchemaInfo(schemaInfoBuild);
        ((TimeLogger) getAppContext().getService(TimeLogger.class)).logTimeDuration("LaunchScheduler_updateAppInfoOnNewIntent", schemaInfoBuild.toString());
        C484670Iso appContext = getAppContext();
        int i = C482310Ip0.LIZIZ;
        C0J9U.LJFF(new RunnableC485330Its(appContext, schemaInfoBuild), ThreadPools.backGround(), true);
        C484670Iso appContext2 = getAppContext();
        if (!appContext2.getAppInfo().isPlayableGame()) {
            BdpPool.runOnAsyncIfMain(new ARunnableS347S0100000_11(appContext2, 50));
        }
        ((BdpAppHistoryService) BdpManager.getInst().getService(BdpAppHistoryService.class)).addToRecentApps(getAppContext().e, getAppContext());
        ((GameTimeline) getAppContext().getService(GameTimeline.class)).startUpRouteEnv(C0IZD.LIZIZ, launchData, schemaInfoBuild, "restart");
        ((GameTimeline) getAppContext().getService(GameTimeline.class)).collectEnd(launchData.routeId, new C0IZJ() { // from class: X.0IZN
        }, "warm_launch");
        ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).loadJsRuntime().map((ICnCall<JsRuntime, N>) new ICnCall<JsRuntime, Object>() { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.19
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public Object call(JsRuntime jsRuntime, Flow flow) {
                boolean z;
                String appId3 = LaunchScheduler.this.getAppContext().e.getAppId();
                String version = LaunchScheduler.this.getAppContext().e.getVersion();
                long versionCode = LaunchScheduler.this.getAppContext().e.getVersionCode();
                String string = LaunchScheduler.this.getAppContext().e.getVersionType().toString();
                String techType = LaunchScheduler.this.getAppContext().e.getTechType();
                WebGLUserDirTransferManager webGLUserDirTransferManager = WebGLUserDirTransferManager.LIZ;
                String appId4 = LaunchScheduler.this.getAppContext().e.getAppId();
                webGLUserDirTransferManager.getClass();
                if (WebGLUserDirTransferManager.LIZIZ(appId4) && WebGLUserDirTransferManager.LIZJ(LaunchScheduler.this.getAppContext().e.getAppId())) {
                    z = true;
                } else {
                    z = false;
                }
                jsRuntime.initAppInfo(appId3, version, versionCode, string, techType, z, LaunchScheduler.this.getAppContext().e.isSCGame());
                return null;
            }
        }).start();
        return true;
    }

    public void tryFinishApp(final int i, final ExitReason exitReason, final String str) {
        BdpPool.runOnMain(new Runnable() { // from class: com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler.21
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LaunchScheduler.this.beforeBackGround(i);
                if (exitReason != null) {
                    ((ExitReasonService) LaunchScheduler.this.getAppContext().getService(ExitReasonService.class)).setExitReason(exitReason, str);
                    ((MiniGameLiveCastService) LaunchScheduler.this.getAppContext().getService(MiniGameLiveCastService.class)).recordExitReason(exitReason);
                    ExitReason exitReason2 = exitReason;
                    if (exitReason2 == ExitReason.CAPSULE_BTN || exitReason2 == ExitReason.ANDROID_PHYSICAL_BACK_BTN || exitReason2 == ExitReason.POPUP || exitReason2 == ExitReason.FEED_GAME) {
                        ((FeedDirectPlayCardService) LaunchScheduler.this.getAppContext().getService(FeedDirectPlayCardService.class)).recordExitReason(exitReason);
                    }
                }
                BdpAppStatusListener bdpAppStatusListener = LaunchScheduler.this.mAppStatusListener;
                if (bdpAppStatusListener != null) {
                    bdpAppStatusListener.onAppExit(i);
                }
            }
        });
    }

    public synchronized void startLaunch(SchemaInfo schemaInfo, LaunchData launchData, String str) {
        C0IZB c0izb;
        boolean fromHistory = launchData.getFromHistory();
        GameTimeline gameTimeline = (GameTimeline) getAppContext().getService(GameTimeline.class);
        if (fromHistory) {
            c0izb = C0IZH.LIZIZ;
        } else {
            c0izb = C0IZC.LIZIZ;
        }
        gameTimeline.startUpRouteEnv(c0izb, launchData, schemaInfo, str);
        if (this.mState > 0) {
            return;
        }
        this.mLaunchBundleData = launchData.bundleData;
        ((AutoTestManager) getAppContext().getService(AutoTestManager.class)).addEvent("startLaunchBegin");
        ((TimeLogger) getAppContext().getService(TimeLogger.class)).logTimeDuration("LaunchScheduler_startLaunch");
        this.mState = 1;
        getAppContext().setSchemaInfo(schemaInfo);
        ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).bindBaseBundle();
        ((IMglFoldScreenService) BdpManager.getInst().getService(IMglFoldScreenService.class)).setIsFoldDevice(launchData.bundleData.getBoolean("params_is_fold_devices", Boolean.FALSE));
        if (InteractionSdkKt.openGameUseInteractionSdk(schemaInfo)) {
            this.mSubScheduler = new InteractionGameLaunchScheduler(getAppContext());
        } else {
            this.mSubScheduler = new MiniGameLaunchScheduler(getAppContext());
        }
        MiniAppVersionHelper.INSTANCE.updateCrashParams(schemaInfo, getAppContext());
        ((TimeLogger) getAppContext().getService(TimeLogger.class)).scheduleFlush();
        handleLaunchExtraBundle(launchData);
        ((LifeCycleManager) getAppContext().getService(LifeCycleManager.class)).notifyAppInfoInited();
        DeviceMonitorService deviceMonitorService = (DeviceMonitorService) getAppContext().getService(DeviceMonitorService.class);
        deviceMonitorService.start();
        deviceMonitorService.setMemoryDialogManager(new MinigameMemoryDialogManager(getAppContext()));
        this.mSubScheduler.handleStartLaunch(schemaInfo, launchData);
        reportMpLaunchStart(schemaInfo);
        C484670Iso appContext = getAppContext();
        int i = C482310Ip0.LIZIZ;
        C0J9U.LJFF(new RunnableC485330Its(appContext, schemaInfo), ThreadPools.backGround(), true);
        C484670Iso bdpAppContext = getAppContext();
        String launchType = this.mSubScheduler.getLaunchType();
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        long startTimestamp = launchData.getStartTimestamp();
        long startUptime = launchData.getStartUptime();
        if (startTimestamp != -1 && startUptime != -1) {
            ((MpTimeLineReporterService) bdpAppContext.getService(MpTimeLineReporterService.class)).addPoint("open_app_schema", startTimestamp, startUptime, new ACallableS3S1000000_11(launchType, 6));
        }
        ((AutoTestManager) getAppContext().getService(AutoTestManager.class)).addEventWithValue("startLaunchFrom", str);
        ((AutoTestManager) getAppContext().getService(AutoTestManager.class)).addEvent("startLaunchEnd");
        this.mState = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$reportMpLaunchStart$0(SchemaInfo schemaInfo, MiniAppFileDao miniAppFileDao, Throwable th, Flow flow) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("_param_for_special", "micro_game");
            if (miniAppFileDao != null && !InteractionSdkKt.openGameUseInteractionSdk(schemaInfo)) {
                JSONArray jSONArray = new JSONArray();
                for (MiniAppPkgInfo miniAppPkgInfo : miniAppFileDao.metaInfo.getPkgList()) {
                    if (miniAppPkgInfo.isSharedPlugin()) {
                        jSONArray.put(miniAppPkgInfo.root);
                    }
                }
                if (jSONArray.length() > 0) {
                    jSONObject.put("plugins", jSONArray);
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.m.bu.lau.con8.lau22", "lam4mplausta34", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("LaunchScheduler", "reportMpLaunchStart error", e);
        }
        C486640Ivz.LIZ(getAppContext(), schemaInfo, "mp_launch_start", jSONObject, null, null);
        return null;
    }
}
