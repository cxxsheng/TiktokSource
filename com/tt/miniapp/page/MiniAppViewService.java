package com.tt.miniapp.page;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonEntity;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.appbase.service.protocol.skeleton.SkeletonService;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.container.IBdpAppView;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.ad.MiniAppAdManagerService;
import com.tt.miniapp.ad.manager.MiniAppAdManager;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.ui.viewwindow.ViewWindowRoot;
import com.tt.miniapp.business.ime.KeyboardDialog;
import com.tt.miniapp.container.BaseContainerActivity;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.jsbridge.JscCoreService;
import com.tt.miniapp.keyboarddetect.KeyBoardHeightService;
import com.tt.miniapp.mvp.TTAppbrandView;
import com.tt.miniapp.process.manager.MiniAppLaunchInfoPool;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.util.PageUtil;
import com.tt.miniapphost.process.HostProcessBridge;
import com.tt.miniapphost.util.TimeMeter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS234S0300000_11;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppViewService extends ContextService<MiniAppContext> {
    public static final Companion Companion = new Companion();
    public final ArrayList<ActivityBindListener> activityBindListenerList;
    public final Lazy anchorView$delegate;
    public final Lazy bdpAppView$delegate;
    public long destroyDelayTime;
    public boolean hasBoundActivity;
    public KeyboardDialog keyboardDialog;
    public PageSizeInfo latestPageSizeInfo;
    public final Lazy mMiniAppViewHelper$delegate;
    public final Lazy miniAppView$delegate;
    public ConcurrentHashMap<String, PageSizeInfo> pageSizeInfoMap;
    public final Lazy ttAppbrandView$delegate;

    public interface ActivityBindListener {
        void onBindActivity(Activity activity);
    }

    public static final class Companion {
    }

    public static final class PageSizeInfo {
        public final int height;
        public final boolean isInteractive;
        public final float screenRatio;
        public final String url;
        public final int width;

        public final int getHeight() {
            return this.height;
        }

        public final float getScreenRatio() {
            return this.screenRatio;
        }

        public final String getUrl() {
            return this.url;
        }

        public final int getWidth() {
            return this.width;
        }

        public final boolean isInteractive() {
            return this.isInteractive;
        }

        public PageSizeInfo(String url, int i, int i2, float f, boolean z) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.width = i;
            this.height = i2;
            this.screenRatio = f;
            this.isInteractive = z;
        }
    }

    public final PageSizeInfo getCurrentPageSizeInfo() {
        return this.latestPageSizeInfo;
    }

    public final long getDestroyDelayTime() {
        return this.destroyDelayTime;
    }

    public final boolean getHasBoundActivity() {
        return this.hasBoundActivity;
    }

    public final MiniAppAnchorViewContainer getAnchorView() {
        return (MiniAppAnchorViewContainer) this.anchorView$delegate.getValue();
    }

    public final BdpAppViewImpl getBdpAppView() {
        return (BdpAppViewImpl) this.bdpAppView$delegate.getValue();
    }

    public final BaseRenderView getCurrentPageRenderer() {
        return getMiniAppView().getViewWindowRoot().getCurrentPageRenderer();
    }

    public final long getLaunchDuration() {
        MiniAppViewHelper mMiniAppViewHelper = getMMiniAppViewHelper();
        if (mMiniAppViewHelper != null) {
            return mMiniAppViewHelper.getLaunchDuration();
        }
        return 0L;
    }

    public final long getLoadStartTime() {
        return TimeMeter.nowAfterStart(getMMiniAppViewHelper().mLoadStartTime);
    }

    public final MiniAppViewHelper getMMiniAppViewHelper() {
        return (MiniAppViewHelper) this.mMiniAppViewHelper$delegate.getValue();
    }

    public final MiniAppView getMiniAppView() {
        return (MiniAppView) this.miniAppView$delegate.getValue();
    }

    public final TTAppbrandViewImpl getTtAppbrandView() {
        return (TTAppbrandViewImpl) this.ttAppbrandView$delegate.getValue();
    }

    public final AppbrandViewWindowRoot getViewWindowRoot() {
        return getMiniAppView().getViewWindowRoot();
    }

    public final boolean onBackPressed() {
        return getMiniAppView().dispatchBackPressed();
    }

    public final class BdpAppViewImpl implements IBdpAppView {
        @Override // com.bytedance.bdp.bdpbase.core.container.IBdpAppView
        public boolean onBackPress() {
            MiniAppViewService.this.getAppContext().getLog().i("MiniAppViewService", "#onBackPress");
            return MiniAppViewService.this.onBackPress(ExitReason.OTHERS, "on bdp view back press");
        }

        private final Bundle buildExitParam() {
            ExitReasonEntity exitReason = ((ExitReasonService) MiniAppViewService.this.getAppContext().getService(ExitReasonService.class)).getExitReason();
            Bundle bundle = new Bundle();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(exitReason.getExitReason().getValue());
            sb.append('-');
            String subExitReason = exitReason.getSubExitReason();
            if (subExitReason == null) {
                subExitReason = "";
            }
            sb.append(subExitReason);
            bundle.putString("exit_reason", StringBuilderCache.release(sb));
            return bundle;
        }

        public final void onCreate() {
            FragmentActivity currentActivity = MiniAppViewService.this.getAppContext().getCurrentActivity();
            if (currentActivity != null) {
                String appId = MiniAppViewService.this.getAppContext().getAppInfo().getAppId();
                if (appId == null) {
                    appId = "";
                }
                HostProcessBridge.notifyLifecycle(currentActivity, appId, "onCreate", null);
            }
        }

        public final void onStart() {
            MiniAppViewService.this.getAppContext().getLog().i("MiniAppViewService", "#onStart");
            FragmentActivity currentActivity = MiniAppViewService.this.getAppContext().getCurrentActivity();
            if (currentActivity != null) {
                String appId = MiniAppViewService.this.getAppContext().getAppInfo().getAppId();
                if (appId == null) {
                    appId = "";
                }
                HostProcessBridge.notifyLifecycle(currentActivity, appId, "onStart", null);
            }
        }

        @Override // com.bytedance.bdp.bdpbase.core.container.IBdpAppView
        public void onPause() {
            MiniAppViewService.this.getAppContext().getLog().i("MiniAppViewService", "#onPause");
            ((MiniAppAdManagerService) MiniAppViewService.this.getAppContext().getService(MiniAppAdManagerService.class)).onPauseActivity();
            if (((MiniAppAdManagerService) MiniAppViewService.this.getAppContext().getService(MiniAppAdManagerService.class)).isShowingVideoAd()) {
                return;
            }
            MiniAppViewService.this.getMMiniAppViewHelper().onPause();
            FragmentActivity currentActivity = MiniAppViewService.this.getAppContext().getCurrentActivity();
            if (currentActivity != null) {
                String appId = MiniAppViewService.this.getAppContext().getAppInfo().getAppId();
                if (appId == null) {
                    appId = "";
                }
                HostProcessBridge.notifyLifecycle(currentActivity, appId, "onPause", buildExitParam());
            }
        }

        public final void onStop() {
            MiniAppViewService.this.getAppContext().getLog().i("MiniAppViewService", "#onStop");
            MiniAppViewService.this.getMMiniAppViewHelper().onStop();
            FragmentActivity currentActivity = MiniAppViewService.this.getAppContext().getCurrentActivity();
            if (currentActivity != null) {
                String appId = MiniAppViewService.this.getAppContext().getAppInfo().getAppId();
                if (appId == null) {
                    appId = "";
                }
                HostProcessBridge.notifyLifecycle(currentActivity, appId, "onStop", buildExitParam());
            }
        }

        @Override // com.bytedance.bdp.bdpbase.core.container.IBdpAppView
        public void onResume() {
            MiniAppViewService.this.getAppContext().getLog().i("MiniAppViewService", "#onResume");
            ((MiniAppAdManagerService) MiniAppViewService.this.getAppContext().getService(MiniAppAdManagerService.class)).onResumeActivity();
            if (((MiniAppAdManagerService) MiniAppViewService.this.getAppContext().getService(MiniAppAdManagerService.class)).isShowingVideoAd()) {
                return;
            }
            MiniAppViewService.this.getMMiniAppViewHelper().onResume();
            FragmentActivity currentActivity = MiniAppViewService.this.getAppContext().getCurrentActivity();
            if (currentActivity != null) {
                String appId = MiniAppViewService.this.getAppContext().getAppInfo().getAppId();
                if (appId == null) {
                    appId = "";
                }
                HostProcessBridge.notifyLifecycle(currentActivity, appId, "onResume", null);
            }
            if (((MiniAppStatusService) MiniAppViewService.this.getAppContext().getService(MiniAppStatusService.class)).isFloatState()) {
                ((LaunchScheduler) MiniAppViewService.this.getAppContext().getService(LaunchScheduler.class)).screenStateChange(1);
            } else {
                ((LaunchScheduler) MiniAppViewService.this.getAppContext().getService(LaunchScheduler.class)).screenStateChange(6);
            }
        }

        public BdpAppViewImpl() {
        }

        public final void onNewIntent(SchemaInfo schemaInfo, LaunchData launchData) {
            Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
            Intrinsics.checkNotNullParameter(launchData, "launchData");
            BdpAppContextLogger log = MiniAppViewService.this.getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#onNewIntent schema=");
            sb.append(schemaInfo);
            log.i("MiniAppViewService", StringBuilderCache.release(sb));
            ((ForeBackgroundService) MiniAppViewService.this.getAppContext().getService(ForeBackgroundService.class)).pauseBackgroundOverLimitTimeStrategy();
            ((LaunchScheduler) MiniAppViewService.this.getAppContext().getService(LaunchScheduler.class)).restartOnNewIntent(schemaInfo, launchData);
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final void sendCustomEvent(String event, Bundle bundle) {
            Intrinsics.checkNotNullParameter(event, "event");
            BdpAppContextLogger log = MiniAppViewService.this.getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#onCustomEvent event=");
            sb.append(event);
            log.i("MiniAppViewService", StringBuilderCache.release(sb));
            boolean z = false;
            if (event.length() == 0) {
            }
            switch (event.hashCode()) {
                case -1060856425:
                    if (event.equals("drag_start")) {
                        InnerEventHelper.mpInteractiveStart(MiniAppViewService.this.getAppContext());
                        break;
                    }
                    break;
                case -934426579:
                    if (event.equals("resume")) {
                        InnerEventHelper.mpInteractiveResume(MiniAppViewService.this.getAppContext());
                        break;
                    }
                    break;
                case 106440182:
                    if (event.equals("pause")) {
                        InnerEventHelper.mpInteractivePause(MiniAppViewService.this.getAppContext());
                        break;
                    }
                    break;
                case 1431246216:
                    if (event.equals("drag_result")) {
                        MiniAppContext appContext = MiniAppViewService.this.getAppContext();
                        if (bundle != null) {
                            z = bundle.getBoolean("result");
                        }
                        InnerEventHelper.mpInteractiveResult(appContext, z);
                        break;
                    }
                    break;
            }
        }

        public final void onActivityResult(int i, int i2, Intent intent) {
            BdpAppContextLogger log = MiniAppViewService.this.getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#onActivityResult reqCode=");
            sb.append(i);
            sb.append(" resCode=");
            sb.append(i2);
            log.i("MiniAppViewService", StringBuilderCache.release(sb));
            MiniAppViewService.this.getMMiniAppViewHelper().onActivityResult(i, i2, intent);
        }

        public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            Intrinsics.checkNotNullParameter(grantResults, "grantResults");
            BdpAppContextLogger log = MiniAppViewService.this.getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#onRequestPermissionsResult reqCode=");
            sb.append(i);
            sb.append(" grantResults=");
            sb.append(grantResults);
            sb.append(" permissions=");
            sb.append(permissions);
            log.i("MiniAppViewService", StringBuilderCache.release(sb));
            MiniAppViewService.this.getMMiniAppViewHelper().onRequestPermissionsResult(i, permissions, grantResults);
        }
    }

    public final class TTAppbrandViewImpl implements TTAppbrandView {
        @Override // com.tt.miniapp.mvp.TTAppbrandView
        public void onDOMReady() {
            MiniAppViewService.this.getAppContext().getLog().i("MiniAppViewService", "#onDOMReady");
            MiniAppViewService.this.getMMiniAppViewHelper().onDOMReady();
        }

        @Override // com.tt.miniapp.mvp.TTAppbrandView
        public void onFirstMeaningfulPaint() {
            MiniAppViewService.this.getAppContext().getLog().i("MiniAppViewService", "#onFMP");
            MiniAppViewService.this.getMMiniAppViewHelper().onFirstMeaningfulPaint();
        }

        @Override // com.tt.miniapp.mvp.TTAppbrandView
        public void onUpdateMiniAppLaunchConfig() {
            MiniAppViewService.this.getAppContext().getLog().i("MiniAppViewService", "#onUpdateMiniAppLaunchConfig");
            MiniAppViewService.this.getMMiniAppViewHelper().onUpdateMiniAppLaunchConfig();
            MiniAppViewService.this.getMiniAppView().onUpdateMiniAppLaunchConfig();
        }

        @Override // com.tt.miniapp.mvp.TTAppbrandView
        public void loadSkeletonSuccess() {
            String entryPath;
            String strValueOf;
            List<String> listLIZLLL;
            SkeletonService skeletonService = (SkeletonService) MiniAppViewService.this.getAppContext().getService(SkeletonService.class);
            if (!skeletonService.enableSkeleton(MiniAppViewService.this.getAppContext().getAppInfo().getSchemeInfo())) {
                return;
            }
            AppConfig appConfigCache = ((AbsPkgSource) MiniAppViewService.this.getAppContext().getService(AbsPkgSource.class)).getAppConfigCache();
            SchemaInfo schemeInfo = MiniAppViewService.this.getAppContext().getAppInfo().getSchemeInfo();
            if (schemeInfo == null || (strValueOf = schemeInfo.getStartPage()) == null) {
                if (appConfigCache != null) {
                    entryPath = appConfigCache.getEntryPath();
                } else {
                    entryPath = null;
                }
                strValueOf = String.valueOf(entryPath);
            }
            if (appConfigCache != null && (listLIZLLL = appConfigCache.LIZLLL()) != null && listLIZLLL.contains(strValueOf)) {
                int skeletonStrategy = skeletonService.getSkeletonStrategy();
                if (skeletonStrategy != 1 && skeletonStrategy != 2 && skeletonStrategy != 4) {
                    return;
                }
                BdpPool.runOnMain(new ALambdaS842S0100000_11(MiniAppViewService.this, 612));
            }
        }

        public TTAppbrandViewImpl() {
        }

        @Override // com.tt.miniapp.mvp.TTAppbrandView
        public void onProgressChanged(int i) {
            MiniAppViewService.this.getMiniAppView().onProgressChanged(i);
        }

        @Override // com.tt.miniapp.mvp.TTAppbrandView
        public void postError(ErrorCodeEvent errorCodeEvent) {
            Intrinsics.checkNotNullParameter(errorCodeEvent, "errorCodeEvent");
            MiniAppViewService.this.getMMiniAppViewHelper().postError(errorCodeEvent);
        }

        @Override // com.tt.miniapp.mvp.TTAppbrandView
        public void forceFallbackToNotOnline(ErrorCodeEvent errorCodeEvent) {
            Intrinsics.checkNotNullParameter(errorCodeEvent, "errorCodeEvent");
            MiniAppViewService.this.getAppContext().getLog().i("MiniAppViewService", "#forceFallbackToNotOnline");
            MiniAppViewService.this.getMMiniAppViewHelper().forceFallbackToNotOnline(errorCodeEvent);
        }

        @Override // com.tt.miniapp.mvp.TTAppbrandView
        public void metaExpired(ErrorCodeEvent errorCodeEvent) {
            Intrinsics.checkNotNullParameter(errorCodeEvent, "errorCodeEvent");
            MiniAppViewService.this.getAppContext().getLog().i("MiniAppViewService", "#metaExpired");
            MiniAppViewService.this.getMMiniAppViewHelper().metaExpired(errorCodeEvent);
        }

        @Override // com.tt.miniapp.mvp.TTAppbrandView
        public void mismatchHost(ErrorCodeEvent errorCodeEvent) {
            Intrinsics.checkNotNullParameter(errorCodeEvent, "errorCodeEvent");
            MiniAppViewService.this.getAppContext().getLog().e("MiniAppViewService", "#mismatchHost");
            MiniAppViewService.this.getMMiniAppViewHelper().mismatchHost(errorCodeEvent);
        }

        @Override // com.tt.miniapp.mvp.TTAppbrandView
        public void noPermission(ErrorCodeEvent errorCodeEvent) {
            Intrinsics.checkNotNullParameter(errorCodeEvent, "errorCodeEvent");
            MiniAppViewService.this.getAppContext().getLog().e("MiniAppViewService", "#noPermission");
            MiniAppViewService.this.getMMiniAppViewHelper().noPermission(errorCodeEvent);
        }

        @Override // com.tt.miniapp.mvp.TTAppbrandView
        public void notOnline(ErrorCodeEvent errorCodeEvent) {
            Intrinsics.checkNotNullParameter(errorCodeEvent, "errorCodeEvent");
            MiniAppViewService.this.getAppContext().getLog().i("MiniAppViewService", "#notOnline");
            MiniAppViewService.this.getMMiniAppViewHelper().notOnline(errorCodeEvent);
        }

        @Override // com.tt.miniapp.mvp.TTAppbrandView
        public void showNotSupportView(ErrorCodeEvent errorCodeEvent) {
            Intrinsics.checkNotNullParameter(errorCodeEvent, "errorCodeEvent");
            MiniAppViewService.this.getAppContext().getLog().e("MiniAppViewService", "#showNotSupportView");
            MiniAppViewService.this.getMMiniAppViewHelper().showNotSupportView(errorCodeEvent);
        }

        @Override // com.tt.miniapp.mvp.TTAppbrandView
        public void onEnvironmentReady(boolean z) {
            MiniAppViewService.this.getAppContext().getLog().i("MiniAppViewService", "#onEnvironmentReady");
            MiniAppViewService.this.getMiniAppView().onEnvironmentReady(z);
            MiniAppViewService.this.getMMiniAppViewHelper().onEnvironmentReady(z);
        }

        @Override // com.tt.miniapp.mvp.TTAppbrandView
        public void onFirstScreenPaint(long j) {
            BdpAppContextLogger log = MiniAppViewService.this.getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#onFSP fspDur=");
            sb.append(j);
            log.i("MiniAppViewService", StringBuilderCache.release(sb));
            MiniAppViewService.this.getMMiniAppViewHelper().onFirstScreenPaint(j);
        }

        @Override // com.tt.miniapp.mvp.TTAppbrandView
        public void onStartLaunch(boolean z) {
            TimeMeter timeMeter;
            BdpAppContextLogger log = MiniAppViewService.this.getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#onStartLaunch showLoading=");
            sb.append(z);
            log.i("MiniAppViewService", StringBuilderCache.release(sb));
            MiniAppViewService.this.getMMiniAppViewHelper().onStartLaunch(z);
            MiniAppView miniAppView = MiniAppViewService.this.getMiniAppView();
            MiniAppViewHelper mMiniAppViewHelper = MiniAppViewService.this.getMMiniAppViewHelper();
            if (mMiniAppViewHelper != null) {
                timeMeter = mMiniAppViewHelper.mLoadStartTime;
            } else {
                timeMeter = null;
            }
            miniAppView.onStartLaunch(z, timeMeter);
        }

        @Override // com.tt.miniapp.mvp.TTAppbrandView
        public void requestAppInfoFail(ErrorCodeEvent errorCodeEvent) {
            Intrinsics.checkNotNullParameter(errorCodeEvent, "errorCodeEvent");
            BdpAppContextLogger log = MiniAppViewService.this.getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#requestAppInfoFail errCode=");
            sb.append(errorCodeEvent.getCode());
            sb.append(" errMsg=");
            sb.append(errorCodeEvent.getDetailMsg());
            log.e("MiniAppViewService", StringBuilderCache.release(sb));
            MiniAppViewService.this.getMMiniAppViewHelper().requestAppInfoFail(errorCodeEvent);
        }

        @Override // com.tt.miniapp.mvp.TTAppbrandView
        public void miniAppDownloadInstallFail(ErrorCodeEvent errorCodeEvent) {
            Intrinsics.checkNotNullParameter(errorCodeEvent, "errorCodeEvent");
            BdpAppContextLogger log = MiniAppViewService.this.getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#miniAppDownloadInstallFail errCode=");
            sb.append(errorCodeEvent.getCode());
            sb.append(" errMsg=");
            sb.append(errorCodeEvent.getDetailMsg());
            log.e("MiniAppViewService", StringBuilderCache.release(sb));
            MiniAppViewService.this.getMiniAppView().miniAppDownloadInstallFail();
            MiniAppViewService.this.getMMiniAppViewHelper().miniAppDownloadInstallFail(errorCodeEvent);
        }

        @Override // com.tt.miniapp.mvp.TTAppbrandView
        public void requestAppInfoSuccess(AppInfo appInfo) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(appInfo, "appInfo");
            BdpAppContextLogger log = MiniAppViewService.this.getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#requestAppInfoSuccess fromType=");
            MetaInfo metaInfo = appInfo.getMetaInfo();
            if (metaInfo != null) {
                numValueOf = Integer.valueOf(metaInfo.fromType);
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            log.i("MiniAppViewService", StringBuilderCache.release(sb));
            MiniAppViewService.this.getMiniAppView().requestAppInfoSuccess(appInfo);
            MiniAppViewService.this.getMMiniAppViewHelper().requestAppInfoSuccess(appInfo);
        }

        @Override // com.tt.miniapp.mvp.TTAppbrandView
        public void offline(ErrorCodeEvent errorCodeEvent, MetaInfo metaInfo) {
            Intrinsics.checkNotNullParameter(errorCodeEvent, "errorCodeEvent");
            MiniAppViewService.this.getAppContext().getLog().e("MiniAppViewService", "#offline");
            MiniAppViewService.this.getMMiniAppViewHelper().offline(errorCodeEvent, metaInfo);
        }

        @Override // com.tt.miniapp.mvp.TTAppbrandView
        public void onWebTimeToInteractive(long j, boolean z) {
            MiniAppViewService.this.getAppContext().getLog().i("MiniAppViewService", "#onWebTTI");
            MiniAppViewService.this.getMMiniAppViewHelper().onWebTimeToInteractive(j, z);
        }

        @Override // com.tt.miniapp.mvp.TTAppbrandView
        public void onFirstContentfulPaint(long j, boolean z) {
            BdpAppContextLogger log = MiniAppViewService.this.getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#onFCP fcpDur=");
            sb.append(j);
            sb.append(" isFirstPage=");
            sb.append(z);
            log.i("MiniAppViewService", StringBuilderCache.release(sb));
            MiniAppViewService.this.getMMiniAppViewHelper().onFirstContentfulPaint(j, z);
        }

        @Override // com.tt.miniapp.mvp.TTAppbrandView
        public void onWebFirstInputDelay(long j, boolean z) {
            BdpAppContextLogger log = MiniAppViewService.this.getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#onWebFirstInputDelay dur=");
            sb.append(j);
            sb.append(" isFirstPage=");
            sb.append(z);
            log.i("MiniAppViewService", StringBuilderCache.release(sb));
            MiniAppViewService.this.getMMiniAppViewHelper().onWebFirstInputDelay(j, z);
        }

        @Override // com.tt.miniapp.mvp.TTAppbrandView
        public void onWebTotalBlockTime(long j, boolean z) {
            BdpAppContextLogger log = MiniAppViewService.this.getAppContext().getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#onWebTotalBlockTime dur=");
            sb.append(j);
            sb.append(" isFirstPage=");
            sb.append(z);
            log.i("MiniAppViewService", StringBuilderCache.release(sb));
            MiniAppViewHelper mMiniAppViewHelper = MiniAppViewService.this.getMMiniAppViewHelper();
            if (mMiniAppViewHelper != null) {
                mMiniAppViewHelper.onWebTotalBlockTime(j, z);
            }
        }

        @Override // com.tt.miniapp.mvp.TTAppbrandView
        public void onLargestContentfulPaint(long j, boolean z, String triggerScene, JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(triggerScene, "triggerScene");
            MiniAppViewService.this.getAppContext().getLog().i("MiniAppViewService", "#onLCP");
            MiniAppViewHelper mMiniAppViewHelper = MiniAppViewService.this.getMMiniAppViewHelper();
            if (mMiniAppViewHelper != null) {
                mMiniAppViewHelper.onLargestContentfulPaint(j, z, triggerScene, jSONObject);
            }
        }
    }

    public final Activity getBindActivity() {
        return ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getCurrentActivity();
    }

    public final KeyboardDialog getKeyboardDialog() {
        KeyboardDialog keyboardDialog = this.keyboardDialog;
        if (keyboardDialog != null) {
            return keyboardDialog;
        }
        KeyboardDialog keyboardDialog2 = new KeyboardDialog(getAppContext());
        this.keyboardDialog = keyboardDialog2;
        keyboardDialog2.setOnKeyboardListener(new KeyboardDialog.OnKeyboardListener() { // from class: com.tt.miniapp.page.MiniAppViewService$getKeyboardDialog$2$1
            @Override // com.tt.miniapp.business.ime.KeyboardDialog.OnKeyboardListener
            public void onKeyboardHeightChanged(int i) {
            }
        });
        return keyboardDialog2;
    }

    public final float getCurrentPageRatio() {
        PageSizeInfo pageSizeInfo = this.latestPageSizeInfo;
        if (pageSizeInfo != null) {
            return pageSizeInfo.getScreenRatio();
        }
        float containerViewInitHeightRate = ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().getContainerViewInitHeightRate();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Real ratio haven't acquired, use config screenRatio: ");
        sb.append(containerViewInitHeightRate);
        BdpLogger.d("MiniAppViewService", StringBuilderCache.release(sb));
        return containerViewInitHeightRate;
    }

    public final void goBackOrFinish() {
        getAppContext().getLog().i("MiniAppViewService", "#goBackOrFinish");
        ExitReason exitReason = ExitReason.TITLE_BAR_BACK_BTN;
        if (!onBackPress(exitReason, "")) {
            ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).tryFinishApp(100, exitReason, "");
        }
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        long jLongValue;
        AppbrandViewWindowRoot viewWindowRoot = getViewWindowRoot();
        Long lValueOf = Long.valueOf(this.destroyDelayTime);
        if (lValueOf.longValue() > 0) {
            jLongValue = lValueOf.longValue();
        } else {
            jLongValue = 350;
        }
        ViewWindowRoot.destroyAllViewWindow$default(viewWindowRoot, jLongValue, false, null, 6, null);
        getAppContext().getLog().i("MiniAppViewService", "#onDestroy");
        ((MiniAppAdManagerService) getAppContext().getService(MiniAppAdManagerService.class)).onDestroyActivity();
        getMMiniAppViewHelper().onDestroy();
    }

    public final void onRestartXScreenViewState() {
        AppbrandViewWindowRoot viewWindowRoot = getMiniAppView().getViewWindowRoot();
        if (viewWindowRoot.getTopNormalViewWindow() != null) {
            List<AppbrandViewWindowBase> allStacksViewList = viewWindowRoot.getAllStacksViewList();
            if (allStacksViewList != null && !allStacksViewList.isEmpty()) {
                for (AppbrandViewWindowBase appbrandViewWindowBase : allStacksViewList) {
                    appbrandViewWindowBase.setMForceIgnoreFullScreen(true);
                    appbrandViewWindowBase.setEnableLift(true);
                    appbrandViewWindowBase.setCurrentState(-4);
                }
                return;
            }
            BdpLogger.e("MiniAppViewService", "restartOnNewIntent viewWindowList is null");
            return;
        }
        BdpLogger.e("MiniAppViewService", "restartOnNewIntent topView is null");
    }

    public final void unBindActivity() {
        ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).setCurrentActivity(null);
        ((KeyBoardHeightService) getAppContext().getService(KeyBoardHeightService.class)).unBind();
        ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).unbind();
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        LaunchInfo bindLaunchInfo = MiniAppLaunchInfoPool.getBindLaunchInfo(appId);
        if (bindLaunchInfo != null) {
            bindLaunchInfo.bindActivity(null);
        }
    }

    public final void setDestroyDelayTime(long j) {
        this.destroyDelayTime = j;
    }

    private final void onBindActivity(Activity activity) {
        Iterator<ActivityBindListener> it = this.activityBindListenerList.iterator();
        while (it.hasNext()) {
            it.next().onBindActivity(activity);
        }
        this.activityBindListenerList.clear();
    }

    public final void registerOnBindActivityListener(ActivityBindListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.hasBoundActivity) {
            Activity bindActivity = getBindActivity();
            if (bindActivity == null) {
                return;
            }
            listener.onBindActivity(bindActivity);
            return;
        }
        this.activityBindListenerList.add(listener);
    }

    public final void onPageDestroyed$miniapp_basic_release(AppbrandSinglePage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        String pageUrl = page.getPageUrl();
        if (pageUrl == null) {
            return;
        }
        this.pageSizeInfoMap.remove(pageUrl);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageDestroyed: ");
        sb.append(pageUrl);
        BdpLogger.i("MiniAppViewService", StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppViewService(MiniAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.miniAppView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(context, 616));
        this.anchorView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 613));
        this.bdpAppView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 614));
        this.ttAppbrandView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 617));
        this.mMiniAppViewHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 615));
        this.pageSizeInfoMap = new ConcurrentHashMap<>();
        this.destroyDelayTime = -1L;
        this.activityBindListenerList = new ArrayList<>();
    }

    public final void onKeyDown(int i, KeyEvent keyEvent) {
        getMiniAppView().dispatchKeyDown(i, keyEvent);
    }

    public final MiniAppView addMiniAppViewToContainer(ViewGroup container, ViewGroup.LayoutParams lp) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(lp, "lp");
        ViewParent parent = getMiniAppView().getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, getMiniAppView());
        }
        container.addView(getMiniAppView(), lp);
        return getMiniAppView();
    }

    public final void startLaunch(SchemaInfo schemaEntity, LaunchData launchData) {
        Intrinsics.checkNotNullParameter(schemaEntity, "schemaEntity");
        Intrinsics.checkNotNullParameter(launchData, "launchData");
        Chain chainCreate = Chain.Companion.create(new ALambdaS234S0300000_11(this, schemaEntity, launchData, 20));
        final ALambdaS331S0300000_11 aLambdaS331S0300000_11 = new ALambdaS331S0300000_11(this, launchData, schemaEntity, 167);
        chainCreate.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.page.MiniAppViewService$startLaunch$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = aLambdaS331S0300000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
    }

    public final boolean onBackPress(ExitReason exitReason, String str) {
        Intrinsics.checkNotNullParameter(exitReason, "exitReason");
        if (getMiniAppView().isShowLoadingView()) {
            getMMiniAppViewHelper().reportCancelLoading$miniapp_basic_release();
            ExitReasonService exitReasonService = (ExitReasonService) getAppContext().getService(ExitReasonService.class);
            ExitReason exitReason2 = ExitReason.LAUNCH_ERROR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cancel loading ");
            sb.append(exitReason.getValue());
            exitReasonService.setExitReason(exitReason2, StringBuilderCache.release(sb));
            AppContextManager.finishAppContext(getAppContext(), 4);
            return true;
        }
        return getMiniAppView().onBackPress(exitReason, str);
    }

    public final void bindActivity(FragmentActivity activity, BdpAppStatusListener bdpAppStatusListener) {
        BaseContainerActivity baseContainerActivity;
        BaseContainerActivity baseContainerActivity2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.hasBoundActivity = true;
        onBindActivity(activity);
        BdpAppContextLogger log = getAppContext().getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#bindActivity activity=");
        sb.append(activity);
        log.i("MiniAppViewService", StringBuilderCache.release(sb));
        FragmentActivity currentActivity = ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).getCurrentActivity();
        ((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).setCurrentActivity(activity);
        if (currentActivity != null && !currentActivity.isFinishing()) {
            if ((currentActivity instanceof BaseContainerActivity) && (baseContainerActivity = (BaseContainerActivity) currentActivity) != null && !baseContainerActivity.isInHostStack() && (activity instanceof BaseContainerActivity) && (baseContainerActivity2 = (BaseContainerActivity) activity) != null && baseContainerActivity2.isInHostStack()) {
                currentActivity.finishAndRemoveTask();
            } else {
                currentActivity.finish();
            }
        }
        BdpPool.executeQuickly(new ALambdaS536S0200000_11(this, activity, 138));
        getMiniAppView().bind(activity);
        ((MiniAppAdManagerService) getAppContext().getService(MiniAppAdManagerService.class)).bindManager(new MiniAppAdManager.Callback() { // from class: com.tt.miniapp.page.MiniAppViewService.bindActivity.2
            public int lastLayoutInDisplayCutoutMode;

            @Override // com.tt.miniapp.ad.manager.MiniAppAdManager.Callback
            public ViewGroup getVideoAdContainer() {
                return null;
            }

            @Override // com.tt.miniapp.ad.context.AdContext
            public BdpAppContext getAppContext() {
                return MiniAppViewService.this.getAppContext();
            }

            private final void enterFullscreen() {
                Window window;
                Activity currentActivity2 = getAppContext().getCurrentActivity();
                if (currentActivity2 != null && (window = currentActivity2.getWindow()) != null) {
                    MiniAppViewService miniAppViewService = MiniAppViewService.this;
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    if (Build.VERSION.SDK_INT >= 28) {
                        this.lastLayoutInDisplayCutoutMode = attributes.layoutInDisplayCutoutMode;
                        attributes.layoutInDisplayCutoutMode = 1;
                    }
                    window.setAttributes(attributes);
                    miniAppViewService.getMiniAppView().setEnterFullscreen();
                }
            }

            @Override // com.tt.miniapp.ad.manager.MiniAppAdManager.Callback
            public void onCloseVideoAd() {
                exitFullscreen();
                ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getAppbrandHomePage().setDragEnable(((MiniAppAdManagerService) getAppContext().getService(MiniAppAdManagerService.class)).isSwipeEnableBefore());
                MiniAppViewHelper mMiniAppViewHelper = MiniAppViewService.this.getMMiniAppViewHelper();
                if (mMiniAppViewHelper != null) {
                    mMiniAppViewHelper.onResume();
                }
                ToastManager.Companion.getGlobalInstance().onVideoAdClose();
            }

            private final void exitFullscreen() {
                Window window;
                AppbrandSinglePage currentPage;
                BdpTitleBar titleBar;
                Activity currentActivity2 = getAppContext().getCurrentActivity();
                if (currentActivity2 != null && (window = currentActivity2.getWindow()) != null) {
                    MiniAppViewService miniAppViewService = MiniAppViewService.this;
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    if (Build.VERSION.SDK_INT >= 28) {
                        attributes.layoutInDisplayCutoutMode = this.lastLayoutInDisplayCutoutMode;
                    }
                    window.setAttributes(attributes);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 5120);
                    AppbrandViewWindowBase topNormalViewWindow = miniAppViewService.getViewWindowRoot().getTopNormalViewWindow();
                    if (topNormalViewWindow != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null && (titleBar = currentPage.getTitleBar()) != null) {
                        titleBar.LIZLLL();
                    }
                }
            }

            @Override // com.tt.miniapp.ad.manager.MiniAppAdManager.Callback
            public void onShowVideoAd() {
                enterFullscreen();
                AppbrandHomePageViewWindow appbrandHomePage = ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getAppbrandHomePage();
                ((MiniAppAdManagerService) getAppContext().getService(MiniAppAdManagerService.class)).setSwipeEnableBefore(appbrandHomePage.isDragEnabled());
                appbrandHomePage.setDragEnable(false);
                MiniAppViewHelper mMiniAppViewHelper = MiniAppViewService.this.getMMiniAppViewHelper();
                if (mMiniAppViewHelper != null) {
                    mMiniAppViewHelper.onPause();
                }
                ToastManager.Companion.getGlobalInstance().onVideoAdShow();
            }
        });
        ((LaunchScheduler) getAppContext().getService(LaunchScheduler.class)).bindView(getTtAppbrandView(), bdpAppStatusListener);
        ((MiniAppAdManagerService) getAppContext().getService(MiniAppAdManagerService.class)).onCreateActivity();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006e A[PHI: r2
      0x006e: PHI (r2v2 boolean) = (r2v1 boolean), (r2v4 boolean) binds: [B:6:0x004b, B:12:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean showFailMessage(java.lang.String r5, boolean r6) {
        /*
            r4 = this;
            java.lang.String r0 = "str"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r4.getAppContext()
            com.bytedance.bdp.appbase.base.log.BdpAppContextLogger r2 = r0.getLog()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "#showFailMessage errMsg="
            r1.append(r0)
            r1.append(r5)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "MiniAppViewService"
            r2.e(r0, r1)
            com.tt.miniapp.page.MiniAppView r0 = r4.getMiniAppView()
            r3 = 1
            r0.setShowFailMessage(r3)
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r4.getAppContext()
            java.lang.Class<com.bytedance.bdp.appbase.service.protocol.skeleton.SkeletonService> r0 = com.bytedance.bdp.appbase.service.protocol.skeleton.SkeletonService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.bytedance.bdp.appbase.service.protocol.skeleton.SkeletonService r0 = (com.bytedance.bdp.appbase.service.protocol.skeleton.SkeletonService) r0
            boolean r0 = r0.isStartPageSkeleton()
            if (r0 == 0) goto L43
            com.tt.miniapp.page.MiniAppView r0 = r4.getMiniAppView()
            r0.forceShowLoading()
        L43:
            com.tt.miniapp.page.MiniAppView r0 = r4.getMiniAppView()
            boolean r2 = r0.isShowLoadingView()
            if (r2 != 0) goto L6e
            java.lang.String r0 = "bdp_stability_config"
            org.json.JSONObject r1 = com.tt.miniapp.settings.data.MiniAppSettingsHelper.getSettings(r0)
            if (r1 == 0) goto L91
            java.lang.String r0 = "show_error_page_feedback"
            boolean r0 = r1.optBoolean(r0)
            if (r0 != r3) goto L91
            com.tt.miniapp.page.MiniAppView r0 = r4.getMiniAppView()
            r0.forceShowLoading()
            com.tt.miniapp.page.MiniAppView r0 = r4.getMiniAppView()
            boolean r2 = r0.isShowLoadingView()
            if (r2 == 0) goto L91
        L6e:
            com.tt.miniapp.page.MiniAppView r0 = r4.getMiniAppView()
            r0.showFailMessage(r5, r6)
            com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig r1 = com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig.getCustomUiConfig()
            java.lang.String r0 = "getCustomUiConfig()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomLaunchViewConfig r0 = r1.getBdpCustomLaunchViewConfig()
            if (r0 == 0) goto L91
            com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomLaunchViewConfig r0 = r1.getBdpCustomLaunchViewConfig()
            com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomLaunchViewConfig$LaunchLoadingListener r0 = r0.getLaunchLoadingListener()
            if (r0 == 0) goto L91
            r0.onLoadingFail(r5)
        L91:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.page.MiniAppViewService.showFailMessage(java.lang.String, boolean):boolean");
    }

    public final void checkPageSizeChange$miniapp_basic_release(String str, int i, int i2, float f, boolean z, String from) {
        String str2;
        String strRelease;
        String strRelease2;
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkPageSizeChange(");
        sb.append(from);
        sb.append("): url: [");
        sb.append(str);
        sb.append("], interactive: [");
        sb.append(z);
        sb.append("]\n");
        String strRelease3 = StringBuilderCache.release(sb);
        if (str != null && f >= 0.0f && f <= 1.0f) {
            PageSizeInfo pageSizeInfo = new PageSizeInfo(str, i, i2, f, z);
            PageSizeInfo pageSizeInfo2 = this.pageSizeInfoMap.get(str);
            PageSizeInfo pageSizeInfo3 = this.latestPageSizeInfo;
            if (pageSizeInfo3 == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease3);
                sb2.append("Cold boot, record only (");
                sb2.append(pageSizeInfo.getHeight());
                sb2.append(", ");
                sb2.append(pageSizeInfo.getWidth());
                sb2.append(", ");
                sb2.append(pageSizeInfo.getScreenRatio());
                sb2.append(')');
                strRelease2 = StringBuilderCache.release(sb2);
            } else if (pageSizeInfo2 == null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease3);
                sb3.append("First open url, record only (");
                sb3.append(pageSizeInfo.getHeight());
                sb3.append(", ");
                sb3.append(pageSizeInfo.getWidth());
                sb3.append(", ");
                sb3.append(pageSizeInfo.getScreenRatio());
                sb3.append(')');
                strRelease2 = StringBuilderCache.release(sb3);
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strRelease3);
                if (Intrinsics.areEqual(pageSizeInfo.getUrl(), pageSizeInfo3.getUrl())) {
                    str2 = "Same page: ";
                } else {
                    str2 = "Different page: ";
                }
                sb4.append(str2);
                String strRelease4 = StringBuilderCache.release(sb4);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(strRelease4);
                if (pageSizeInfo.getHeight() == pageSizeInfo2.getHeight() && pageSizeInfo.getWidth() == pageSizeInfo2.getWidth()) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("Unchanged, ignore (");
                    sb6.append(pageSizeInfo.getHeight());
                    sb6.append(", ");
                    sb6.append(pageSizeInfo.getWidth());
                    sb6.append(", ");
                    sb6.append(pageSizeInfo.getScreenRatio());
                    sb6.append(')');
                    strRelease = StringBuilderCache.release(sb6);
                } else {
                    JscCoreService jscCoreService = (JscCoreService) getAppContext().getService(JscCoreService.class);
                    int width = pageSizeInfo.getWidth();
                    int height = pageSizeInfo.getHeight();
                    String cleanPath = PageUtil.getCleanPath(pageSizeInfo.getUrl());
                    Intrinsics.checkNotNullExpressionValue(cleanPath, "getCleanPath(newSize.url)");
                    jscCoreService.sendOnPageReSize(width, height, cleanPath, z, pageSizeInfo.getScreenRatio());
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("Changed, send (");
                    sb7.append(pageSizeInfo2.getHeight());
                    sb7.append(", ");
                    sb7.append(pageSizeInfo2.getWidth());
                    sb7.append(", ");
                    sb7.append(pageSizeInfo2.getScreenRatio());
                    sb7.append(") -> (");
                    sb7.append(pageSizeInfo.getHeight());
                    sb7.append(", ");
                    sb7.append(pageSizeInfo.getWidth());
                    sb7.append(", ");
                    sb7.append(pageSizeInfo.getScreenRatio());
                    sb7.append(')');
                    strRelease = StringBuilderCache.release(sb7);
                }
                sb5.append(strRelease);
                strRelease2 = StringBuilderCache.release(sb5);
            }
            BdpLogger.d("MiniAppViewService", strRelease2);
            this.pageSizeInfoMap.put(str, pageSizeInfo);
            this.latestPageSizeInfo = pageSizeInfo;
        }
    }
}
