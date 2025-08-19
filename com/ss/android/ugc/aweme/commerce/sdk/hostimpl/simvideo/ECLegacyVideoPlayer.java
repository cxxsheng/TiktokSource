package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo;

import X.C0LOC;
import X.C0YVD;
import X.C1323450kR2;
import X.C144M;
import X.C20055213Sh;
import X.C20073313Zg;
import X.C20180513qy;
import X.RunnableC20183813rV;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.view.Surface;
import android.view.TextureView;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECALogService;
import com.bytedance.android.shopping.api.video.ECPlayerOptions;
import com.bytedance.android.shopping.api.video.ECVideoModel;
import com.bytedance.android.shopping.api.video.IECPlayListener;
import com.bytedance.android.shopping.api.video.IECVideoPlayer;
import com.bytedance.android.shopping.api.video.IECVideoViewHelper;
import com.bytedance.android.shopping.api.video.PlayerActionFactory$ACTION;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ECLegacyVideoPlayer implements IECVideoPlayer, C144M {
    public final IPlayerManager a;
    public final String b;
    public final Function0<Unit> c;
    public final C1323450kR2 d;
    public Video e;
    public volatile boolean f;
    public Surface g;
    public KeepSurfaceTextureView h;
    public RunnableC20183813rV i;

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void LJIIJJI(float f, float f2) {
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void LJIILIIL() {
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void LJIILL(IECVideoViewHelper iECVideoViewHelper) {
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void configGaussianParams(Bundle bundle) {
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final String getCurrentSimInfo() {
        return null;
    }

    @Override // X.C144M
    public final IPlayerManager getPlayerManager() {
        return null;
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void preLoad(int i) {
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void preRender() {
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final long getCurPosition() {
        return this.a.getCurrentPosition();
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final long getDuration() {
        return this.a.getDuration();
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final int getVideoHeight() {
        return this.a.getVideoHeight();
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final int getVideoWidth() {
        return this.a.getVideoWidth();
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final long getWatchedDuration() {
        return this.a.getWatchedDuration();
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final boolean isMute() {
        return this.a.isMute();
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final boolean isPlaying() {
        return this.a.isPlaying();
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void resume() {
        this.a.resumePlay();
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final boolean isLoading() {
        return this.a.LLIIJLIL().getPlayState().isLoading();
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final boolean isPaused() {
        return this.a.LLIIJLIL().getPlayState().isPaused();
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void stop() {
        this.a.stopPlay();
        LJ(false);
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final boolean isIdle() {
        if (this.a.LLIIJLIL().getPlayState().getState() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final boolean isPreparing() {
        if (this.a.LLIIJLIL().getPlayState().getState() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void pause() {
        Video video = this.e;
        if (video != null && Intrinsics.areEqual(SessionManager.LJJIIZ.LJI().sourceId, video.getPlayAddr().getSourceId())) {
            this.a.LJIIIZ();
        }
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final boolean play() {
        if (this.f) {
            LIZ();
            return true;
        }
        this.i = new RunnableC20183813rV(this);
        return true;
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void release() {
        this.a.release();
        this.g = null;
        LJ(false);
        int i = C0YVD.LIZJ;
        C0LOC.LIZ.LIZIZ(this.a);
    }

    public final void LIZ() {
        Video video = this.e;
        if (video != null) {
            this.a.setOnUIPlayListener(this.d);
            Surface surface = this.g;
            if (surface != null) {
                this.a.setSurface(surface);
            }
            if (Intrinsics.areEqual(SessionManager.LJJIIZ.LJI().sourceId, video.getPlayAddr().getSourceId())) {
                this.a.LLD(this.e, this.d, 0, "");
                LJ(true);
                ECALogService eCALogService = ECALogService.INSTANCE;
                String str = this.b;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("playInternal, resume same video: ");
                sb.append(this.e);
                eCALogService.logINFO(str, StringBuilderCache.release(sb));
                return;
            }
            IPlayerManager iPlayerManager = this.a;
            C20073313Zg c20073313Zg = new C20073313Zg();
            c20073313Zg.LIZ.LJII = true;
            SimVideo simVideoLJIIIZ = C20055213Sh.LJIIIZ(this.e);
            PlayRequest playRequest = c20073313Zg.LIZ;
            playRequest.LIZJ = simVideoLJIIIZ;
            playRequest.LJIIIZ = true;
            playRequest.setInitialStartTimeMs(0);
            c20073313Zg.LJFF("share");
            c20073313Zg.LJ("share");
            iPlayerManager.LJLJLLL(c20073313Zg.LIZ());
            ECALogService eCALogService2 = ECALogService.INSTANCE;
            String str2 = this.b;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("playInternal, play new video: ");
            sb2.append(this.e);
            eCALogService2.logINFO(str2, StringBuilderCache.release(sb2));
        }
    }

    @Override // X.C144M
    public final void LIZIZ(Video video) {
        Intrinsics.checkNotNullParameter(video, "video");
        this.e = video;
    }

    @Override // X.C144M
    public final void LIZLLL(Aweme awe) {
        Intrinsics.checkNotNullParameter(awe, "awe");
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void LJIILJJIL(PlayerActionFactory$ACTION actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void bindVideoModel(ECVideoModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void mergeVideoPlayOptions(ECPlayerOptions options) {
        Intrinsics.checkNotNullParameter(options, "options");
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void registerPlayerListener(IECPlayListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void removePlayerListener(IECPlayListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void seekTo(float f) {
        this.a.seek(f);
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void setSpeed(float f) {
        this.a.setSpeed(f);
    }

    public final void LJ(boolean z) {
        if (z) {
            this.a.startSamplePlayProgress();
        } else {
            this.a.stopSamplePlayProgress();
        }
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void loop(boolean z) {
        this.a.LLIIJLIL().setLoop(z);
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void mute(boolean z) {
        if (z) {
            this.a.LJFF();
        } else {
            this.a.LJLJLJ();
        }
    }

    public ECLegacyVideoPlayer(IPlayerManager externalPlayerManager) {
        Intrinsics.checkNotNullParameter(externalPlayerManager, "externalPlayerManager");
        this.a = externalPlayerManager;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECSimVideoLegacyPlayer$");
        sb.append(hashCode());
        this.b = StringBuilderCache.release(sb);
        ALambdaS871S0100000_40 aLambdaS871S0100000_40 = new ALambdaS871S0100000_40(this, 74);
        this.c = aLambdaS871S0100000_40;
        this.d = new C1323450kR2(aLambdaS871S0100000_40);
    }

    @Override // X.C144M
    public final void LIZJ(OnUIPlayListener playListener) {
        Intrinsics.checkNotNullParameter(playListener, "playListener");
        C1323450kR2 c1323450kR2 = this.d;
        c1323450kR2.getClass();
        if (!c1323450kR2.b.remove(playListener)) {
            ECALogService.INSTANCE.logWARN("ECUIComposePlayListener", "remove legacy listener which doesn't exist in list.");
        }
        if (this.d.b.isEmpty() && this.a.LJIL(this.d)) {
            this.a.setOnUIPlayListener(null);
        }
    }

    @Override // X.C144M
    public final void setPlayListener(OnUIPlayListener playListener) {
        Intrinsics.checkNotNullParameter(playListener, "playListener");
        C1323450kR2 c1323450kR2 = this.d;
        c1323450kR2.getClass();
        if (c1323450kR2.b.contains(playListener)) {
            ECALogService.INSTANCE.logWARN("ECUIComposePlayListener", "Add legacy listener which has already existed in list.");
        } else {
            c1323450kR2.b.add(playListener);
        }
    }

    @Override // com.bytedance.android.shopping.api.video.IECVideoPlayer
    public final void LJIIL(C20180513qy host, boolean z) {
        Intrinsics.checkNotNullParameter(host, "host");
        FrameLayout frameLayout = host.LIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        KeepSurfaceTextureView keepSurfaceTextureView = new KeepSurfaceTextureView(frameLayout.getContext(), null);
        this.h = keepSurfaceTextureView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout.addView(keepSurfaceTextureView, layoutParams);
        keepSurfaceTextureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.13rU
            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
                Intrinsics.checkNotNullParameter(surface, "surface");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                this.a.f = true;
                this.a.g = new Surface(surface);
                RunnableC20183813rV runnableC20183813rV = this.a.i;
                if (runnableC20183813rV != null) {
                    runnableC20183813rV.run();
                    this.a.i = null;
                }
            }
        });
    }
}
