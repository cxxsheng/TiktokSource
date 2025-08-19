package com.tt.miniapp.component.nativeview.bgplay.video;

import android.graphics.SurfaceTexture;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.component.nativeview.video.EmbedVideoView;
import com.tt.miniapp.component.nativeview.video.VideoEvents;
import com.tt.miniapp.component.nativeview.video.controller.EmbedController;
import com.tt.miniapp.video.patchad.PatchAdVideoController;
import com.tt.miniapp.video.plugin.event.VideoCommonEvent;
import com.tt.miniapp.video.view.widget.VideoTextureView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class EmbedVideoBgPlayWindow extends VideoBgPlayWindow {
    public final EmbedVideoView embedVideoView;

    @Override // com.tt.miniapp.component.nativeview.bgplay.video.VideoBgPlayWindow
    public void hide() {
        if (!((ForeBackgroundService) this.embedVideoView.getAppContext().getService(ForeBackgroundService.class)).isBackground()) {
            this.embedVideoView.postAfterTextureDestory(new Runnable() { // from class: com.tt.miniapp.component.nativeview.bgplay.video.EmbedVideoBgPlayWindow.hide.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SurfaceTexture surfaceTexture = EmbedVideoBgPlayWindow.this.embedVideoView.getSurfaceTexture();
                    if (surfaceTexture != null) {
                        EmbedVideoBgPlayWindow.this.embedVideoView.getVideoController().textureViewCreated(surfaceTexture);
                    }
                }
            });
        }
        super.hide();
    }

    @Override // com.tt.miniapp.component.nativeview.bgplay.video.VideoBgPlayWindow
    public void restoreVideoView(boolean z) {
        VideoTextureView renderView = this.embedVideoView.getVideoController().getVideoView().getRenderView();
        if (renderView != null) {
            renderView.releaseSurface(true);
        }
        if (z) {
            getHandler().postDelayed(new Runnable() { // from class: com.tt.miniapp.component.nativeview.bgplay.video.EmbedVideoBgPlayWindow.restoreVideoView.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (DebugUtil.DEBUGLOG) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("resume video play after bg play, hasBgPlay = ");
                        sb.append(EmbedVideoBgPlayWindow.this.getMIsBgPlayStarted());
                        BdpLogger.d("video_BgPlay", StringBuilderCache.release(sb));
                    }
                    EmbedVideoBgPlayWindow.this.embedVideoView.startVideo(VideoEvents.OnVideoLogicEvent.Action.RESUME_BY_BG_PLAY);
                }
            }, 50L);
        } else {
            PatchAdVideoController videoController = this.embedVideoView.getVideoController();
            if (videoController != null) {
                if (videoController.isVideoPlaybackCompleted()) {
                    videoController.notifyVideoPluginEvent(new VideoCommonEvent(402));
                } else {
                    videoController.notifyVideoPluginEvent(new VideoCommonEvent(401));
                    if (videoController instanceof EmbedController) {
                        EmbedController embedController = (EmbedController) videoController;
                        embedController.setNeedInvalidateVideoAndPoster(true);
                        embedController.tryInvalidateVideoAndPoster();
                    }
                }
            }
        }
        this.embedVideoView.releaseBgPlay();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmbedVideoBgPlayWindow(BdpAppContext miniAppContext, EmbedVideoView embedVideoView) {
        super(miniAppContext, embedVideoView);
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
        Intrinsics.checkNotNullParameter(embedVideoView, "embedVideoView");
        this.embedVideoView = embedVideoView;
    }
}
