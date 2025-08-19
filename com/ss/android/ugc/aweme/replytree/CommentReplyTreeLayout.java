package com.ss.android.ugc.aweme.replytree;

import X.C0XNL;
import X.C1065190diU;
import X.C1065210diW;
import X.C1065220diX;
import X.C847350X5u;
import X.InterfaceC1047870dGY;
import X.InterfaceC1059200dYp;
import X.InterfaceC1324000kRv;
import X.InterpolatorC836940Wld;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import androidx.core.util.Pools;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingParent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.replytree.CommentReplyTreeLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class CommentReplyTreeLayout extends LinearLayout implements NestedScrollingParent, InterfaceC1059200dYp {
    public static final /* synthetic */ KProperty<Object>[] F;
    public static final Pools.SynchronizedPool<Rect> G;
    public final C1065190diU A;
    public boolean B;
    public InterfaceC1324000kRv C;
    public final C1065220diX D;
    public final C1065210diW E;
    public ObjectAnimator a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final float k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public final float f11960m;
    public InterfaceC1047870dGY n;
    public boolean o;
    public float p;
    public float q;
    public float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11961t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public final Lazy y;
    public boolean z;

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
    public final boolean onNestedPreFling(View target, float f, float f2) {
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

    public final InterfaceC1324000kRv getScrollableContainer() {
        return this.C;
    }

    public final InterfaceC1047870dGY getSlideCloseListener$aweme_comment_release() {
        return this.n;
    }

    public final boolean getSupportSlide$aweme_comment_release() {
        return this.o;
    }

    private final boolean getMAnimating() {
        if (!this.f11961t && !this.u) {
            return false;
        }
        return true;
    }

    private final InterpolatorC836940Wld getMBezierAnimInterpolator() {
        return (InterpolatorC836940Wld) this.c.getValue();
    }

    private final Interpolator getMDownwardAnimInterpolator() {
        return (Interpolator) this.b.getValue();
    }

    private final Interpolator getMInAnimInterpolator() {
        return (Interpolator) this.d.getValue();
    }

    private final float getMMaximumVelocity() {
        return ((Number) this.j.getValue()).floatValue();
    }

    private final float getMMinimumVelocity() {
        return ((Number) this.i.getValue()).floatValue();
    }

    private final Interpolator getMOutAnimInterpolator() {
        return (Interpolator) this.e.getValue();
    }

    private final View getMPlaceholder() {
        return (View) this.y.getValue();
    }

    private final int getMTouchSlop() {
        return ((Number) this.h.getValue()).intValue();
    }

    private final VelocityTracker getMVelocityTracker() {
        return (VelocityTracker) this.f.getValue();
    }

    private final RecyclerView getRecyclerView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v1l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LIZJ() {
        this.v = false;
        setMTouchScrollingChild(false);
        this.z = false;
    }

    public final ViewConfiguration getMViewConfiguration() {
        return (ViewConfiguration) this.g.getValue();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(CommentReplyTreeLayout.class, "mTouchScrollingChild", "getMTouchScrollingChild()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        F = new KProperty[]{mutablePropertyReference1Impl};
        G = new Pools.SynchronizedPool<>(12);
    }

    private final boolean getMTouchScrollingChild() {
        return getValue(this, F[0]).booleanValue();
    }

    public final RecyclerView getMScrollingChild() {
        RecyclerView recyclerView;
        InterfaceC1324000kRv interfaceC1324000kRv = this.C;
        View viewLJJI = null;
        if (interfaceC1324000kRv != null) {
            viewLJJI = interfaceC1324000kRv.LJJI();
        }
        if (!(viewLJJI instanceof RecyclerView) || (recyclerView = (RecyclerView) viewLJJI) == null) {
            return getRecyclerView();
        }
        return recyclerView;
    }

    public final void setScrollableContainer(InterfaceC1324000kRv interfaceC1324000kRv) {
        this.C = interfaceC1324000kRv;
    }

    public final void setSlideCloseListener$aweme_comment_release(InterfaceC1047870dGY interfaceC1047870dGY) {
        this.n = interfaceC1047870dGY;
    }

    public final void setSupportSlide$aweme_comment_release(boolean z) {
        this.o = z;
    }

    private final void setMTouchScrollingChild(boolean z) {
        setValue(this, F[0], Boolean.valueOf(z));
    }

    public final void setMIsFocus(boolean z) {
        if (this.B ^ z) {
            setFocusable(z);
            setFocusableInTouchMode(z);
            this.B = z;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onStopNestedScroll(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (getOrientation() != 0) {
            getTranslationY();
            if (!getMAnimating()) {
                getOrientation();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getActionMasked() == 0) {
            this.w = getMAnimating();
        }
        if (this.w && !getMAnimating() && ev.getActionMasked() == 2) {
            ev.setAction(0);
            this.w = false;
        }
        if (getVisibility() == 8) {
            return false;
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // X.InterfaceC1059200dYp
    public final void LIZ(boolean z) {
        ObjectAnimator objectAnimator;
        if (getMAnimating()) {
            return;
        }
        ObjectAnimator objectAnimator2 = this.a;
        if (objectAnimator2 != null && objectAnimator2.isRunning() && (objectAnimator = this.a) != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<CommentReplyTreeLayout, Float>) View.TRANSLATION_X, 0.0f);
        this.a = objectAnimatorOfFloat;
        if (z) {
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(260L);
            }
        } else if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(0L);
        }
        ObjectAnimator objectAnimator3 = this.a;
        if (objectAnimator3 != null) {
            objectAnimator3.setInterpolator(getMBezierAnimInterpolator());
        }
        ObjectAnimator objectAnimator4 = this.a;
        if (objectAnimator4 != null) {
            TimonTransmit.android_animation_Animator_addListener(objectAnimator4, this.D);
        }
        ObjectAnimator objectAnimator5 = this.a;
        if (objectAnimator5 != null) {
            objectAnimator5.start();
        }
    }

    public final void LIZLLL(boolean z) {
        ObjectAnimator objectAnimator;
        if (getMAnimating()) {
            return;
        }
        ObjectAnimator objectAnimator2 = this.a;
        if (objectAnimator2 != null && objectAnimator2.isRunning() && (objectAnimator = this.a) != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<CommentReplyTreeLayout, Float>) View.TRANSLATION_Y, getY(), getHeight());
        this.a = objectAnimatorOfFloat;
        if (z) {
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(150L);
            }
        } else if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(0L);
        }
        ObjectAnimator objectAnimator3 = this.a;
        if (objectAnimator3 != null) {
            objectAnimator3.setInterpolator(getMDownwardAnimInterpolator());
        }
        ObjectAnimator objectAnimator4 = this.a;
        if (objectAnimator4 != null) {
            TimonTransmit.android_animation_Animator_addListener(objectAnimator4, this.E);
        }
        ObjectAnimator objectAnimator5 = this.a;
        if (objectAnimator5 != null) {
            objectAnimator5.start();
        }
    }

    public final void LJ(boolean z) {
        ObjectAnimator objectAnimator;
        if (getMAnimating()) {
            return;
        }
        ObjectAnimator objectAnimator2 = this.a;
        if (objectAnimator2 != null && objectAnimator2.isRunning() && (objectAnimator = this.a) != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<CommentReplyTreeLayout, Float>) View.TRANSLATION_X, this.k);
        this.a = objectAnimatorOfFloat;
        if (z) {
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(260L);
            }
        } else if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(0L);
        }
        ObjectAnimator objectAnimator3 = this.a;
        if (objectAnimator3 != null) {
            TimonTransmit.android_animation_Animator_addListener(objectAnimator3, new AnimatorListenerAdapter() { // from class: X.0diV
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.setY(r1.getHeight());
                    ObjectAnimator objectAnimator4 = this.a.a;
                    if (objectAnimator4 != null) {
                        TimonTransmit.android_animation_Animator_removeListener(objectAnimator4, this);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.setY(r1.getHeight());
                    ObjectAnimator objectAnimator4 = this.a.a;
                    if (objectAnimator4 != null) {
                        TimonTransmit.android_animation_Animator_removeListener(objectAnimator4, this);
                    }
                }
            });
        }
        ObjectAnimator objectAnimator4 = this.a;
        if (objectAnimator4 != null) {
            objectAnimator4.setInterpolator(getMBezierAnimInterpolator());
        }
        ObjectAnimator objectAnimator5 = this.a;
        if (objectAnimator5 != null) {
            TimonTransmit.android_animation_Animator_addListener(objectAnimator5, this.E);
        }
        ObjectAnimator objectAnimator6 = this.a;
        if (objectAnimator6 != null) {
            objectAnimator6.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ca  */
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
            if (r0 != 0) goto L4a
            r6.LIZJ()
            float r0 = r7.getX()
            r6.p = r0
            float r0 = r7.getY()
            r6.q = r0
            r6.r = r0
            float r0 = r7.getRawY()
            r6.s = r0
            android.view.VelocityTracker r0 = r6.getMVelocityTracker()
            r0.clear()
            android.view.VelocityTracker r0 = r6.getMVelocityTracker()
            r0.addMovement(r7)
            android.view.View r1 = r6.getMPlaceholder()
            java.lang.String r0 = "<get-mPlaceholder>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r6.LIZIZ(r7, r1)
            r6.z = r0
            androidx.recyclerview.widget.RecyclerView r0 = r6.getMScrollingChild()
            boolean r0 = r6.LIZIZ(r7, r0)
            r6.setMTouchScrollingChild(r0)
        L4a:
            boolean r0 = r6.getMAnimating()
            r2 = 1
            if (r0 != 0) goto L5b
            int r0 = r6.getVisibility()
            if (r0 == 0) goto L66
            boolean r2 = super.onInterceptTouchEvent(r7)
        L5b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto Lee
            boolean r5 = r0.booleanValue()
            goto Lcf
        L66:
            int r1 = r7.getActionMasked()
            r0 = 3
            if (r1 != r0) goto L70
            r6.LIZJ()
        L70:
            int r0 = r7.getActionMasked()
            if (r0 != r2) goto L79
            r6.LIZJ()
        L79:
            int r1 = r7.getActionMasked()
            if (r1 == 0) goto La7
            r0 = 2
            if (r1 != r0) goto Lca
            boolean r0 = r6.z
            if (r0 != 0) goto Lab
            float r3 = r6.r
            float r0 = r7.getY()
            float r3 = r3 - r0
            boolean r0 = r6.getMTouchScrollingChild()
            if (r0 != 0) goto Lad
            boolean r0 = r6.v
            if (r0 != 0) goto La4
            float r1 = java.lang.Math.abs(r3)
            int r0 = r6.getMTouchSlop()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lad
        La4:
            r6.v = r2
            goto L5b
        La7:
            boolean r0 = r6.z
            if (r0 == 0) goto Lca
        Lab:
            r2 = 0
            goto L5b
        Lad:
            boolean r0 = r6.getMTouchScrollingChild()
            if (r0 == 0) goto Lca
            boolean r0 = r6.x
            if (r0 == 0) goto Lca
            float r1 = java.lang.Math.abs(r3)
            int r0 = r6.getMTouchSlop()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto Lca
            int r0 = r6.getOrientation()
            if (r0 != 0) goto L5b
        Lca:
            boolean r2 = super.onInterceptTouchEvent(r7)
            goto L5b
        Lcf:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Le1
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Le1
            if (r0 == 0) goto Led
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Le1
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Le1
            if (r0 == 0) goto Led
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> Le1
            return r5
        Le1:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.replytree.CommentReplyTreeLayout"
            java.lang.String r0 = "com_ss_android_ugc_aweme_replytree_CommentReplyTreeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Led:
            return r5
        Lee:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.replytree.CommentReplyTreeLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!getMAnimating()) {
            int actionMasked = event.getActionMasked();
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked == 3) {
                        onStopNestedScroll(this);
                        LIZJ();
                    }
                } else if (!getMTouchScrollingChild() || this.x) {
                    getMVelocityTracker().addMovement(event);
                    float x = this.p - event.getX();
                    float y = this.q - event.getY();
                    if (this.v || Math.abs(y) > getMTouchSlop()) {
                        this.v = true;
                        onNestedPreScroll(getMScrollingChild(), (int) x, (int) y, new int[]{0, 0});
                    }
                    event.getRawY();
                    this.s = event.getRawY();
                }
            } else {
                VelocityTracker mVelocityTracker = getMVelocityTracker();
                mVelocityTracker.computeCurrentVelocity(1000, getMMaximumVelocity());
                if (Math.abs(mVelocityTracker.getYVelocity()) > getMMinimumVelocity() && !getMAnimating()) {
                    if (!getMAnimating()) {
                        getOrientation();
                    }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.replytree.CommentReplyTreeLayout", "com_ss_android_ugc_aweme_replytree_CommentReplyTreeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(i, i2);
        super.onMeasure(i, i2);
        if (getOrientation() == 0) {
            getMeasuredHeight();
        } else {
            getMeasuredHeight();
            getMPlaceholder().getMeasuredHeight();
        }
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
    /* JADX WARN: Type inference failed for: r0v39, types: [X.0diU] */
    /* JADX WARN: Type inference failed for: r0v40, types: [X.0diX] */
    /* JADX WARN: Type inference failed for: r0v41, types: [X.0diW] */
    public CommentReplyTreeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setTranslationX(UIUtils.getScreenWidth(context));
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(569));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(568));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(570));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(571));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(572));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(context, 681));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 680));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 678));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 677));
        this.k = UIUtils.getScreenWidth(context);
        UIUtils.getScreenHeight(context);
        this.l = getX();
        this.f11960m = getY();
        this.o = true;
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 679));
        final Boolean bool = Boolean.FALSE;
        this.A = new ObservableProperty<Boolean>(bool) { // from class: X.0diU
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Boolean bool2, Boolean bool3) {
                boolean z;
                Intrinsics.checkNotNullParameter(property, "property");
                if (bool3.booleanValue() ^ bool2.booleanValue()) {
                    CommentReplyTreeLayout commentReplyTreeLayout = this;
                    if (commentReplyTreeLayout.getMScrollingChild().computeVerticalScrollExtent() >= this.getMScrollingChild().computeVerticalScrollRange()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    commentReplyTreeLayout.x = z;
                }
            }
        };
        this.D = new Animator.AnimatorListener() { // from class: X.0diX
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                CommentReplyTreeLayout commentReplyTreeLayout = this.a;
                commentReplyTreeLayout.u = false;
                commentReplyTreeLayout.LIZJ();
                this.a.setMIsFocus(true);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                CommentReplyTreeLayout commentReplyTreeLayout = this.a;
                commentReplyTreeLayout.u = false;
                commentReplyTreeLayout.LIZJ();
                this.a.setMIsFocus(true);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.setVisibility(0);
                this.a.u = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation, boolean z) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation, z);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation, boolean z) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation, z);
            }
        };
        this.E = new Animator.AnimatorListener() { // from class: X.0diW
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.f11961t = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                CommentReplyTreeLayout commentReplyTreeLayout = this.a;
                commentReplyTreeLayout.f11961t = false;
                commentReplyTreeLayout.LIZJ();
                this.a.setMIsFocus(false);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                CommentReplyTreeLayout commentReplyTreeLayout = this.a;
                commentReplyTreeLayout.f11961t = false;
                commentReplyTreeLayout.setVisibility(8);
                this.a.LIZJ();
                this.a.setMIsFocus(false);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation, boolean z) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation, z);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation, boolean z) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation, z);
            }
        };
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

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        getOrientation();
    }
}
