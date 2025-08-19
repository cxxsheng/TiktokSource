package com.tt.miniapp.component.nativeview.liveplayer.scheme.embed;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.ViewGroup;
import com.bytedance.bdp.appbase.service.protocol.media.MediaService;
import com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.liveplayer.core.controller.PluginLivePlayerController;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerFEAction;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerFEEvents;
import com.tt.miniapp.video.core.EmbedVideoSupportViewGroup;
import com.tt.miniapp.video.core.VideoGestureSupportViewGroup;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class EmbedLivePlayerController extends PluginLivePlayerController {
    public final EmbedLivePlayer embedLivePlayer;
    public EmbedVideoSupportViewGroup mEmbedVideoSupportViewGroup;

    public final EmbedLivePlayer getEmbedLivePlayer() {
        return this.embedLivePlayer;
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.PluginLivePlayerController, com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPluginHost
    public VideoGestureSupportViewGroup getPluginMainContainer() {
        EmbedVideoSupportViewGroup embedVideoSupportViewGroup = this.mEmbedVideoSupportViewGroup;
        if (embedVideoSupportViewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEmbedVideoSupportViewGroup");
            return null;
        }
        return embedVideoSupportViewGroup;
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.tt.miniapp.component.nativeview.liveplayer.context.ILivePlayerController
    public void setDisplayMode(ITTLivePlayer.DisplayMode displayMode) {
        Intrinsics.checkNotNullParameter(displayMode, "displayMode");
        super.setDisplayMode(displayMode);
        this.embedLivePlayer.applyFitType();
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        EmbedVideoSupportViewGroup embedVideoSupportViewGroup = this.mEmbedVideoSupportViewGroup;
        if (embedVideoSupportViewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEmbedVideoSupportViewGroup");
            embedVideoSupportViewGroup = null;
        }
        embedVideoSupportViewGroup.setKeepScreenOn(false);
        return super.onSurfaceTextureDestroyed(surface);
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.PluginLivePlayerController, com.tt.miniapp.component.nativeview.liveplayer.core.controller.FEEventController, com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController
    public void exitFullScreen(LivePlayerFEAction livePlayerFEAction) {
        super.exitFullScreen(livePlayerFEAction);
        ((MediaService) getMMiniAppContext().getService(MediaService.class)).exitFullScreen(this.embedLivePlayer.getAbsoluteParent());
        dispatchFEEvent(new LivePlayerFEEvents.OnLivePlayerFullScreenDivChange(false, 0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmbedLivePlayerController(MiniAppContext miniAppContext, EmbedLivePlayer embedLivePlayer) {
        super(miniAppContext);
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
        Intrinsics.checkNotNullParameter(embedLivePlayer, "embedLivePlayer");
        this.embedLivePlayer = embedLivePlayer;
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.PluginLivePlayerController, com.tt.miniapp.component.nativeview.liveplayer.core.controller.FEEventController, com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onVideoSizeChanged(int i, int i2) {
        super.onVideoSizeChanged(i, i2);
        this.embedLivePlayer.onVideoSizeChanged(i, i2);
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.PluginLivePlayerController
    public void initMediaView(Context context, ViewGroup rootView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.mEmbedVideoSupportViewGroup = new EmbedVideoSupportViewGroup(context);
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.PluginLivePlayerController, com.tt.miniapp.component.nativeview.liveplayer.core.controller.FEEventController, com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController
    public void enterFullScreen(int i, LivePlayerFEAction livePlayerFEAction) {
        super.enterFullScreen(i, livePlayerFEAction);
        MediaService mediaService = (MediaService) getMMiniAppContext().getService(MediaService.class);
        AbsoluteLayout absoluteParent = this.embedLivePlayer.getAbsoluteParent();
        if (i != 0) {
            if (i != 90) {
                mediaService.enterFullScreen(absoluteParent, MediaService.ScreenOrientation.LANDSCAPE);
            } else {
                mediaService.enterFullScreen(absoluteParent, MediaService.ScreenOrientation.REVERSE_LANDSCAPE);
            }
        } else {
            mediaService.enterFullScreen(absoluteParent, MediaService.ScreenOrientation.PORTRAIT);
        }
        dispatchFEEvent(new LivePlayerFEEvents.OnLivePlayerFullScreenDivChange(true, Integer.valueOf(i)));
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        super.onSurfaceTextureAvailable(surfaceTexture, i, i2);
        EmbedVideoSupportViewGroup embedVideoSupportViewGroup = this.mEmbedVideoSupportViewGroup;
        if (embedVideoSupportViewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEmbedVideoSupportViewGroup");
            embedVideoSupportViewGroup = null;
        }
        embedVideoSupportViewGroup.setKeepScreenOn(true);
    }
}
