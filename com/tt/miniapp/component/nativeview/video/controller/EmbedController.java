package com.tt.miniapp.component.nativeview.video.controller;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.view.ViewGroup;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.service.protocol.media.MediaService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ttvideoengine.TTVideoEngine;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.cast.ByteCastSourceManager;
import com.tt.miniapp.component.Event;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import com.tt.miniapp.component.nativeview.video.EmbedVideoView;
import com.tt.miniapp.component.nativeview.video.VideoComponent;
import com.tt.miniapp.component.nativeview.video.VideoEvents;
import com.tt.miniapp.component.nativeview.video.VideoPlaybackRateInfo;
import com.tt.miniapp.component.nativeview.video.VideoView;
import com.tt.miniapp.video.base.TTBaseVideoController;
import com.tt.miniapp.video.core.EmbedVideoSupportViewGroup;
import com.tt.miniapp.video.core.VideoGestureSupportViewGroup;
import com.tt.miniapp.video.event.BaseVideoEventUploader;
import com.tt.miniapp.video.event.IVideoEventUploader;
import com.tt.miniapp.video.plugin.event.VideoCommonEvent;
import com.tt.miniapp.video.view.CoreVideoView;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class EmbedController extends BaseVideoViewController {
    public final VideoComponent component;
    public CoreVideoView mCoreVideoView;
    public EmbedVideoSupportViewGroup mEmbedVideoSupportViewGroup;
    public volatile boolean needInvalidateVideoAndPoster;
    public AbsoluteLayout viewParent;

    public final VideoComponent getComponent() {
        return this.component;
    }

    public final CoreVideoView getMCoreVideoView() {
        return this.mCoreVideoView;
    }

    public final boolean getNeedInvalidateVideoAndPoster() {
        return this.needInvalidateVideoAndPoster;
    }

    public final AbsoluteLayout getViewParent() {
        return this.viewParent;
    }

    @Override // com.tt.miniapp.video.core.PluginVideoController, com.tt.miniapp.video.plugin.base.IVideoPluginHost
    public VideoGestureSupportViewGroup getPluginMainContainer() {
        EmbedVideoSupportViewGroup embedVideoSupportViewGroup = this.mEmbedVideoSupportViewGroup;
        if (embedVideoSupportViewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEmbedVideoSupportViewGroup");
            return null;
        }
        return embedVideoSupportViewGroup;
    }

    public final void tryInvalidateVideoAndPoster() {
        int currentPlaybackTime;
        boolean z;
        if (!this.needInvalidateVideoAndPoster) {
            return;
        }
        boolean zIsCastReady = false;
        this.needInvalidateVideoAndPoster = false;
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine != null) {
            currentPlaybackTime = tTVideoEngine.getCurrentPlaybackTime();
        } else {
            currentPlaybackTime = 0;
        }
        if (!isVideoPlaying() && !isVideoPlaybackCompleted() && currentPlaybackTime > 0) {
            z = true;
        } else {
            z = false;
        }
        VideoModelWrap videoModelWrap = this.mPlayerEntity;
        if (videoModelWrap != null) {
            zIsCastReady = ByteCastSourceManager.isCastReady(videoModelWrap.videoComponentId);
        }
        if (z && !zIsCastReady) {
            seekTo(currentPlaybackTime, null, VideoEvents.OnVideoLogicEvent.Action.SEEK_BY_CREATE_NEW_TEXTURE_VIEW);
        }
        notifyVideoPluginEvent(new VideoCommonEvent(209));
    }

    public final void setMCoreVideoView(CoreVideoView coreVideoView) {
        this.mCoreVideoView = coreVideoView;
    }

    public final void setNeedInvalidateVideoAndPoster(boolean z) {
        this.needInvalidateVideoAndPoster = z;
    }

    public final void setViewParent(AbsoluteLayout absoluteLayout) {
        Intrinsics.checkNotNullParameter(absoluteLayout, "<set-?>");
        this.viewParent = absoluteLayout;
    }

    @Override // com.tt.miniapp.video.core.PluginVideoController, com.tt.miniapp.video.base.TTBaseVideoController
    public IVideoEventUploader createEventUploader(MiniAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return new BaseVideoEventUploader(appContext) { // from class: com.tt.miniapp.component.nativeview.video.controller.EmbedController.createEventUploader.1
            @Override // com.tt.miniapp.video.event.BaseVideoEventUploader
            public String type() {
                return "embed";
            }
        };
    }

    public final void changeViewParent(AbsoluteLayout viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        this.viewParent = viewParent;
        this.mVideoConsole.setReusedVideoAcrossPages(true);
        this.mVideoReportLogic.setReusedVideoAcrossPages(true);
    }

    @Override // com.tt.miniapp.video.base.TTBaseVideoController
    public void setKeepScreenOn(boolean z) {
        super.setKeepScreenOn(z);
        EmbedVideoSupportViewGroup embedVideoSupportViewGroup = this.mEmbedVideoSupportViewGroup;
        if (embedVideoSupportViewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEmbedVideoSupportViewGroup");
            embedVideoSupportViewGroup = null;
        }
        embedVideoSupportViewGroup.setKeepScreenOn(z);
    }

    @Override // com.tt.miniapp.video.base.TTBaseVideoController, com.tt.miniapp.video.view.IVideoViewCallback
    public void textureViewCreated(SurfaceTexture surfaceTexture) {
        super.textureViewCreated(surfaceTexture);
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine != null && tTVideoEngine.getPlaybackState() == 1) {
            setKeepScreenOn(true);
        }
        tryInvalidateVideoAndPoster();
    }

    @Override // com.tt.miniapp.video.base.TTBaseVideoController
    public void exitFullScreen(VideoEvents.OnVideoLogicEvent.Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (!isFullScreen() && !isMediaKeepFullScreen()) {
            return;
        }
        super.exitFullScreen(action);
        ((MediaService) getAppContext().getService(MediaService.class)).exitFullScreen(this.viewParent);
        this.needInvalidateVideoAndPoster = true;
    }

    @Override // com.tt.miniapp.video.base.TTBaseVideoController, com.tt.miniapp.video.view.IVideoViewCallback
    public void textureViewDestroyed(SurfaceTexture surfaceTexture) {
        Runnable runnablePoll;
        super.textureViewDestroyed(surfaceTexture);
        if ((getVideoView() instanceof EmbedVideoView) && !((EmbedVideoView) getVideoView()).getTaskAfterTextureDestroy().isEmpty() && (runnablePoll = ((EmbedVideoView) getVideoView()).getTaskAfterTextureDestroy().poll()) != null) {
            runnablePoll.run();
        }
    }

    @Override // com.tt.miniapp.video.base.TTBaseVideoController, com.tt.miniapp.video.base.ITTVideoController
    public void updateShowState(VideoModelWrap entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine != null) {
            TTBaseVideoController.setVideoLayout(tTVideoEngine);
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("showState", entity);
        notifyVideoPluginEvent(new VideoCommonEvent(203, bundle));
        VideoPlaybackRateInfo.INSTANCE.save(entity.videoId, entity.playbackRateList);
    }

    @Override // com.tt.miniapp.video.core.PluginVideoController, com.tt.miniapp.video.base.TTBaseVideoController, com.ss.ttvideoengine.VideoEngineCallback
    public void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
        int iInnerGetBufferingUpdatePercent = innerGetBufferingUpdatePercent(i);
        super.onBufferingUpdate(tTVideoEngine, iInnerGetBufferingUpdatePercent);
        getEventsSubscriber().onEvent(new VideoEvents.OnVideoBufferProgress(iInnerGetBufferingUpdatePercent));
    }

    @Override // com.tt.miniapp.video.core.PluginVideoController
    public void initMediaView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.mContextRef = new WeakReference<>(context);
        this.mEmbedVideoSupportViewGroup = new EmbedVideoSupportViewGroup(context);
        CoreVideoView coreVideoView = new CoreVideoView(context);
        this.mCoreVideoView = coreVideoView;
        setVideoView(coreVideoView);
        getVideoView().setFullScreenCallback(this);
        notifyVideoPluginEvent(new VideoCommonEvent(CameraPositionSearchWaitTime.DEFAULT));
        if (viewGroup != null) {
            viewGroup.addView(this.mCoreVideoView, new ViewGroup.LayoutParams(-1, -1));
        }
    }

    @Override // com.tt.miniapp.video.core.PluginVideoController
    public void interceptFullScreen(boolean z, VideoEvents.OnVideoLogicEvent.Action action) {
        Event onVideoExitFullscreenChange;
        Intrinsics.checkNotNullParameter(action, "action");
        VideoView.EventSubscriber eventsSubscriber = getEventsSubscriber();
        if (z) {
            onVideoExitFullscreenChange = new VideoEvents.OnVideoRequestFullscreenChange();
        } else {
            onVideoExitFullscreenChange = new VideoEvents.OnVideoExitFullscreenChange();
        }
        eventsSubscriber.onEvent(onVideoExitFullscreenChange);
        if (z) {
            enterFullScreen(getVideoView().getVideoModel().direction, VideoEvents.OnVideoLogicEvent.Action.ENTER_FULLSCREEN_BY_UI_CONTROLS, false);
        } else {
            exitFullScreen(VideoEvents.OnVideoLogicEvent.Action.EXIT_FULLSCREEN_BY_UI_CONTROLS);
        }
        getEventsSubscriber().onEvent(new VideoEvents.OnOperateVideoFullscreenDivChange(z));
        this.needInvalidateVideoAndPoster = true;
    }

    @Override // com.tt.miniapp.video.base.TTBaseVideoController, com.tt.miniapp.video.view.IVideoViewCallback
    public void textureViewSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        super.textureViewSizeChanged(surfaceTexture, i, i2);
        BdpPool.postMain(500L, new ALambdaS878S0100000_47(this, 295));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmbedController(EmbedVideoView videoView, VideoComponent component, AbsoluteLayout viewParent) {
        super(videoView, component.getMiniAppContext());
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        this.component = component;
        this.viewParent = viewParent;
        applyTagPrefix(videoView.getVideoModel().tagPrefix);
    }

    @Override // com.tt.miniapp.video.base.TTBaseVideoController
    public void enterFullScreen(int i, VideoEvents.OnVideoLogicEvent.Action action, boolean z) {
        Intrinsics.checkNotNullParameter(action, "action");
        super.enterFullScreen(i, action, z);
        MediaService mediaService = (MediaService) getAppContext().getService(MediaService.class);
        if (i != 0) {
            if (i != 90) {
                mediaService.enterFullScreen(this.viewParent, MediaService.ScreenOrientation.LANDSCAPE, z);
            } else {
                mediaService.enterFullScreen(this.viewParent, MediaService.ScreenOrientation.REVERSE_LANDSCAPE, z);
            }
        } else {
            mediaService.enterFullScreen(this.viewParent, MediaService.ScreenOrientation.PORTRAIT, z);
        }
        this.needInvalidateVideoAndPoster = true;
    }
}
