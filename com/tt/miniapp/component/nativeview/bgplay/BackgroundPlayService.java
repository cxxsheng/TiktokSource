package com.tt.miniapp.component.nativeview.bgplay;

import android.app.Application;
import android.content.Intent;
import android.provider.Settings;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.video.VideoComponent;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import com.tt.miniapphost.util.ProcessIpcUtil;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BackgroundPlayService extends ContextService<MiniAppContext> {
    public final String TAG;
    public boolean isBgPlayShowing;
    public final MiniAppContext miniAppContext;
    public boolean waitToRequestPermission;

    public final MiniAppContext getMiniAppContext() {
        return this.miniAppContext;
    }

    public final boolean isBackgroundPlayShowing() {
        return this.isBgPlayShowing;
    }

    public final void checkAndRequestBgPlayPermission() {
        if (!this.waitToRequestPermission) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d(this.TAG, "not need to request bg play permission");
            }
        } else {
            this.waitToRequestPermission = false;
            BdpLogger.i(this.TAG, "request video bg play permission");
            ((AuthorizationService) this.miniAppContext.getService(AuthorizationService.class)).getAuthorizeManager().requestBdpAppPermission(new AppPermissionRequest(CollectionsKt__CollectionsKt.mutableListOf(MiniAppPermissions.VIDEO_BACKGROUND_PLAY), null), new AppAuthorizeCallback() { // from class: com.tt.miniapp.component.nativeview.bgplay.BackgroundPlayService.checkAndRequestBgPlayPermission.1
                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                public void onDenied(AppPermissionResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("AppAuthorizeCallback", "request bg play permission onDenied");
                    }
                    BackgroundPlayService.this.monitorVideoBgPlay(-1000);
                }

                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                public void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("AppAuthorizeCallback", "request bg play permission onFail");
                    }
                }

                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
                public void onGranted(AppPermissionResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    BdpLogger.i("AppAuthorizeCallback", "request bg play permission onGranted");
                    if (Settings.canDrawOverlays(BackgroundPlayService.this.getMiniAppContext().getApplicationContext())) {
                        if (DebugUtil.DEBUGLOG) {
                            BdpLogger.d("AppAuthorizeCallback", "already has system float window permission");
                        }
                    } else {
                        FragmentActivity currentActivity = BackgroundPlayService.this.getMiniAppContext().getCurrentActivity();
                        if (currentActivity == null) {
                            return;
                        }
                        new BdpActivityResultRequest(currentActivity).startForResult(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION"), new BdpActivityResultRequest.Callback() { // from class: com.tt.miniapp.component.nativeview.bgplay.BackgroundPlayService$checkAndRequestBgPlayPermission$1$onGranted$1
                            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
                            public final void onActivityResult(int i, int i2, Intent intent) {
                                if (DebugUtil.DEBUGLOG) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("onResult  ");
                                    sb.append(i);
                                    sb.append(", ");
                                    sb.append(i2);
                                    BdpLogger.d("AppAuthorizeCallback", StringBuilderCache.release(sb));
                                }
                            }
                        });
                    }
                }
            }, null);
        }
    }

    public final void checkPlayVideoInBackground() {
        long lastPlayStartTime;
        Application applicationContext = this.miniAppContext.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "miniAppContext.applicationContext");
        if ((!ProcessIpcUtil.isCurrentAppForeground(applicationContext) || SystemEventCapture.INSTANCE.checkHasRecentAppOrHome()) && DevicesUtil.isScreenOn(applicationContext)) {
            JSONObject jSONObject = SettingsDAO.getJSONObject(applicationContext, com.tt.miniapp.settings.keys.Settings.BDP_VIDEO_CONFIG, Settings.BdpVideoConfig.BG_PLAY_CONFIG);
            if (jSONObject != null && jSONObject.optInt("switch", 1) != 1) {
                BdpLogger.i(this.TAG, "setting switch off, not need for bg play");
                return;
            }
            int currentWebViewId = ((MiniAppStatusService) this.miniAppContext.getService(MiniAppStatusService.class)).getCurrentWebViewId();
            if (currentWebViewId < 0) {
                BdpLogger.e(this.TAG, "can not locate current webview id,not need for bg play");
                return;
            }
            List<BaseAppComponent> componentsByName = ((NativeComponentService) this.miniAppContext.getService(NativeComponentService.class)).getComponentsByName(currentWebViewId, UGCMonitor.TYPE_VIDEO);
            if (componentsByName.isEmpty()) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d(this.TAG, "no video component found,not need for bg play");
                    return;
                }
                return;
            }
            BaseAppComponent baseAppComponent = null;
            for (BaseAppComponent baseAppComponent2 : componentsByName) {
                if (baseAppComponent2 instanceof VideoComponent) {
                    VideoComponent videoComponent = (VideoComponent) baseAppComponent2;
                    if (videoComponent.isPlayingBeforePause()) {
                        long lastPlayStartTime2 = videoComponent.getLastPlayStartTime();
                        VideoComponent videoComponent2 = (VideoComponent) baseAppComponent;
                        if (videoComponent2 != null) {
                            lastPlayStartTime = videoComponent2.getLastPlayStartTime();
                        } else {
                            lastPlayStartTime = 0;
                        }
                        if (lastPlayStartTime2 > lastPlayStartTime) {
                            baseAppComponent = baseAppComponent2;
                        }
                    }
                }
            }
            VideoComponent videoComponent3 = (VideoComponent) baseAppComponent;
            if (videoComponent3 == null) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d(this.TAG, "no video component playing, not need for bg play");
                    return;
                }
                return;
            }
            Intrinsics.checkNotNull(baseAppComponent);
            if (!videoComponent3.enablePlayInBackground()) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d(this.TAG, "not set enable play in background,not need for bg play");
                    return;
                }
                return;
            }
            AuthorizeManager authorizeManager = ((AuthorizationService) this.miniAppContext.getService(AuthorizationService.class)).getAuthorizeManager();
            BdpPermission bdpPermission = MiniAppPermissions.VIDEO_BACKGROUND_PLAY;
            if (!authorizeManager.hasRequestedBefore(bdpPermission)) {
                this.waitToRequestPermission = true;
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d(this.TAG, "not request bg play before , wait to request next time on resume");
                    return;
                }
                return;
            }
            if (authorizeManager.isGranted(bdpPermission)) {
                videoComponent3.playInBackground();
                return;
            } else {
                BdpLogger.i(this.TAG, "user not granted to play in background");
                monitorVideoBgPlay(-1000);
                return;
            }
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.TAG, "not app enter background scene, not need for bg play");
        }
    }

    public final void setBackgroundPlayShowing(boolean z) {
        this.isBgPlayShowing = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackgroundPlayService(MiniAppContext miniAppContext) {
        super(miniAppContext);
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
        this.miniAppContext = miniAppContext;
        this.TAG = "BgPlay_Service";
    }

    public final void monitorVideoBgPlay(final int i) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.component.nativeview.bgplay.BackgroundPlayService.monitorVideoBgPlay.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AppBrandMonitor.statusRate(BackgroundPlayService.this.getMiniAppContext(), null, null, "mp_video_bg_play", i, new JSONObject());
            }
        });
    }
}
