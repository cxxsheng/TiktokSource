package com.ss.android.ugc.aweme.playlet.videodetail.enter;

import X.AnonymousClass1463;
import X.C0Y1L;
import X.C1694520u5X;
import X.C1696980u9V;
import X.C1697760uAl;
import X.C1698450uBs;
import X.C1698470uBu;
import X.C20279914Gs;
import X.C490510J5i;
import X.InterfaceC20176913qO;
import android.animation.Animator;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.playlet.videodetail.enter.PlayletSearchDetailFeedAnimExtension;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class PlayletSearchDetailFeedAnimExtension extends DetailFeedAnimExtension<FeedParam> {
    public static final C1698470uBu Companion = new Object() { // from class: X.0uBu
    };
    public boolean fragmentInitialized;
    public IPlayerManager playerManager;

    private final void initPlayerManager() {
        this.playerManager = C0Y1L.LIZIZ().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension
    public boolean customExitingAnim() {
        C1696980u9V.LIZ = null;
        C1696980u9V.LIZIZ = null;
        C1696980u9V.LIZJ = null;
        C1696980u9V.LIZLLL = null;
        C1696980u9V.LJ = false;
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension
    public boolean customEnteringAnim() {
        try {
            boolean zDoTransfer = doTransfer();
            C1696980u9V.LIZ = null;
            C1696980u9V.LIZIZ = null;
            C1696980u9V.LIZJ = null;
            C1696980u9V.LIZLLL = null;
            C1696980u9V.LJ = false;
            return zDoTransfer;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.vid20.ent8.pla74", "cusent9ani1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }

    public final void initFragmentIfNeeded() {
        final FragmentManager supportFragmentManager;
        final AnonymousClass1463 anonymousClass1463;
        if (this.fragmentInitialized || getActivity() == null || getActivity().getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED || (supportFragmentManager = getActivity().getSupportFragmentManager()) == null) {
            return;
        }
        KeyEventDispatcher.Component activity = getActivity();
        if ((activity instanceof AnonymousClass1463) && (anonymousClass1463 = (AnonymousClass1463) activity) != null) {
            log("initFragment");
            if (!supportFragmentManager.isStateSaved()) {
                C490510J5i.LIZ(getActivity());
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0LiM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.a.getActivity().getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED && !supportFragmentManager.isStateSaved()) {
                            anonymousClass1463.LLLLIILL(this.a.getDetailFeedContext().LJJIL());
                        }
                    }
                });
            } else {
                getActivity().finish();
            }
            this.fragmentInitialized = true;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r3v5, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    private final boolean doTransfer() throws Throwable {
        AnonymousClass1463 anonymousClass1463;
        final FrameLayout frameLayoutC0;
        String aid;
        IPlayerManager.PlayHost playHostLJZ;
        KeyEventDispatcher.Component activity = getActivity();
        if (activity instanceof AnonymousClass1463) {
            anonymousClass1463 = (AnonymousClass1463) activity;
        } else {
            anonymousClass1463 = null;
        }
        boolean z = false;
        if (anonymousClass1463 == null || (frameLayoutC0 = anonymousClass1463.C0()) == null) {
            return false;
        }
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        ?? feedParam = getFeedParam();
        if (feedParam != 0) {
            aid = feedParam.getAid();
        } else {
            aid = null;
        }
        final Aweme awemeById = iAwemeServiceLJIJI.getAwemeById(aid);
        if (awemeById == null || !(!awemeById.isAd()) || awemeById.getVideo() == null) {
            return false;
        }
        C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
        if ((c1697760uAl.LIZIZ(awemeById) && !c1697760uAl.LJI(awemeById)) || C1694520u5X.LIZIZ.LJ(awemeById)) {
            return false;
        }
        frameLayoutC0.setVisibility(0);
        TimonTransmit.android_view_View_postDelayed(frameLayoutC0, new Runnable() { // from class: X.0YWU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FrameLayout frameLayout = frameLayoutC0;
                if (frameLayout != null && frameLayout.getVisibility() == 0) {
                    frameLayoutC0.setVisibility(8);
                    this.initFragmentIfNeeded();
                    this.log("error: set transition video gone after");
                }
            }
        }, 3500L);
        initPlayerManager();
        if (this.playerManager == null) {
            return false;
        }
        log("start transition");
        getActivity().overridePendingTransition(0, 0);
        getActivity().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        C490510J5i.LIZIZ(getActivity(), null);
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getDetailFeedContext().getActivity()), R.layout.__res_0x7f0d2849, frameLayoutC0, true);
        final FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4kk_res_0x7f0ac653);
        IPlayerManager iPlayerManager = this.playerManager;
        if (iPlayerManager != null && (playHostLJZ = iPlayerManager.LJZ()) != null && playHostLJZ.LLLLIILLL(awemeById.getAid())) {
            z = true;
        }
        final VideoSurfaceHolderImpl videoSurfaceHolderImplLJIIJ = VideoSurfaceHolderImpl.LJIIJ(frameLayout, z);
        if (frameLayout != null) {
            frameLayout.setTag("transfer_cover");
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4kp_res_0x7f0ac658);
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4kj_res_0x7f0ac652);
        new C20279914Gs().LJIILIIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), awemeById, videoSurfaceHolderImplLJIIJ.getView(), null, awemeById.getOcrLocation(), frameLayout.getHeight(), frameLayout.getWidth(), getFeedParam().getEventType());
        videoSurfaceHolderImplLJIIJ.LJ(new InterfaceC20176913qO() { // from class: X.0YWX
            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i, int i2) {
                ISimPlayer iSimPlayerLLIIJLIL;
                IPlayerManager iPlayerManager2 = this.a.playerManager;
                if (iPlayerManager2 != null) {
                    iPlayerManager2.setSurface(videoSurfaceHolderImplLJIIJ.getSurface());
                }
                final PlayletSearchDetailFeedAnimExtension playletSearchDetailFeedAnimExtension = this.a;
                IPlayerManager iPlayerManager3 = playletSearchDetailFeedAnimExtension.playerManager;
                if (iPlayerManager3 != null) {
                    final Aweme aweme = awemeById;
                    iPlayerManager3.setOnUIPlayListener(new OnUIPlayListener() { // from class: X.0YWS
                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                            return OnUIPlayListener.CC.$default$getWrapperedListener(this);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onBufferedPercent(String str, long j, int i3) {
                            OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i3);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                            OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onBuffering(String str, boolean z2) {
                            OnUIPlayListener.CC.$default$onBuffering(this, str, z2);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onBuffering(String str, boolean z2, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onBuffering(this, str, z2, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onBuffering(boolean z2) {
                            OnUIPlayListener.CC.$default$onBuffering(this, z2);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onCompleteLoaded(String str, boolean z2) {
                            OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z2);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onDecoderBuffering(String str, boolean z2) {
                            OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z2);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onDecoderBuffering(String str, boolean z2, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z2, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onDecoderBuffering(boolean z2) {
                            OnUIPlayListener.CC.$default$onDecoderBuffering(this, z2);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onFrameAboutToBeRendered(int i3, long j, long j2, Map map) {
                            OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i3, j, j2, map);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i3) {
                            OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i3);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                            OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPausePlay(String str) {
                            OnUIPlayListener.CC.$default$onPausePlay(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayCompleted(String str) {
                            OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayCompleted(String str, int i3) {
                            OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i3);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                            OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                            OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
                            OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayPause(String str) {
                            OnUIPlayListener.CC.$default$onPlayPause(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayPrepare(String str) {
                            OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayPrepared(String str) {
                            OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayProgressChange(float f) {
                            OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
                            OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z2) {
                            OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z2);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayRelease(String str) {
                            OnUIPlayListener.CC.$default$onPlayRelease(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayStop(String str) {
                            OnUIPlayListener.CC.$default$onPlayStop(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                            OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayStop(String str, boolean z2) {
                            OnUIPlayListener.CC.$default$onPlayStop(this, str, z2);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlayerInternalEvent(String str, int i3, JSONObject jSONObject) {
                            OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i3, jSONObject);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlaying(String str) {
                            OnUIPlayListener.CC.$default$onPlaying(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPreRenderSessionMissed(String str) {
                            OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPreparePlay(String str) {
                            OnUIPlayListener.CC.$default$onPreparePlay(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                            OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                            OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                            OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                            OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                            OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                            OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onSeekEnd(String str, boolean z2) {
                            OnUIPlayListener.CC.$default$onSeekEnd(this, str, z2);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onSeekStart(String str, int i3, float f) {
                            OnUIPlayListener.CC.$default$onSeekStart(this, str, i3, f);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onSpeedChanged(String str, float f) {
                            OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i3) {
                            OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i3);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final /* synthetic */ void onVideoSizeChanged(String str, int i3, int i4) {
                            OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i3, i4);
                        }

                        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                        public final void onResumePlay(String str) {
                            OnUIPlayListener.CC.$default$onResumePlay(this, str);
                            playletSearchDetailFeedAnimExtension.log("on transition video playing");
                            C1298800jnH.LIZIZ(aweme.getSeriesId(), "series_play_page").LJIILIIL();
                        }
                    });
                }
                IPlayerManager iPlayerManager4 = this.a.playerManager;
                if (iPlayerManager4 != null) {
                    iPlayerManager4.LJLJLJ();
                }
                IPlayerManager iPlayerManager5 = this.a.playerManager;
                if (iPlayerManager5 != null) {
                    iPlayerManager5.resumePlay();
                }
                IPlayerManager iPlayerManager6 = this.a.playerManager;
                if (iPlayerManager6 != null && (iSimPlayerLLIIJLIL = iPlayerManager6.LLIIJLIL()) != null) {
                    iSimPlayerLLIIJLIL.setLoop(true);
                }
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceAvailable(i, i2);
            }
        });
        final C1698450uBs c1698450uBs = new C1698450uBs(C1696980u9V.LIZ, C1696980u9V.LIZIZ, C1696980u9V.LIZJ, C1696980u9V.LIZLLL);
        ViewTreeObserver viewTreeObserver = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getViewTreeObserver();
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0uBr
                /* JADX WARN: Type inference failed for: r4v1, types: [X.0YWV] */
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    ViewTreeObserver viewTreeObserver2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getViewTreeObserver();
                    if (viewTreeObserver2 != null && viewTreeObserver2.isAlive()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver2, this);
                    }
                    C14HE.LIZ(frameLayout, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this.getActivity(), null);
                    FragmentActivity activity2 = this.getActivity();
                    View view = videoSurfaceHolderImplLJIIJ.getView();
                    C1698450uBs animParams = c1698450uBs;
                    final PlayletSearchDetailFeedAnimExtension playletSearchDetailFeedAnimExtension = this;
                    final ?? r4 = new Animator.AnimatorListener() { // from class: X.0YWV
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            playletSearchDetailFeedAnimExtension.initFragmentIfNeeded();
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            playletSearchDetailFeedAnimExtension.initFragmentIfNeeded();
                            playletSearchDetailFeedAnimExtension.log("on transition video anim end");
                        }
                    };
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                    Intrinsics.checkNotNullParameter(animParams, "animParams");
                    Integer num = animParams.LIZJ;
                    Integer num2 = animParams.LIZLLL;
                    Integer num3 = animParams.LIZ;
                    Integer num4 = animParams.LIZIZ;
                    if (num != null && num2 != null && num3 != null && num4 != null && view != null) {
                        int screenHeight = ScreenUtils.getScreenHeight(activity2);
                        int screenWidth = ScreenUtils.getScreenWidth(activity2);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
                        view.setPivotX(0.0f);
                        view.setPivotY(0.0f);
                        view.setScaleX(Math.min(num.intValue(), screenWidth) / Math.max(view.getMeasuredWidth(), 1));
                        view.setScaleY(Math.min(num2.intValue(), screenHeight) / Math.max(view.getMeasuredHeight(), 1));
                        view.setTranslationX(num3.intValue() - r6[0]);
                        view.setTranslationY(num4.intValue() - r6[1]);
                        view.animate().translationX(0.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setListener(new Animator.AnimatorListener() { // from class: X.0ZRW
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                Animator.AnimatorListener animatorListener = r4;
                                if (animatorListener != null) {
                                    animatorListener.onAnimationCancel(animation);
                                }
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                Animator.AnimatorListener animatorListener = r4;
                                if (animatorListener != null) {
                                    animatorListener.onAnimationEnd(animation);
                                }
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                Animator.AnimatorListener animatorListener = r4;
                                if (animatorListener != null) {
                                    animatorListener.onAnimationRepeat(animation);
                                }
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                Animator.AnimatorListener animatorListener = r4;
                                if (animatorListener != null) {
                                    animatorListener.onAnimationStart(animation);
                                }
                            }
                        }).start();
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    public final void log(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" aid = ");
        sb.append(getFeedParam().getAid());
        sb.append(" previous page = ");
        sb.append(getFeedParam().getPreviousPage());
        ALog.i("PlayletSearchEnter", StringBuilderCache.release(sb));
    }
}
