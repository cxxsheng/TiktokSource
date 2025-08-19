package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode;

import X.C1659690tBM;
import X.InterfaceC1659700tBN;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class OriginCleanModeAnimImpl implements InterfaceC1659700tBN {
    public final ViewGroup LIZ;
    public final float LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final ViewGroup LJ;
    public final ViewGroup LJFF;
    public final ViewGroup LJI;
    public final ViewGroup LJII;
    public final ViewGroup LJIIIIZZ;
    public final ViewGroup LJIIIZ;
    public View LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public Animator.AnimatorListener LJIILL;

    public final View LJFF() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.LJIIJ;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            try {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.h_9_res_0x7f0a391f);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.con6.newcleanmode.OriginCleanModeAnimImpl", "gsli1phpro2v", "java/lang/Throwable", ProfileManager.VERSION);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.LJIIJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.InterfaceC1659700tBN
    public final void LIZIZ() {
        ((ValueAnimator) this.LJIIJJI.getValue()).cancel();
        ValueAnimator valueAnimator = (ValueAnimator) this.LJIIL.getValue();
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ((ValueAnimator) this.LJIILIIL.getValue()).cancel();
        ((ValueAnimator) this.LJIILJJIL.getValue()).cancel();
    }

    @Override // X.InterfaceC1659700tBN
    public final void LIZLLL() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        this.LJFF.animate().cancel();
        View viewLJFF = LJFF();
        if (viewLJFF != null && (viewPropertyAnimatorAnimate = viewLJFF.animate()) != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        this.LJIIIIZZ.animate().cancel();
        this.LJIIIZ.animate().cancel();
    }

    @Override // X.InterfaceC1659700tBN
    public final void LJ() {
        ((ObjectAnimator) this.LJIIJJI.getValue()).start();
        ObjectAnimator objectAnimator = (ObjectAnimator) this.LJIIL.getValue();
        if (objectAnimator != null) {
            objectAnimator.start();
        }
        ((ObjectAnimator) this.LJIILIIL.getValue()).start();
        ((ObjectAnimator) this.LJIILJJIL.getValue()).start();
    }

    @Override // X.InterfaceC1659700tBN
    public final void LIZ() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        this.LJFF.animate().alpha(1.0f).setListener(this.LJIILL).setDuration(this.LIZLLL).start();
        View viewLJFF = LJFF();
        if (viewLJFF != null && (viewPropertyAnimatorAnimate = viewLJFF.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(this.LIZLLL)) != null) {
            duration.start();
        }
        this.LJIIIIZZ.animate().alpha(1.0f).setDuration(this.LIZLLL).start();
        this.LJIIIZ.animate().alpha(1.0f).setDuration(this.LIZLLL).start();
    }

    @Override // X.InterfaceC1659700tBN
    public final void LIZJ(C1659690tBM listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIILL = listener;
    }

    public OriginCleanModeAnimImpl(ViewGroup mRootView) {
        Intrinsics.checkNotNullParameter(mRootView, "mRootView");
        this.LIZ = mRootView;
        this.LIZIZ = ((Number) FeedScrollWidgetOpt.LJFF.getValue()).floatValue();
        this.LIZJ = FeedScrollWidgetOpt.LIZ();
        this.LIZLLL = Math.min(250L, FeedScrollWidgetOpt.LIZ());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.vac);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJ = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.jm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJFF = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJI = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.if9);
        this.LJII = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.zo);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.wdv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJIIIIZZ = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.wdw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJIIIZ = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 375));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 376));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 374));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 377));
    }
}
