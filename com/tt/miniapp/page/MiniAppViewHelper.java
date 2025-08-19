package com.tt.miniapp.page;

import X.C0IXY;
import X.C0IZT;
import X.C483300Iqb;
import android.app.Application;
import android.content.Intent;
import android.os.SystemClock;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.business.debug.contextservice.SwitchManager;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.ThreadPools;
import com.bytedance.bdp.appbase.base.utils.EventHelper;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.appbase.service.protocol.im.ImService;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService;
import com.bytedance.bdp.bdpbase.core.BdpLocalAB;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.serviceapi.hostimpl.dynamic_container.BdpDynamicContainerService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.BaseActivityProxy;
import com.tt.miniapp.MiniAppBaseInit;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.bgplay.BackgroundPlayService;
import com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.dialog.LoadHelper;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.event.external.search.SearchEventHelper;
import com.tt.miniapp.guide.RevisitGuideService;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.livecast.MiniAppLiveCastService;
import com.tt.miniapp.lynx.BdpBulletService;
import com.tt.miniapp.monitor.performance.MiniAppPerformanceDialog;
import com.tt.miniapp.preload.PreloadManager;
import com.tt.miniapp.signature.SignatureContextService;
import com.tt.miniapp.subscribe.MiniAppSubscribeMessageService;
import com.tt.miniapp.thread.ThreadUtil;
import com.tt.miniapp.userecord.UsedRecordContextService;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import com.tt.miniapphost.process.HostProcessBridge;
import com.tt.miniapphost.util.JsonBuilder;
import com.tt.miniapphost.util.TimeMeter;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS124S0110000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

@Deprecated(message = "后续迁移")
/* loaded from: classes4.dex */
public class MiniAppViewHelper extends BaseActivityProxy {
    public static final Companion Companion = new Companion();
    public static final Lazy<Boolean> isBugfix$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(572));
    public boolean isLaunched;
    public final Lazy launchTaskOptimizer$delegate;
    public final MiniAppContext mAppContext;
    public boolean mNeedReportMpOpenOnColdStart;
    public boolean mNeedReportResultOnResume;
    public boolean mReportedFCP;
    public boolean mReportedFMP;
    public AtomicBoolean mReportedFP;
    public boolean mReportedFSP;
    public boolean mReportedLCP;
    public int mReportedStatus;
    public SystemEventCapture.OnSystemEventListener mSystemEventListener;
    public long preloadProcessBootDuration;

    public static final boolean isBugfix() {
        return Companion.isBugfix();
    }

    @Override // com.tt.miniapp.ad.manager.MiniAppAdManager.Callback
    public ViewGroup getVideoAdContainer() {
        return null;
    }

    @Override // com.tt.miniapp.mvp.TTAppbrandView
    public void loadSkeletonSuccess() {
    }

    @Override // com.tt.miniapphost.IActivityProxy
    public void onBackPressed() {
    }

    @Override // com.tt.miniapp.ad.manager.MiniAppAdManager.Callback
    public void onCloseVideoAd() {
    }

    @Override // com.tt.miniapp.mvp.TTAppbrandView
    public void onProgressChanged(int i) {
    }

    @Override // com.tt.miniapp.ad.manager.MiniAppAdManager.Callback
    public void onShowVideoAd() {
    }

    @Override // com.tt.miniapp.mvp.TTAppbrandView
    public void onUpdateMiniAppLaunchConfig() {
    }

    @Override // com.tt.miniapp.BaseActivityProxy
    public void updateProgressTv(int i, int i2) {
    }

    public final MiniAppContext getMAppContext() {
        return this.mAppContext;
    }

    @Override // com.tt.miniapp.BaseActivityProxy
    public MiniAppContext getMiniAppContext() {
        return this.mAppContext;
    }

    public final long getPreloadProcessBootDuration() {
        return this.preloadProcessBootDuration;
    }

    public static final class Companion {
        @JvmStatic
        public static /* synthetic */ void isBugfix$annotations() {
        }

        public final boolean isBugfix() {
            return MiniAppViewHelper.isBugfix$delegate.getValue().booleanValue();
        }
    }

    private final LaunchTaskOptService getLaunchTaskOptimizer() {
        return (LaunchTaskOptService) this.launchTaskOptimizer$delegate.getValue();
    }

    @Override // com.tt.miniapp.mvp.TTAppbrandView
    public void onDOMReady() {
        reportFirstDOMReady();
        reportMpOpenOnColdStart();
        refreshFavoriteList(false);
        initPerformanceDialog();
    }

    private final void doResume() {
        reportResultIfNeed();
        refreshFavoriteList(true);
        ((BackgroundPlayService) this.mAppContext.getService(BackgroundPlayService.class)).checkAndRequestBgPlayPermission();
    }

    private final void initPerformanceDialog() {
        if (this.mAppContext.getAppInfo().isLocalTest()) {
            return;
        }
        ThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.page.MiniAppViewHelper.initPerformanceDialog.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                if (!BdpLocalAB.PerformanceDialog.getValue() && !((SwitchManager) MiniAppViewHelper.this.getMAppContext().getService(SwitchManager.class)).isPerformanceSwitchOn()) {
                    z = false;
                } else {
                    z = true;
                }
                FragmentActivity currentActivity = MiniAppViewHelper.this.getMAppContext().getCurrentActivity();
                if (z && currentActivity != null) {
                    ((MiniAppPerformanceDialog) MiniAppViewHelper.this.getMiniAppContext().getService(MiniAppPerformanceDialog.class)).showPerformanceDialog(currentActivity, new MiniAppPerformanceDialog.IDismissCallback() { // from class: com.tt.miniapp.page.MiniAppViewHelper.initPerformanceDialog.1.1
                        @Override // com.tt.miniapp.monitor.performance.MiniAppPerformanceDialog.IDismissCallback
                        public final void onDismiss() {
                        }
                    });
                }
            }
        });
    }

    private final void updateSensitiveResources() {
        getLaunchTaskOptimizer().delayTask("updateSensitiveResources", AFLambdaS307S0000000_11.get$arr$(575));
    }

    @Override // com.tt.miniapp.BaseActivityProxy, com.tt.miniapphost.IActivityProxy
    public void onPause() {
        super.onPause();
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("MiniAppViewHelper", "onPause");
        }
    }

    @Override // com.tt.miniapp.BaseActivityProxy, com.tt.miniapphost.IActivityProxy
    public void onResume() {
        super.onResume();
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("MiniAppViewHelper", "onResume");
        }
        doResume();
    }

    private final void reportMpOpenOnColdStart() {
        if (!this.mNeedReportMpOpenOnColdStart) {
            return;
        }
        this.mNeedReportMpOpenOnColdStart = false;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("MiniAppViewHelper", "reportMpOpenOnColdStart");
        }
        InnerEventHelper.mpOpen(this.mAppContext, true);
        ((RevisitGuideService) getAppContext().getService(RevisitGuideService.class)).recordUseMiniApp(true);
    }

    @Override // com.tt.miniapp.BaseActivityProxy, com.tt.miniapphost.IActivityProxy
    public void onDestroy() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("MiniAppViewHelper", "onDestroy");
        }
        InnerEventHelper.mpTechnologyMsg(getAppContext(), "micro app onDestroy called");
        ((ForeBackgroundService) this.mAppContext.getService(ForeBackgroundService.class)).unregisterAllForeBackgroundListener();
        SystemEventCapture.OnSystemEventListener onSystemEventListener = this.mSystemEventListener;
        if (onSystemEventListener != null) {
            SystemEventCapture.INSTANCE.removeSystemEventListener(onSystemEventListener);
        }
        SystemEventCapture.INSTANCE.stopSystemEventCapture(getAppContext().getApplicationContext());
    }

    @Override // com.tt.miniapp.BaseActivityProxy, com.tt.miniapphost.IActivityProxy
    public void onStop() {
        boolean zAreEqual;
        String stopReason = ((MiniAppStatusService) this.mAppContext.getService(MiniAppStatusService.class)).getStopReason();
        if (Intrinsics.areEqual(stopReason, "backpress")) {
            zAreEqual = true;
        } else {
            zAreEqual = Intrinsics.areEqual(stopReason, "click_close_btn");
        }
        super.onStop();
        if (!zAreEqual) {
            BdpPool.postMain(100L, new Runnable() { // from class: com.tt.miniapp.page.MiniAppViewHelper.onStop.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((BackgroundPlayService) MiniAppViewHelper.this.getMAppContext().getService(BackgroundPlayService.class)).checkPlayVideoInBackground();
                }
            });
        }
    }

    private final boolean isFirstPage() {
        String pagePath;
        String str;
        AppbrandViewWindowBase topNormalViewWindow;
        AppbrandSinglePage currentPage;
        AppbrandViewWindowRoot viewWindowRoot = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot();
        if (viewWindowRoot != null && (topNormalViewWindow = viewWindowRoot.getTopNormalViewWindow()) != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null) {
            pagePath = currentPage.getPagePath();
        } else {
            pagePath = null;
        }
        if (pagePath == null) {
            return false;
        }
        C0IXY startPageVerifyResult = ((LaunchScheduler) this.mAppContext.getService(LaunchScheduler.class)).getStartPageVerifyResult();
        if (startPageVerifyResult == null || (str = startPageVerifyResult.LIZIZ) == null) {
            str = "";
        }
        return StringsKt__StringsJVMKt.startsWith$default(str, pagePath, false, 2, null);
    }

    private final void preloadAfterLcp() {
        BdpDynamicContainerService bdpDynamicContainerService = (BdpDynamicContainerService) BdpManager.getInst().getService(BdpDynamicContainerService.class);
        Application applicationContext = this.mAppContext.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "mAppContext.applicationContext");
        bdpDynamicContainerService.startOptimize(applicationContext, this.mAppContext.getAppInfo().getSchemeInfo(), "on_lcp");
        ((ImService) this.mAppContext.getService(ImService.class)).getRecentContactCache();
        if (MiniAppSubscribeMessageService.Companion.getLcpPreload()) {
            ((MiniAppSubscribeMessageService) this.mAppContext.getService(MiniAppSubscribeMessageService.class)).initSubscribeMessageCache();
        }
        ((SignatureContextService) this.mAppContext.getService(SignatureContextService.class)).validateSchemaSign();
    }

    private final void reportResultIfNeed() {
        if (!this.mNeedReportResultOnResume) {
            return;
        }
        this.mNeedReportResultOnResume = false;
        this.mLaunchDuration = this.mLoadingViewShowTimes.getTime();
        ((LoadStateManager) this.mAppContext.getService(LoadStateManager.class)).reportPreloadResult("success");
        InnerEventHelper.mpLoadResultSuccess(this.mAppContext, TimeMeter.stop(this.mLoadStartTime), this.mLaunchProfileTime.getTime(), TimeMeter.stop(this.mEntranceClickTimeMeter), this.mHasActivityStoped, this.mIsActivityRecreate);
        InnerEventHelper.mpLaunch(this.mAppContext, this.mLaunchDuration, this.preloadProcessBootDuration);
    }

    @Override // com.tt.miniapp.mvp.TTAppbrandView
    public void onFirstMeaningfulPaint() {
        if (this.mReportedFMP) {
            return;
        }
        this.mReportedFMP = true;
        BdpAppContextLogger log = getAppContext().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onFMP fmpDur=");
        sb.append(this.mLaunchProfileTime.getTime());
        log.i("MiniAppViewHelper", StringBuilderCache.release(sb));
        InnerEventHelper.mpFirstMeaningfulPaint(this.mAppContext, this.mLaunchProfileTime.getTime(), this.mHasActivityStoped, this.mIsActivityRecreate, getLaunchScheduler().getLaunchProgress(), isFirstPage());
    }

    public final void reportCancelLoading$miniapp_basic_release() {
        ((MiniAppStatusService) this.mAppContext.getService(MiniAppStatusService.class)).setStopReason("backpress");
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("MiniAppViewHelper", "onBackPressed cancel");
        }
        MiniAppContext miniAppContext = this.mAppContext;
        C0IZT NO_ERROR_CANCEL_OR_CLOSE = C0IZT.d;
        Intrinsics.checkNotNullExpressionValue(NO_ERROR_CANCEL_OR_CLOSE, "NO_ERROR_CANCEL_OR_CLOSE");
        InnerEventHelper.mpLoadResult(miniAppContext, new ErrorCodeEvent(NO_ERROR_CANCEL_OR_CLOSE, "exit_back", null, null), TimeMeter.stop(this.mLoadStartTime), "cancel", TimeMeter.stop(this.mEntranceClickTimeMeter), TimeMeter.stop(this.mEntranceClickTimeMeter), this.mHasActivityStoped, this.mIsActivityRecreate);
    }

    public final void reportResult() {
        ((LoadStateManager) this.mAppContext.getService(LoadStateManager.class)).stopRenderTime();
        TimeMeter.stop(this.mLoadStartTime);
        TimeMeter.stop(this.mEntranceClickTimeMeter);
        Long childBaseInitRealtime = MiniAppBaseInit.getChildBaseInitRealtime();
        if (childBaseInitRealtime != null) {
            childBaseInitRealtime.longValue();
            if (!Intrinsics.areEqual(MiniAppBaseInit.getBaseInitType(), PreloadEntryType.Launch.INSTANCE)) {
                this.preloadProcessBootDuration = SystemClock.elapsedRealtime() - childBaseInitRealtime.longValue();
            }
        }
        Runnable runnable = new Runnable() { // from class: com.tt.miniapp.page.MiniAppViewHelper$reportResult$loadDetailEventTask$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SearchEventHelper.loadDetailEvent(this.this$0.getMAppContext(), false, false, TimeMeter.stop(this.this$0.mLoadStartTime), 1, CharacterUtils.empty());
            }
        };
        if (!((ForeBackgroundService) this.mAppContext.getService(ForeBackgroundService.class)).isBackground()) {
            this.mLaunchDuration = this.mLoadingViewShowTimes.getTime();
            ((MiniAppPerformanceDialog) getMiniAppContext().getService(MiniAppPerformanceDialog.class)).saveLaunchTime(this.mLaunchProfileTime.getTime());
            BdpPool.executeQuickly(new ALambdaS536S0200000_11(runnable, this, 137));
        } else {
            BdpPool.executeQuickly(runnable);
            this.mNeedReportResultOnResume = true;
        }
    }

    private final void reportFirstDOMReady() {
        if (!this.mReportedFP.compareAndSet(false, true)) {
            return;
        }
        long time = this.mLaunchProfileTime.getTime();
        if (BdpTrace.ENABLE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("report mp_load_domready openDuration:");
            sb.append(time);
            BdpTrace.appendTrace(StringBuilderCache.release(sb), null);
            BdpPool.executeQuickly(AFLambdaS307S0000000_11.get$arr$(573));
        }
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.delayedMillis(5000L);
        builder.lifecycleOnlyDestroy(getAppContext());
        builder.runnable(new ALambdaS842S0100000_11(this, 610));
        builder.start();
        BdpAppContextLogger log = this.mAppContext.getLog();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#reportFirstDOMReady fpDur=");
        sb2.append(time);
        log.i("MiniAppViewHelper", StringBuilderCache.release(sb2));
        long firstPageDomReadyTimestamp = getLaunchScheduler().getFirstPageDomReadyTimestamp() - getLaunchScheduler().getMpOpenSchemaTimeStamp();
        MiniAppContext miniAppContext = this.mAppContext;
        SchemaInfo schemeInfo = miniAppContext.getAppInfo().getSchemeInfo();
        long jNowAfterStart = TimeMeter.nowAfterStart(this.mLoadStartTime);
        long jNowAfterStart2 = TimeMeter.nowAfterStart(this.mEntranceClickTimeMeter);
        boolean z = this.mHasActivityStoped;
        boolean z2 = this.mIsActivityRecreate;
        long j = 0;
        if (firstPageDomReadyTimestamp > 0) {
            j = firstPageDomReadyTimestamp;
        }
        InnerEventHelper.mpLoadDomReady(miniAppContext, schemeInfo, jNowAfterStart, time, jNowAfterStart2, z, z2, j);
    }

    public final void setPreloadProcessBootDuration(long j) {
        this.preloadProcessBootDuration = j;
    }

    private final synchronized boolean hasReported(int i) {
        boolean z;
        if ((i & this.mReportedStatus) == 0) {
            z = false;
        } else {
            z = true;
        }
        return z;
    }

    private final synchronized void markReported(int i) {
        this.mReportedStatus = i | this.mReportedStatus;
    }

    private final void reportLoadStart(final SchemaInfo schemaInfo) {
        ThreadUtil.runOnWorkThread(new Runnable() { // from class: com.tt.miniapp.page.MiniAppViewHelper.reportLoadStart.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InnerEventHelper.mpLoadStart(MiniAppViewHelper.this.getMAppContext(), schemaInfo);
            }
        }, ThreadPools.backGround());
    }

    @Override // com.tt.miniapp.mvp.TTAppbrandView
    public void onStartLaunch(boolean z) {
        ((UsedRecordContextService) getAppContext().getService(UsedRecordContextService.class)).onColdLaunchStart();
    }

    @Override // com.tt.miniapp.BaseActivityProxy, com.tt.miniapp.mvp.TTAppbrandView
    public void miniAppDownloadInstallFail(ErrorCodeEvent errorCodeEvent) {
        Intrinsics.checkNotNullParameter(errorCodeEvent, "errorCodeEvent");
        super.miniAppDownloadInstallFail(errorCodeEvent);
        SearchEventHelper.loadDetailEvent(this.mAppContext, false, false, TimeMeter.stop(this.mLoadStartTime), 0, SearchEventHelper.failReasonClient("download_fail"));
    }

    public final void refreshFavoriteList(boolean z) {
        getLaunchTaskOptimizer().delayTask("refreshFavoriteList", new ALambdaS124S0110000_11(this, z, 12));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppViewHelper(MiniAppContext mAppContext) {
        super(mAppContext);
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
        this.mAppContext = mAppContext;
        this.mNeedReportMpOpenOnColdStart = true;
        this.mReportedFP = new AtomicBoolean(false);
        this.launchTaskOptimizer$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS842S0100000_11(this, 609));
        this.preloadProcessBootDuration = -1L;
    }

    private final void reportMpFirstContentfulPaint(boolean z) {
        InnerEventHelper.mpFirstContentfulPaint(this.mAppContext, "success", this.mLaunchProfileTime.getTime(), getLaunchScheduler().getDurationForOpen(), "", this.mHasActivityStoped, this.mIsActivityRecreate, getLaunchScheduler().getLaunchProgress(), z);
    }

    @Override // com.tt.miniapp.mvp.TTAppbrandView
    public void onEnvironmentReady(boolean z) {
        if (Companion.isBugfix()) {
            this.isShowingLoadingView = false;
        }
        this.mAppContext.getLog().i("MiniAppViewHelper", "#onEnvironmentReady");
        ThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.page.MiniAppViewHelper.onEnvironmentReady.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Long lValueOf;
                if (DebugUtil.DEBUGLOG) {
                    Object[] objArr = new Object[2];
                    objArr[0] = "onEnvironmentReady ";
                    TimeMeter timeMeter = MiniAppViewHelper.this.mLoadStartTime;
                    if (timeMeter != null) {
                        lValueOf = Long.valueOf(timeMeter.getMillisAfterStart());
                    } else {
                        lValueOf = null;
                    }
                    objArr[1] = lValueOf;
                    BdpLogger.d("MiniAppViewHelper", objArr);
                }
                MiniAppViewHelper.this.reportResult();
                MiniAppViewHelper.this.mMicroAppStartShowTimes = System.currentTimeMillis();
                HostProcessBridge.onMiniAppStart(MiniAppViewHelper.this.getMAppContext().getAppInfo(), false, MiniAppViewHelper.this.getScreenOrientationFromAppConfig());
                ((UsedRecordContextService) MiniAppViewHelper.this.getAppContext().getService(UsedRecordContextService.class)).onLaunchFinish(true);
            }
        });
    }

    @Override // com.tt.miniapp.mvp.TTAppbrandView
    public void onFirstScreenPaint(long j) {
        if (!this.mReportedFSP && C483300Iqb.b.isTTWebView()) {
            this.mReportedFSP = true;
            InnerEventHelper.mpFirstScreenPaint(this.mAppContext, "success", this.mLaunchProfileTime.getTime(), getLaunchScheduler().getDurationForOpen(), "", this.mHasActivityStoped, getLaunchScheduler().getLaunchProgress(), isFirstPage());
        }
    }

    @Override // com.tt.miniapp.mvp.TTAppbrandView
    public void postError(ErrorCodeEvent errorCodeEvent) {
        Intrinsics.checkNotNullParameter(errorCodeEvent, "errorCodeEvent");
        boolean z = this.mReportedFP.get();
        BdpAppContextLogger log = getAppContext().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#postError args=");
        sb.append(errorCodeEvent.getDetailMsg());
        sb.append(" reportedFP=");
        sb.append(z);
        log.e("MiniAppViewHelper", StringBuilderCache.release(sb));
        MiniAppContext miniAppContext = this.mAppContext;
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("errCode", 5000);
        jsonBuilder.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "WebView postError");
        JSONObject jSONObjectBuild = jsonBuilder.build();
        JsonBuilder jsonBuilder2 = new JsonBuilder();
        jsonBuilder2.put("mArgs", errorCodeEvent.getDetailMsg());
        AppBrandMonitor.event(miniAppContext, null, null, "mp_start_error", jSONObjectBuild, null, jsonBuilder2.build());
        if (!z) {
            LoadHelper.handleMiniProcessFail(this.mAppContext, errorCodeEvent);
        }
    }

    @Override // com.tt.miniapp.BaseActivityProxy, com.tt.miniapp.mvp.TTAppbrandView
    public void requestAppInfoSuccess(AppInfo appInfo) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        BdpAppContextLogger log = this.mAppContext.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#requestAppInfoSuccess fromType=");
        MetaInfo metaInfo = appInfo.getMetaInfo();
        if (metaInfo != null) {
            numValueOf = Integer.valueOf(metaInfo.fromType);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        log.i("MiniAppViewHelper", StringBuilderCache.release(sb));
        setActivityTaskDescription();
        ((BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class)).triggerStrategos(this.mAppContext);
    }

    @Override // com.tt.miniapp.mvp.TTAppbrandView
    public void onFirstContentfulPaint(long j, boolean z) {
        if (this.mReportedFCP) {
            return;
        }
        this.mReportedFCP = true;
        reportMpFirstContentfulPaint(z);
        ((MiniAppLiveCastService) this.mAppContext.getService(MiniAppLiveCastService.class)).resumeLiveCastIfNeeded();
        ((PreloadManager) this.mAppContext.getService(PreloadManager.class)).preloadMdl();
    }

    @Override // com.tt.miniapp.mvp.TTAppbrandView
    public void onWebFirstInputDelay(long j, boolean z) {
        if (hasReported(1)) {
            return;
        }
        markReported(1);
        InnerEventHelper.mpFirstInputDelay(this.mAppContext, j, getLaunchScheduler().getDurationForOpen(), "", this.mHasActivityStoped, getLaunchScheduler().getLaunchProgress(), z);
    }

    @Override // com.tt.miniapp.mvp.TTAppbrandView
    public void onWebTimeToInteractive(long j, boolean z) {
        if (hasReported(2)) {
            return;
        }
        markReported(2);
        InnerEventHelper.mpTimeToInteractive(this.mAppContext, j - getLaunchScheduler().getMpOpenSchemaTimeStamp(), getLaunchScheduler().getDurationForOpen(), "", this.mHasActivityStoped, getLaunchScheduler().getLaunchProgress(), z);
    }

    @Override // com.tt.miniapp.mvp.TTAppbrandView
    public void onWebTotalBlockTime(long j, boolean z) {
        if (hasReported(4)) {
            return;
        }
        markReported(4);
        InnerEventHelper.mpTotalBlockTime(this.mAppContext, j, getLaunchScheduler().getDurationForOpen(), "", this.mHasActivityStoped, getLaunchScheduler().getLaunchProgress(), z);
    }

    public final void startLaunch(SchemaInfo schemaEntity, LaunchData launchData) {
        Intrinsics.checkNotNullParameter(schemaEntity, "schemaEntity");
        Intrinsics.checkNotNullParameter(launchData, "launchData");
        if (this.isLaunched) {
            return;
        }
        this.isLaunched = true;
        this.mAppContext.getLog().i("MiniAppViewHelper", "#startLaunch (onCreate)");
        onCreate(schemaEntity, launchData);
        ((MpTimeLineReporterService) this.mAppContext.getService(MpTimeLineReporterService.class)).addPoint("activity_on_create_end");
    }

    @Override // com.tt.miniapp.BaseActivityProxy, com.tt.miniapphost.IActivityProxy
    public void onCreate(SchemaInfo schemaEntity, LaunchData launchData) {
        Intrinsics.checkNotNullParameter(schemaEntity, "schemaEntity");
        Intrinsics.checkNotNullParameter(launchData, "launchData");
        super.onCreate(schemaEntity, launchData);
        this.mAppContext.getLog().i("MiniAppViewHelper", "#onCreate");
        SearchEventHelper.init(this.mAppContext.getAppInfo().getLaunchFrom(), this.mAppContext.getAppInfo().getSchemeInfo());
        EventHelper.reportSessionLaunch(schemaEntity, 2033, ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getPluginVersion());
        reportLoadStart(schemaEntity);
        SearchEventHelper.onLoadStart(getAppContext());
        SystemEventCapture systemEventCapture = SystemEventCapture.INSTANCE;
        Application applicationContext = this.mAppContext.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "mAppContext.applicationContext");
        systemEventCapture.startSystemEventCapture(applicationContext);
        final ExitReasonService exitReasonService = (ExitReasonService) this.mAppContext.getService(ExitReasonService.class);
        SystemEventCapture.OnSystemEventListenerAdapter onSystemEventListenerAdapter = new SystemEventCapture.OnSystemEventListenerAdapter() { // from class: com.tt.miniapp.page.MiniAppViewHelper.onCreate.1
            @Override // com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture.OnSystemEventListenerAdapter, com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture.OnSystemEventListener
            public void onHome() {
                BdpLogger.i("MiniAppViewHelper", "on system home click");
                exitReasonService.setExitReason(ExitReason.ANDROID_SYSTEM_BTN, "home button");
            }

            @Override // com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture.OnSystemEventListenerAdapter, com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture.OnSystemEventListener
            public void onRecentApps() {
                BdpLogger.i("MiniAppViewHelper", "on system recent apps");
                exitReasonService.setExitReason(ExitReason.ANDROID_SYSTEM_BTN, "recent apps");
            }

            @Override // com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture.OnSystemEventListenerAdapter, com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture.OnSystemEventListener
            public void onScreenOff() {
                BdpLogger.i("MiniAppViewHelper", "on screen off");
                exitReasonService.setExitReason(ExitReason.ANDROID_SYSTEM_BTN, "screen off");
            }
        };
        this.mSystemEventListener = onSystemEventListenerAdapter;
        systemEventCapture.addSystemEventListener(onSystemEventListenerAdapter);
        BdpDynamicContainerService bdpDynamicContainerService = (BdpDynamicContainerService) BdpManager.getInst().getService(BdpDynamicContainerService.class);
        Application applicationContext2 = this.mAppContext.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "mAppContext.applicationContext");
        bdpDynamicContainerService.startOptimize(applicationContext2, this.mAppContext.getAppInfo().getSchemeInfo(), "mp_load_start");
        this.mAppContext.getLog().i("MiniAppViewHelper", "#onCreate (finish)");
    }

    @Override // com.tt.miniapphost.IActivityProxy
    public boolean onActivityResult(int i, int i2, Intent intent) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("MiniAppViewHelper", "onActivityResult", Integer.valueOf(i), Integer.valueOf(i));
        }
        BdpLogger.logOrToast("MiniAppViewHelper", "please use BdpActivityResultRequest.startForResult()");
        return false;
    }

    @Override // com.tt.miniapp.mvp.TTAppbrandView
    public void onLargestContentfulPaint(long j, boolean z, String triggerScene, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(triggerScene, "triggerScene");
        if (this.mReportedLCP) {
            return;
        }
        this.mReportedLCP = true;
        ((LaunchTaskOptService) this.mAppContext.getService(LaunchTaskOptService.class)).onLcp();
        ((JsRuntimeService) this.mAppContext.getService(JsRuntimeService.class)).flushCodeCache();
        updateSensitiveResources();
        long mpOpenSchemaTimeStamp = j - getLaunchScheduler().getMpOpenSchemaTimeStamp();
        BdpAppContextLogger log = this.mAppContext.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onLCP lcpDur=");
        sb.append(mpOpenSchemaTimeStamp);
        sb.append(" isFirstPage=");
        sb.append(z);
        sb.append(" scene=");
        sb.append(triggerScene);
        log.i("MiniAppViewHelper", StringBuilderCache.release(sb));
        InnerEventHelper.mpLargestContentfulPaint(this.mAppContext, "success", mpOpenSchemaTimeStamp, getLaunchScheduler().getDurationForOpen(), "", this.mHasActivityStoped, getLaunchScheduler().getLaunchProgress(), z, triggerScene, jSONObject);
        preloadAfterLcp();
    }
}
