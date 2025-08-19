package com.bytedance.android.xr.business.effect.panel;

import X.InterfaceC1811570x8K;
import X.InterfaceC1811610x8O;
import Y.AUListenerS228S0200000_36;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.effect.panel.XrBottomPanelWrapper;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrBottomPanelWrapper implements InterfaceC1811570x8K {
    public final FrameLayout LIZ;
    public final View LIZIZ;
    public volatile boolean LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public volatile ValueAnimator LJI;
    public volatile ValueAnimator LJII;
    public View LJIIIIZZ;
    public InterfaceC1811610x8O LJIIIZ;

    @Override // X.InterfaceC1811570x8K
    public final InterfaceC1811610x8O LIZ() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC1811570x8K
    public final boolean isShowing() {
        return this.LIZJ;
    }

    public final float LIZLLL() {
        return ((Number) this.LJ.getValue()).floatValue();
    }

    @Override // X.InterfaceC1811570x8K
    public final void release() {
        this.LJIIIIZZ = null;
        InterfaceC1811610x8O interfaceC1811610x8O = this.LJIIIZ;
        if (interfaceC1811610x8O != null) {
            interfaceC1811610x8O.onRelease();
        }
        this.LJIIIZ = null;
    }

    public XrBottomPanelWrapper(FrameLayout mRootView, View view) {
        Intrinsics.checkNotNullParameter(mRootView, "mRootView");
        this.LIZ = mRootView;
        this.LIZIZ = view;
        this.LIZLLL = new ALambdaS837S0100000_6(this, 238);
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(66));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(65));
    }

    @Override // X.InterfaceC1811570x8K
    public final void LIZJ(Function0 animateDone, boolean z) {
        Intrinsics.checkNotNullParameter(animateDone, "animateDone");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hide, animate = ");
        sb.append(z);
        xrRtcLogger.LJI("XrBottomPanelWrapper", StringBuilderCache.release(sb));
        View view = this.LIZIZ;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, null);
        }
        View view2 = this.LIZIZ;
        if (view2 != null) {
            view2.setClickable(false);
        }
        View view3 = this.LIZIZ;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        if (this.LJI != null) {
            ValueAnimator valueAnimator = this.LJI;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.LJI = null;
        }
        if (z) {
            this.LJII = ObjectAnimator.ofFloat(0.0f, 1.0f);
            ValueAnimator valueAnimator2 = this.LJII;
            if (valueAnimator2 != null) {
                valueAnimator2.setInterpolator((Interpolator) this.LJFF.getValue());
            }
            ValueAnimator valueAnimator3 = this.LJII;
            if (valueAnimator3 != null) {
                valueAnimator3.setDuration(240L);
            }
            ValueAnimator valueAnimator4 = this.LJII;
            if (valueAnimator4 != null) {
                valueAnimator4.addUpdateListener(new AUListenerS228S0200000_36(this, animateDone, 0));
            }
            ValueAnimator valueAnimator5 = this.LJII;
            if (valueAnimator5 != null) {
                valueAnimator5.start();
            }
        } else {
            View view4 = this.LJIIIIZZ;
            if (view4 != null) {
                view4.setTranslationY(LIZLLL());
            }
            View view5 = this.LJIIIIZZ;
            if (view5 != null) {
                view5.setVisibility(8);
            }
            animateDone.invoke();
        }
        this.LIZJ = false;
    }

    @Override // X.InterfaceC1811570x8K
    public final void LIZIZ(final Function0 animateDone, boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(animateDone, "animateDone");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show, animate = ");
        sb.append(z);
        sb.append(", isGameListShowing = ");
        sb.append(this.LIZJ);
        xrRtcLogger.LJI("XrBottomPanelWrapper", StringBuilderCache.release(sb));
        if (this.LIZJ) {
            return;
        }
        if (this.LJII != null) {
            ValueAnimator valueAnimator = this.LJII;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.LJII = null;
        }
        InterfaceC1811610x8O interfaceC1811610x8O = this.LJIIIZ;
        if (interfaceC1811610x8O != null) {
            interfaceC1811610x8O.onShow();
        }
        if (z) {
            this.LJI = ObjectAnimator.ofFloat(1.0f, 0.0f);
            ValueAnimator valueAnimator2 = this.LJI;
            if (valueAnimator2 != null) {
                valueAnimator2.setInterpolator((Interpolator) this.LJFF.getValue());
            }
            ValueAnimator valueAnimator3 = this.LJI;
            if (valueAnimator3 != null) {
                valueAnimator3.setDuration(300L);
            }
            ValueAnimator valueAnimator4 = this.LJI;
            if (valueAnimator4 != null) {
                valueAnimator4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0xAY
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator it) {
                        View view;
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue = ((Float) animatedValue).floatValue();
                        if (fFloatValue == 1.0f && (view = this.a.LJIIIIZZ) != null) {
                            view.setVisibility(0);
                        }
                        XrBottomPanelWrapper xrBottomPanelWrapper = this.a;
                        View view2 = xrBottomPanelWrapper.LJIIIIZZ;
                        if (view2 != null) {
                            view2.setTranslationY(xrBottomPanelWrapper.LIZLLL() * fFloatValue);
                        }
                        if (fFloatValue == 0.0f) {
                            this.a.LJI = null;
                            animateDone.invoke();
                            if (z2) {
                                this.a.LIZLLL.invoke();
                            }
                        }
                    }
                });
            }
            ValueAnimator valueAnimator5 = this.LJI;
            if (valueAnimator5 != null) {
                valueAnimator5.start();
            }
        } else {
            View view = this.LJIIIIZZ;
            if (view != null) {
                view.setTranslationY(0.0f);
            }
            View view2 = this.LJIIIIZZ;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            animateDone.invoke();
            if (z2) {
                this.LIZLLL.invoke();
            }
        }
        this.LIZJ = true;
    }
}
