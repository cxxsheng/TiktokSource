package com.tt.miniapp.component.nativeview.liveplayer.scheme.cover;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.service.protocol.media.MediaService;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.liveplayer.BaseLivePlayer;
import com.tt.miniapp.component.nativeview.liveplayer.LivePlayerComponent;
import com.tt.miniapp.component.nativeview.liveplayer.core.controller.PluginLivePlayerController;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerFEAction;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerFEEvents;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class DigHoleLivePlayerController extends PluginLivePlayerController {
    public static final Companion Companion = new Companion();
    public AbsoluteLayout.LayoutParams mBeforeFullscreenLp;
    public BaseLivePlayer mLivePlayer;
    public final LivePlayerComponent mLivePlayerComponent;

    public static final class Companion {
    }

    public final LivePlayerComponent getMLivePlayerComponent() {
        return this.mLivePlayerComponent;
    }

    private final void applyPreviousLayoutInfo() {
        AbsoluteLayout.LayoutParams layoutParams;
        if ((this.mLivePlayer.getParent() instanceof AbsoluteLayout) && (layoutParams = this.mBeforeFullscreenLp) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mLivePlayer, layoutParams);
        }
    }

    private final void savePreviousLayoutInfo() {
        if (this.mLivePlayer.getParent() instanceof AbsoluteLayout) {
            ViewGroup.LayoutParams layoutParams = this.mLivePlayer.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.tt.miniapp.view.webcore.AbsoluteLayout.LayoutParams");
            this.mBeforeFullscreenLp = (AbsoluteLayout.LayoutParams) layoutParams;
        }
    }

    private final void realEnterFullscreen(final int i) {
        final DigHoleLivePlayer digHoleLivePlayer;
        BaseLivePlayer baseLivePlayer = this.mLivePlayer;
        if ((baseLivePlayer instanceof DigHoleLivePlayer) && (digHoleLivePlayer = (DigHoleLivePlayer) baseLivePlayer) != null) {
            final ViewTreeObserver viewTreeObserver = digHoleLivePlayer.getMParent().getViewTreeObserver();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tt.miniapp.component.nativeview.liveplayer.scheme.cover.DigHoleLivePlayerController.realEnterFullscreen.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    int renderWidth;
                    int renderHeight;
                    AppbrandSinglePage page = DigHoleLivePlayerController.this.getMLivePlayerComponent().getPage();
                    if (page != null) {
                        renderWidth = page.getRenderWidth();
                        renderHeight = page.getRenderHeight();
                    } else {
                        renderWidth = 0;
                        renderHeight = 0;
                    }
                    AbsoluteLayout.LayoutParams layoutParams = new AbsoluteLayout.LayoutParams(new ViewGroup.LayoutParams(renderWidth, renderHeight));
                    layoutParams.x = 0;
                    layoutParams.y = 0;
                    layoutParams.zIndex = i;
                    layoutParams.isFullScreen = true;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(digHoleLivePlayer, layoutParams);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this);
                }
            });
        } else {
            BdpLogger.e("CoverLivePlayerController", "controller is dig_hole, while live_player can not be converted to DigHoleLivePlayer, requestFullscreen error.");
        }
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.PluginLivePlayerController, com.tt.miniapp.component.nativeview.liveplayer.core.controller.FEEventController, com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController
    public void exitFullScreen(LivePlayerFEAction livePlayerFEAction) {
        if (!getMFullScreen()) {
            return;
        }
        MediaService mMediaServer = getMMediaServer();
        if (mMediaServer != null) {
            mMediaServer.exitFullScreen(this.mLivePlayer);
        }
        applyPreviousLayoutInfo();
        super.exitFullScreen(livePlayerFEAction);
        dispatchFEEvent(new LivePlayerFEEvents.OnLivePlayerFullScreenDivChange(false, 0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DigHoleLivePlayerController(LivePlayerComponent mLivePlayerComponent, MiniAppContext mMiniAppContext) {
        super(mMiniAppContext);
        Intrinsics.checkNotNullParameter(mLivePlayerComponent, "mLivePlayerComponent");
        Intrinsics.checkNotNullParameter(mMiniAppContext, "mMiniAppContext");
        this.mLivePlayerComponent = mLivePlayerComponent;
        this.mLivePlayer = mLivePlayerComponent.getLivePlayerView();
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.PluginLivePlayerController, com.tt.miniapp.component.nativeview.liveplayer.core.controller.FEEventController, com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController
    public void enterFullScreen(int i, LivePlayerFEAction livePlayerFEAction) {
        int iIntValue;
        if (getMFullScreen()) {
            return;
        }
        savePreviousLayoutInfo();
        BaseLivePlayer baseLivePlayer = this.mLivePlayer;
        Integer zIndex = baseLivePlayer.getZIndex();
        if (zIndex != null) {
            iIntValue = zIndex.intValue();
        } else {
            iIntValue = UserPublishActiveness.INVALID_VALUE;
        }
        realEnterFullscreen(iIntValue);
        MediaService.ScreenOrientation screenOrientationConvertDirectionAngle2ScreenOrientation = ((MediaService) getMMiniAppContext().getService(MediaService.class)).convertDirectionAngle2ScreenOrientation(i);
        MediaService mMediaServer = getMMediaServer();
        if (mMediaServer != null) {
            mMediaServer.enterFullScreen(baseLivePlayer, screenOrientationConvertDirectionAngle2ScreenOrientation);
        }
        super.enterFullScreen(i, livePlayerFEAction);
        dispatchFEEvent(new LivePlayerFEEvents.OnLivePlayerFullScreenDivChange(true, Integer.valueOf(i)));
    }
}
