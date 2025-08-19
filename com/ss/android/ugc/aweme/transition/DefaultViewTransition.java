package com.ss.android.ugc.aweme.transition;

import X.C0SKB;
import X.C1415005Yz;
import X.C1774020w9l;
import X.C696830REw;
import X.InterfaceC1375630lnC;
import X.InterfaceC696820REv;
import X.InterpolatorC1392700mEj;
import Y.AUListenerS28S0201000_50;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.transition.DefaultViewTransition;
import com.ss.android.ugc.aweme.transition.ITransition;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public class DefaultViewTransition extends C0SKB implements InterfaceC1375630lnC {
    public final ViewGroup LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final Interpolator LJFF;
    public final Interpolator LJI;
    public final boolean LJII;
    public final Pair<String, String> LJIIIIZZ;
    public InterfaceC696820REv LJIIIZ;
    public boolean LJIIJ;

    public final Pair<String, String> getAnimatorTag() {
        return this.LJIIIIZZ;
    }

    public final Interpolator getEndInterpolator() {
        return this.LJI;
    }

    public final long getEndTransitionDuration() {
        return this.LJ;
    }

    public final InterfaceC696820REv getListener() {
        return this.LJIIIZ;
    }

    public final View getTarget() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1375630lnC
    public final void setTransitionListener(InterfaceC696820REv listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIIIZ = listener;
    }

    @Override // X.InterfaceC1375630lnC
    public final void startTransition(ITransition iTransition) {
        final ViewGroup viewGroup;
        ViewParent parent = this.LIZIZ.getParent();
        if ((parent instanceof ViewGroup) && parent != null) {
            viewGroup = (ViewGroup) parent;
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZ);
            this.LIZ.addView(this.LIZIZ);
            viewGroup = this.LIZ;
        }
        final C696830REw c696830REw = (C696830REw) iTransition;
        TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.1FTU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String first;
                if (viewGroup.indexOfChild(this.LIZIZ) != -1 && !(!ViewCompat.isAttachedToWindow(this.LIZIZ))) {
                    InterfaceC696820REv listener = this.getListener();
                    if (listener != null) {
                        listener.LIZIZ();
                    }
                    this.getTarget().setVisibility(0);
                    ITransition iTransition2 = c696830REw;
                    if (iTransition2 != null) {
                        iTransition2.LIZIZ();
                    }
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(this.LIZLLL);
                    Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                    Pair<String, String> animatorTag = this.getAnimatorTag();
                    if (animatorTag == null || (first = animatorTag.getFirst()) == null) {
                        first = "";
                    }
                    C1415005Yz.LIZ(duration, first, this.LJIIJ);
                    DefaultViewTransition defaultViewTransition = this;
                    defaultViewTransition.LJIIJ = false;
                    Interpolator interpolator = defaultViewTransition.LJFF;
                    if (interpolator != null) {
                        duration.setInterpolator(interpolator);
                    }
                    duration.addUpdateListener(new AUListenerS28S0201000_50(this.getTarget().getMeasuredHeight(), this, c696830REw, 10));
                    final DefaultViewTransition defaultViewTransition2 = this;
                    final ITransition iTransition3 = c696830REw;
                    TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.1FTT
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationEnd(animation);
                            if (!ViewCompat.isAttachedToWindow(defaultViewTransition2.LIZIZ)) {
                                return;
                            }
                            InterfaceC696820REv listener2 = defaultViewTransition2.getListener();
                            if (listener2 != null) {
                                listener2.onShowEnd();
                            }
                            ITransition iTransition4 = iTransition3;
                            if (iTransition4 != null) {
                                iTransition4.onShowEnd();
                            }
                        }
                    });
                    duration.start();
                }
            }
        });
    }

    public void endTransition(ITransition iTransition) {
        String second;
        InterfaceC696820REv interfaceC696820REv = this.LJIIIZ;
        if (interfaceC696820REv != null) {
            interfaceC696820REv.LIZJ();
        }
        iTransition.LIZJ();
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(this.LJ);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        Pair<String, String> pair = this.LJIIIIZZ;
        if (pair == null || (second = pair.getSecond()) == null) {
            second = "";
        }
        C1415005Yz.LIZ(duration, second, false);
        Interpolator interpolator = this.LJI;
        if (interpolator != null) {
            duration.setInterpolator(interpolator);
        }
        final C696830REw c696830REw = (C696830REw) iTransition;
        duration.addUpdateListener(new AUListenerS28S0201000_50(this.LIZJ.getMeasuredHeight(), this, c696830REw, 9));
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.1FTW
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!ViewCompat.isAttachedToWindow(this.a.LIZIZ)) {
                    return;
                }
                InterfaceC696820REv listener = this.a.getListener();
                if (listener != null) {
                    listener.LIZ();
                }
                final DefaultViewTransition defaultViewTransition = this.a;
                TimonTransmit.android_view_View_post(defaultViewTransition.LIZ, new Runnable() { // from class: X.1FTY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DefaultViewTransition defaultViewTransition2 = defaultViewTransition;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(defaultViewTransition2.LIZ, defaultViewTransition2.LIZIZ);
                    }
                });
                ITransition iTransition2 = c696830REw;
                if (iTransition2 != null) {
                    iTransition2.LIZ();
                }
            }
        });
        duration.start();
    }

    @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
    public final void LIZLLL(float f, int i, int i2) {
        this.LIZJ.setTranslationY(i2 + ((i - i2) * f));
        if (this.LJII) {
            this.LIZJ.setAlpha(f);
        }
    }

    @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
    public final void LJ(float f, int i, int i2) {
        this.LIZJ.setTranslationY((i2 - i) * f);
        if (this.LJII) {
            this.LIZJ.setAlpha(1 - f);
        }
    }

    public DefaultViewTransition(ViewGroup root, View self, View target, long j, long j2, Interpolator interpolator, Interpolator interpolator2, boolean z, Pair<String, String> pair) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(self, "self");
        Intrinsics.checkNotNullParameter(target, "target");
        this.LIZ = root;
        this.LIZIZ = self;
        this.LIZJ = target;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = interpolator;
        this.LJI = interpolator2;
        this.LJII = z;
        this.LJIIIIZZ = pair;
        this.LJIIJ = true;
    }

    public /* synthetic */ DefaultViewTransition(ViewGroup viewGroup, View view, View view2, long j, long j2, Interpolator interpolator, boolean z, Pair pair, int i) {
        C1774020w9l c1774020w9l;
        long j3 = j2;
        boolean z2 = z;
        Interpolator interpolatorC1392700mEj = interpolator;
        long j4 = (i & 8) != 0 ? 490L : j;
        j3 = (i & 16) != 0 ? 250L : j3;
        interpolatorC1392700mEj = (i & 32) != 0 ? new InterpolatorC1392700mEj() : interpolatorC1392700mEj;
        if ((i & 64) != 0) {
            c1774020w9l = new C1774020w9l();
        } else {
            c1774020w9l = null;
        }
        this(viewGroup, view, view2, j4, j3, interpolatorC1392700mEj, c1774020w9l, (i & 128) != 0 ? false : z2, (Pair<String, String>) ((i & 256) == 0 ? pair : null));
    }
}
