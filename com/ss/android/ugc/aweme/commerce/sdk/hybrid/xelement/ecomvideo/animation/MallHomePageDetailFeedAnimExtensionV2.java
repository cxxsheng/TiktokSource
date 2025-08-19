package com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.animation;

import X.AnonymousClass1463;
import X.C0LOC;
import X.C0O2J;
import X.C0Y1L;
import X.C0YVD;
import X.C20279914Gs;
import android.animation.Animator;
import android.graphics.SurfaceTexture;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.tools.TransitionAnimationHelper;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomvideo.animation.MallHomePageDetailFeedAnimExtensionV2;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class MallHomePageDetailFeedAnimExtensionV2 extends DetailFeedAnimExtension<FeedParam> {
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

    public final void clearData() {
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
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension
    public boolean customScaleExitTransition() {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        long jLongValue;
        float fFloatValue;
        Lazy lazy = TransitionAnimationHelper.LIZ;
        FragmentActivity activity = getActivity();
        C0O2J.LIZ.getClass();
        ImageView imageViewLIZLLL = TransitionAnimationHelper.LIZLLL(activity, C0O2J.LJIIJ, true);
        ImageView imageViewLIZLLL2 = TransitionAnimationHelper.LIZLLL(getActivity(), C0O2J.LJIIJJI, false);
        Integer num = C0O2J.LIZJ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        Integer num2 = C0O2J.LIZLLL;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        Integer num3 = C0O2J.LJ;
        if (num3 != null) {
            iIntValue3 = num3.intValue();
        } else {
            iIntValue3 = 0;
        }
        Integer num4 = C0O2J.LJFF;
        if (num4 != null) {
            iIntValue4 = num4.intValue();
        } else {
            iIntValue4 = 0;
        }
        if (TransitionAnimationHelper.LIZ(imageViewLIZLLL2, iIntValue, iIntValue2, iIntValue3, iIntValue4) && imageViewLIZLLL != null) {
            Long l = C0O2J.LJII;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = C0O2J.LJI;
            }
            Float f = C0O2J.LJIIIZ;
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = C0O2J.LJIIIIZZ;
            }
            TransitionAnimationHelper.LJI(getActivity(), imageViewLIZLLL2, imageViewLIZLLL, iIntValue, iIntValue2, iIntValue3, iIntValue4, jLongValue, fFloatValue, new Animator.AnimatorListener() { // from class: X.0LiO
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
                    this.a.clearData();
                    this.a.getActivity().finish();
                    this.a.getActivity().overridePendingTransition(0, R.anim.__res_0x7f010418);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.clearData();
                    this.a.getActivity().finish();
                    this.a.getActivity().overridePendingTransition(0, R.anim.__res_0x7f010418);
                }
            });
            return true;
        }
        clearData();
        return false;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [com.ss.android.ugc.aweme.feed.param.FeedParam] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension
    public boolean customEnteringAnim() throws Throwable {
        final AnonymousClass1463 anonymousClass1463;
        final FrameLayout frameLayoutC0;
        final Video video;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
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
        Lazy lazy = TransitionAnimationHelper.LIZ;
        ImageView imageViewLIZLLL = TransitionAnimationHelper.LIZLLL(getActivity(), C0O2J.LJIIJJI, false);
        Integer num = C0O2J.LIZJ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        Integer num2 = C0O2J.LIZLLL;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        Integer num3 = C0O2J.LJ;
        if (num3 != null) {
            iIntValue3 = num3.intValue();
        } else {
            iIntValue3 = 0;
        }
        Integer num4 = C0O2J.LJFF;
        if (num4 != null) {
            iIntValue4 = num4.intValue();
        } else {
            iIntValue4 = 0;
        }
        long j = C0O2J.LJI;
        float f = C0O2J.LJIIIIZZ;
        if (!TransitionAnimationHelper.LIZ(imageViewLIZLLL, iIntValue, iIntValue2, iIntValue3, iIntValue4)) {
            return false;
        }
        frameLayoutC0.setVisibility(0);
        TimonTransmit.android_view_View_postDelayed(frameLayoutC0, new Runnable() { // from class: X.07lW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (frameLayoutC0.getVisibility() == 0) {
                    frameLayoutC0.setVisibility(8);
                }
            }
        }, 3500L);
        initPlayerManager();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getActivity()), R.layout.__res_0x7f0d07ba, frameLayoutC0, true);
        final KeepSurfaceTextureView keepSurfaceTextureView = (KeepSurfaceTextureView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.video_view);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4kk_res_0x7f0ac653);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTag("transfer_cover");
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4d5_res_0x7f0ac54e);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setAlpha(0.0f);
        new C20279914Gs().LJIILIIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), aweme, keepSurfaceTextureView, null, aweme.getOcrLocation(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth(), getFeedParam().getEventType());
        keepSurfaceTextureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.145W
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
                MallHomePageDetailFeedAnimExtensionV2 mallHomePageDetailFeedAnimExtensionV2 = this.a;
                if (mallHomePageDetailFeedAnimExtensionV2.newPlayer) {
                    IPlayerManager iPlayerManager2 = mallHomePageDetailFeedAnimExtensionV2.playerManager;
                    if (iPlayerManager2 != null) {
                        iPlayerManager2.LLII(video, false);
                        return;
                    }
                    return;
                }
                IPlayerManager iPlayerManager3 = mallHomePageDetailFeedAnimExtensionV2.playerManager;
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
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(keepSurfaceTextureView);
        TransitionAnimationHelper.LJ(f, iIntValue, iIntValue2, iIntValue3, iIntValue4, j, new Animator.AnimatorListener() { // from class: X.0LiF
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
                FragmentManager supportFragmentManager = this.a.getActivity().getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                if (!supportFragmentManager.isStateSaved()) {
                    anonymousClass1463.LLLLIILL(this.a.getDetailFeedContext().LJJIL());
                } else {
                    this.a.getActivity().finish();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                FragmentManager supportFragmentManager = this.a.getActivity().getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                if (!supportFragmentManager.isStateSaved()) {
                    anonymousClass1463.LLLLIILL(this.a.getDetailFeedContext().LJJIL());
                } else {
                    this.a.getActivity().finish();
                }
            }
        }, activity2, keepSurfaceTextureView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, imageViewLIZLLL, null);
        return true;
    }
}
