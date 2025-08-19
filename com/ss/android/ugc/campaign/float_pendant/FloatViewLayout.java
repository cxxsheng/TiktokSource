package com.ss.android.ugc.campaign.float_pendant;

import X.C1101904Co;
import X.C1130170fPI;
import X.C1130450fPk;
import X.C1130480fPn;
import X.InterfaceC1102104Cq;
import X.InterfaceC1107510eok;
import X.InterfaceC1130540fPt;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.highperformanceview.fps.FpsControlFrameLayout;
import com.ss.android.ugc.aweme.singlecreation.SingleCreationIgnoreTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

@SingleCreationIgnoreTag
/* loaded from: classes19.dex */
public class FloatViewLayout extends FpsControlFrameLayout implements InterfaceC1107510eok {
    public InterfaceC1102104Cq f;
    public float g;
    public float h;
    public float i;
    public float j;
    public long k;
    public MutableLiveData<Integer> l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13777m;
    public C1130450fPk n;
    public boolean o;
    public InterfaceC1130540fPt p;

    public C1130450fPk getFloatViewConfig() {
        return this.n;
    }

    public final InterfaceC1102104Cq getListener() {
        return this.f;
    }

    public final MutableLiveData<Integer> getMState() {
        return this.l;
    }

    private final int getMTouchSlop() {
        return ((Number) this.f13777m.getValue()).intValue();
    }

    public final Integer getFloatState() {
        return this.l.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.l.setValue(0);
    }

    @Override // com.bytedance.highperformanceview.fps.FpsControlFrameLayout, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        clearAnimation();
        this.l.setValue(0);
        super.onDetachedFromWindow();
    }

    @Override // X.InterfaceC1107510eok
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

    @Override // X.InterfaceC1107510eok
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

    public final void setListener(InterfaceC1102104Cq interfaceC1102104Cq) {
        this.f = interfaceC1102104Cq;
    }

    public final void setCanDrag(boolean z) {
        getFloatViewConfig().LJJIII = z;
    }

    public final void setMState(MutableLiveData<Integer> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.l = mutableLiveData;
    }

    public final void LJIIZILJ(MotionEvent motionEvent) {
        InterfaceC1102104Cq interfaceC1102104Cq = this.f;
        if (interfaceC1102104Cq != null) {
            boolean z = false;
            if (this.g == motionEvent.getRawX() && this.h == motionEvent.getRawY()) {
                z = true;
            }
            interfaceC1102104Cq.LJIIIZ(z, this, motionEvent);
        }
        Integer value = this.l.getValue();
        if (value != null && value.intValue() == 1) {
            LJIJI(null);
        }
    }

    public final Pair<Float, Float> LJIJ(Pair<Float, Float> inputPosition) {
        Intrinsics.checkNotNullParameter(inputPosition, "inputPosition");
        final Pair<Float, Float> pairLJ = C1130480fPn.LJ(this, getFloatViewConfig(), inputPosition);
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            setX(pairLJ.getFirst().floatValue());
            setY(pairLJ.getSecond().floatValue());
            return pairLJ;
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.04Cr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setX(pairLJ.getFirst().floatValue());
                this.a.setY(pairLJ.getSecond().floatValue());
            }
        });
        return pairLJ;
    }

    public void setFloatViewConfig(C1130450fPk value) {
        Intrinsics.checkNotNullParameter(value, "value");
        int i = value.LJJIIZ;
        if (i != 1) {
            if (i != 2) {
                this.p = null;
            } else {
                this.p = new C1130170fPI(this);
            }
        } else {
            this.p = new C1101904Co(this);
        }
        this.n = value;
    }

    public final ViewPropertyAnimator LJIILL(Pair<Float, Float> pair) {
        ViewPropertyAnimator listener = animate().x(pair.getFirst().floatValue()).y(pair.getSecond().floatValue()).setDuration(getFloatViewConfig().LJJII).setInterpolator(new DecelerateInterpolator()).setListener(new Animator.AnimatorListener() { // from class: X.04Cp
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
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                CampaignLogger.INSTANCE.d("FloatViewLayout", "AdsorptionAnimation onAnimationStart");
                this.a.getMState().setValue(2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                CampaignLogger.INSTANCE.d("FloatViewLayout", "AdsorptionAnimation onAnimationEnd");
                this.a.getMState().setValue(0);
                InterfaceC1102104Cq listener2 = this.a.getListener();
                if (listener2 != null) {
                    listener2.LJIIL(this.a.getX(), this.a.getY());
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(listener, "setListener(...)");
        return listener;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    @Override // com.bytedance.highperformanceview.fps.FpsControlFrameLayout, com.bytedance.highperformanceview.hpview.HPFrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r2 = r7.getActionMasked()
            r1 = 0
            r0 = 1
            if (r2 == r0) goto L2d
            r0 = 2
            if (r2 == r0) goto L29
            r0 = 3
            if (r2 == r0) goto L2d
        L13:
            super.onTouchEvent(r7)
            X.0fPk r0 = r6.getFloatViewConfig()
            boolean r0 = r0.LJJIII
            if (r0 != 0) goto L42
        L1e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            if (r0 == 0) goto L63
            boolean r5 = r0.booleanValue()
            goto L44
        L29:
            r6.LJIILLIIL(r7)
            goto L13
        L2d:
            r6.o = r1
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r6.l
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L3f
            int r0 = r0.intValue()
            if (r0 == 0) goto L13
        L3f:
            r6.LJIIZILJ(r7)
        L42:
            r1 = 1
            goto L1e
        L44:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L56
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L56
            if (r0 == 0) goto L62
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L56
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L56
            if (r0 == 0) goto L62
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L56
            return r5
        L56:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.cam.float_pendant.FloatViewLayout"
            java.lang.String r0 = "com_ss_android_ugc_campaign_float_pendant_FloatViewLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L62:
            return r5
        L63:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.float_pendant.FloatViewLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatViewLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = new MutableLiveData<>(0);
        this.f13777m = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 428));
        this.n = new C1130450fPk(0.0f, 0.0f, 0.0f, 0.0f, false, false, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0L, false, false, 0, -1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, kotlin.Pair] */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, kotlin.Pair] */
    public Pair<Float, Float> LJIJI(Pair<Float, Float> pair) {
        int iLIZ;
        InterfaceC1130540fPt interfaceC1130540fPt = this.p;
        if (interfaceC1130540fPt != null) {
            interfaceC1130540fPt.LIZIZ();
        }
        ValueAnimator valueAnimatorLJIJ = null;
        int iLJIIIIZZ = 0;
        if (!getFloatViewConfig().LJIIJ && !getFloatViewConfig().LJIIJJI && !getFloatViewConfig().LJIIL && !getFloatViewConfig().LJIILIIL) {
            this.l.setValue(0);
            return null;
        }
        InterfaceC1102104Cq interfaceC1102104Cq = this.f;
        if (interfaceC1102104Cq != null && interfaceC1102104Cq.LIZIZ(this)) {
            this.l.setValue(0);
            return null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? LJ = C1130480fPn.LJ(this, getFloatViewConfig(), pair);
        objectRef.element = LJ;
        InterfaceC1102104Cq interfaceC1102104Cq2 = this.f;
        if (interfaceC1102104Cq2 != 0) {
            valueAnimatorLJIJ = interfaceC1102104Cq2.LJIJ(this, LJ, new ALambdaS885S0100000_1(this, 334));
        }
        float fFloatValue = ((Number) ((Pair) objectRef.element).getFirst()).floatValue();
        InterfaceC1102104Cq interfaceC1102104Cq3 = this.f;
        if (interfaceC1102104Cq3 != null) {
            iLIZ = interfaceC1102104Cq3.LIZ();
        } else {
            iLIZ = 0;
        }
        Float fValueOf = Float.valueOf(fFloatValue + iLIZ);
        float fFloatValue2 = ((Number) ((Pair) objectRef.element).getSecond()).floatValue();
        InterfaceC1102104Cq interfaceC1102104Cq4 = this.f;
        if (interfaceC1102104Cq4 != null) {
            iLJIIIIZZ = interfaceC1102104Cq4.LJIIIIZZ(TuplesKt.to(((Pair) objectRef.element).getFirst(), ((Pair) objectRef.element).getSecond()));
        }
        ?? r0 = TuplesKt.to(fValueOf, Float.valueOf(fFloatValue2 + iLJIIIIZZ));
        objectRef.element = r0;
        if (valueAnimatorLJIJ == null) {
            LJIILL(r0).start();
        } else {
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorLJIJ, new AnimatorListenerAdapter() { // from class: X.04Cs
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    CampaignLogger.INSTANCE.d("FloatViewLayout", "preAdsorptionAnimation onAnimationEnd");
                    this.a.LJIILL(objectRef.element).start();
                }
            });
            valueAnimatorLJIJ.start();
        }
        return (Pair) objectRef.element;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJIILLIIL(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.float_pendant.FloatViewLayout.LJIILLIIL(android.view.MotionEvent):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.float_pendant.FloatViewLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatViewLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = new MutableLiveData<>(0);
        this.f13777m = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 428));
        this.n = new C1130450fPk(0.0f, 0.0f, 0.0f, 0.0f, false, false, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0L, false, false, 0, -1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatViewLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = new MutableLiveData<>(0);
        this.f13777m = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 428));
        this.n = new C1130450fPk(0.0f, 0.0f, 0.0f, 0.0f, false, false, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0L, false, false, 0, -1);
    }
}
