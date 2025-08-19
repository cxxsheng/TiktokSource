package com.ss.android.ugc.aweme.feed.adapter;

import X.InterfaceC19890912lM;
import android.view.Surface;
import android.view.View;
import android.widget.ImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;

/* loaded from: classes36.dex */
public interface IFeedPlayerView extends OnUIPlayListener {
    int getContentType();

    InterfaceC19890912lM getInfoHudViewHolder();

    View getLivePlayerView();

    Surface getSurface();

    View getVideoView();

    Integer getVideoViewBackGroundColor();

    Boolean isCopyRightLongVideoAndNeedShowBackground(Aweme aweme);

    boolean isTextureAvailable();

    void makeTexturePaused(boolean z);

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    void onBuffering(boolean z);

    void onFeedResumePlay();

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    void onPausePlay(String str);

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    void onPlayCompletedFirstTime(String str);

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    void onPlayProgressChange(float f);

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    void onPreparePlay(String str);

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent);

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    void onResumePlay(String str);

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    void onRetryOnError(MediaError mediaError);

    void resumeFeedPlay(Aweme aweme);

    void setResumePlay(boolean z);

    /* renamed from: com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView$-CC, reason: invalid class name */
    /* loaded from: classes16.dex */
    public final /* synthetic */ class CC {
        public static InterfaceC19890912lM $default$getInfoHudViewHolder(IFeedPlayerView iFeedPlayerView) {
            return null;
        }

        public static View $default$getLivePlayerView(IFeedPlayerView iFeedPlayerView) {
            return null;
        }

        public static Integer $default$getVideoViewBackGroundColor(IFeedPlayerView iFeedPlayerView) {
            return null;
        }

        public static ImageView $default$getVideoViewBackGroundView(IFeedPlayerView iFeedPlayerView) {
            return null;
        }

        public static void $default$onBuffering(IFeedPlayerView iFeedPlayerView, boolean z) {
        }

        public static void $default$onDecoderBuffering(IFeedPlayerView iFeedPlayerView, boolean z) {
        }

        public static void $default$onFeedResumePlay(IFeedPlayerView iFeedPlayerView) {
        }

        public static void $default$onPausePlay(IFeedPlayerView iFeedPlayerView, String str) {
        }

        public static void $default$onPlayCompleted(IFeedPlayerView iFeedPlayerView, String str) {
        }

        public static void $default$onPlayCompletedFirstTime(IFeedPlayerView iFeedPlayerView, String str) {
        }

        public static void $default$onPlayFailed(IFeedPlayerView iFeedPlayerView, MediaError mediaError) {
        }

        public static void $default$onPlayProgressChange(IFeedPlayerView iFeedPlayerView, float f) {
        }

        public static void $default$onPreparePlay(IFeedPlayerView iFeedPlayerView, String str) {
        }

        public static void $default$onRenderFirstFrame(IFeedPlayerView iFeedPlayerView, PlayerFirstFrameEvent playerFirstFrameEvent) {
        }

        public static void $default$onResumePlay(IFeedPlayerView iFeedPlayerView, String str) {
        }

        public static void $default$onRetryOnError(IFeedPlayerView iFeedPlayerView, MediaError mediaError) {
        }

        public static void $default$reCreateView(IFeedPlayerView iFeedPlayerView) {
        }

        public static void $default$resumeFeedPlay(IFeedPlayerView iFeedPlayerView, Aweme aweme) {
        }

        public static void $default$setResumePlay(IFeedPlayerView iFeedPlayerView, boolean z) {
        }
    }
}
