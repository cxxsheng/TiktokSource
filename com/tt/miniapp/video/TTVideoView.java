package com.tt.miniapp.video;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import com.tt.miniapp.component.nativeview.video.VideoEvents;
import com.tt.miniapp.component.nativeview.video.VideoPlaybackRateInfo;
import com.tt.miniapp.component.nativeview.video.controller.BaseVideoViewController;
import com.tt.miniapp.video.core.PluginVideoController;
import com.tt.miniapp.video.plugin.event.BasePluginCommand;
import com.tt.miniapp.video.plugin.feature.darkwatermark.DarkWaterMarkPlugin;
import com.tt.miniapp.video.plugin.feature.debug.VideoDebugPlugin;
import com.tt.miniapp.video.plugin.feature.gesture.VideoGesturePlugin;
import com.tt.miniapp.video.plugin.feature.loading.VideoLoadingPlugin;
import com.tt.miniapp.video.plugin.feature.poster.PosterPlugin;
import com.tt.miniapp.video.plugin.feature.toolbar.ToolbarPlugin;
import com.tt.miniapp.video.plugin.feature.watermark.WaterMarkPlugin;
import defpackage.v2;

/* loaded from: classes43.dex */
public class TTVideoView extends RelativeLayout {
    public String TAG;
    public MiniAppContext mAppContext;
    public PluginVideoController mVideoController;

    public boolean com_tt_miniapp_video_TTVideoView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_video_TTVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public PluginVideoController getVideoController() {
        return this.mVideoController;
    }

    public PluginVideoController createVideoController() {
        return new PluginVideoController(this.mAppContext);
    }

    public void releaseMedia() {
        PluginVideoController pluginVideoController = this.mVideoController;
        if (pluginVideoController != null) {
            pluginVideoController.releaseMedia();
        }
    }

    public boolean onBackPressed() {
        PluginVideoController pluginVideoController = this.mVideoController;
        if (pluginVideoController != null) {
            return pluginVideoController.onBackPressed();
        }
        return false;
    }

    public void play(VideoModelWrap videoModelWrap) {
        if (this.mVideoController != null) {
            this.mVideoController.play(videoModelWrap);
        }
    }

    public void changePlaybackRate(float f) {
        PluginVideoController pluginVideoController = this.mVideoController;
        if (pluginVideoController != null) {
            pluginVideoController.execCommand(new BasePluginCommand(2017, Float.valueOf(f)));
        }
    }

    public void initVideoController(VideoModelWrap videoModelWrap) {
        this.mVideoController = createVideoController();
        onInitVideoController(videoModelWrap);
        this.mVideoController.initMediaView(getContext(), this);
    }

    public void initView(VideoModelWrap videoModelWrap) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(videoModelWrap.tagPrefix);
        sb.append("TTVideoView");
        this.TAG = StringBuilderCache.release(sb);
        initVideoController(videoModelWrap);
    }

    public void pauseVideo(VideoEvents.OnVideoLogicEvent.Action action) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pauseVideo action = ");
        sb.append(action);
        sb.append(" mVideoController = ");
        sb.append(this.mVideoController);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        PluginVideoController pluginVideoController = this.mVideoController;
        if (pluginVideoController != null) {
            pluginVideoController.pauseVideo(action);
        }
    }

    public void startVideo(VideoEvents.OnVideoLogicEvent.Action action) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startVideo action = ");
        sb.append(action);
        sb.append(" mVideoController = ");
        sb.append(this.mVideoController);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        PluginVideoController pluginVideoController = this.mVideoController;
        if (pluginVideoController != null) {
            pluginVideoController.startVideo(action);
        }
    }

    public void stopVideo(VideoEvents.OnVideoLogicEvent.Action action) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopVideo action = ");
        sb.append(action);
        sb.append(" mVideoController = ");
        sb.append(this.mVideoController);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        PluginVideoController pluginVideoController = this.mVideoController;
        if (pluginVideoController != null) {
            pluginVideoController.stopVideo(action);
        }
    }

    public void updateShowState(VideoModelWrap videoModelWrap) {
        if (this.mVideoController != null) {
            if (videoModelWrap.hasPlaybackRateList && VideoPlaybackRateInfo.INSTANCE.isChanged(videoModelWrap.videoId, videoModelWrap.playbackRateList)) {
                BdpLogger.i(this.TAG, "updateShowState, reset playback speed");
                this.mVideoController.changePlaybackSpeed(1.0f, false, true);
            }
            this.mVideoController.updateShowState(videoModelWrap);
        }
    }

    public void exitFullScreen(VideoEvents.OnVideoLogicEvent.Action action) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exitFullScreen action = ");
        sb.append(action);
        sb.append(" mVideoController = ");
        sb.append(this.mVideoController);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        PluginVideoController pluginVideoController = this.mVideoController;
        if (pluginVideoController != null) {
            if (pluginVideoController.isFullScreen() || this.mVideoController.isMediaKeepFullScreen()) {
                this.mVideoController.exitFullScreen(action);
                this.mVideoController.getEventsSubscriber().onEvent(new VideoEvents.OnOperateVideoFullscreenDivChange(false));
            }
        }
    }

    public void onInitVideoController(VideoModelWrap videoModelWrap) {
        this.mVideoController.onInit(videoModelWrap);
        this.mVideoController.addPlugin(new WaterMarkPlugin());
        PluginVideoController pluginVideoController = this.mVideoController;
        pluginVideoController.addPlugin(new PosterPlugin(pluginVideoController.getVideoReporter()));
        this.mVideoController.addPlugin(new DarkWaterMarkPlugin());
        if (DebugUtil.isLocalTest()) {
            this.mVideoController.addPlugin(new VideoDebugPlugin(this.mAppContext));
        }
        this.mVideoController.addPlugin(new ToolbarPlugin());
        this.mVideoController.addPlugin(new VideoLoadingPlugin());
        this.mVideoController.addPlugin(new VideoGesturePlugin(this.mAppContext));
    }

    public TTVideoView(MiniAppContext miniAppContext, Context context) {
        this(context, null, 0);
        this.mAppContext = miniAppContext;
    }

    public TTVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static boolean com_tt_miniapp_video_TTVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(TTVideoView tTVideoView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(tTVideoView.com_tt_miniapp_video_TTVideoView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, tTVideoView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.vi.TTVideoView", "com_tt_miniapp_video_TTVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public TTVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.TAG = "video_TTVideoView";
    }

    public void seek(int i, Boolean bool, VideoEvents.OnVideoLogicEvent.Action action) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seek action = ");
        sb.append(action);
        sb.append(" mVideoController = ");
        sb.append(this.mVideoController);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        PluginVideoController pluginVideoController = this.mVideoController;
        if (pluginVideoController != null) {
            pluginVideoController.seekTo(i, bool, action);
        }
    }

    public void requestFullScreen(int i, int i2, boolean z, VideoEvents.OnVideoLogicEvent.Action action) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestFullScreen action = ");
        sb.append(action);
        sb.append(" mVideoController = ");
        sb.append(this.mVideoController);
        sb.append(" keepFullScreen = ");
        sb.append(z);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        PluginVideoController pluginVideoController = this.mVideoController;
        if (pluginVideoController != null && !pluginVideoController.isFullScreen()) {
            if (i > 0) {
                PluginVideoController pluginVideoController2 = this.mVideoController;
                if (pluginVideoController2 instanceof BaseVideoViewController) {
                    ((BaseVideoViewController) pluginVideoController2).setZIndex(i);
                }
            }
            this.mVideoController.setKeepFullScreen(z);
            this.mVideoController.enterFullScreen(i2, action, z);
            this.mVideoController.getEventsSubscriber().onEvent(new VideoEvents.OnOperateVideoFullscreenDivChange(true));
        }
    }
}
