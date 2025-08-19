package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.lock;

import X.C09CE;
import X.C1501905na;
import X.C955903hi;
import X.ViewOnTouchListenerC2305908ty;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS42S0100000_4;
import Y.AUListenerS192S0100000_4;
import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeLockPresenter extends LandscapeFragmentBasePresenter {
    public LottieAnimationView u;
    public DuxImageView v;
    public final Lazy w;

    public final void LLLILZ() {
        DuxImageView duxImageView = this.v;
        LottieAnimationView lottieAnimationView = null;
        if (duxImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lockButton");
            duxImageView = null;
        }
        ViewExtensionsKt.makeGone(duxImageView);
        LottieAnimationView lottieAnimationView2 = this.u;
        if (lottieAnimationView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottieLockButton");
        } else {
            lottieAnimationView = lottieAnimationView2;
        }
        lottieAnimationView.animate().translationY(C1501905na.LIZ(64.0f)).setDuration(200L).setInterpolator(new AccelerateDecelerateInterpolator()).withStartAction(new Runnable() { // from class: X.08tt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LottieAnimationView lottieAnimationView3 = this.a.u;
                LottieAnimationView lottieAnimationView4 = null;
                if (lottieAnimationView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lottieLockButton");
                    lottieAnimationView3 = null;
                }
                ViewExtensionsKt.LJIIIIZZ(lottieAnimationView3);
                LottieAnimationView lottieAnimationView5 = this.a.u;
                if (lottieAnimationView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lottieLockButton");
                } else {
                    lottieAnimationView4 = lottieAnimationView5;
                }
                lottieAnimationView4.playAnimation();
            }
        }).start();
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.addUpdateListener(new AUListenerS192S0100000_4(this, 122));
        duration.start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeLockPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 389));
    }

    public final void LLLIL(float f) {
        LottieAnimationView lottieAnimationView = this.u;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottieLockButton");
            lottieAnimationView = null;
        }
        lottieAnimationView.animate().translationY(C1501905na.LIZ(f)).start();
    }

    public final void LLLIILIL(boolean z) {
        if (Intrinsics.areEqual(LLJLLL().a.getValue(), Boolean.TRUE)) {
            return;
        }
        LottieAnimationView lottieAnimationView = this.u;
        DuxImageView duxImageView = null;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottieLockButton");
            lottieAnimationView = null;
        }
        ViewExtensionsKt.makeGone(lottieAnimationView);
        if (z) {
            DuxImageView duxImageView2 = this.v;
            if (duxImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lockButton");
            } else {
                duxImageView = duxImageView2;
            }
            duxImageView.animate().alpha(0.0f).withEndAction(new Runnable() { // from class: X.08tw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DuxImageView duxImageView3 = this.a.v;
                    if (duxImageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lockButton");
                        duxImageView3 = null;
                    }
                    ViewExtensionsKt.makeGone(duxImageView3);
                }
            }).setInterpolator(new AccelerateDecelerateInterpolator()).setDuration(300L).start();
            return;
        }
        DuxImageView duxImageView3 = this.v;
        if (duxImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lockButton");
            duxImageView3 = null;
        }
        duxImageView3.animate().cancel();
        DuxImageView duxImageView4 = this.v;
        if (duxImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lockButton");
            duxImageView4 = null;
        }
        duxImageView4.setAlpha(0.0f);
        DuxImageView duxImageView5 = this.v;
        if (duxImageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lockButton");
        } else {
            duxImageView = duxImageView5;
        }
        ViewExtensionsKt.makeGone(duxImageView);
    }

    public final void LLLILZJ(boolean z) {
        LottieAnimationView lottieAnimationView = this.u;
        DuxImageView duxImageView = null;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottieLockButton");
            lottieAnimationView = null;
        }
        ViewExtensionsKt.makeGone(lottieAnimationView);
        if (z) {
            DuxImageView duxImageView2 = this.v;
            if (duxImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lockButton");
            } else {
                duxImageView = duxImageView2;
            }
            duxImageView.animate().alpha(1.0f).withStartAction(new Runnable() { // from class: X.08tx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DuxImageView duxImageView3 = this.a.v;
                    if (duxImageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lockButton");
                        duxImageView3 = null;
                    }
                    ViewExtensionsKt.LJIIIIZZ(duxImageView3);
                }
            }).setInterpolator(new AccelerateDecelerateInterpolator()).setDuration(300L).start();
        } else {
            DuxImageView duxImageView3 = this.v;
            if (duxImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lockButton");
                duxImageView3 = null;
            }
            duxImageView3.animate().cancel();
            DuxImageView duxImageView4 = this.v;
            if (duxImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lockButton");
                duxImageView4 = null;
            }
            duxImageView4.setAlpha(1.0f);
            DuxImageView duxImageView5 = this.v;
            if (duxImageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lockButton");
            } else {
                duxImageView = duxImageView5;
            }
            ViewExtensionsKt.LJIIIIZZ(duxImageView);
        }
        LandscapeFeedItem landscapeFeedItemLLFZ = LLFZ();
        if (landscapeFeedItemLLFZ == null) {
            return;
        }
        C09CE.LJJ(landscapeFeedItemLLFZ.getAweme(), landscapeFeedItemLLFZ.isFirst(), LLJZ().g1, "unlock", LLJLILLLLZIIL());
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        LandscapeFeedItem landscapeFeedItemLLFZ = LLFZ();
        if (landscapeFeedItemLLFZ == null) {
            return;
        }
        this.v = (DuxImageView) getQuery().find(R.id.n8m).view();
        this.u = (LottieAnimationView) getQuery().find(R.id.n8p).view();
        ACListenerS18S0200000_4 aCListenerS18S0200000_4 = new ACListenerS18S0200000_4(this, landscapeFeedItemLLFZ, 224);
        ViewOnTouchListenerC2305908ty viewOnTouchListenerC2305908ty = new View.OnTouchListener() { // from class: X.08ty
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                if (motionEvent.getActionMasked() == 0) {
                    Intrinsics.checkNotNull(view2);
                    C2307808uH.LIZIZ(view2);
                }
                return false;
            }
        };
        DuxImageView duxImageView = this.v;
        LottieAnimationView lottieAnimationView = null;
        if (duxImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lockButton");
            duxImageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, aCListenerS18S0200000_4);
        DuxImageView duxImageView2 = this.v;
        if (duxImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lockButton");
            duxImageView2 = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(duxImageView2, viewOnTouchListenerC2305908ty);
        LottieAnimationView lottieAnimationView2 = this.u;
        if (lottieAnimationView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottieLockButton");
            lottieAnimationView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(lottieAnimationView2, aCListenerS18S0200000_4);
        LottieAnimationView lottieAnimationView3 = this.u;
        if (lottieAnimationView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottieLockButton");
        } else {
            lottieAnimationView = lottieAnimationView3;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(lottieAnimationView, viewOnTouchListenerC2305908ty);
        getQuery().clickListener(new ACListenerS42S0100000_4(this, 400));
        LLJLLL().B.observe(getQContext().lifecycleOwner(), new C955903hi(new ALambdaS888S0100000_4(this, 424)));
        LLJLLL().C.observe(getQContext().lifecycleOwner(), new C955903hi(new ALambdaS888S0100000_4(this, 425)));
        LLJZIJLIL().v1.observe(getQContext().lifecycleOwner(), new C955903hi(new ALambdaS888S0100000_4(this, 426)));
        LLJZIJLIL().i.observe(getQContext().lifecycleOwner(), new C955903hi(new ALambdaS888S0100000_4(this, 427)));
        if (LLJZ().h) {
            LLLILZ();
            LLJZ().h = false;
        } else {
            LLLIL(64.0f);
        }
    }
}
