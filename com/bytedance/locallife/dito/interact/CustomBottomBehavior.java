package com.bytedance.locallife.dito.interact;

import X.AbstractC1914740zoj;
import X.C165C;
import X.C165D;
import X.C1EB8;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.interact.CustomBottomBehavior;
import com.bytedance.locallife.dito.interact.HeadUnfoldState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.jvm.internal.ALambdaS191S0101000_49;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class CustomBottomBehavior<V extends View> extends AbstractInteractBehavior<V> {
    public static final /* synthetic */ int H0 = 0;
    public boolean A;
    public HeadUnfoldState B;
    public int C;
    public boolean D;
    public int E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f7983J;
    public int K;
    public boolean L;
    public boolean M;
    public float N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f7984O;
    public boolean P;
    public int Q;
    public boolean R;
    public boolean S;
    public int T;
    public boolean U;
    public C165C V;
    public C165D W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f7985X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f7986Y;
    public final C1EB8 Z;
    public final float j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f7987m;
    public int n;
    public int o;
    public int p;
    public ViewDragHelper q;
    public VelocityTracker r;
    public CustomBottomBehavior<V>.c s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7988t;
    public int u;
    public boolean v;
    public WeakReference<V> w;
    public WeakReference<View> x;
    public int y;
    public int z;

    @Override // com.bytedance.locallife.dito.interact.AbstractInteractBehavior
    public final boolean LJII() {
        return this.R;
    }

    @Override // com.bytedance.locallife.dito.interact.AbstractInteractBehavior
    public final int LJIIIIZZ() {
        return this.Q;
    }

    @Override // com.bytedance.locallife.dito.interact.AbstractInteractBehavior
    public final void LJIIJ() {
        setState(6);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onDetachedFromLayoutParams() {
        super.onDetachedFromLayoutParams();
        this.w = null;
        this.q = null;
    }

    @Override // com.bytedance.locallife.dito.interact.AbstractInteractBehavior
    public final boolean LJI() {
        int i = this.e;
        if (i < 0) {
            return false;
        }
        if (this.L) {
            if (i > this.n) {
                return false;
            }
        } else if (i > this.k) {
            return false;
        }
        return true;
    }

    public final class c implements Runnable {
        public CallbackRunnable _d_p;
        public final View a;
        public int b;
        public boolean c;
        public final /* synthetic */ CustomBottomBehavior<V> d;

        @Override // java.lang.Runnable
        public final void run() {
            ViewDragHelper viewDragHelper = this.d.q;
            if (viewDragHelper != null && viewDragHelper.continueSettling(true)) {
                ViewCompat.postOnAnimation(this.a, this);
            } else {
                CustomBottomBehavior<V> customBottomBehavior = this.d;
                if (customBottomBehavior.f7985X && customBottomBehavior.B == HeadUnfoldState.STATE_HEAD_UNFOLD) {
                    customBottomBehavior.f7985X = false;
                    customBottomBehavior.LJIILJJIL();
                }
                this.d.setStateInternal(this.b);
            }
            this.c = false;
        }

        public c(CustomBottomBehavior customBottomBehavior, View view, int i) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.d = customBottomBehavior;
            this.a = view;
            this.b = i;
        }
    }

    @Override // com.bytedance.locallife.dito.interact.AbstractInteractBehavior
    public final void LJIIIZ() {
        V v;
        WeakReference<V> weakReference = this.w;
        if (weakReference != null && !this.L && (v = weakReference.get()) != null) {
            int top = this.k - v.getTop();
            setStateInternal(7);
            ViewCompat.offsetTopAndBottom(v, top);
            LJIILJJIL();
        }
    }

    public final void LJIILJJIL() {
        V v;
        WeakReference<V> weakReference = this.w;
        if (weakReference != null && (v = weakReference.get()) != null) {
            if (!this.G && v.getTop() < this.o + 20) {
                this.G = true;
            }
            LJIIL(v.getTop(), v);
        }
    }

    public final void LJIILL() {
        if (!this.U) {
            return;
        }
        this.f7985X = true;
        LJIJI(HeadUnfoldState.STATE_HEAD_UNFOLD);
        if (this.p == -1) {
            this.p = this.o;
        }
        setStateInternal(3);
        LJIIZILJ(this.T);
        LJIJJLI(6);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onAttachedToLayoutParams(CoordinatorLayout.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        super.onAttachedToLayoutParams(layoutParams);
        this.w = null;
        this.q = null;
    }

    public final void LJIJI(HeadUnfoldState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        HeadUnfoldState headUnfoldState = this.B;
        if (state != headUnfoldState && this.U) {
            this.B = state;
            C165D c165d = this.W;
            if (c165d != null) {
                c165d.LIZ(headUnfoldState, state);
            }
        }
    }

    public final void LJIIZILJ(int i) {
        if (i >= 0) {
            this.o = i;
            LJIIJJI(i);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("offset must be greater than or equal to 0, got ");
        sb.append(i);
        sb.append(", stack: ");
        sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(new Throwable()));
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public final void LJIJJLI(final int i) {
        final V v;
        WeakReference<V> weakReference = this.w;
        if (weakReference != null && (v = weakReference.get()) != null) {
            ViewParent parent = v.getParent();
            if (parent != null && parent.isLayoutRequested() && ViewCompat.isAttachedToWindow(v)) {
                TimonTransmit.android_view_View_post(v, new Runnable() { // from class: X.1EB9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJIJJ(i, v);
                    }
                });
            } else {
                LJIJJ(i, v);
            }
        }
    }

    public final View findScrollingChild(View view) {
        if (ViewCompat.isNestedScrollingEnabled(view) && (!this.S || view.getId() == R.id.f91)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "view.getChildAt(i)");
                View viewFindScrollingChild = findScrollingChild(childAt);
                if (viewFindScrollingChild != null) {
                    return viewFindScrollingChild;
                }
            }
            return null;
        }
        return null;
    }

    public final void setStateInternal(int i) {
        V v;
        if (this.c == i) {
            return;
        }
        if (i == 4 || i == 6) {
            this.E = i;
        }
        this.c = i;
        WeakReference<V> weakReference = this.w;
        if (weakReference != null && (v = weakReference.get()) != null) {
            LJIILIIL(v, i);
        }
    }

    @Override // com.bytedance.locallife.dito.interact.AbstractInteractBehavior
    public final void setState(int i) {
        if (i == this.c) {
            return;
        }
        if (this.L && i >= 6) {
            return;
        }
        if (this.w == null) {
            if (i != 4 && i != 5 && i != 6) {
                return;
            }
            this.c = i;
            return;
        }
        AbstractC1914740zoj abstractC1914740zoj = this.f;
        if (abstractC1914740zoj != null) {
            if (!this.a && i == 4) {
                abstractC1914740zoj.LIZIZ(new ALambdaS191S0101000_49(this, i, 5));
                return;
            } else if (!this.b && i == 5) {
                abstractC1914740zoj.LIZ(new ALambdaS191S0101000_49(this, i, 6));
                return;
            }
        }
        LJIJJLI(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1EB8] */
    public CustomBottomBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        this.o = -1;
        this.p = -1;
        this.B = HeadUnfoldState.STATE_HEAD_FOLD;
        this.D = true;
        this.E = 5;
        this.F = true;
        this.I = true;
        this.K = this.k;
        this.N = 0.5f;
        this.Z = new ViewDragHelper.Callback(this) { // from class: X.1EB8
            public final /* synthetic */ CustomBottomBehavior<V> LIZ;

            {
                this.LIZ = this;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewVerticalDragRange(View child) {
                Intrinsics.checkNotNullParameter(child, "child");
                CustomBottomBehavior<V> customBottomBehavior = this.LIZ;
                if (customBottomBehavior.D) {
                    return customBottomBehavior.l;
                }
                return customBottomBehavior.n;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View child, int i) {
                Reference reference;
                Intrinsics.checkNotNullParameter(child, "child");
                CustomBottomBehavior<V> customBottomBehavior = this.LIZ;
                if (customBottomBehavior.f7985X || customBottomBehavior.c == 2 || customBottomBehavior.A || customBottomBehavior.d != 1 || (reference = customBottomBehavior.w) == null || reference.get() != child) {
                    return false;
                }
                return true;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View child, int i, int i2) {
                Intrinsics.checkNotNullParameter(child, "child");
                return child.getLeft();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View child, int i, int i2) {
                int i3;
                int i4;
                Intrinsics.checkNotNullParameter(child, "child");
                CustomBottomBehavior<V> customBottomBehavior = this.LIZ;
                if (!customBottomBehavior.L && customBottomBehavior.d == 1) {
                    i3 = customBottomBehavior.k;
                } else {
                    i3 = customBottomBehavior.n;
                }
                if (customBottomBehavior.D && customBottomBehavior.d != 2) {
                    i4 = customBottomBehavior.l;
                } else {
                    i4 = customBottomBehavior.n;
                }
                return MathUtils.clamp(i, i3, i4);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View releasedChild, float f, float f2) {
                Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
                int top = releasedChild.getTop();
                CustomBottomBehavior<V> customBottomBehavior = this.LIZ;
                int i = customBottomBehavior.o;
                if (top <= i) {
                    return;
                }
                if (customBottomBehavior.L && top <= customBottomBehavior.n) {
                    return;
                }
                int i2 = 6;
                if (f2 >= 0.0f || top >= customBottomBehavior.n || top <= i) {
                    if (customBottomBehavior.D && customBottomBehavior.shouldHide(releasedChild, f2)) {
                        i = this.LIZ.l;
                    } else {
                        CustomBottomBehavior<V> customBottomBehavior2 = this.LIZ;
                        if (customBottomBehavior2.L) {
                            i = customBottomBehavior2.n;
                            i2 = 4;
                        } else if (!customBottomBehavior2.F && customBottomBehavior2.G) {
                            i = customBottomBehavior2.l;
                            if (top <= ((int) (i * 0.2f))) {
                                i = customBottomBehavior2.o;
                            }
                        } else if (Math.abs(top - customBottomBehavior2.o) < Math.abs(top - this.LIZ.n)) {
                            CustomBottomBehavior<V> customBottomBehavior3 = this.LIZ;
                            if (customBottomBehavior3.B == HeadUnfoldState.STATE_HEAD_TRANSITION) {
                                customBottomBehavior3.LJIJI(HeadUnfoldState.STATE_HEAD_UNFOLD);
                                this.LIZ.LJIILL();
                                return;
                            }
                            i = customBottomBehavior3.o;
                        } else {
                            CustomBottomBehavior<V> customBottomBehavior4 = this.LIZ;
                            i = customBottomBehavior4.n;
                            if (customBottomBehavior4.B == HeadUnfoldState.STATE_HEAD_TRANSITION) {
                                customBottomBehavior4.LJIJI(HeadUnfoldState.STATE_HEAD_FOLD);
                                CustomBottomBehavior<V> customBottomBehavior5 = this.LIZ;
                                customBottomBehavior5.LJIIZILJ(customBottomBehavior5.p);
                            }
                            i2 = 4;
                        }
                    }
                    i2 = 5;
                }
                if (i != -1) {
                    this.LIZ.LJIL(releasedChild, i2, i, true);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View changedView, int i, int i2, int i3, int i4) {
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                this.LIZ.LJIILJJIL();
            }
        };
    }

    public final void LJIJJ(int i, View view) {
        int i2;
        if (i != 4) {
            if (i != 5) {
                if (i == 6) {
                    i2 = this.o;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Illegal state argument: ");
                    sb.append(i);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            } else {
                i2 = this.l;
            }
        } else {
            i2 = this.n;
        }
        LJIL(view, i, i2, false);
    }

    public final boolean LJIILLIIL(MotionEvent motionEvent, View view) {
        ViewDragHelper viewDragHelper;
        int actionIndex = motionEvent.getActionIndex();
        int touchSlop = 0;
        if (actionIndex < 0 || actionIndex >= motionEvent.getPointerCount()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.c == 2 && actionMasked == 0) {
            return true;
        }
        ViewDragHelper viewDragHelper2 = this.q;
        if (viewDragHelper2 != null) {
            viewDragHelper2.processTouchEvent(motionEvent);
        }
        if (actionMasked == 0) {
            this.y = -1;
            VelocityTracker velocityTracker = this.r;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            this.r = null;
        }
        if (this.r == null) {
            this.r = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker2 = this.r;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.q != null && actionMasked == 2 && !this.f7988t) {
            float fAbs = Math.abs(this.z - motionEvent.getY());
            ViewDragHelper viewDragHelper3 = this.q;
            if (viewDragHelper3 != null) {
                touchSlop = viewDragHelper3.getTouchSlop();
            }
            if (fAbs > touchSlop && (viewDragHelper = this.q) != null) {
                viewDragHelper.captureChildView(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.f7988t;
    }

    public final void LJIJ(int i, boolean z) {
        WeakReference<V> weakReference;
        V v;
        if (this.f7987m != i) {
            this.f7987m = Math.max(0, i);
            if (this.w != null) {
                int i2 = this.l - this.f7987m;
                if (i2 < 0) {
                    i2 = 0;
                }
                if (this.n != i2) {
                    this.n = i2;
                    this.f7984O = true;
                    int size = this.i.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        this.i.get(i3).LIZ(i2);
                    }
                }
                if (this.c == 4 && (weakReference = this.w) != null && (v = weakReference.get()) != null) {
                    if (z) {
                        LJIJJLI(this.c);
                    } else {
                        v.requestLayout();
                    }
                }
            }
        }
    }

    public final boolean shouldHide(View view, float f) {
        if (this.d == 2) {
            return false;
        }
        if ((this.E == 6 && this.H) || view.getTop() <= this.n) {
            return false;
        }
        float f2 = this.f7987m;
        if (view.getTop() > ((int) (this.l - (this.N * f2)))) {
            return true;
        }
        if (this.u >= -15 || f <= 2000.0f) {
            return false;
        }
        float top = view.getTop();
        float f3 = this.g;
        if (f3 <= 0.0f) {
            f3 = 0.25f;
        }
        if (Math.abs((top + (f * f3)) - this.n) / f2 <= 0.75f) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zLJIILLIIL = false;
        if (!child.isShown()) {
            return false;
        }
        try {
            zLJIILLIIL = LJIILLIIL(event, child);
            return zLJIILLIIL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.dit.int3.cus32", "otoe", "java/lang/Exception", ProfileManager.VERSION);
            return zLJIILLIIL;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout parent, V child, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        if (ViewCompat.getFitsSystemWindows(parent) && !ViewCompat.getFitsSystemWindows(child)) {
            child.setFitsSystemWindows(true);
        }
        if (this.w == null) {
            this.w = new WeakReference<>(child);
            if (ViewCompat.getImportantForAccessibility(child) == 0) {
                ViewCompat.setImportantForAccessibility(child, 1);
            }
        }
        if (this.q == null) {
            this.q = ViewDragHelper.create(parent, this.Z);
        }
        int top = child.getTop();
        parent.onLayoutChild(child, i);
        int i3 = this.l;
        int height = parent.getHeight();
        this.l = height;
        int i4 = height - this.f7987m;
        if (i4 < 0) {
            i4 = 0;
        }
        if (this.n != i4) {
            this.n = i4;
            this.f7984O = true;
            int size = this.i.size();
            for (int i5 = 0; i5 < size; i5++) {
                this.i.get(i5).LIZ(i4);
            }
        }
        if (this.B != HeadUnfoldState.STATE_HEAD_FOLD) {
            LJIIJJI(this.o);
        } else {
            int i6 = this.o;
            int i7 = this.n;
            if (i6 >= i7 && i7 - 50 >= 0) {
                this.o = i2;
            }
            LJIIJJI(this.o);
        }
        int i8 = this.c;
        if (i8 == 7) {
            ViewCompat.offsetTopAndBottom(child, this.k);
        } else if (i8 == 6) {
            ViewCompat.offsetTopAndBottom(child, this.o);
        } else if (i8 == 5) {
            ViewCompat.offsetTopAndBottom(child, this.l);
        } else if (i8 == 4) {
            ViewCompat.offsetTopAndBottom(child, this.n);
            if (this.f7984O || i3 != this.l) {
                this.f7984O = false;
                LJIILJJIL();
            }
        } else if (i8 == 1 || i8 == 2 || i8 == 3) {
            ViewCompat.offsetTopAndBottom(child, top - child.getTop());
        }
        this.x = new WeakReference<>(findScrollingChild(child));
        if (this.M) {
            this.M = false;
            child.requestLayout();
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onInterceptTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        boolean z;
        boolean z2;
        WeakReference<View> weakReference;
        View view;
        int touchSlop;
        ViewDragHelper viewDragHelper;
        int i;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.P ? this.d != 1 : !((i = this.d) == 1 || i == 3)) {
            z = true;
        } else {
            z = false;
        }
        if (child.isShown() && !z) {
            int actionMasked = event.getActionMasked();
            View view2 = null;
            if (actionMasked == 0) {
                this.y = -1;
                VelocityTracker velocityTracker = this.r;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                }
                this.r = null;
            }
            if (this.r == null) {
                this.r = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker2 = this.r;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(event);
            }
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    this.A = false;
                    this.y = -1;
                    if (this.f7988t) {
                        this.f7988t = false;
                        return false;
                    }
                }
            } else {
                int x = (int) event.getX();
                this.z = (int) event.getY();
                if (this.c != 3 && (weakReference = this.x) != null && (view = weakReference.get()) != null && parent.isPointInChildBounds(view, x, this.z)) {
                    this.y = event.getPointerId(event.getActionIndex());
                    this.A = true;
                }
                if (this.y == -1 && !parent.isPointInChildBounds(child, x, this.z)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.f7988t = z2;
            }
            if (!this.L && !this.f7988t && (viewDragHelper = this.q) != null && viewDragHelper.shouldInterceptTouchEvent(event)) {
                return true;
            }
            WeakReference<View> weakReference2 = this.x;
            if (weakReference2 != null) {
                view2 = weakReference2.get();
            }
            if (actionMasked != 2 || this.L || view2 == null || this.f7988t || this.c == 2 || parent.isPointInChildBounds(view2, (int) event.getX(), (int) event.getY()) || this.q == null) {
                return false;
            }
            float fAbs = Math.abs(this.z - event.getY());
            ViewDragHelper viewDragHelper2 = this.q;
            if (viewDragHelper2 != null) {
                touchSlop = viewDragHelper2.getTouchSlop();
            } else {
                touchSlop = 0;
            }
            if (fAbs <= touchSlop) {
                return false;
            }
            return true;
        }
        this.f7988t = true;
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL(android.view.View r6, int r7, int r8, boolean r9) {
        /*
            r5 = this;
            boolean r0 = r5.b
            if (r0 == 0) goto L5
            return
        L5:
            if (r9 == 0) goto L39
            androidx.customview.widget.ViewDragHelper r1 = r5.q
            if (r1 == 0) goto L4a
            int r0 = r6.getLeft()
            boolean r0 = r1.settleCapturedViewAt(r0, r8)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
        L17:
            r0 = 4
            r3 = 0
            r2 = 1
            if (r7 != r0) goto L4c
            boolean r0 = r5.a
            if (r0 != 0) goto L67
            r5.a = r2
            java.util.ArrayList<X.1EB4> r0 = r5.i
            int r3 = r0.size()
            r1 = 0
        L29:
            if (r1 >= r3) goto L67
            java.util.ArrayList<X.1EB4> r0 = r5.i
            java.lang.Object r0 = r0.get(r1)
            X.1EB4 r0 = (X.C1EB4) r0
            r0.LJI()
            int r1 = r1 + 1
            goto L29
        L39:
            androidx.customview.widget.ViewDragHelper r1 = r5.q
            if (r1 == 0) goto L4a
            int r0 = r6.getLeft()
            boolean r0 = r1.smoothSlideViewTo(r6, r0, r8)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
            goto L17
        L4a:
            r4 = 0
            goto L17
        L4c:
            r0 = 5
            if (r7 != r0) goto L67
            r5.b = r2
            java.util.ArrayList<X.1EB4> r0 = r5.i
            int r1 = r0.size()
        L57:
            if (r3 >= r1) goto L67
            java.util.ArrayList<X.1EB4> r0 = r5.i
            java.lang.Object r0 = r0.get(r3)
            X.1EB4 r0 = (X.C1EB4) r0
            r0.LJFF()
            int r3 = r3 + 1
            goto L57
        L67:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L91
            r0 = 3
            r5.setStateInternal(r0)
            com.bytedance.locallife.dito.interact.CustomBottomBehavior<V>$c r0 = r5.s
            if (r0 != 0) goto L7e
            com.bytedance.locallife.dito.interact.CustomBottomBehavior$c r0 = new com.bytedance.locallife.dito.interact.CustomBottomBehavior$c
            r0.<init>(r5, r6, r7)
            r5.s = r0
        L7e:
            com.bytedance.locallife.dito.interact.CustomBottomBehavior<V>$c r1 = r5.s
            if (r1 == 0) goto L8d
            boolean r0 = r1.c
            if (r0 != 0) goto L8e
            r1.b = r7
            androidx.core.view.ViewCompat.postOnAnimation(r6, r1)
            r1.c = r2
        L8d:
            return
        L8e:
            r1.b = r7
            return
        L91:
            r5.setStateInternal(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.dito.interact.CustomBottomBehavior.LJIL(android.view.View, int, int, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d3  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout r12, V r13, android.view.View r14, int r15) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.dito.interact.CustomBottomBehavior.onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V child, View target, float f, float f2) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        int top = child.getTop();
        View view = null;
        if (this.L) {
            WeakReference<View> weakReference = this.x;
            if (weakReference != null) {
                view = weakReference.get();
            }
            if (Intrinsics.areEqual(target, view) && top > this.n) {
                return true;
            }
            return false;
        }
        WeakReference<View> weakReference2 = this.x;
        if (weakReference2 != null) {
            view = weakReference2.get();
        }
        if (Intrinsics.areEqual(target, view)) {
            if (top > this.o || this.f7983J) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onMeasureChild(CoordinatorLayout parent, V child, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        if (this.L) {
            if (this.f7987m == 0) {
                this.M = true;
            } else {
                ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
                if (((ViewGroup.MarginLayoutParams) layoutParams).height == -1) {
                    parent.onMeasureChild(child, i, i2, View.MeasureSpec.makeMeasureSpec(this.f7987m, 1073741824), i4);
                    return true;
                }
            }
        }
        return super.onMeasureChild(parent, child, i, i2, i3, i4);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V child, View directTargetChild, View target, int i, int i2) {
        boolean z;
        int i3;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(directTargetChild, "directTargetChild");
        Intrinsics.checkNotNullParameter(target, "target");
        this.u = 0;
        this.v = false;
        if (this.I && this.B == HeadUnfoldState.STATE_HEAD_FOLD && child.getTop() >= this.n) {
            z = true;
        } else {
            z = false;
        }
        this.f7983J = z;
        if (z) {
            i3 = this.o;
        } else {
            i3 = this.k;
        }
        this.K = i3;
        if ((i & 2) == 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0173  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onNestedPreScroll(androidx.coordinatorlayout.widget.CoordinatorLayout r16, V r17, android.view.View r18, int r19, int r20, int[] r21, int r22) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.dito.interact.CustomBottomBehavior.onNestedPreScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int, int, int[], int):void");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedScroll(CoordinatorLayout coordinatorLayout, V child, View target, int i, int i2, int i3, int i4, int i5) {
        int top;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        WeakReference<View> weakReference = this.x;
        if (weakReference != null && target == weakReference.get() && i5 != 0 && i4 <= 0 && (top = child.getTop()) < this.o && top >= 0) {
            int i6 = top - i4;
            if (!target.canScrollVertically(-1)) {
                int i7 = this.o;
                if (i6 < i7) {
                    ViewCompat.offsetTopAndBottom(child, -i4);
                    setStateInternal(2);
                } else {
                    ViewCompat.offsetTopAndBottom(child, -(top - i7));
                    setStateInternal(6);
                }
                LJIILJJIL();
            }
        }
    }
}
