package com.bytedance.ies.ugc.aweme.dito.interact;

import X.AbstractC20802616Lt;
import X.C1EBD;
import X.C1EBH;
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
import com.bytedance.ies.ugc.aweme.dito.interact.ImmerseBottomBehavior;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS191S0101000_49;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class ImmerseBottomBehavior<V extends View> extends AbstractInteractBehavior<V> {
    public final float j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7668m;
    public int n;
    public boolean o;
    public WeakReference<V> p;
    public WeakReference<View> q;
    public ViewDragHelper r;
    public VelocityTracker s;

    /* renamed from: t, reason: collision with root package name */
    public ImmerseBottomBehavior<V>.b f7669t;
    public int u;
    public int v;
    public boolean w;
    public final boolean x;
    public final float y;
    public final C1EBD z;

    @Override // com.bytedance.ies.ugc.aweme.dito.interact.AbstractInteractBehavior
    public final void LJIIJ() {
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.interact.AbstractInteractBehavior
    public final boolean LJI() {
        int i = this.e;
        if (i < 0 || i > 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onDetachedFromLayoutParams() {
        super.onDetachedFromLayoutParams();
        this.p = null;
        this.r = null;
    }

    public final class b implements Runnable {
        public CallbackRunnable _d_p;
        public final View a;
        public int b;
        public boolean c;
        public final /* synthetic */ ImmerseBottomBehavior<V> d;

        @Override // java.lang.Runnable
        public final void run() {
            ViewDragHelper viewDragHelper = this.d.r;
            if (viewDragHelper != null && viewDragHelper.continueSettling(true)) {
                ViewCompat.postOnAnimation(this.a, this);
            } else {
                this.d.setStateInternal(this.b);
            }
            this.c = false;
        }

        public b(ImmerseBottomBehavior immerseBottomBehavior, View view, int i) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.d = immerseBottomBehavior;
            this.a = view;
            this.b = i;
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.interact.AbstractInteractBehavior
    public final void LJIIIZ() {
        V v;
        WeakReference<V> weakReference = this.p;
        if (weakReference != null && (v = weakReference.get()) != null) {
            int i = -v.getTop();
            setStateInternal(7);
            ViewCompat.offsetTopAndBottom(v, i);
            LJIILJJIL();
        }
    }

    public final void LJIILJJIL() {
        V v;
        WeakReference<V> weakReference = this.p;
        if (weakReference != null && (v = weakReference.get()) != null) {
            LJIIL(v.getTop(), v);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onAttachedToLayoutParams(CoordinatorLayout.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        super.onAttachedToLayoutParams(layoutParams);
        this.p = null;
        this.r = null;
    }

    public final void setStateInternal(int i) {
        V v;
        if (this.c == i) {
            return;
        }
        this.c = i;
        WeakReference<V> weakReference = this.p;
        if (weakReference != null && (v = weakReference.get()) != null) {
            LJIILIIL(v, i);
        }
    }

    public final void LJIIZILJ(final int i) {
        final V v;
        WeakReference<V> weakReference = this.p;
        if (weakReference != null && (v = weakReference.get()) != null) {
            ViewParent parent = v.getParent();
            if (parent != null && parent.isLayoutRequested() && ViewCompat.isAttachedToWindow(v)) {
                TimonTransmit.android_view_View_post(v, new Runnable() { // from class: X.1EBF
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJIILLIIL(i, v);
                    }
                });
            } else {
                LJIILLIIL(i, v);
            }
        }
    }

    public final View findScrollingChild(View view) {
        if (ViewCompat.isNestedScrollingEnabled(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                View viewFindScrollingChild = findScrollingChild(childAt);
                if (viewFindScrollingChild != null) {
                    return viewFindScrollingChild;
                }
            }
            return null;
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.interact.AbstractInteractBehavior
    public final void setState(int i) {
        if (i == this.c) {
            return;
        }
        if (this.p == null) {
            if (i != 4 && i != 5) {
                return;
            }
            this.c = i;
            return;
        }
        AbstractC20802616Lt abstractC20802616Lt = this.f;
        if (abstractC20802616Lt != null) {
            if (!this.a && i == 4) {
                new ALambdaS191S0101000_49(this, i, 3).invoke();
                return;
            } else if (!this.b && i == 5) {
                abstractC20802616Lt.LIZ(new ALambdaS191S0101000_49(this, i, 4));
                return;
            }
        }
        LJIIZILJ(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1EBD] */
    public ImmerseBottomBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        this.x = true;
        this.y = 0.5f;
        this.z = new ViewDragHelper.Callback(this) { // from class: X.1EBD
            public final /* synthetic */ ImmerseBottomBehavior<V> LIZ;

            {
                this.LIZ = this;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewDragStateChanged(int i) {
                if (i == 1) {
                    this.LIZ.setStateInternal(2);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewVerticalDragRange(View child) {
                Intrinsics.checkNotNullParameter(child, "child");
                ImmerseBottomBehavior<V> immerseBottomBehavior = this.LIZ;
                if (immerseBottomBehavior.x) {
                    return immerseBottomBehavior.k;
                }
                return immerseBottomBehavior.l;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View child, int i) {
                Object obj;
                Intrinsics.checkNotNullParameter(child, "child");
                ImmerseBottomBehavior<V> immerseBottomBehavior = this.LIZ;
                if (immerseBottomBehavior.c == 2 || immerseBottomBehavior.w || immerseBottomBehavior.d != 1) {
                    return false;
                }
                Reference reference = immerseBottomBehavior.p;
                if (reference != null) {
                    obj = reference.get();
                } else {
                    obj = null;
                }
                return Intrinsics.areEqual(obj, child);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View child, int i, int i2) {
                Intrinsics.checkNotNullParameter(child, "child");
                return child.getLeft();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View child, int i, int i2) {
                int i3;
                Intrinsics.checkNotNullParameter(child, "child");
                ImmerseBottomBehavior<V> immerseBottomBehavior = this.LIZ;
                if (immerseBottomBehavior.x) {
                    i3 = immerseBottomBehavior.k;
                } else {
                    i3 = immerseBottomBehavior.l;
                }
                return MathUtils.clamp(i, 0, i3);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View releasedChild, float f, float f2) {
                int i;
                int i2;
                Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
                ImmerseBottomBehavior<V> immerseBottomBehavior = this.LIZ;
                if (immerseBottomBehavior.x && immerseBottomBehavior.shouldHide(releasedChild, f2)) {
                    i = this.LIZ.k;
                    i2 = 5;
                } else {
                    i = this.LIZ.l;
                    i2 = 4;
                }
                this.LIZ.LJIJ(releasedChild, i2, i, true);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View changedView, int i, int i2, int i3, int i4) {
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                this.LIZ.LJIILJJIL();
            }
        };
    }

    public final void LJIILLIIL(int i, View view) {
        int i2;
        if (i != 4) {
            if (i == 5) {
                i2 = this.k;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Illegal state argument: ");
                sb.append(i);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        } else {
            i2 = this.l;
        }
        LJIJ(view, i, i2, false);
    }

    public final boolean LJIILL(MotionEvent motionEvent, View view) {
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
        ViewDragHelper viewDragHelper2 = this.r;
        if (viewDragHelper2 != null) {
            viewDragHelper2.processTouchEvent(motionEvent);
        }
        if (actionMasked == 0) {
            this.u = -1;
            VelocityTracker velocityTracker = this.s;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            this.s = null;
        }
        if (this.s == null) {
            this.s = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker2 = this.s;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.r != null && actionMasked == 2 && !this.f7668m) {
            float fAbs = Math.abs(this.v - motionEvent.getY());
            ViewDragHelper viewDragHelper3 = this.r;
            if (viewDragHelper3 != null) {
                touchSlop = viewDragHelper3.getTouchSlop();
            }
            if (fAbs > touchSlop && (viewDragHelper = this.r) != null) {
                viewDragHelper.captureChildView(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.f7668m;
    }

    public final boolean shouldHide(View child, float f) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (child.getTop() <= this.l) {
            return false;
        }
        float f2 = 0;
        if (child.getTop() > ((int) (this.k - (this.y * f2)))) {
            return true;
        }
        if (this.n >= -15 || f <= 2000.0f) {
            return false;
        }
        float top = child.getTop();
        float f3 = this.g;
        if (f3 <= 0.0f) {
            f3 = 0.25f;
        }
        if (Math.abs((top + (f * f3)) - this.l) / f2 <= 0.75f) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zLJIILL = false;
        if (child.isShown() && this.d == 1) {
            try {
                zLJIILL = LJIILL(event, child);
                return zLJIILL;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.int3.imm11", "otoe", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return zLJIILL;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onInterceptTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        boolean z;
        WeakReference<View> weakReference;
        View view;
        int touchSlop;
        ViewDragHelper viewDragHelper;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        if (child.isShown() && this.d == 1) {
            int actionMasked = event.getActionMasked();
            View view2 = null;
            if (actionMasked == 0) {
                this.u = -1;
                VelocityTracker velocityTracker = this.s;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                }
                this.s = null;
            }
            if (this.s == null) {
                this.s = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker2 = this.s;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(event);
            }
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    this.w = false;
                    this.u = -1;
                    if (this.f7668m) {
                        this.f7668m = false;
                        return false;
                    }
                }
            } else {
                int x = (int) event.getX();
                this.v = (int) event.getY();
                if (this.c != 3 && (weakReference = this.q) != null && (view = weakReference.get()) != null && parent.isPointInChildBounds(view, x, this.v)) {
                    this.u = event.getPointerId(event.getActionIndex());
                    this.w = true;
                }
                if (this.u == -1 && !parent.isPointInChildBounds(child, x, this.v)) {
                    z = true;
                } else {
                    z = false;
                }
                this.f7668m = z;
            }
            if (!this.f7668m && (viewDragHelper = this.r) != null && viewDragHelper.shouldInterceptTouchEvent(event)) {
                return true;
            }
            WeakReference<View> weakReference2 = this.q;
            if (weakReference2 != null) {
                view2 = weakReference2.get();
            }
            if (actionMasked != 2 || view2 == null || this.f7668m || this.c == 2 || parent.isPointInChildBounds(view2, (int) event.getX(), (int) event.getY()) || this.r == null) {
                return false;
            }
            float fAbs = Math.abs(this.v - event.getY());
            ViewDragHelper viewDragHelper2 = this.r;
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
        this.f7668m = true;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout parent, V child, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        if (ViewCompat.getFitsSystemWindows(parent) && !ViewCompat.getFitsSystemWindows(child)) {
            child.setFitsSystemWindows(true);
        }
        if (this.p == null) {
            this.p = new WeakReference<>(child);
            if (ViewCompat.getImportantForAccessibility(child) == 0) {
                ViewCompat.setImportantForAccessibility(child, 1);
            }
        }
        if (this.r == null) {
            this.r = ViewDragHelper.create(parent, this.z);
        }
        int top = child.getTop();
        parent.onLayoutChild(child, i);
        int i2 = this.k;
        int height = parent.getHeight();
        this.k = height;
        if (this.l != height) {
            this.l = height;
            int size = this.i.size();
            for (int i3 = 0; i3 < size; i3++) {
                this.i.get(i3).LIZ(height);
            }
        }
        int i4 = this.c;
        if (i4 == 5) {
            ViewCompat.offsetTopAndBottom(child, this.k);
        } else if (i4 == 4) {
            ViewCompat.offsetTopAndBottom(child, this.l);
            if (i2 != this.k) {
                LJIILJJIL();
            }
        } else if (i4 == 1 || i4 == 2 || i4 == 3) {
            ViewCompat.offsetTopAndBottom(child, top - child.getTop());
        }
        this.q = new WeakReference<>(findScrollingChild(child));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007a  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout r7, V r8, android.view.View r9, int r10) {
        /*
            r6 = this;
            java.lang.String r0 = "coordinatorLayout"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "child"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "target"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            int r2 = r8.getTop()
            java.lang.ref.WeakReference<android.view.View> r0 = r6.q
            if (r0 == 0) goto L7d
            java.lang.Object r0 = r0.get()
            if (r9 != r0) goto L7d
            boolean r0 = r6.o
            if (r0 == 0) goto L7d
            r0 = 1
            if (r10 == r0) goto L7d
            r6.setStateInternal(r0)
            int r1 = r6.l
            if (r2 >= r1) goto L2c
            return
        L2c:
            int r0 = r6.n
            r5 = 4
            r4 = -1
            if (r0 <= 0) goto L56
            if (r2 > r1) goto L36
            r1 = -1
            r5 = -1
        L36:
            r0 = 0
            if (r1 == r4) goto L3c
            r6.LJIJ(r8, r5, r1, r0)
        L3c:
            r6.o = r0
            java.util.List<X.1EBH> r0 = r6.h
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r1 = r0.iterator()
        L46:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L7d
            java.lang.Object r0 = r1.next()
            X.1EBH r0 = (X.C1EBH) r0
            r0.LIZ()
            goto L46
        L56:
            boolean r0 = r6.x
            if (r0 == 0) goto L7a
            android.view.VelocityTracker r3 = r6.s
            r2 = 0
            if (r3 == 0) goto L70
            r1 = 1000(0x3e8, float:1.401E-42)
            float r0 = r6.j
            r3.computeCurrentVelocity(r1, r0)
            android.view.VelocityTracker r1 = r6.s
            if (r1 == 0) goto L70
            int r0 = r6.u
            float r2 = r1.getYVelocity(r0)
        L70:
            boolean r0 = r6.shouldHide(r8, r2)
            if (r0 == 0) goto L7a
            int r1 = r6.k
            r5 = 5
            goto L36
        L7a:
            int r1 = r6.l
            goto L36
        L7d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.dito.interact.ImmerseBottomBehavior.onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(android.view.View r6, int r7, int r8, boolean r9) {
        /*
            r5 = this;
            if (r9 == 0) goto L34
            androidx.customview.widget.ViewDragHelper r1 = r5.r
            if (r1 == 0) goto L45
            int r0 = r6.getLeft()
            boolean r0 = r1.settleCapturedViewAt(r0, r8)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
        L12:
            r0 = 4
            r3 = 0
            r2 = 1
            if (r7 != r0) goto L47
            boolean r0 = r5.a
            if (r0 != 0) goto L60
            r5.a = r2
            java.util.ArrayList<X.1EBG> r0 = r5.i
            int r3 = r0.size()
            r1 = 0
        L24:
            if (r1 >= r3) goto L60
            java.util.ArrayList<X.1EBG> r0 = r5.i
            java.lang.Object r0 = r0.get(r1)
            X.1EBG r0 = (X.C1EBG) r0
            r0.LJFF()
            int r1 = r1 + 1
            goto L24
        L34:
            androidx.customview.widget.ViewDragHelper r1 = r5.r
            if (r1 == 0) goto L45
            int r0 = r6.getLeft()
            boolean r0 = r1.smoothSlideViewTo(r6, r0, r8)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
            goto L12
        L45:
            r4 = 0
            goto L12
        L47:
            r0 = 5
            if (r7 != r0) goto L60
            java.util.ArrayList<X.1EBG> r0 = r5.i
            int r1 = r0.size()
        L50:
            if (r3 >= r1) goto L60
            java.util.ArrayList<X.1EBG> r0 = r5.i
            java.lang.Object r0 = r0.get(r3)
            X.1EBG r0 = (X.C1EBG) r0
            r0.LJ()
            int r3 = r3 + 1
            goto L50
        L60:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L8a
            r0 = 3
            r5.setStateInternal(r0)
            com.bytedance.ies.ugc.aweme.dito.interact.ImmerseBottomBehavior<V>$b r0 = r5.f7669t
            if (r0 != 0) goto L77
            com.bytedance.ies.ugc.aweme.dito.interact.ImmerseBottomBehavior$b r0 = new com.bytedance.ies.ugc.aweme.dito.interact.ImmerseBottomBehavior$b
            r0.<init>(r5, r6, r7)
            r5.f7669t = r0
        L77:
            com.bytedance.ies.ugc.aweme.dito.interact.ImmerseBottomBehavior<V>$b r1 = r5.f7669t
            if (r1 == 0) goto L86
            boolean r0 = r1.c
            if (r0 != 0) goto L87
            r1.b = r7
            androidx.core.view.ViewCompat.postOnAnimation(r6, r1)
            r1.c = r2
        L86:
            return
        L87:
            r1.b = r7
            return
        L8a:
            r5.setStateInternal(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.dito.interact.ImmerseBottomBehavior.LJIJ(android.view.View, int, int, boolean):void");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V child, View target, float f, float f2) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        int top = child.getTop();
        WeakReference<View> weakReference = this.q;
        if (weakReference == null || !Intrinsics.areEqual(target, weakReference.get()) || top < this.l) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V child, View directTargetChild, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(directTargetChild, "directTargetChild");
        Intrinsics.checkNotNullParameter(target, "target");
        this.n = 0;
        this.o = false;
        if ((i & 2) == 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V child, View target, int i, int i2, int[] consumed, int i3) {
        View view;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        int i4 = this.d;
        if (i4 == 2) {
            return;
        }
        if (i4 == 3 && i2 > 0) {
            return;
        }
        WeakReference<View> weakReference = this.q;
        if (weakReference != null) {
            view = weakReference.get();
        } else {
            view = null;
        }
        if (!Intrinsics.areEqual(target, view)) {
            return;
        }
        int top = child.getTop();
        int i5 = top - i2;
        if (i3 == 0) {
            if (i2 > 0) {
                if (i5 <= 0) {
                    consumed[1] = top;
                    ViewCompat.offsetTopAndBottom(child, -top);
                    setStateInternal(7);
                } else {
                    consumed[1] = i2;
                    ViewCompat.offsetTopAndBottom(child, -i2);
                    setStateInternal(2);
                }
            } else if (i2 < 0 && !target.canScrollVertically(-1)) {
                if (!this.x && top >= this.l) {
                    consumed[1] = i2;
                    setStateInternal(4);
                } else {
                    consumed[1] = i2;
                    ViewCompat.offsetTopAndBottom(child, -i2);
                    setStateInternal(2);
                }
            }
        } else {
            if (top >= this.l) {
                return;
            }
            if (i2 > 0) {
                if (top <= 0) {
                    return;
                }
                if (i5 <= 0) {
                    consumed[1] = top;
                    ViewCompat.offsetTopAndBottom(child, -top);
                    setStateInternal(7);
                } else {
                    consumed[1] = i2;
                    ViewCompat.offsetTopAndBottom(child, -i2);
                    setStateInternal(2);
                }
            } else if (i2 < 0 && !target.canScrollVertically(-1)) {
                int i6 = this.l;
                if (i5 <= i6) {
                    consumed[1] = i2;
                    ViewCompat.offsetTopAndBottom(child, -i2);
                    setStateInternal(2);
                } else {
                    int i7 = top - i6;
                    consumed[1] = i7;
                    ViewCompat.offsetTopAndBottom(child, -i7);
                    setStateInternal(4);
                }
            }
        }
        LJIILJJIL();
        this.o = true;
        this.n = i2;
        Iterator it = ((ArrayList) this.h).iterator();
        while (it.hasNext()) {
            ((C1EBH) it.next()).LIZIZ(i2);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedScroll(CoordinatorLayout coordinatorLayout, V child, View target, int i, int i2, int i3, int i4, int i5) {
        int top;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        WeakReference<View> weakReference = this.q;
        if (weakReference != null && target == weakReference.get() && i5 != 0 && (top = child.getTop()) < this.l && top >= 0) {
            if (i4 < 0) {
                int i6 = top - i4;
                if (!target.canScrollVertically(-1)) {
                    int i7 = this.l;
                    if (i6 < i7) {
                        ViewCompat.offsetTopAndBottom(child, -i4);
                        setStateInternal(2);
                    } else {
                        ViewCompat.offsetTopAndBottom(child, -(top - i7));
                        setStateInternal(4);
                    }
                }
            }
            LJIILJJIL();
        }
    }
}
