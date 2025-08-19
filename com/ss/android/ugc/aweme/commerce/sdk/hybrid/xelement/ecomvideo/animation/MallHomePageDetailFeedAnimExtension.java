package com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.animation;

import X.AnonymousClass1463;
import X.C0LOC;
import X.C0O2J;
import X.C0Y1L;
import X.C0YVD;
import X.C20279914Gs;
import X.C490510J5i;
import android.animation.Animator;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.animation.MallHomePageDetailFeedAnimExtension;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class MallHomePageDetailFeedAnimExtension extends DetailFeedAnimExtension<FeedParam> {
    public boolean newPlayer;
    public IPlayerManager playerManager;

    private final void initPlayerManager() {
        IPlayerManager iPlayerManagerLIZ = C0Y1L.LIZIZ().LIZ();
        this.playerManager = iPlayerManagerLIZ;
        if (iPlayerManagerLIZ == null) {
            this.newPlayer = true;
            int i = C0YVD.LIZJ;
            this.playerManager = C0LOC.LIZ.LIZ();
            C0Y1L.LIZIZ().LIZLLL(this.playerManager);
            C0Y1L.LIZIZ().LIZJ = -1L;
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension
    public boolean customExitingAnim() {
        IPlayerManager iPlayerManager;
        C0O2J.LIZ.getClass();
        C0O2J.LIZ();
        IPlayerManager iPlayerManager2 = this.playerManager;
        if (iPlayerManager2 != null) {
            iPlayerManager2.stopSamplePlayProgress();
        }
        IPlayerManager iPlayerManager3 = this.playerManager;
        if (iPlayerManager3 != null) {
            iPlayerManager3.LJLJJI();
        }
        IPlayerManager iPlayerManager4 = this.playerManager;
        if (iPlayerManager4 != null) {
            iPlayerManager4.stopPlay();
        }
        if (ABManager.getInstance().getBooleanValue(true, "ec_player_home_detail_release_fix", 31744, false) && (iPlayerManager = this.playerManager) != null) {
            iPlayerManager.release();
        }
        IPlayerManager iPlayerManager5 = this.playerManager;
        if (iPlayerManager5 != null) {
            iPlayerManager5.setOnUIPlayListener(null);
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension
    public boolean customEnteringAnim() throws Throwable {
        AnonymousClass1463 anonymousClass1463;
        final FrameLayout frameLayoutC0;
        final Video video;
        KeyEventDispatcher.Component activity = getActivity();
        if (activity instanceof AnonymousClass1463) {
            anonymousClass1463 = (AnonymousClass1463) activity;
        } else {
            anonymousClass1463 = null;
        }
        if (anonymousClass1463 == null || (frameLayoutC0 = anonymousClass1463.C0()) == null) {
            return false;
        }
        C0O2J.LIZ.getClass();
        Aweme aweme = C0O2J.LIZIZ;
        if (aweme == null || (video = aweme.getVideo()) == null) {
            return false;
        }
        frameLayoutC0.setVisibility(0);
        TimonTransmit.android_view_View_postDelayed(frameLayoutC0, new Runnable() { // from class: X.0NBt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (frameLayoutC0.getVisibility() == 0) {
                    frameLayoutC0.setVisibility(8);
                }
            }
        }, 3500L);
        initPlayerManager();
        getActivity().overridePendingTransition(0, 0);
        getActivity().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        C490510J5i.LIZIZ(getActivity(), null);
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getDetailFeedContext().getActivity()), R.layout.__res_0x7f0d07b9, frameLayoutC0, true);
        final KeepSurfaceTextureView keepSurfaceTextureView = (KeepSurfaceTextureView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.video_view);
        final FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4kk_res_0x7f0ac653);
        if (frameLayout != null) {
            frameLayout.setTag("transfer_cover");
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4kp_res_0x7f0ac658);
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4kj_res_0x7f0ac652);
        new C20279914Gs().LJIILIIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), aweme, keepSurfaceTextureView, null, aweme.getOcrLocation(), frameLayout.getHeight(), frameLayout.getWidth(), getFeedParam().getEventType());
        keepSurfaceTextureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.145U
            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                return false;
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
                ISimPlayer iSimPlayerLLIIJLIL;
                Intrinsics.checkNotNullParameter(surface, "surface");
                IPlayerManager iPlayerManager = this.a.playerManager;
                if (iPlayerManager != null) {
                    iPlayerManager.setSurface(keepSurfaceTextureView.getSurface());
                }
                MallHomePageDetailFeedAnimExtension mallHomePageDetailFeedAnimExtension = this.a;
                if (mallHomePageDetailFeedAnimExtension.newPlayer) {
                    IPlayerManager iPlayerManager2 = mallHomePageDetailFeedAnimExtension.playerManager;
                    if (iPlayerManager2 != null) {
                        iPlayerManager2.LLII(video, false);
                        return;
                    }
                    return;
                }
                IPlayerManager iPlayerManager3 = mallHomePageDetailFeedAnimExtension.playerManager;
                if (iPlayerManager3 != null) {
                    iPlayerManager3.LJLJLJ();
                }
                IPlayerManager iPlayerManager4 = this.a.playerManager;
                if (iPlayerManager4 != null) {
                    iPlayerManager4.resumePlay();
                }
                IPlayerManager iPlayerManager5 = this.a.playerManager;
                if (iPlayerManager5 == null || (iSimPlayerLLIIJLIL = iPlayerManager5.LLIIJLIL()) == null) {
                    return;
                }
                iSimPlayerLLIIJLIL.setLoop(true);
            }
        });
        ViewTreeObserver viewTreeObserver = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getViewTreeObserver();
        if (viewTreeObserver != null) {
            final AnonymousClass1463 anonymousClass14632 = anonymousClass1463;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0O60
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    ViewTreeObserver viewTreeObserver2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getViewTreeObserver();
                    if (viewTreeObserver2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver2, this);
                    }
                    C14HE.LIZ(frameLayout, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this.getActivity(), null);
                    C0O2H c0o2h = C0O2H.LIZ;
                    FragmentActivity activity2 = this.getActivity();
                    KeepSurfaceTextureView keepSurfaceTextureView2 = keepSurfaceTextureView;
                    final MallHomePageDetailFeedAnimExtension mallHomePageDetailFeedAnimExtension = this;
                    final AnonymousClass1463 anonymousClass14633 = anonymousClass14632;
                    Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: X.0LiH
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
                            FragmentManager supportFragmentManager = mallHomePageDetailFeedAnimExtension.getActivity().getSupportFragmentManager();
                            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                            if (!supportFragmentManager.isStateSaved()) {
                                anonymousClass14633.LLLLIILL(mallHomePageDetailFeedAnimExtension.getDetailFeedContext().LJJIL());
                                C490510J5i.LIZ(mallHomePageDetailFeedAnimExtension.getActivity());
                            } else {
                                mallHomePageDetailFeedAnimExtension.getActivity().finish();
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            FragmentManager supportFragmentManager = mallHomePageDetailFeedAnimExtension.getActivity().getSupportFragmentManager();
                            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                            if (!supportFragmentManager.isStateSaved()) {
                                anonymousClass14633.LLLLIILL(mallHomePageDetailFeedAnimExtension.getDetailFeedContext().LJJIL());
                                C490510J5i.LIZ(mallHomePageDetailFeedAnimExtension.getActivity());
                            } else {
                                mallHomePageDetailFeedAnimExtension.getActivity().finish();
                            }
                        }
                    };
                    c0o2h.getClass();
                    C0O2H.LIZ(activity2, keepSurfaceTextureView2, null, animatorListener);
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
            return true;
        }
        return true;
    }
}
