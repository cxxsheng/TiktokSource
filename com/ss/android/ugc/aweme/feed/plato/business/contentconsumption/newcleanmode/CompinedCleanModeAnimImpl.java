package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode;

import X.C1659690tBM;
import X.InterfaceC1659700tBN;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class CompinedCleanModeAnimImpl implements InterfaceC1659700tBN {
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
    public boolean LJIIJJI;
    public final Lazy LJIIL;
    public boolean LJIILIIL;
    public final Lazy LJIILJJIL;
    public Animator.AnimatorListener LJIILL;

    @Override // X.InterfaceC1659700tBN
    public final void LIZIZ() {
        this.LJIIJJI = true;
        ((ValueAnimator) this.LJIIL.getValue()).cancel();
    }

    @Override // X.InterfaceC1659700tBN
    public final void LIZLLL() {
        this.LJIILIIL = true;
        ((ValueAnimator) this.LJIILJJIL.getValue()).cancel();
    }

    @Override // X.InterfaceC1659700tBN
    public final void LJ() {
        this.LJIIJJI = false;
        ((ValueAnimator) this.LJIIL.getValue()).start();
    }

    @Override // X.InterfaceC1659700tBN
    public final void LIZ() {
        this.LJIILIIL = false;
        ((ValueAnimator) this.LJIILJJIL.getValue()).setFloatValues(this.LJFF.getAlpha(), 1.0f);
        ((ValueAnimator) this.LJIILJJIL.getValue()).start();
    }

    @Override // X.InterfaceC1659700tBN
    public final void LIZJ(C1659690tBM listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIILL = listener;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0024 A[PHI: r0
      0x0024: PHI (r0v9 android.view.View) = (r0v1 android.view.View), (r0v4 android.view.View) binds: [B:3:0x0007, B:8:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(float r6) {
        /*
            r5 = this;
            android.view.ViewGroup r0 = r5.LJFF
            r0.setAlpha(r6)
            android.view.View r0 = r5.LJIIJ
            if (r0 != 0) goto L24
            android.view.ViewGroup r1 = r5.LIZ     // Catch: java.lang.Throwable -> L13
            r0 = 2131376415(0x7f0a391f, float:1.8373005E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)     // Catch: java.lang.Throwable -> L13
            goto L20
        L13:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.pla1.bu.con6.newcleanmode.CompinedCleanModeAnimImpl"
            java.lang.String r0 = "gsli1phpro2v"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            r0 = 0
        L20:
            r5.LJIIJ = r0
            if (r0 == 0) goto L27
        L24:
            r0.setAlpha(r6)
        L27:
            android.view.ViewGroup r0 = r5.LJIIIIZZ
            r0.setAlpha(r6)
            android.view.ViewGroup r0 = r5.LJIIIZ
            r0.setAlpha(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.CompinedCleanModeAnimImpl.LJFF(float):void");
    }

    public CompinedCleanModeAnimImpl(ViewGroup mRootView) {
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
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 373));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 372));
    }
}
