package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.above.guide;

import X.C2297808sf;
import X.C2298008sh;
import X.C2329108xi;
import X.C2329208xj;
import X.C817760Vvn;
import X.InterfaceC2329608xn;
import X.RunnableC2328408xb;
import X.RunnableC2329408xl;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.gestureguide.DuxGuestureGuideLottieAnimationView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.common.ConstantsKt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.above.guide.LandscapeGuidePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class LandscapeGuidePresenter extends LandscapeFragmentBasePresenter {
    public final C2329108xi A;
    public LandscapeFeedItem B;
    public final RunnableC2328408xb C;
    public final Lazy D;
    public final Lazy E;
    public final RunnableC2329408xl F;
    public LottieAnimationView u;
    public DuxGuestureGuideLottieAnimationView v;
    public DuxTextView w;
    public DuxTextView x;
    public SmartImageView y;
    public DuxTextView z;

    public final Animator LLLIILIL() {
        Object value = this.D.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Animator) value;
    }

    public final Animator LLLIL() {
        Object value = this.E.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Animator) value;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLI() {
        this.k = false;
        LLLILZ();
        QmiHandler.removeCallbacks2(LLLFF(), this.C);
        QmiHandler.removeCallbacks2(LLLFF(), this.F);
    }

    public final boolean LLLILZJ() {
        return Intrinsics.areEqual(LLJZIJLIL().f1301Y.getValue(), Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        LLLILZ();
        QmiHandler.removeCallbacks2(LLLFF(), this.C);
        QmiHandler.removeCallbacks2(LLLFF(), this.F);
    }

    public final void LLLILZ() {
        DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView;
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2 = this.u;
        if (lottieAnimationView2 != null && lottieAnimationView2.isAnimating() && (lottieAnimationView = this.u) != null) {
            lottieAnimationView.cancelAnimation();
        }
        LottieAnimationView lottieAnimationView3 = this.u;
        if (lottieAnimationView3 != null) {
            lottieAnimationView3.removeAllAnimatorListeners();
        }
        DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView2 = this.v;
        if (duxGuestureGuideLottieAnimationView2 != null && duxGuestureGuideLottieAnimationView2.isAnimating() && (duxGuestureGuideLottieAnimationView = this.v) != null) {
            duxGuestureGuideLottieAnimationView.cancelAnimation();
        }
        DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView3 = this.v;
        if (duxGuestureGuideLottieAnimationView3 != null) {
            duxGuestureGuideLottieAnimationView3.removeAllAnimatorListeners();
        }
        if (LLLIILIL().isRunning()) {
            LLLIILIL().cancel();
        }
        LLLIILIL().removeAllListeners();
        if (LLLIL().isRunning()) {
            LLLIL().cancel();
        }
        LLLIL().removeAllListeners();
        LottieAnimationView lottieAnimationView4 = this.u;
        if (lottieAnimationView4 != null) {
            lottieAnimationView4.setVisibility(8);
        }
        DuxTextView duxTextView = this.x;
        if (duxTextView != null) {
            duxTextView.setVisibility(8);
        }
        DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView4 = this.v;
        if (duxGuestureGuideLottieAnimationView4 != null) {
            duxGuestureGuideLottieAnimationView4.setVisibility(8);
        }
        DuxTextView duxTextView2 = this.w;
        if (duxTextView2 != null) {
            duxTextView2.setVisibility(8);
        }
        SmartImageView smartImageView = this.y;
        if (smartImageView != null) {
            smartImageView.setVisibility(8);
        }
        SmartImageView smartImageView2 = this.y;
        if (smartImageView2 != null) {
            smartImageView2.stopAnimation();
        }
        DuxTextView duxTextView3 = this.z;
        if (duxTextView3 != null) {
            duxTextView3.setVisibility(8);
        }
        LLJZIJLIL().o3.setValue(null);
        getQuery().gone();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.08xb] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.08xl] */
    public LandscapeGuidePresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.A = new C2329108xi(this);
        this.C = new Runnable() { // from class: X.08xb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<InterfaceC2327708xU> list = C2328208xZ.LIZ;
                LandscapeGuidePresenter landscapeGuidePresenter = this.a;
                C2328208xZ.LIZ(3, landscapeGuidePresenter.B, landscapeGuidePresenter.A);
            }
        };
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 382));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 383));
        this.F = new Runnable() { // from class: X.08xl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LLLIL().removeAllListeners();
                Animator animatorLLLIL = this.a.LLLIL();
                final LandscapeGuidePresenter landscapeGuidePresenter = this.a;
                TimonTransmit.android_animation_Animator_addListener(animatorLLLIL, new AnimatorListenerAdapter() { // from class: X.08xq
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        landscapeGuidePresenter.LLLILZ();
                    }
                });
                this.a.LLLIL().start();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLIIII(boolean z) {
        LandscapeFeedItem landscapeFeedItem;
        if (!z && (landscapeFeedItem = this.B) != null && landscapeFeedItem.isFirst() && !ConstantsKt.LIZ().contains("key_swipe_guide_show")) {
            ConstantsKt.LIZ().storeInt("key_swipe_guide_show", 1);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Intrinsics.checkNotNullParameter(view, "view");
        if (qModel instanceof LandscapeFeedItem) {
            landscapeFeedItem = (LandscapeFeedItem) qModel;
        } else {
            landscapeFeedItem = null;
        }
        this.B = landscapeFeedItem;
        getQuery().invisible();
        this.u = (LottieAnimationView) getQuery().find(R.id.n8o).view();
        this.x = (DuxTextView) getQuery().find(R.id.n8n).view();
        this.y = (SmartImageView) getQuery().find(R.id.n9e).view();
        this.z = (DuxTextView) getQuery().find(R.id.n9d).view();
        this.v = (DuxGuestureGuideLottieAnimationView) getQuery().find(R.id.n7__res_0x7f0a5edb).view();
        this.w = (DuxTextView) getQuery().find(R.id.n7_).view();
        LLJZIJLIL().f1301Y.observe(getQContext().lifecycleOwner(), new C2329208xj(new ALambdaS477S0200000_4(this, qModel, 60)));
        LLJZIJLIL().l.observe(getQContext().lifecycleOwner(), new C2329208xj(new ALambdaS477S0200000_4(qModel, this, 61)));
        LLJZIJLIL().W.observe(getQContext().lifecycleOwner(), new C2329208xj(new ALambdaS888S0100000_4(this, 403)));
        LLJLLL().e.observe(getQContext().lifecycleOwner(), new C2329208xj(new ALambdaS477S0200000_4(this, qModel, 62)));
        LLJLLL().D.observe(getQContext().lifecycleOwner(), new C2329208xj(new ALambdaS888S0100000_4(this, 404)));
    }

    public final void LLLIZZ(InterfaceC2329608xn interfaceC2329608xn, Runnable runnable) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        DuxTextView duxTextView;
        getQuery().visible();
        if (interfaceC2329608xn.type() == 0) {
            final LottieAnimationView lottieAnimationView = this.u;
            if (lottieAnimationView == null || (duxTextView = this.x) == null) {
                return;
            }
            duxTextView.setVisibility(0);
            AhaUtil.Companion.getClass();
            String strLJFF = C817760Vvn.LJFF(interfaceC2329608xn.LIZ());
            duxTextView.setText(strLJFF);
            duxTextView.setContentDescription(strLJFF);
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAnimation(interfaceC2329608xn.LJIIIIZZ());
            lottieAnimationView.setImageAssetsFolder(interfaceC2329608xn.LJII());
            LLLIL().removeAllListeners();
            TimonTransmit.android_animation_Animator_addListener(LLLIL(), new AnimatorListenerAdapter() { // from class: X.08xr
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LLLILZ();
                }
            });
            lottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.08xo
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LLLIL().start();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LLLIL().start();
                }
            });
            LLLIILIL().removeAllListeners();
            TimonTransmit.android_animation_Animator_addListener(LLLIILIL(), new AnimatorListenerAdapter() { // from class: X.03f5
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    lottieAnimationView.playAnimation();
                }
            });
            LLLIILIL().start();
            runnable.run();
            return;
        }
        DuxTextView duxTextView2 = this.w;
        if (duxTextView2 != null) {
            duxTextView2.setVisibility(0);
        }
        AhaUtil.Companion.getClass();
        String strLJFF2 = C817760Vvn.LJFF(interfaceC2329608xn.LIZ());
        DuxTextView duxTextView3 = this.w;
        if (duxTextView3 != null) {
            duxTextView3.setText(strLJFF2);
        }
        DuxTextView duxTextView4 = this.w;
        if (duxTextView4 != null) {
            duxTextView4.setContentDescription(strLJFF2);
        }
        C2298008sh c2298008shLIZIZ = C2297808sf.LIZIZ(getQContext().activity());
        DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView = this.v;
        if (duxGuestureGuideLottieAnimationView != null) {
            duxGuestureGuideLottieAnimationView.setVisibility(0);
        }
        DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView2 = this.v;
        if (duxGuestureGuideLottieAnimationView2 != null) {
            duxGuestureGuideLottieAnimationView2.LIZJ(interfaceC2329608xn.LJFF(), DuxGuestureGuideLottieAnimationView.FromMode.Code);
        }
        DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView3 = this.v;
        if (duxGuestureGuideLottieAnimationView3 != null) {
            int iLJIIJ = interfaceC2329608xn.LJIIJ(c2298008shLIZIZ.LIZIZ);
            int iLJIIIZ = interfaceC2329608xn.LJIIIZ(c2298008shLIZIZ.LIZ);
            ViewGroup.LayoutParams layoutParams = duxGuestureGuideLottieAnimationView3.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                if (iLJIIJ >= 0) {
                    marginLayoutParams.topMargin = iLJIIJ;
                }
                if (iLJIIIZ >= 0) {
                    marginLayoutParams.rightMargin = iLJIIIZ;
                }
                duxGuestureGuideLottieAnimationView3.requestLayout();
            }
        }
        LLLIL().removeAllListeners();
        TimonTransmit.android_animation_Animator_addListener(LLLIL(), new AnimatorListenerAdapter() { // from class: X.08xs
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LLLILZ();
            }
        });
        DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView4 = this.v;
        if (duxGuestureGuideLottieAnimationView4 != null) {
            duxGuestureGuideLottieAnimationView4.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.08xp
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LLLIL().start();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LLLIL().start();
                }
            });
        }
        LLLIILIL().removeAllListeners();
        TimonTransmit.android_animation_Animator_addListener(LLLIILIL(), new AnimatorListenerAdapter() { // from class: X.08xk
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView5 = this.a.v;
                if (duxGuestureGuideLottieAnimationView5 != null) {
                    duxGuestureGuideLottieAnimationView5.playAnimation();
                }
            }
        });
        LLLIILIL().start();
        runnable.run();
    }
}
