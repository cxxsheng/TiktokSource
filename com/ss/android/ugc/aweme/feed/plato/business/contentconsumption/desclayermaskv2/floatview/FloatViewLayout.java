package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.floatview;

import X.C1230910i1m;
import X.InterfaceC1230940i1p;
import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.widget.RadiusLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public class FloatViewLayout extends RadiusLayout implements IFloatView {
    public float h;
    public float i;
    public float j;
    public float k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public MutableLiveData<Integer> f9946m;
    public MutableLiveData<Integer> n;
    public final Lazy o;
    public FloatViewConfig p;
    public boolean q;

    public final InterfaceC1230940i1p getListener() {
        return null;
    }

    public final void setListener(InterfaceC1230940i1p interfaceC1230940i1p) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.floatview.IFloatView
    public FloatViewConfig getFloatViewConfig() {
        return this.p;
    }

    public final MutableLiveData<Integer> getMState() {
        return this.f9946m;
    }

    public final MutableLiveData<Integer> getMVisibility() {
        return this.n;
    }

    private final int getMTouchSlop() {
        return ((Number) this.o.getValue()).intValue();
    }

    public final Integer getFloatState() {
        return this.f9946m.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f9946m.setValue(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        clearAnimation();
        this.f9946m.setValue(0);
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.floatview.IFloatView
    public final boolean isBottomSide() {
        int height;
        View rootView = getRootView();
        if (rootView != null) {
            height = rootView.getHeight();
        } else {
            height = 0;
        }
        if (getY() + (getHeight() / 2) <= height / 2) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.floatview.IFloatView
    public final boolean isLeftSide() {
        int width;
        View rootView = getRootView();
        if (rootView != null) {
            width = rootView.getWidth();
        } else {
            width = 0;
        }
        if (getX() + (getWidth() / 2) > width / 2) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.floatview.IFloatView
    public final boolean isRightSide() {
        int width;
        View rootView = getRootView();
        if (rootView != null) {
            width = rootView.getWidth();
        } else {
            width = 0;
        }
        if (getX() + (getWidth() / 2) <= width / 2) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.floatview.IFloatView
    public final boolean isTopSide() {
        int height;
        View rootView = getRootView();
        if (rootView != null) {
            height = rootView.getHeight();
        } else {
            height = 0;
        }
        if (getY() + (getHeight() / 2) > height / 2) {
            return false;
        }
        return true;
    }

    public final void LJIIJJI() {
        int width;
        Pair<Float, Float> pairLJ;
        Integer value = this.f9946m.getValue();
        if (value != null && value.intValue() == 1) {
            int height = 0;
            if (!getFloatViewConfig().LJIIJ && !getFloatViewConfig().LJIIJJI && !getFloatViewConfig().LJIIL && !getFloatViewConfig().LJIILIIL) {
                this.f9946m.setValue(0);
                return;
            }
            new Ref.ObjectRef();
            FloatViewConfig config = getFloatViewConfig();
            Intrinsics.checkNotNullParameter(config, "config");
            if (!config.LJIIJ && !config.LJIIJJI && !config.LJIIL && !config.LJIILIIL) {
                pairLJ = new Pair<>(Float.valueOf(getX()), Float.valueOf(getY()));
            } else {
                View rootView = getRootView();
                if (rootView != null) {
                    width = rootView.getWidth();
                    height = rootView.getHeight();
                } else {
                    width = 0;
                }
                float f = width / 2;
                if (getX() + (getWidth() / 2) <= f && getY() + (getHeight() / 2) <= height / 2) {
                    if (!config.LJIIJ && !config.LJIIL) {
                        pairLJ = C1230910i1m.LJ(this, config);
                    } else {
                        pairLJ = C1230910i1m.LIZLLL(this, config);
                    }
                } else if (getX() + (getWidth() / 2) <= f && getY() + (getHeight() / 2) > height / 2) {
                    if (!config.LJIIJ && !config.LJIILIIL) {
                        pairLJ = C1230910i1m.LJI(this, config);
                    } else {
                        pairLJ = C1230910i1m.LIZIZ(this, config);
                    }
                } else if (getX() + (getWidth() / 2) > f && getY() + (getHeight() / 2) <= height / 2) {
                    if (!config.LJIIJJI && !config.LJIIL) {
                        pairLJ = C1230910i1m.LIZIZ(this, config);
                    } else {
                        pairLJ = C1230910i1m.LJI(this, config);
                    }
                } else if (!config.LJIIJJI && !config.LJIILIIL) {
                    pairLJ = C1230910i1m.LIZLLL(this, config);
                } else {
                    pairLJ = C1230910i1m.LJ(this, config);
                }
            }
            LJIIIZ(pairLJ).start();
        }
    }

    public final void setCanDrag(boolean z) {
        getFloatViewConfig().setDragFlag(z);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.floatview.IFloatView
    public void setFloatViewConfig(FloatViewConfig floatViewConfig) {
        Intrinsics.checkNotNullParameter(floatViewConfig, "<set-?>");
        this.p = floatViewConfig;
    }

    public final void setMState(MutableLiveData<Integer> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.f9946m = mutableLiveData;
    }

    public final void setMVisibility(MutableLiveData<Integer> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.n = mutableLiveData;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FloatViewLayout(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final ViewPropertyAnimator LJIIIZ(Pair<Float, Float> pair) {
        ViewPropertyAnimator listener = animate().x(pair.getFirst().floatValue()).y(pair.getSecond().floatValue()).setDuration(getFloatViewConfig().LJJII).setInterpolator(new DecelerateInterpolator()).setListener(new Animator.AnimatorListener() { // from class: X.0i1n
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.getMState().setValue(0);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.getMState().setValue(2);
            }
        });
        Intrinsics.checkNotNullExpressionValue(listener, "setListener(...)");
        return listener;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001e  */
    @Override // com.bytedance.dux.widget.RadiusLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r1 = r7.getActionMasked()
            r5 = 1
            if (r1 == r5) goto L1e
            r0 = 2
            if (r1 == r0) goto L1a
            r0 = 3
            if (r1 == r0) goto L1e
        L12:
            super.onTouchEvent(r7)
        L15:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            if (r0 == 0) goto L54
            goto L35
        L1a:
            r6.LJIIJ(r7)
            goto L12
        L1e:
            r0 = 0
            r6.q = r0
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r6.f9946m
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L31
            int r0 = r0.intValue()
            if (r0 == 0) goto L12
        L31:
            r6.LJIIJJI()
            goto L15
        L35:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L47
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L53
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L47
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L53
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L47
            return r5
        L47:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.pla1.bu.con6.des6.flo2.FloatViewLayout"
            java.lang.String r0 = "com_ss_android_ugc_aweme_feed_plato_business_contentconsumption_desclayermaskv2_floatview_FloatViewLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L53:
            return r5
        L54:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.floatview.FloatViewLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.floatview.FloatViewLayout.LJIIJ(android.view.MotionEvent):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.floatview.FloatViewLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FloatViewLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatViewLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f9946m = new MutableLiveData<>(0);
        this.n = new MutableLiveData<>(0);
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 279));
        this.p = new FloatViewConfig(0);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }
}
