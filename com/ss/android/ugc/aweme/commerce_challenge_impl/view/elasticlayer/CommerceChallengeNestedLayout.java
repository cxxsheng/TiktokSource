package com.ss.android.ugc.aweme.commerce_challenge_impl.view.elasticlayer;

import X.C0XNL;
import X.C2348331GpQ;
import X.C2348341GpR;
import X.C2348351GpS;
import X.C847350X5u;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.LinearLayout;
import androidx.core.util.Pools;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.ScrollingView;
import androidx.core.widget.NestedScrollView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce_challenge_impl.view.elasticlayer.CommerceChallengeNestedLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes48.dex */
public final class CommerceChallengeNestedLayout extends LinearLayout implements NestedScrollingParent {
    public static final Pools.SynchronizedPool<Rect> A;
    public static final /* synthetic */ KProperty<Object>[] z;
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public boolean f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9125m;
    public ObjectAnimator n;
    public final C2348331GpQ o;
    public final Lazy p;
    public boolean q;
    public final Lazy r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9126t;
    public boolean u;
    public final C2348351GpS v;
    public final C2348341GpR w;
    public Function1<? super Boolean, Unit> x;
    public Function2<? super Float, ? super Float, Unit> y;

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedFling(View target, float f, float f2, boolean z2) {
        Intrinsics.checkNotNullParameter(target, "target");
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(target, "target");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScrollAccepted(View child, View target, int i) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
    }

    public final Function2<Float, Float, Unit> getOnShowHeightChangeListener() {
        return this.y;
    }

    public final Function1<Boolean, Unit> getOnVisibleChangeListener() {
        return this.x;
    }

    private final boolean getMAnimating() {
        if (!this.s && !this.f9126t) {
            return false;
        }
        return true;
    }

    private final float getMMaximumVelocity() {
        return ((Number) this.d.getValue()).floatValue();
    }

    private final float getMMinimumVelocity() {
        return ((Number) this.c.getValue()).floatValue();
    }

    private final View getMPlaceholder() {
        return (View) this.p.getValue();
    }

    private final int getMTouchSlop() {
        return ((Number) this.b.getValue()).intValue();
    }

    private final VelocityTracker getMVelocityTracker() {
        return (VelocityTracker) this.e.getValue();
    }

    public final void LIZJ() {
        this.f9125m = false;
        setMTouchScrollingChild(false);
        this.q = false;
        this.k = 0.0f;
    }

    public final NestedScrollView getMScrollingChild() {
        return (NestedScrollView) this.r.getValue();
    }

    public final ViewConfiguration getMViewConfiguration() {
        return (ViewConfiguration) this.a.getValue();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(CommerceChallengeNestedLayout.class, "mTouchScrollingChild", "getMTouchScrollingChild()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        z = new KProperty[]{mutablePropertyReference1Impl};
        A = new Pools.SynchronizedPool<>(12);
    }

    private final boolean getMTouchScrollingChild() {
        return getValue(this, z[0]).booleanValue();
    }

    public final void setOnShowHeightChangeListener(Function2<? super Float, ? super Float, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.y = function2;
    }

    public final void setOnVisibleChangeListener(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.x = function1;
    }

    private final void setMTouchScrollingChild(boolean z2) {
        setValue(this, z[0], Boolean.valueOf(z2));
    }

    public final void setMIsFocus(boolean z2) {
        if (this.u ^ z2) {
            setFocusable(z2);
            setFocusableInTouchMode(z2);
            if (z2) {
                this.u = requestFocus();
            } else {
                clearFocus();
                this.u = false;
            }
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.y.invoke(Float.valueOf(this.l - f), Float.valueOf(this.l));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getActionMasked() == 0) {
            this.f = getMAnimating();
        }
        if (this.f && !getMAnimating() && ev.getActionMasked() == 2) {
            ev.setAction(0);
            this.f = false;
        }
        if (getVisibility() == 8) {
            return false;
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onStopNestedScroll(View child) {
        boolean z2;
        Intrinsics.checkNotNullParameter(child, "child");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStopNestedScroll: ");
        sb.append(getTranslationY());
        sb.append("  ");
        float f = 2;
        boolean z3 = true;
        if (getTranslationY() * f < this.l) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        StringBuilderCache.release(sb);
        if (getTranslationY() * f >= this.l) {
            z3 = false;
        }
        LIZ(z3, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b2  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r0 = r7.getActionMasked()
            if (r0 != 0) goto L4f
            r6.LIZJ()
            float r0 = r7.getX()
            r6.g = r0
            float r0 = r7.getY()
            r6.h = r0
            r6.i = r0
            float r0 = r7.getRawY()
            r6.j = r0
            android.view.VelocityTracker r0 = r6.getMVelocityTracker()
            r0.clear()
            android.view.VelocityTracker r0 = r6.getMVelocityTracker()
            r0.addMovement(r7)
            android.view.View r1 = r6.getMPlaceholder()
            java.lang.String r0 = "<get-mPlaceholder>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r6.LIZIZ(r7, r1)
            r6.q = r0
            androidx.core.widget.NestedScrollView r1 = r6.getMScrollingChild()
            java.lang.String r0 = "<get-mScrollingChild>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r6.LIZIZ(r7, r1)
            r6.setMTouchScrollingChild(r0)
        L4f:
            boolean r0 = r6.getMAnimating()
            r2 = 1
            if (r0 != 0) goto L60
            int r0 = r6.getVisibility()
            if (r0 == 0) goto L6b
            boolean r2 = super.onInterceptTouchEvent(r7)
        L60:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto Ld6
            boolean r5 = r0.booleanValue()
            goto Lb7
        L6b:
            int r1 = r7.getActionMasked()
            r0 = 3
            if (r1 != r0) goto L75
            r6.LIZJ()
        L75:
            int r0 = r7.getActionMasked()
            if (r0 != r2) goto L7e
            r6.LIZJ()
        L7e:
            int r1 = r7.getActionMasked()
            if (r1 == 0) goto Lac
            r0 = 2
            if (r1 != r0) goto Lb2
            boolean r0 = r6.q
            if (r0 != 0) goto Lb0
            float r1 = r6.i
            float r0 = r7.getY()
            float r1 = r1 - r0
            boolean r0 = r6.getMTouchScrollingChild()
            if (r0 != 0) goto Lb2
            boolean r0 = r6.f9125m
            if (r0 != 0) goto La9
            float r1 = java.lang.Math.abs(r1)
            int r0 = r6.getMTouchSlop()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lb2
        La9:
            r6.f9125m = r2
            goto L60
        Lac:
            boolean r0 = r6.q
            if (r0 == 0) goto Lb2
        Lb0:
            r2 = 0
            goto L60
        Lb2:
            boolean r2 = super.onInterceptTouchEvent(r7)
            goto L60
        Lb7:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lc9
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lc9
            if (r0 == 0) goto Ld5
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lc9
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lc9
            if (r0 == 0) goto Ld5
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> Lc9
            return r5
        Lc9:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.com15.v.ela.CommerceChallengeNestedLayout"
            java.lang.String r0 = "com_ss_android_ugc_aweme_commerce_challenge_impl_view_elasticlayer_CommerceChallengeNestedLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Ld5:
            return r5
        Ld6:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce_challenge_impl.view.elasticlayer.CommerceChallengeNestedLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        boolean z2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!getMAnimating()) {
            int actionMasked = event.getActionMasked();
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked == 3) {
                        onStopNestedScroll(this);
                        LIZJ();
                    }
                } else if (!getMTouchScrollingChild()) {
                    getMVelocityTracker().addMovement(event);
                    float x = this.g - event.getX();
                    float y = this.h - event.getY();
                    if (this.f9125m || Math.abs(y) > getMTouchSlop()) {
                        this.f9125m = true;
                        NestedScrollView mScrollingChild = getMScrollingChild();
                        Intrinsics.checkNotNullExpressionValue(mScrollingChild, "<get-mScrollingChild>(...)");
                        onNestedPreScroll(mScrollingChild, (int) x, (int) y, new int[]{0, 0});
                    }
                    this.k = event.getRawY() - this.j;
                    this.j = event.getRawY();
                }
            } else {
                VelocityTracker mVelocityTracker = getMVelocityTracker();
                mVelocityTracker.computeCurrentVelocity(1000, getMMaximumVelocity());
                if (Math.abs(mVelocityTracker.getYVelocity()) > getMMinimumVelocity() && !getMAnimating()) {
                    if (this.k < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    LIZ(z2, false);
                } else {
                    onStopNestedScroll(this);
                }
                LIZJ();
            }
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, event, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.v.ela.CommerceChallengeNestedLayout", "com_ss_android_ugc_aweme_commerce_challenge_impl_view_elasticlayer_CommerceChallengeNestedLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.l = getMeasuredHeight() - getMPlaceholder().getMeasuredHeight();
    }

    public final boolean LIZIZ(MotionEvent motionEvent, View view) {
        if (view.getVisibility() != 0) {
            return false;
        }
        Pools.SynchronizedPool<Rect> synchronizedPool = A;
        Rect rectAcquire = synchronizedPool.acquire();
        if (rectAcquire == null) {
            rectAcquire = new Rect();
        }
        C847350X5u.LIZIZ(this, view, rectAcquire);
        try {
            boolean zContains = rectAcquire.contains((int) motionEvent.getX(), (int) motionEvent.getY());
            rectAcquire.setEmpty();
            synchronizedPool.release(rectAcquire);
            return zContains;
        } catch (Throwable th) {
            rectAcquire.setEmpty();
            A.release(rectAcquire);
            throw th;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.1GpQ] */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.1GpS] */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.1GpR] */
    public CommerceChallengeNestedLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(context, 221));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 220));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 218));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 217));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(168));
        final Boolean bool = Boolean.FALSE;
        this.o = new ObservableProperty<Boolean>(bool) { // from class: X.1GpQ
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool2, Boolean bool3) {
                Intrinsics.checkNotNullParameter(property, "property");
                if (bool3.booleanValue() ^ bool2.booleanValue()) {
                    CommerceChallengeNestedLayout commerceChallengeNestedLayout = this;
                    commerceChallengeNestedLayout.getMScrollingChild().computeVerticalScrollExtent();
                    this.getMScrollingChild().computeVerticalScrollRange();
                    commerceChallengeNestedLayout.getClass();
                }
            }
        };
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 199));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 219));
        this.v = new Animator.AnimatorListener() { // from class: X.1GpS
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                CommerceChallengeNestedLayout commerceChallengeNestedLayout = this.a;
                commerceChallengeNestedLayout.f9126t = false;
                commerceChallengeNestedLayout.LIZJ();
                this.a.setMIsFocus(true);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                CommerceChallengeNestedLayout commerceChallengeNestedLayout = this.a;
                commerceChallengeNestedLayout.f9126t = false;
                commerceChallengeNestedLayout.LIZJ();
                this.a.setMIsFocus(true);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.setVisibility(0);
                CommerceChallengeNestedLayout commerceChallengeNestedLayout = this.a;
                commerceChallengeNestedLayout.f9126t = true;
                commerceChallengeNestedLayout.getOnVisibleChangeListener().invoke(Boolean.TRUE);
            }
        };
        this.w = new Animator.AnimatorListener() { // from class: X.1GpR
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.s = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                CommerceChallengeNestedLayout commerceChallengeNestedLayout = this.a;
                commerceChallengeNestedLayout.s = false;
                commerceChallengeNestedLayout.LIZJ();
                this.a.setMIsFocus(false);
                this.a.getOnVisibleChangeListener().invoke(Boolean.FALSE);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                CommerceChallengeNestedLayout commerceChallengeNestedLayout = this.a;
                commerceChallengeNestedLayout.s = false;
                commerceChallengeNestedLayout.setVisibility(8);
                this.a.LIZJ();
                this.a.setMIsFocus(false);
                this.a.getOnVisibleChangeListener().invoke(Boolean.FALSE);
            }
        };
        this.x = AFLambdaS397S0000000_39.get$arr$(199);
        this.y = AFLambdaS417S0000000_4.get$arr$(49);
        setOnKeyListener(new View.OnKeyListener() { // from class: X.0kZv
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                CommerceChallengeNestedLayout commerceChallengeNestedLayout = this.a;
                if ((!commerceChallengeNestedLayout.f9126t && (commerceChallengeNestedLayout.s || commerceChallengeNestedLayout.getTranslationY() >= commerceChallengeNestedLayout.l)) || i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    this.a.LIZ(false, true);
                }
                return true;
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0090, code lost:
    
        if (getVisibility() == 8) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(boolean r8, boolean r9) {
        /*
            r7 = this;
            android.animation.ObjectAnimator r0 = r7.n
            r3 = 1
            r6 = 0
            if (r0 == 0) goto L28
            boolean r0 = r0.isRunning()
            if (r0 != r3) goto L28
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "tranAnimator?.isRunning == true: "
            r1.append(r0)
            android.animation.ObjectAnimator r0 = r7.n
            if (r0 == 0) goto L26
            boolean r0 = r0.isRunning()
            if (r0 != r3) goto L26
        L1f:
            r1.append(r3)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            return
        L26:
            r3 = 0
            goto L1f
        L28:
            r5 = 0
            if (r8 == 0) goto Lbf
            r4 = 0
        L2c:
            float r0 = r7.getTranslationY()
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L5c
            r2 = 8
            if (r8 == 0) goto L8c
            int r0 = r7.getVisibility()
            if (r0 == 0) goto L92
            r2 = 0
        L3f:
            r7.setVisibility(r2)
            r7.LIZJ()
            if (r9 == 0) goto L5c
            if (r8 == 0) goto L59
            float r1 = r7.l
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 > 0) goto L8a
            r0 = 4647503709213818880(0x407f400000000000, double:500.0)
            int r0 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r0)
            float r5 = (float) r0
        L59:
            r7.setTranslationY(r5)
        L5c:
            android.util.Property r2 = android.view.View.TRANSLATION_Y
            r0 = 2
            float[] r1 = new float[r0]
            float r0 = r7.getTranslationY()
            r1[r6] = r0
            r1[r3] = r4
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofFloat(r7, r2, r1)
            r0 = 500(0x1f4, double:2.47E-321)
            r2.setDuration(r0)
            X.0BPb r0 = new X.0BPb
            r0.<init>()
            r2.setInterpolator(r0)
            if (r8 == 0) goto L87
            X.1GpS r0 = r7.v
        L7e:
            t.TimonTransmit.android_animation_Animator_addListener(r2, r0)
            r2.start()
            r7.n = r2
            return
        L87:
            X.1GpR r0 = r7.w
            goto L7e
        L8a:
            r5 = r1
            goto L59
        L8c:
            int r0 = r7.getVisibility()
            if (r0 != r2) goto L3f
        L92:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "(visible && visibility == View.VISIBLE): "
            r1.append(r0)
            if (r8 == 0) goto Lbd
            int r0 = r7.getVisibility()
            if (r0 != 0) goto Lbd
            r0 = 1
        La4:
            r1.append(r0)
            java.lang.String r0 = ",  (!visible && visibility == View.GONE): "
            r1.append(r0)
            if (r8 != 0) goto Lbb
            int r0 = r7.getVisibility()
            if (r0 != r2) goto Lbb
        Lb4:
            r1.append(r3)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            return
        Lbb:
            r3 = 0
            goto Lb4
        Lbd:
            r0 = 0
            goto La4
        Lbf:
            float r4 = r7.l
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce_challenge_impl.view.elasticlayer.CommerceChallengeNestedLayout.LIZ(boolean, boolean):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onStartNestedScroll(View child, View target, int i) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if ((target instanceof NestedScrollingChild) && (i & 2) != 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedPreFling(View target, float f, float f2) {
        boolean z2;
        Intrinsics.checkNotNullParameter(target, "target");
        if ((target instanceof ScrollingView) && ((ScrollingView) target).computeVerticalScrollOffset() != 0) {
            return false;
        }
        if (getTranslationY() * 2 < this.l) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZ(z2, false);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        float translationY = getTranslationY();
        float f = 0.0f;
        if (translationY > 0.0f) {
            float f2 = translationY - i2;
            if (f2 >= 0.0f) {
                f = f2;
            }
            float f3 = this.l;
            if (f > f3) {
                f = f3;
            }
            setTranslationY(f);
            if (getMTouchScrollingChild()) {
                consumed[1] = consumed[1] + i2;
                return;
            }
            return;
        }
        int iComputeVerticalScrollOffset = 0;
        if (translationY != 0.0f) {
            return;
        }
        if (target instanceof ScrollingView) {
            iComputeVerticalScrollOffset = ((ScrollingView) target).computeVerticalScrollOffset();
        }
        if (i2 >= 0) {
            return;
        }
        if (iComputeVerticalScrollOffset != 0 && getMTouchScrollingChild()) {
            return;
        }
        float f4 = translationY - i2;
        float f5 = this.l;
        if (f4 > f5) {
            f4 = f5;
        }
        setTranslationY(f4);
    }
}
