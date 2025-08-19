package com.tt.miniapp.component.nativeview.video;

import X.C0XNL;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.bdp.serviceapi.hostimpl.video.BdpVideoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.tt.miniapp.ad.manager.VideoPatchAdManager;
import com.tt.miniapp.ad.service.BdpAdDependService;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.Event;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import com.tt.miniapp.component.nativeview.video.VideoEvents;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.manager.AudioBroadcastManager;
import com.tt.miniapp.video.core.PluginVideoController;
import com.tt.miniapp.video.patchad.PatchAdVideoController;
import com.tt.miniapp.video.patchad.PatchAdVideoView;
import com.tt.miniapp.video.plugin.base.IVideoPlugin;
import com.tt.miniapp.view.ScreenVisibilityDetector;
import com.tt.miniapp.view.webcore.ComponentConfig;
import com.tt.miniapphost.util.UIUtils;
import com.vivo.push.BuildConfig;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public class VideoView extends PatchAdVideoView implements ScreenVisibilityDetector.OnScreenVisibilityChangedListener {
    public final String TAG;
    public final MiniAppContext appContext;
    public final BroadcastReceiver mBecomingNoisyReceiver;
    public final Context mContext;
    public boolean mIsVideoPlayingBeforePause;
    public boolean mIsVideoShouldPlayBeforePause;
    public final VideoPatchAdManager mPatchAdManager;
    public Runnable mScheduleResumeRunnable;
    public final VideoModelWrap videoModel;

    public interface EventSubscriber {
        void onEvent(Event event);
    }

    public boolean com_tt_miniapp_component_nativeview_video_VideoView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.miniapp.video.patchad.PatchAdVideoView, com.tt.miniapp.video.TTVideoView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_component_nativeview_video_VideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void updateView(VideoModelWrap entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
    }

    public final MiniAppContext getAppContext() {
        return this.appContext;
    }

    public final BroadcastReceiver getMBecomingNoisyReceiver() {
        return this.mBecomingNoisyReceiver;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final boolean getMIsVideoPlayingBeforePause() {
        return this.mIsVideoPlayingBeforePause;
    }

    public final boolean getMIsVideoShouldPlayBeforePause() {
        return this.mIsVideoShouldPlayBeforePause;
    }

    @Override // com.tt.miniapp.video.patchad.PatchAdVideoCallback
    public VideoPatchAdManager getPatchAdManager() {
        return this.mPatchAdManager;
    }

    public String getTAG() {
        return this.TAG;
    }

    public final VideoModelWrap getVideoModel() {
        return this.videoModel;
    }

    public final boolean isVideoPlayingBeforePause() {
        return this.mIsVideoPlayingBeforePause;
    }

    public void removeView() {
        releaseSelf();
    }

    @Override // com.tt.miniapp.video.patchad.PatchAdVideoCallback
    public String getPostRollAdUnitId() {
        return this.videoModel.postRollUnitId;
    }

    @Override // com.tt.miniapp.video.patchad.PatchAdVideoCallback
    public String getPreRollAdUnitId() {
        return this.videoModel.preRollUnitId;
    }

    public final boolean isPlaying() {
        return this.mVideoController.isVideoPlaying();
    }

    public final void resetVideoPlayingBeforePause() {
        if (this.mIsVideoPlayingBeforePause) {
            this.mIsVideoPlayingBeforePause = false;
        }
    }

    public final boolean isMute() {
        return getVideoController().isMute();
    }

    public final boolean isPlayFullScreen() {
        PatchAdVideoController videoController = getVideoController();
        if (videoController != null) {
            return videoController.isFullScreen();
        }
        return false;
    }

    public final void unSetRoundRect() {
        PatchAdVideoController videoController = getVideoController();
        if (videoController != null) {
            videoController.restoreFromRoundRect();
        }
    }

    @Override // com.tt.miniapp.video.TTVideoView
    public boolean onBackPressed() {
        if (super.onBackPressed()) {
            return true;
        }
        PatchAdVideoController videoController = getVideoController();
        if (videoController == null || !videoController.isFullScreen()) {
            return false;
        }
        videoController.interceptFullScreen(false, VideoEvents.OnVideoLogicEvent.Action.EXIT_FULLSCREEN_BY_BACK_BUTTON);
        return true;
    }

    public final void onClickMore() {
        PatchAdVideoController videoController = getVideoController();
        if (videoController != null && videoController.isFullScreen()) {
            videoController.interceptFullScreen(false, VideoEvents.OnVideoLogicEvent.Action.EXIT_FULLSCREEN_BY_CLICK_MORE);
        }
    }

    public void onViewResume() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(getTAG(), "onViewResume");
        }
        final PatchAdVideoController videoController = getVideoController();
        if (videoController != null) {
            if (this.mIsVideoPlayingBeforePause || (this.mIsVideoShouldPlayBeforePause && this.mVideoController.isVideoLooping())) {
                Runnable runnable = new Runnable() { // from class: com.tt.miniapp.component.nativeview.video.VideoView$onViewResume$1$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BdpLogger.i(this.this$0.getTAG(), "onView resume start video");
                        videoController.startVideo(VideoEvents.OnVideoLogicEvent.Action.RESUME_BY_PAGE);
                        this.this$0.mScheduleResumeRunnable = null;
                    }
                };
                this.mScheduleResumeRunnable = runnable;
                Intrinsics.checkNotNull(runnable);
                BdpPool.postMain(100L, runnable);
            }
            videoController.resumePatchAd();
        }
    }

    private final void releaseSelf() {
        getVideoController().notifyPatchAdEvent(BuildConfig.VERSION_CODE, new Bundle());
        PluginVideoController pluginVideoController = this.mVideoController;
        if (pluginVideoController != null && pluginVideoController.isFullScreen() && !this.mVideoController.isKeepFullScreen()) {
            exitFullScreen(VideoEvents.OnVideoLogicEvent.Action.EXIT_FULLSCREEN_BY_DESTROY);
        }
        getVideoController().destroyPatchAd();
        getVideoController().releaseMedia();
        Context context = this.mContext;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity) == 0 && !WindowAdapterUtil.isAdaptLargeScreenAndEnableOrientation(context)) {
                MiniAppLaunchConfig miniAppLaunchConfig = ((MiniAppStatusService) this.appContext.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig();
                Intrinsics.checkNotNullExpressionValue(miniAppLaunchConfig, "appContext.getService(Mi…java).miniAppLaunchConfig");
                UIUtils.setActivityOrientation(miniAppLaunchConfig, activity, 1);
            }
        }
        AudioBroadcastManager.INSTANCE.unregister(this.mBecomingNoisyReceiver);
    }

    public final void onViewPause() {
        boolean z;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(getTAG(), "onViewPause");
        }
        Runnable runnable = this.mScheduleResumeRunnable;
        if (runnable != null) {
            TimonTransmit.android_view_View_removeCallbacks(this, runnable);
            this.mScheduleResumeRunnable = null;
            return;
        }
        if (getVideoController() == null) {
            return;
        }
        this.mIsVideoShouldPlayBeforePause = getVideoController().isShouldPlay();
        if (!getVideoController().isVideoPlaying() && !this.mIsVideoPlayingBeforePause) {
            z = false;
        } else {
            z = true;
        }
        this.mIsVideoPlayingBeforePause = z;
        if (ComponentConfig.Companion.getVideoStateBugfix() || this.mIsVideoPlayingBeforePause || this.mIsVideoShouldPlayBeforePause) {
            BdpLogger.i(getTAG(), "onViewPause pause video");
            getVideoController().pauseVideo(VideoEvents.OnVideoLogicEvent.Action.PAUSE_BY_PAGE);
        }
        getVideoController().pausePatchAd();
        getVideoController().reportLeave();
    }

    public final void onViewStop() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(getTAG(), "onViewStop");
        }
        PatchAdVideoController videoController = getVideoController();
        if (videoController != null) {
            if (ComponentConfig.Companion.getVideoStateBugfix() || ((this.mIsVideoPlayingBeforePause || this.mIsVideoShouldPlayBeforePause) && videoController.isVideoPlaying())) {
                BdpLogger.i(getTAG(), "onViewStop pause video");
                videoController.pauseVideo(VideoEvents.OnVideoLogicEvent.Action.PAUSE_BY_PAGE);
            }
            videoController.pausePatchAd();
            videoController.reportLeave();
        }
    }

    public final void setMIsVideoPlayingBeforePause(boolean z) {
        this.mIsVideoPlayingBeforePause = z;
    }

    public final void setMIsVideoShouldPlayBeforePause(boolean z) {
        this.mIsVideoShouldPlayBeforePause = z;
    }

    public final void addVideoPlugin(IVideoPlugin videoPlugin) {
        Intrinsics.checkNotNullParameter(videoPlugin, "videoPlugin");
        PluginVideoController pluginVideoController = this.mVideoController;
        if (pluginVideoController != null) {
            pluginVideoController.addPlugin(videoPlugin);
        }
    }

    @Override // com.tt.miniapp.video.TTVideoView
    public void initView(VideoModelWrap videoModelWrap) {
        Intrinsics.checkNotNullParameter(videoModelWrap, "videoModelWrap");
        super.initView(videoModelWrap);
        AudioBroadcastManager.INSTANCE.registerBecomingNoisyListener(this.mBecomingNoisyReceiver);
    }

    public final void removeVideoPlugin(IVideoPlugin videoPlugin) {
        Intrinsics.checkNotNullParameter(videoPlugin, "videoPlugin");
        PluginVideoController pluginVideoController = this.mVideoController;
        if (pluginVideoController != null) {
            pluginVideoController.removePlugin(videoPlugin);
        }
    }

    public final void setRoundRect(float f) {
        PatchAdVideoController videoController = getVideoController();
        if (videoController != null) {
            videoController.setRoundRect(f);
        }
    }

    public void startUpdateVideoModel(VideoModelWrap entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        entity.videoId = this.videoModel.videoId;
        updateVideoModel(entity);
    }

    public final void subscribeEvents(EventSubscriber eventSubscriber) {
        Intrinsics.checkNotNullParameter(eventSubscriber, "eventSubscriber");
        PluginVideoController pluginVideoController = this.mVideoController;
        if (pluginVideoController != null) {
            pluginVideoController.subscribeEvents(eventSubscriber);
        }
    }

    public final void updateControlShowState(boolean z) {
        this.videoModel.controls = z;
        PatchAdVideoController videoController = getVideoController();
        if (videoController != null) {
            videoController.updateControlShowState(z);
        }
    }

    public final void onEvent(Event event) {
        EventSubscriber eventsSubscriber;
        Intrinsics.checkNotNullParameter(event, "event");
        PluginVideoController pluginVideoController = this.mVideoController;
        if (pluginVideoController != null && (eventsSubscriber = pluginVideoController.getEventsSubscriber()) != null) {
            eventsSubscriber.onEvent(event);
        }
    }

    public final void playVideo(VideoModelWrap videoModel) {
        Intrinsics.checkNotNullParameter(videoModel, "videoModel");
        String path = videoModel.src;
        if (!TextUtils.isEmpty(path)) {
            Intrinsics.checkNotNullExpressionValue(path, "path");
            if (StringsKt__StringsJVMKt.startsWith$default(path, "ttfile", false, 2, null)) {
                path = ((PathService) this.appContext.getService(PathService.class)).toRealPath(path);
            }
        }
        videoModel.src = path;
        play(videoModel);
        if (Intrinsics.areEqual("intertrust", videoModel.drmType)) {
            ((BdpVideoService) BdpManager.getInst().getService(BdpVideoService.class)).queryVideoFeature(241);
            BdpLogger.i(getTAG(), "try to query video feature: intertrust drm.");
        }
    }

    public final void updateVideoModel(VideoModelWrap entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        VideoModelWrap videoModelWrap = this.videoModel;
        videoModelWrap.direction = entity.direction;
        videoModelWrap.position = entity.position;
        videoModelWrap.data = entity.data;
        videoModelWrap.controls = entity.controls;
        videoModelWrap.autoplay = entity.autoplay;
        videoModelWrap.loop = entity.loop;
        videoModelWrap.hidden = entity.hidden;
        videoModelWrap.live = entity.live;
        videoModelWrap.muted = entity.muted;
        videoModelWrap.needEvent = entity.needEvent;
        videoModelWrap.showPlayBtn = entity.showPlayBtn;
        videoModelWrap.showMuteBtn = entity.showMuteBtn;
        videoModelWrap.showPlaybackRateBtn = entity.showPlaybackRateBtn;
        videoModelWrap.showFullscreenBtn = entity.showFullscreenBtn;
        videoModelWrap.enablePlayGesture = entity.enablePlayGesture;
        videoModelWrap.enablePlayInBackground = entity.enablePlayInBackground;
        videoModelWrap.enableProgressGesture = entity.enableProgressGesture;
    }

    @Override // com.tt.miniapp.view.ScreenVisibilityDetector.OnScreenVisibilityChangedListener
    public void onScreenVisibilityChanged(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        PatchAdVideoController videoController = getVideoController();
        if (videoController == null || videoController.isFullScreen()) {
            return;
        }
        if (z) {
            videoController.onEnterScreen();
        } else {
            videoController.onLeaveScreen();
        }
    }

    public static boolean com_tt_miniapp_component_nativeview_video_VideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(VideoView videoView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(videoView.com_tt_miniapp_component_nativeview_video_VideoView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, videoView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.vi.VideoView", "com_tt_miniapp_component_nativeview_video_VideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoView(MiniAppContext appContext, Context mContext, VideoModelWrap videoModel) {
        super(appContext, mContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(videoModel, "videoModel");
        this.appContext = appContext;
        this.mContext = mContext;
        this.videoModel = videoModel;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(videoModel.tagPrefix);
        sb.append("VideoView");
        this.TAG = StringBuilderCache.release(sb);
        this.mBecomingNoisyReceiver = new BroadcastReceiver() { // from class: com.tt.miniapp.component.nativeview.video.VideoView$mBecomingNoisyReceiver$1
            public AsyncContext _async_context;

            public void com_tt_miniapp_component_nativeview_video_VideoView$mBecomingNoisyReceiver$1_fork_by_transmit_onReceive(Context context, Intent intent) {
                com_tt_miniapp_component_nativeview_video_VideoView$mBecomingNoisyReceiver$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    com_tt_miniapp_component_nativeview_video_VideoView$mBecomingNoisyReceiver$1_fork_by_transmit_onReceive(context, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public void com_tt_miniapp_component_nativeview_video_VideoView$mBecomingNoisyReceiver$1__onReceive$___twin___(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                this.this$0.pauseVideo(VideoEvents.OnVideoLogicEvent.Action.PAUSE_BY_BECOMING_NOISY);
            }

            public static void com_tt_miniapp_component_nativeview_video_VideoView$mBecomingNoisyReceiver$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(VideoView$mBecomingNoisyReceiver$1 videoView$mBecomingNoisyReceiver$1, Context context, Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                com_tt_miniapp_component_nativeview_video_VideoView$mBecomingNoisyReceiver$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(videoView$mBecomingNoisyReceiver$1, context, intent);
            }

            public static void com_tt_miniapp_component_nativeview_video_VideoView$mBecomingNoisyReceiver$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(VideoView$mBecomingNoisyReceiver$1 videoView$mBecomingNoisyReceiver$1, Context context, Intent intent) {
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                videoView$mBecomingNoisyReceiver$1.com_tt_miniapp_component_nativeview_video_VideoView$mBecomingNoisyReceiver$1__onReceive$___twin___(context, intent);
            }
        };
        this.mPatchAdManager = ((BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class)).createVideoPatchAdManager(new VideoPatchAdManager.Callback() { // from class: com.tt.miniapp.component.nativeview.video.VideoView.1
            @Override // com.tt.miniapp.ad.context.AdContext
            public BdpAppContext getAppContext() {
                MiniAppContext mAppContext = VideoView.this.mAppContext;
                Intrinsics.checkNotNullExpressionValue(mAppContext, "mAppContext");
                return mAppContext;
            }
        });
    }
}
