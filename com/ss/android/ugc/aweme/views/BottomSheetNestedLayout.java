package com.ss.android.ugc.aweme.views;

import X.C0XNL;
import X.C2348281GpL;
import X.C2348291GpM;
import X.C2348301GpN;
import X.C847350X5u;
import Y.AUListenerS233S0100000_51;
import android.animation.Animator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import androidx.core.util.Pools;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.ScrollingView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.views.BottomSheetNestedLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes48.dex */
public final class BottomSheetNestedLayout extends LinearLayout implements NestedScrollingParent {
    public static final /* synthetic */ KProperty<Object>[] B;
    public static final Pools.SynchronizedPool<Rect> C;
    public Function1<? super Float, Unit> A;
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
    public boolean f13677m;
    public final C2348301GpN n;
    public final Lazy o;
    public boolean p;
    public final Lazy q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13678t;
    public boolean u;
    public Function1<? super Boolean, Unit> v;
    public Function1<? super Boolean, Unit> w;
    public final C2348291GpM x;
    public final C2348281GpL y;
    public Function1<? super String, Unit> z;

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedFling(View target, float f, float f2, boolean z) {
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

    public final Function1<Float, Unit> getTranslationYUpdateListener() {
        return this.A;
    }

    private final boolean getMAnimating() {
        if (!this.s && !this.f13678t) {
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
        return (View) this.o.getValue();
    }

    private final int getMTouchSlop() {
        return ((Number) this.b.getValue()).intValue();
    }

    private final VelocityTracker getMVelocityTracker() {
        return (VelocityTracker) this.e.getValue();
    }

    public final void LIZJ() {
        this.f13677m = false;
        setMTouchScrollingChild(false);
        this.p = false;
        this.k = 0.0f;
    }

    public final RecyclerView getMScrollingChild() {
        return (RecyclerView) this.q.getValue();
    }

    public final ViewConfiguration getMViewConfiguration() {
        return (ViewConfiguration) this.a.getValue();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(BottomSheetNestedLayout.class, "mTouchScrollingChild", "getMTouchScrollingChild()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        B = new KProperty[]{mutablePropertyReference1Impl};
        C = new Pools.SynchronizedPool<>(12);
    }

    private final boolean getMTouchScrollingChild() {
        return getValue(this, B[0]).booleanValue();
    }

    public final void setOnCloseMetherListener(Function1<? super String, Unit> function1) {
        this.z = function1;
    }

    public final void setShowStateChangedListener(Function1<? super Boolean, Unit> function1) {
        this.w = function1;
    }

    public final void setTranslationYUpdateListener(Function1<? super Float, Unit> function1) {
        this.A = function1;
    }

    public final void setVisibleChangedListener(Function1<? super Boolean, Unit> function1) {
        this.v = function1;
    }

    private final void setMTouchScrollingChild(boolean z) {
        setValue(this, B[0], Boolean.valueOf(z));
    }

    public final void setMIsFocus(boolean z) {
        if (this.u ^ z) {
            setFocusable(z);
            setFocusableInTouchMode(z);
            if (z) {
                requestFocus();
            } else {
                clearFocus();
            }
            this.u = z;
        }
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
        return super.dispatchTouchEvent(ev);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onStopNestedScroll(View child) {
        boolean z;
        Function1<? super String, Unit> function1;
        Intrinsics.checkNotNullParameter(child, "child");
        float f = 2;
        if (getTranslationY() * f >= this.l && (function1 = this.z) != null) {
            function1.invoke("slide_down");
        }
        if (getTranslationY() * f < this.l) {
            z = true;
        } else {
            z = false;
        }
        LIZ(z, false);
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
            r6.p = r0
            androidx.recyclerview.widget.RecyclerView r1 = r6.getMScrollingChild()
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
            boolean r0 = r6.p
            if (r0 != 0) goto Lb0
            float r1 = r6.i
            float r0 = r7.getY()
            float r1 = r1 - r0
            boolean r0 = r6.getMTouchScrollingChild()
            if (r0 != 0) goto Lb2
            boolean r0 = r6.f13677m
            if (r0 != 0) goto La9
            float r1 = java.lang.Math.abs(r1)
            int r0 = r6.getMTouchSlop()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lb2
        La9:
            r6.f13677m = r2
            goto L60
        Lac:
            boolean r0 = r6.p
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
            java.lang.String r1 = "c.s.a.u.aw.vie3.BottomSheetNestedLayout"
            java.lang.String r0 = "com_ss_android_ugc_aweme_views_BottomSheetNestedLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Ld5:
            return r5
        Ld6:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.views.BottomSheetNestedLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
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
                if (this.f13677m || Math.abs(y) > getMTouchSlop()) {
                    this.f13677m = true;
                    RecyclerView mScrollingChild = getMScrollingChild();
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
                    z = true;
                } else {
                    z = false;
                }
                Function1<? super String, Unit> function1 = this.z;
                if (function1 != null) {
                    function1.invoke("slide_down");
                }
                LIZ(z, false);
            } else {
                onStopNestedScroll(this);
            }
            LIZJ();
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(true, event, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.BottomSheetNestedLayout", "com_ss_android_ugc_aweme_views_BottomSheetNestedLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        Pools.SynchronizedPool<Rect> synchronizedPool = C;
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
            C.release(rectAcquire);
            throw th;
        }
    }

    public final void LIZ(boolean z, boolean z2) {
        float f;
        Animator.AnimatorListener animatorListener;
        if (getMAnimating()) {
            return;
        }
        float fDip2Px = 0.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = this.l;
        }
        int i = 0;
        if (getTranslationY() == f) {
            if (z) {
                if (getVisibility() == 0) {
                    return;
                }
            } else if (!z) {
                if (getVisibility() != 8) {
                    i = 8;
                } else {
                    return;
                }
            }
            setVisibility(i);
            LIZJ();
            if (z2) {
                if (z) {
                    float f2 = this.l;
                    if (f2 <= 0.0f) {
                        fDip2Px = UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 500.0f);
                    } else {
                        fDip2Px = f2;
                    }
                }
                setTranslationY(fDip2Px);
            }
        }
        ViewPropertyAnimator updateListener = animate().translationY(f).setDuration(150L).setInterpolator(new AccelerateDecelerateInterpolator()).setUpdateListener(new AUListenerS233S0100000_51(this, 10));
        if (z) {
            animatorListener = this.x;
        } else {
            animatorListener = this.y;
        }
        updateListener.setListener(animatorListener).start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.1GpN] */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.1GpM] */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.1GpL] */
    public BottomSheetNestedLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(context, 363));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 362));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 360));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 359));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(229));
        final Boolean bool = Boolean.FALSE;
        this.n = new ObservableProperty<Boolean>(bool) { // from class: X.1GpN
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool2, Boolean bool3) {
                boolean z;
                Intrinsics.checkNotNullParameter(property, "property");
                if (bool3.booleanValue() ^ bool2.booleanValue()) {
                    BottomSheetNestedLayout bottomSheetNestedLayout = this;
                    if (bottomSheetNestedLayout.getMScrollingChild().computeVerticalScrollExtent() >= this.getMScrollingChild().computeVerticalScrollRange()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bottomSheetNestedLayout.r = z;
                }
            }
        };
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 453));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 361));
        this.x = new Animator.AnimatorListener() { // from class: X.1GpM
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
                Function1<? super Boolean, Unit> function1 = this.a.w;
                if (function1 != null) {
                    function1.invoke(Boolean.TRUE);
                }
                BottomSheetNestedLayout bottomSheetNestedLayout = this.a;
                bottomSheetNestedLayout.f13678t = false;
                bottomSheetNestedLayout.setMIsFocus(true);
                this.a.LIZJ();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Function1<? super Boolean, Unit> function1;
                Intrinsics.checkNotNullParameter(animation, "animation");
                BottomSheetNestedLayout bottomSheetNestedLayout = this.a;
                if (!bottomSheetNestedLayout.f13678t && ((bottomSheetNestedLayout.s || bottomSheetNestedLayout.getTranslationY() >= bottomSheetNestedLayout.l) && (function1 = this.a.v) != null)) {
                    function1.invoke(Boolean.TRUE);
                }
                this.a.setVisibility(0);
                this.a.f13678t = true;
            }
        };
        this.y = new Animator.AnimatorListener() { // from class: X.1GpL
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
                Function1<? super Boolean, Unit> function1 = this.a.w;
                if (function1 != null) {
                    function1.invoke(Boolean.FALSE);
                }
                BottomSheetNestedLayout bottomSheetNestedLayout = this.a;
                bottomSheetNestedLayout.s = false;
                bottomSheetNestedLayout.setVisibility(8);
                this.a.setMIsFocus(false);
                this.a.LIZJ();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Function1<? super Boolean, Unit> function1;
                Intrinsics.checkNotNullParameter(animation, "animation");
                BottomSheetNestedLayout bottomSheetNestedLayout = this.a;
                if ((bottomSheetNestedLayout.f13678t || (!bottomSheetNestedLayout.s && bottomSheetNestedLayout.getTranslationY() <= this.a.l)) && (function1 = this.a.v) != null) {
                    function1.invoke(Boolean.FALSE);
                }
                this.a.s = true;
            }
        };
        setMIsFocus(true);
        setOnKeyListener(new View.OnKeyListener() { // from class: X.1GpO
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                BottomSheetNestedLayout bottomSheetNestedLayout = this.a;
                if ((!bottomSheetNestedLayout.f13678t && (bottomSheetNestedLayout.s || bottomSheetNestedLayout.getTranslationY() >= bottomSheetNestedLayout.l)) || i != 4) {
                    return false;
                }
                Function1<? super String, Unit> function1 = this.a.z;
                if (function1 != null) {
                    function1.invoke("press_back");
                }
                if (keyEvent.getAction() == 1) {
                    this.a.LIZ(false, true);
                }
                return true;
            }
        });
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
        boolean z;
        Function1<? super String, Unit> function1;
        Intrinsics.checkNotNullParameter(target, "target");
        if ((target instanceof ScrollingView) && ((ScrollingView) target).computeVerticalScrollOffset() != 0) {
            return false;
        }
        if (f2 <= 0.0f && (function1 = this.z) != null) {
            function1.invoke("slide_down");
        }
        if (f2 > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        LIZ(z, false);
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
            Function1<? super Float, Unit> function1 = this.A;
            if (function1 != null) {
                function1.invoke(Float.valueOf(getTranslationY()));
            }
            if (getMTouchScrollingChild() && !this.r) {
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
