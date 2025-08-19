package com.ss.android.ugc.aweme.discover.ui;

import X.C0XNL;
import X.C14HE;
import X.C1546660qF3;
import X.C2348371GpU;
import X.C2348381GpV;
import X.C2348391GpW;
import X.C847350X5u;
import X.InterfaceC2348421GpZ;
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
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.ui.SearchNestedLayout;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes48.dex */
public final class SearchNestedLayout extends LinearLayout implements NestedScrollingParent {
    public static final /* synthetic */ KProperty<Object>[] F;
    public static final Pools.SynchronizedPool<Rect> G;
    public final C2348381GpV A;
    public final C2348371GpU B;
    public final boolean C;
    public int D;
    public int E;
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
    public boolean f9494m;
    public ObjectAnimator n;
    public OnShowHeightChangeListener o;
    public InterfaceC2348421GpZ p;
    public final C2348391GpW q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9495t;
    public final Lazy u;
    public boolean v;
    public boolean w;
    public boolean x;
    public Function1<? super Boolean, Unit> y;
    public Function1<? super Boolean, Unit> z;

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

    public final boolean getHaveBangs() {
        return this.C;
    }

    public final int getHeightOffset() {
        return this.E;
    }

    public final OnShowHeightChangeListener getMOnShowHeightChangeListener() {
        return this.o;
    }

    public final int getNotchHeight() {
        return this.D;
    }

    public final InterfaceC2348421GpZ getOnDialogListener() {
        return this.p;
    }

    private final boolean getMAnimating() {
        if (!this.v && !this.w) {
            return false;
        }
        return true;
    }

    private final View getMCommentBgContainer() {
        return (View) this.s.getValue();
    }

    private final float getMMaximumVelocity() {
        return ((Number) this.d.getValue()).floatValue();
    }

    private final float getMMinimumVelocity() {
        return ((Number) this.c.getValue()).floatValue();
    }

    private final View getMPlaceholder() {
        return (View) this.r.getValue();
    }

    private final int getMTouchSlop() {
        return ((Number) this.b.getValue()).intValue();
    }

    private final VelocityTracker getMVelocityTracker() {
        return (VelocityTracker) this.e.getValue();
    }

    public final void LIZJ() {
        this.f9494m = false;
        setMTouchScrollingChild(false);
        this.f9495t = false;
        this.k = 0.0f;
    }

    public final NestedScrollingChildFrameLayout getMScrollingChild() {
        return (NestedScrollingChildFrameLayout) this.u.getValue();
    }

    public final ViewConfiguration getMViewConfiguration() {
        return (ViewConfiguration) this.a.getValue();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(SearchNestedLayout.class, "mTouchScrollingChild", "getMTouchScrollingChild()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        F = new KProperty[]{mutablePropertyReference1Impl};
        G = new Pools.SynchronizedPool<>(12);
    }

    private final boolean getMTouchScrollingChild() {
        return getValue(this, F[0]).booleanValue();
    }

    public final void setHeightOffset(int i) {
        this.E = i;
    }

    public final void setMOnShowHeightChangeListener(OnShowHeightChangeListener onShowHeightChangeListener) {
        this.o = onShowHeightChangeListener;
    }

    public final void setNotchHeight(int i) {
        this.D = i;
    }

    public final void setOnDialogListener(InterfaceC2348421GpZ interfaceC2348421GpZ) {
        this.p = interfaceC2348421GpZ;
    }

    public final void setPreScrollChangeListener(Function1<? super Boolean, Unit> function1) {
        this.z = function1;
    }

    public final void setVisibleChangedListener(Function1<? super Boolean, Unit> function1) {
        this.y = function1;
    }

    private final void setMTouchScrollingChild(boolean z) {
        setValue(this, F[0], Boolean.valueOf(z));
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        OnShowHeightChangeListener onShowHeightChangeListener = this.o;
        if (onShowHeightChangeListener != null) {
            float f2 = this.l;
            onShowHeightChangeListener.onShowHeightChange(f2 - f, f2);
        }
    }

    public final void setMIsFocus(boolean z) {
        if (this.x ^ z) {
            setFocusable(z);
            setFocusableInTouchMode(z);
            if (z) {
                requestFocus();
            } else {
                clearFocus();
            }
            this.x = z;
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
        if (getVisibility() == 8) {
            return false;
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onStopNestedScroll(View child) {
        boolean z;
        Intrinsics.checkNotNullParameter(child, "child");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStopNestedScroll: ");
        sb.append(getTranslationY());
        sb.append("  ");
        float f = 2;
        boolean z2 = true;
        if (getTranslationY() * f < this.l) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        if (getTranslationY() * f >= this.l) {
            z2 = false;
        }
        LIZ(z2, false);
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
            r6.f9495t = r0
            com.ss.android.ugc.aweme.discover.ui.NestedScrollingChildFrameLayout r1 = r6.getMScrollingChild()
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
            boolean r0 = r6.f9495t
            if (r0 != 0) goto Lb0
            float r1 = r6.i
            float r0 = r7.getY()
            float r1 = r1 - r0
            boolean r0 = r6.getMTouchScrollingChild()
            if (r0 != 0) goto Lb2
            boolean r0 = r6.f9494m
            if (r0 != 0) goto La9
            float r1 = java.lang.Math.abs(r1)
            int r0 = r6.getMTouchSlop()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lb2
        La9:
            r6.f9494m = r2
            goto L60
        Lac:
            boolean r0 = r6.f9495t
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
            java.lang.String r1 = "c.s.a.u.aw.d.ui.SearchNestedLayout"
            java.lang.String r0 = "com_ss_android_ugc_aweme_discover_ui_SearchNestedLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Ld5:
            return r5
        Ld6:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.SearchNestedLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        boolean z;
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
                    if (this.f9494m || Math.abs(y) > getMTouchSlop()) {
                        this.f9494m = true;
                        NestedScrollingChildFrameLayout mScrollingChild = getMScrollingChild();
                        Intrinsics.checkNotNullExpressionValue(mScrollingChild, "<get-mScrollingChild>(...)");
                        onNestedPreScroll(mScrollingChild, (int) x, (int) y, new int[]{0, 0});
                        Function1<? super Boolean, Unit> function1 = this.z;
                        if (function1 != null) {
                            function1.invoke(Boolean.TRUE);
                        }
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
                    LIZ(z, false);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.SearchNestedLayout", "com_ss_android_ugc_aweme_discover_ui_SearchNestedLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        Pools.SynchronizedPool<Rect> synchronizedPool = G;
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
            G.release(rectAcquire);
            throw th;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.1GpW] */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.1GpV] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.1GpU] */
    public SearchNestedLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = false;
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(context, 232));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 231));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 228));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 227));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(169));
        final Boolean bool = Boolean.FALSE;
        this.q = new ObservableProperty<Boolean>(bool) { // from class: X.1GpW
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool2, Boolean bool3) {
                Intrinsics.checkNotNullParameter(property, "property");
                if (bool3.booleanValue() ^ bool2.booleanValue()) {
                    SearchNestedLayout searchNestedLayout = this;
                    searchNestedLayout.getMScrollingChild().computeVerticalScrollExtent();
                    this.getMScrollingChild().computeVerticalScrollRange();
                    searchNestedLayout.getClass();
                }
            }
        };
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 229));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 226));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 230));
        this.A = new Animator.AnimatorListener() { // from class: X.1GpV
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                SearchNestedLayout searchNestedLayout = this.a;
                searchNestedLayout.w = false;
                searchNestedLayout.LIZJ();
                this.a.setMIsFocus(true);
                InterfaceC2348421GpZ onDialogListener = this.a.getOnDialogListener();
                if (onDialogListener != null) {
                    onDialogListener.LIZ(true);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                SearchNestedLayout searchNestedLayout = this.a;
                searchNestedLayout.w = false;
                searchNestedLayout.LIZJ();
                this.a.setMIsFocus(true);
                InterfaceC2348421GpZ onDialogListener = this.a.getOnDialogListener();
                if (onDialogListener != null) {
                    onDialogListener.LIZ(true);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Function1<? super Boolean, Unit> function1;
                Intrinsics.checkNotNullParameter(animation, "animation");
                SearchNestedLayout searchNestedLayout = this.a;
                if (!searchNestedLayout.w && ((searchNestedLayout.v || searchNestedLayout.getTranslationY() >= searchNestedLayout.l) && (function1 = this.a.y) != null)) {
                    function1.invoke(Boolean.TRUE);
                }
                this.a.setVisibility(0);
                this.a.w = true;
            }
        };
        this.B = new Animator.AnimatorListener() { // from class: X.1GpU
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                SearchNestedLayout searchNestedLayout = this.a;
                searchNestedLayout.v = false;
                searchNestedLayout.LIZJ();
                this.a.setMIsFocus(false);
                InterfaceC2348421GpZ onDialogListener = this.a.getOnDialogListener();
                if (onDialogListener != null) {
                    onDialogListener.LIZ(false);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                SearchNestedLayout searchNestedLayout = this.a;
                searchNestedLayout.v = false;
                searchNestedLayout.setVisibility(8);
                this.a.LIZJ();
                this.a.setMIsFocus(false);
                InterfaceC2348421GpZ onDialogListener = this.a.getOnDialogListener();
                if (onDialogListener != null) {
                    onDialogListener.LIZ(false);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Function1<? super Boolean, Unit> function1;
                Intrinsics.checkNotNullParameter(animation, "animation");
                SearchNestedLayout searchNestedLayout = this.a;
                if ((searchNestedLayout.w || (!searchNestedLayout.v && searchNestedLayout.getTranslationY() <= this.a.l)) && (function1 = this.a.y) != null) {
                    function1.invoke(Boolean.FALSE);
                }
                this.a.v = true;
            }
        };
        setMIsFocus(true);
        setOnKeyListener(new View.OnKeyListener() { // from class: X.1GpX
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                SearchNestedLayout searchNestedLayout = this.a;
                if ((!searchNestedLayout.w && (searchNestedLayout.v || searchNestedLayout.getTranslationY() >= searchNestedLayout.l)) || i != 4) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    this.a.LIZ(false, true);
                }
                return true;
            }
        });
        if (C1546660qF3.LIZJ(getContext()) && C14HE.LJIIJJI() == 0) {
            z = true;
        }
        this.C = z;
        this.D = C14HE.LJIILIIL(context);
        this.E = UnitUtils.dp2px(8.0d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b4, code lost:
    
        if (getVisibility() == 8) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(boolean r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.SearchNestedLayout.LIZ(boolean, boolean):void");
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
        Intrinsics.checkNotNullParameter(target, "target");
        if ((target instanceof ScrollingView) && ((ScrollingView) target).computeVerticalScrollOffset() != 0) {
            return false;
        }
        if (getTranslationY() * 2 < this.l) {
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
