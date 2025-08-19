package com.ss.android.ugc.aweme.specact.mesentra;

import X.C0XNL;
import X.InterfaceC20638115ia;
import X.InterfaceC2348861GqH;
import X.InterfaceC2348901GqL;
import Y.AUListenerS233S0100000_51;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.specact.experiment.PullDrawerOptimize;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class PullExtendRelativeLayout extends RelativeLayout implements InterfaceC20638115ia {
    public InterfaceC2348901GqL a;
    public View b;
    public ViewGroup c;
    public InterfaceC2348861GqH d;
    public boolean e;
    public int f;
    public VelocityTracker g;
    public boolean h;
    public Function0<Unit> i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public float f12744m;
    public float n;
    public float o;
    public float p;
    public boolean q;
    public boolean r;
    public Animator s;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PullExtendRelativeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final long getSmoothScrollDuration() {
        return 200L;
    }

    @Override // X.InterfaceC20638115ia
    public View getContainerView() {
        return this;
    }

    @Override // X.InterfaceC20638115ia
    public final boolean LIZIZ() {
        return this.l;
    }

    public boolean getEnableIntercept() {
        return this.h;
    }

    public final Function0<Unit> getHideGuidePopWindow() {
        return this.i;
    }

    public final int getScrollYValue() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
    }

    @Override // X.InterfaceC20638115ia
    public View getSubTitleView() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zdo);
    }

    @Override // X.InterfaceC20638115ia
    public View getTitleView() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_title);
    }

    @Override // X.InterfaceC20638115ia
    public final boolean LIZ() {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) < 0) {
            return true;
        }
        return false;
    }

    public final boolean LJIIIIZZ() {
        if (this.e && this.d != null) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        VelocityTracker velocityTracker = this.g;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.g = null;
        super.onDetachedFromWindow();
    }

    private final int getMaxHeaderScrollValue() {
        InterfaceC2348861GqH interfaceC2348861GqH = this.d;
        if (interfaceC2348861GqH != null) {
            return interfaceC2348861GqH.LJIIZILJ();
        }
        return UIUtils.getScreenHeight(getContext());
    }

    @Override // X.InterfaceC20638115ia
    public final void LIZJ() {
        if (LJIIIIZZ()) {
            InterfaceC2348861GqH interfaceC2348861GqH = this.d;
            if (interfaceC2348861GqH != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                interfaceC2348861GqH.LJIIL(context);
            }
            LJIIJJI(this, -getMaxHeaderScrollValue(), getSmoothScrollDuration(), false, new ALambdaS882S0100000_51(this, 342), 4);
        }
    }

    @Override // X.InterfaceC20638115ia
    public final void LIZLLL() {
        InterfaceC2348861GqH interfaceC2348861GqH = this.d;
        if (interfaceC2348861GqH != null) {
            interfaceC2348861GqH.LJIIIIZZ();
        }
        InterfaceC2348861GqH interfaceC2348861GqH2 = this.d;
        if (interfaceC2348861GqH2 != null) {
            interfaceC2348861GqH2.LIZ();
        }
        this.l = false;
        LJIIJJI(this, 0, 50L, false, new ALambdaS882S0100000_51(this, 341), 4);
    }

    @Override // X.InterfaceC20638115ia
    public final void LJ() {
        if (LJIIIIZZ()) {
            InterfaceC2348861GqH interfaceC2348861GqH = this.d;
            if (interfaceC2348861GqH != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                interfaceC2348861GqH.LJIIL(context);
            }
            LJIIJJI(this, -getMaxHeaderScrollValue(), 0L, false, new ALambdaS882S0100000_51(this, 343), 4);
        }
    }

    @Override // X.InterfaceC20638115ia
    public final void LJFF() {
        int iLJIILLIIL;
        if (LJIIIIZZ()) {
            InterfaceC2348861GqH interfaceC2348861GqH = this.d;
            if (interfaceC2348861GqH != null) {
                interfaceC2348861GqH.LJIIJJI();
            }
            InterfaceC2348861GqH interfaceC2348861GqH2 = this.d;
            if (interfaceC2348861GqH2 != null) {
                iLJIILLIIL = interfaceC2348861GqH2.LJIILLIIL();
            } else {
                iLJIILLIIL = 0;
            }
            LJIIJJI(this, -iLJIILLIIL, 300L, false, new ALambdaS882S0100000_51(this, 346), 4);
        }
    }

    @Override // X.InterfaceC20638115ia
    public final void LJI() {
        if (LJIIIIZZ() && getScrollYValue() != 0) {
            InterfaceC2348861GqH interfaceC2348861GqH = this.d;
            if (interfaceC2348861GqH != null) {
                interfaceC2348861GqH.LJIIIIZZ();
            }
            LJIIJJI(this, 0, getSmoothScrollDuration(), false, new ALambdaS882S0100000_51(this, 340), 4);
        }
    }

    public final void LJIIIZ() {
        Float fValueOf;
        int iAbs = Math.abs(getScrollYValue());
        InterfaceC2348861GqH interfaceC2348861GqH = this.d;
        if (interfaceC2348861GqH != null && !interfaceC2348861GqH.LIZLLL(iAbs)) {
            ((Boolean) PullDrawerOptimize.LIZ.getValue()).booleanValue();
            LJIIJJI(this, 0, getSmoothScrollDuration(), false, null, 12);
            return;
        }
        VelocityTracker velocityTracker = this.g;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(CameraPositionSearchWaitTime.DEFAULT);
        }
        VelocityTracker velocityTracker2 = this.g;
        if (velocityTracker2 != null && (fValueOf = Float.valueOf(velocityTracker2.getYVelocity())) != null && fValueOf.floatValue() < -500.0f) {
            LJIIJJI(this, 0, getSmoothScrollDuration(), false, null, 12);
            return;
        }
        InterfaceC2348861GqH interfaceC2348861GqH2 = this.d;
        if (interfaceC2348861GqH2 != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            interfaceC2348861GqH2.LJIIL(context);
        }
        LJIIJJI(this, -getMaxHeaderScrollValue(), getSmoothScrollDuration(), false, new ALambdaS882S0100000_51(this, 344), 4);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int childCount = getChildCount();
        if (childCount != 1) {
            if (childCount != 2) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type android.view.ViewGroup");
                this.c = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 1);
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, "null cannot be cast to non-null type android.view.ViewGroup");
                this.c = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
                this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 1);
            }
        } else {
            this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        }
        if (this.b != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            LJII(context);
            return;
        }
        "布局异常，一定要有内容布局".toString();
        throw new IllegalStateException("布局异常，一定要有内容布局");
    }

    private final void setOffsetRadio(float f) {
        this.p = f;
    }

    @Override // X.InterfaceC20638115ia
    public void setEnableIntercept(boolean z) {
        this.h = z;
    }

    public final void setHideGuideBubbleView(Function0<Unit> function0) {
        this.i = function0;
    }

    public final void setHideGuidePopWindow(Function0<Unit> function0) {
        this.i = function0;
    }

    public final void setInMessage(boolean z) {
        this.k = z;
    }

    @Override // X.InterfaceC20638115ia
    public void setIsFamiliar(boolean z) {
        this.j = z;
    }

    @Override // X.InterfaceC20638115ia
    public void setPullExtendEnabled(boolean z) {
        this.e = z;
    }

    @Override // X.InterfaceC20638115ia
    public void setContent(InterfaceC2348901GqL content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.a = content;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return super.dispatchTouchEvent(ev);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        if (this.h) {
            super.requestDisallowInterceptTouchEvent(z);
        } else {
            super.requestDisallowInterceptTouchEvent(false);
        }
    }

    public final void LJII(Context context) {
        ViewGroup.LayoutParams layoutParams;
        InterfaceC2348861GqH interfaceC2348861GqH = this.d;
        Integer numValueOf = null;
        if (interfaceC2348861GqH != null) {
            numValueOf = Integer.valueOf(interfaceC2348861GqH.LJIIZILJ());
        }
        this.f = ViewConfiguration.get(context).getScaledTouchSlop();
        if (numValueOf != null) {
            ViewGroup viewGroup = this.c;
            if (viewGroup != null && (layoutParams = viewGroup.getLayoutParams()) != null) {
                layoutParams.height = numValueOf.intValue();
                layoutParams.width = -1;
                ViewGroup viewGroup2 = this.c;
                if (viewGroup2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams);
                }
            }
            setPadding(getPaddingLeft(), -numValueOf.intValue(), getPaddingRight(), getPaddingBottom());
        }
    }

    @Override // X.InterfaceC20638115ia
    public void setHeaderController(InterfaceC2348861GqH controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        if (this.d == null) {
            this.d = controller;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            View viewLJIILIIL = controller.LJIILIIL(context);
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
            if (viewLJIILIIL.getParent() != null) {
                ViewParent parent = viewLJIILIIL.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, viewLJIILIIL);
            }
            ViewGroup viewGroup = this.c;
            if (viewGroup != null) {
                viewGroup.addView(viewLJIILIIL, layoutParams);
            }
            controller.LJIILL(this);
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            LJII(context2);
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            controller.LJIIJ(context3);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z = false;
        if (LJIIIIZZ()) {
            int action = event.getAction();
            if (action != 0) {
                if (action == 2) {
                    float y = event.getY() - this.f12744m;
                    float x = event.getX() - this.o;
                    InterfaceC2348901GqL interfaceC2348901GqL = this.a;
                    if (interfaceC2348901GqL != null && interfaceC2348901GqL.shouldPullExtendLayoutIntercept() && Math.abs(y) > this.f && ((!this.j && !this.k) || Math.abs(y) > Math.abs(x))) {
                        z = true;
                    }
                }
            } else {
                this.n = event.getY();
                this.f12744m = event.getY();
                event.getX();
                this.o = event.getX();
                this.q = true;
                Animator animator = this.s;
                if (animator != null && animator.isRunning()) {
                    Animator animator2 = this.s;
                    if (animator2 != null) {
                        animator2.cancel();
                    }
                    LJIIJJI(this, 0, 300L, false, null, 12);
                }
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.mes4.PullExtendRelativeLayout", "com_ss_android_ugc_aweme_specact_mesentra_PullExtendRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        float fLJFF;
        Animator animator;
        float fDip2Px;
        Intrinsics.checkNotNullParameter(ev, "ev");
        VelocityTracker velocityTracker = this.g;
        if (velocityTracker != null) {
            velocityTracker.addMovement(ev);
        }
        int action = ev.getAction();
        boolean z = false;
        if (action != 0) {
            float f = 0.0f;
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        if (this.r) {
                            InterfaceC2348861GqH interfaceC2348861GqH = this.d;
                            if (interfaceC2348861GqH != null) {
                                interfaceC2348861GqH.LJII();
                            }
                            this.r = false;
                        }
                    } else {
                        if (getScrollYValue() < 0) {
                            LJIIIZ();
                        }
                        if (this.r) {
                            InterfaceC2348861GqH interfaceC2348861GqH2 = this.d;
                            if (interfaceC2348861GqH2 != null) {
                                interfaceC2348861GqH2.LJII();
                            }
                            this.r = false;
                        }
                    }
                } else {
                    float y = ev.getY() - this.f12744m;
                    ev.getX();
                    this.f12744m = ev.getY();
                    this.o = ev.getX();
                    if (LJIIIIZZ()) {
                        if (LJIIJ(y, ev.getY())) {
                            if (getScrollYValue() != 0) {
                                float f2 = -getScrollYValue();
                                InterfaceC2348861GqH interfaceC2348861GqH3 = this.d;
                                if (interfaceC2348861GqH3 != null) {
                                    fDip2Px = interfaceC2348861GqH3.LIZIZ();
                                } else {
                                    fDip2Px = UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 300.0f);
                                }
                                f = f2 / fDip2Px;
                            }
                            InterfaceC2348861GqH interfaceC2348861GqH4 = this.d;
                            if (interfaceC2348861GqH4 != null) {
                                fLJFF = interfaceC2348861GqH4.LJFF();
                            } else {
                                fLJFF = 1.3f;
                            }
                            setOffsetRadio(f + fLJFF);
                            InterfaceC2348861GqH interfaceC2348861GqH5 = this.d;
                            if (interfaceC2348861GqH5 != null && interfaceC2348861GqH5.LJ(y, getScrollYValue())) {
                                this.r = true;
                                float f3 = y / this.p;
                                int i = (int) (-f3);
                                if (getScrollYValue() + i > 0) {
                                    i = -getScrollYValue();
                                }
                                scrollBy(0, i);
                                int iAbs = Math.abs(getScrollYValue());
                                InterfaceC2348861GqH interfaceC2348861GqH6 = this.d;
                                if (interfaceC2348861GqH6 != null) {
                                    int scrollYValue = getScrollYValue();
                                    float f4 = f3 / this.p;
                                    InterfaceC2348861GqH interfaceC2348861GqH7 = this.d;
                                    if (interfaceC2348861GqH7 != null) {
                                        interfaceC2348861GqH7.LIZLLL(iAbs);
                                    }
                                    interfaceC2348861GqH6.LJIILJJIL(f4, scrollYValue);
                                    if ((MessageEntranceAbManager.LIZ() == 1 || MessageEntranceAbManager.LIZ() == 4 || MessageEntranceAbManager.LIZ() == 5) && (animator = this.s) != null) {
                                        animator.cancel();
                                    }
                                }
                                Function0<Unit> function0 = this.i;
                                if (function0 != null) {
                                    function0.invoke();
                                }
                            }
                            z = true;
                        } else if (this.q) {
                            ev.setAction(0);
                            View view = this.b;
                            if ((view instanceof ViewGroup) && (viewGroup3 = (ViewGroup) view) != null) {
                                viewGroup3.dispatchTouchEvent(ev);
                            }
                            this.q = false;
                        } else {
                            View view2 = this.b;
                            if ((view2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view2) != null) {
                                viewGroup2.dispatchTouchEvent(ev);
                            }
                        }
                    }
                }
            } else {
                if (!LJIIJ(0.0f, ev.getY())) {
                    View view3 = this.b;
                    if ((view3 instanceof ViewGroup) && (viewGroup = (ViewGroup) view3) != null) {
                        viewGroup.dispatchTouchEvent(ev);
                    }
                }
                if (getScrollYValue() < 0) {
                    LJIIIZ();
                    if (this.r) {
                        InterfaceC2348861GqH interfaceC2348861GqH8 = this.d;
                        if (interfaceC2348861GqH8 != null) {
                            interfaceC2348861GqH8.LJII();
                        }
                        this.r = false;
                    }
                }
            }
        } else {
            this.f12744m = ev.getY();
            this.o = ev.getX();
            this.q = true;
            this.r = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.mes4.PullExtendRelativeLayout", "com_ss_android_ugc_aweme_specact_mesentra_PullExtendRelativeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final boolean LJIIJ(float f, float f2) {
        InterfaceC2348901GqL interfaceC2348901GqL;
        if (getScrollYValue() < 0 || (getScrollYValue() == 0 && f2 - this.n > 0.0f && f > 0.0f && (interfaceC2348901GqL = this.a) != null && interfaceC2348901GqL.shouldPullExtendLayoutIntercept())) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PullExtendRelativeLayout(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.f = 8;
        this.g = VelocityTracker.obtain();
        this.f12744m = -1.0f;
        this.n = -1.0f;
        this.o = -1.0f;
        this.p = 1.0f;
    }

    public static void LJIIJJI(final PullExtendRelativeLayout pullExtendRelativeLayout, int i, long j, final boolean z, final Function0 function0, int i2) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        if ((i2 & 8) != 0) {
            function0 = null;
        }
        Animator animator = pullExtendRelativeLayout.s;
        if (animator != null) {
            animator.cancel();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(pullExtendRelativeLayout.getScrollYValue(), i);
        valueAnimatorOfInt.setDuration(j);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS233S0100000_51(pullExtendRelativeLayout, 6));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.1GqI
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                InterfaceC2348861GqH interfaceC2348861GqH;
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                if (z && (interfaceC2348861GqH = pullExtendRelativeLayout.d) != null) {
                    interfaceC2348861GqH.LJI();
                }
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        valueAnimatorOfInt.start();
        pullExtendRelativeLayout.s = valueAnimatorOfInt;
    }
}
