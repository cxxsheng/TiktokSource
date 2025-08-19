package com.bytedance.locallife.dito.interact;

import X.C1EB1;
import X.C1EB3;
import X.InterpolatorC2281301EAz;
import Y.AUListenerS234S0200000_49;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.locallife.dito.interact.BounceExpandBehavior;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class BounceExpandBehavior<V extends View> extends AbstractInteractBehavior<V> {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f7980J = 0;
    public final C1EB3 A;
    public final OverScroller B;
    public BounceExpandBehavior<V>.a C;
    public int D;
    public float E;
    public int F;
    public ValueAnimator G;
    public boolean H;
    public final C1EB1 I;
    public int j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7981m;
    public boolean n;
    public int o;
    public int p;
    public boolean q;
    public boolean r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f7982t;
    public int u;
    public int v;
    public WeakReference<V> w;
    public WeakReference<View> x;
    public ViewDragHelper y;
    public BounceExpandBehavior<V>.e z;

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedFling(CoordinatorLayout coordinatorLayout, V child, View target, float f, float f2, boolean z) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        return false;
    }

    @Override // com.bytedance.locallife.dito.interact.AbstractInteractBehavior
    public final boolean LJI() {
        if (this.e == 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onDetachedFromLayoutParams() {
        super.onDetachedFromLayoutParams();
        this.w = null;
        this.y = null;
    }

    @Override // com.bytedance.locallife.dito.interact.AbstractInteractBehavior
    public final void LJIIIZ() {
        V v;
        WeakReference<V> weakReference = this.w;
        if (weakReference != null && (v = weakReference.get()) != null) {
            ViewCompat.offsetTopAndBottom(v, -v.getTop());
            LJIILJJIL(v);
        }
    }

    public final void LJIILL() {
        int i;
        if (this.r && (i = this.c) != 9 && i == 8) {
            LJIJJ();
        }
    }

    public final class e implements Runnable {
        public CallbackRunnable _d_p;
        public final View a;
        public int b;
        public boolean c;
        public final /* synthetic */ BounceExpandBehavior<V> d;

        @Override // java.lang.Runnable
        public final void run() {
            V v;
            ViewDragHelper viewDragHelper = this.d.y;
            if (viewDragHelper != null && viewDragHelper.continueSettling(true)) {
                ViewCompat.postOnAnimation(this.a, this);
            } else {
                BounceExpandBehavior<V> bounceExpandBehavior = this.d;
                bounceExpandBehavior.H = false;
                int i = this.b;
                if (bounceExpandBehavior.c != i) {
                    bounceExpandBehavior.c = i;
                    WeakReference<V> weakReference = bounceExpandBehavior.w;
                    if (weakReference != null && (v = weakReference.get()) != null) {
                        bounceExpandBehavior.LJIILIIL(v, i);
                    }
                }
            }
            this.c = false;
        }

        public e(BounceExpandBehavior bounceExpandBehavior, View view, int i) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.d = bounceExpandBehavior;
            this.a = view;
            this.b = i;
        }
    }

    public final class a implements Runnable {
        public CallbackRunnable _d_p;
        public final float a;
        public final int b;
        public final int c;
        public int d;
        public final int e;
        public boolean f;
        public final TransmitHandler g;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f) {
                return;
            }
            int i = this.d + 16;
            this.d = i;
            double d = i / 1000;
            int i2 = (int) (this.b + (this.a * r2) + (this.c * 0.5d * d * d));
            BounceExpandBehavior.this.LJIJJLI(i2);
            if (this.d < this.e && Math.abs(i2) < BounceExpandBehavior.this.j * 2) {
                QmiHandler.removeCallbacks2(this.g, this);
                this.g.postDelayed(this, 16);
            } else {
                BounceExpandBehavior.this.LJIJ();
            }
        }

        public a(float f, int i) {
            int i2;
            this.a = f;
            this.b = i;
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "BounceExpandBehavior$BounceAnimRunnable_<init>_handler");
            this.g = transmitHandler;
            if (f < 0.0f) {
                i2 = 90000;
            } else {
                i2 = -90000;
            }
            this.c = i2;
            this.e = (int) (((-f) / i2) * 1000);
        }
    }

    @Override // com.bytedance.locallife.dito.interact.AbstractInteractBehavior
    public final void LJIIJ() {
        V v;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.G = null;
        WeakReference<V> weakReference = this.w;
        if (weakReference == null || (v = weakReference.get()) == null || v.getTop() == this.o) {
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(v.getTop(), this.o);
        this.G = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        }
        ValueAnimator valueAnimator2 = this.G;
        if (valueAnimator2 != null) {
            valueAnimator2.setDuration(200L);
        }
        ValueAnimator valueAnimator3 = this.G;
        if (valueAnimator3 != null) {
            valueAnimator3.addUpdateListener(new AUListenerS234S0200000_49(v, this, 4));
        }
        ValueAnimator valueAnimator4 = this.G;
        if (valueAnimator4 != null) {
            valueAnimator4.start();
        }
    }

    public final void LJIJ() {
        V v;
        View view;
        RecyclerView recyclerView;
        WeakReference<V> weakReference = this.w;
        if (weakReference == null || (v = weakReference.get()) == null || this.H) {
            return;
        }
        this.H = true;
        WeakReference<View> weakReference2 = this.x;
        if (weakReference2 != null && (view = weakReference2.get()) != null) {
            ViewCompat.stopNestedScroll(view, 0);
            ViewCompat.stopNestedScroll(view, 1);
            if ((view instanceof RecyclerView) && (recyclerView = (RecyclerView) view) != null) {
                recyclerView.stopScroll();
            }
        }
        LJIJI(8, this.o, v);
        if (this.c == 9) {
            int size = this.i.size();
            for (int i = 0; i < size; i++) {
                this.i.get(i).LIZJ();
            }
        }
    }

    public final void LJIJJ() {
        V v;
        View view;
        WeakReference<V> weakReference = this.w;
        if (weakReference != null && (v = weakReference.get()) != null && !this.H && this.c != 9) {
            this.H = true;
            WeakReference<View> weakReference2 = this.x;
            if (weakReference2 != null && (view = weakReference2.get()) != null) {
                ViewCompat.stopNestedScroll(view, 0);
                ViewCompat.stopNestedScroll(view, 1);
            }
            LJIJI(9, this.f7982t, v);
            int size = this.i.size();
            for (int i = 0; i < size; i++) {
                this.i.get(i).LIZLLL();
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onAttachedToLayoutParams(CoordinatorLayout.LayoutParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.onAttachedToLayoutParams(params);
        this.w = null;
        this.y = null;
    }

    public final void LJIILJJIL(View view) {
        V v;
        LJIIL(view.getTop(), view);
        if (view.getTop() <= this.o && this.c != 8) {
            this.c = 8;
            WeakReference<V> weakReference = this.w;
            if (weakReference != null && (v = weakReference.get()) != null) {
                LJIILIIL(v, 8);
            }
        }
    }

    public final View findScrollingChild(View view) {
        Intrinsics.checkNotNull(view);
        if (ViewCompat.isNestedScrollingEnabled(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewFindScrollingChild = findScrollingChild(viewGroup.getChildAt(i));
                if (viewFindScrollingChild != null) {
                    return viewFindScrollingChild;
                }
            }
            return null;
        }
        return null;
    }

    public final void LJIJJLI(int i) {
        V v;
        WeakReference<V> weakReference = this.w;
        if (weakReference != null && (v = weakReference.get()) != null) {
            int top = v.getTop();
            if (this.r && top >= this.f7982t) {
                return;
            }
            this.D = i;
            if (this.u == 0) {
                int i2 = this.j;
                ViewCompat.offsetTopAndBottom(v, (((int) (i2 * this.A.getInterpolation(Math.abs(i / i2)))) + this.o) - top);
            } else {
                ViewCompat.offsetTopAndBottom(v, ((int) ((-r4) * this.A.getInterpolation(Math.abs(i / this.j)))) - top);
            }
            LJIILJJIL(v);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1EB1] */
    public BounceExpandBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = 1500;
        this.k = true;
        this.l = true;
        this.n = true;
        this.A = new C1EB3();
        this.B = new OverScroller(context.getApplicationContext(), new InterpolatorC2281301EAz());
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        this.c = 8;
        this.I = new ViewDragHelper.Callback(this) { // from class: X.1EB1
            public final /* synthetic */ BounceExpandBehavior<V> LIZ;

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View child, int i) {
                Intrinsics.checkNotNullParameter(child, "child");
                return false;
            }

            {
                this.LIZ = this;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View changedView, int i, int i2, int i3, int i4) {
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                this.LIZ.LJIILJJIL(changedView);
                int top = changedView.getTop();
                BounceExpandBehavior<V> bounceExpandBehavior = this.LIZ;
                C1EB3 c1eb3 = bounceExpandBehavior.A;
                float fAbs = Math.abs((top - bounceExpandBehavior.o) / bounceExpandBehavior.j);
                c1eb3.getClass();
                bounceExpandBehavior.D = (int) (((((float) Math.log(1 - fAbs)) / ((float) Math.log(0.7f))) / 2) * this.LIZ.j);
            }
        };
    }

    public final void LJIIZILJ(int i, View view) {
        int i2;
        int top = view.getTop();
        if (i >= 0) {
            i2 = (i - top) + this.o;
        } else {
            i2 = i - top;
        }
        float f = i2 / this.j;
        C1EB3 c1eb3 = this.A;
        float fAbs = Math.abs(f);
        c1eb3.getClass();
        int iLog = (int) (((((float) Math.log(1 - fAbs)) / ((float) Math.log(0.7f))) / 2) * this.j);
        this.D = iLog;
        if (f < 0.0f) {
            iLog = -iLog;
        }
        this.D = iLog;
        ViewCompat.offsetTopAndBottom(view, -i);
        LJIILJJIL(view);
    }

    public final void LJIJI(int i, int i2, View view) {
        Boolean boolValueOf;
        ViewDragHelper viewDragHelper = this.y;
        if (viewDragHelper != null) {
            boolValueOf = Boolean.valueOf(viewDragHelper.smoothSlideViewTo(view, 0, i2));
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            if (this.z == null) {
                this.z = new e(this, view, i);
            }
            this.H = true;
            BounceExpandBehavior<V>.e eVar = this.z;
            if (eVar != null) {
                eVar.b = i;
                if (!eVar.c) {
                    ViewCompat.postOnAnimation(view, eVar);
                    eVar.c = true;
                    return;
                }
                return;
            }
            return;
        }
        this.H = false;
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
        if (this.y == null) {
            this.y = ViewDragHelper.create(parent, this.I);
        }
        int top = child.getTop();
        parent.onLayoutChild(child, i);
        if (!this.q && (i2 = this.o) > 0) {
            this.q = true;
            ViewCompat.offsetTopAndBottom(child, i2);
        } else {
            ViewCompat.offsetTopAndBottom(child, top - child.getTop());
        }
        this.p = this.o;
        this.e = child.getTop();
        this.x = new WeakReference<>(findScrollingChild(child));
        return true;
    }

    public final void LJIILLIIL(View view, int i, int i2, int[] iArr) {
        if (i < 0 && i2 < 0) {
            if (i <= i2) {
                iArr[1] = i2;
                LJIIZILJ(i2, view);
                return;
            } else {
                iArr[1] = i;
                LJIIZILJ(i, view);
                return;
            }
        }
        int i3 = this.o;
        if (i <= i3 || i2 <= 0) {
            return;
        }
        if (i - i3 >= i2) {
            iArr[1] = i2;
            LJIIZILJ(i2, view);
        } else {
            iArr[1] = i - i3;
            LJIIZILJ(i - i3, view);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onStopNestedScroll(CoordinatorLayout coordinatorLayout, V child, View target, int i) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        super.onStopNestedScroll(coordinatorLayout, child, target, i);
        if (this.r) {
            if (this.D != 0 && !this.H) {
                int i2 = this.c;
                if (i2 == 8) {
                    if (child.getTop() >= this.s) {
                        LJIJJ();
                        return;
                    } else {
                        LJIJ();
                        return;
                    }
                }
                if (i2 != 9 || child.getTop() >= this.f7982t) {
                    return;
                }
                LJIJ();
                return;
            }
            return;
        }
        if (this.D == 0) {
            return;
        }
        LJIJ();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V child, View target, float f, float f2) {
        int i;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (this.n && this.k) {
            if (f2 < 0.0f) {
                i = -1;
            } else {
                i = 1;
            }
            this.F = i;
            this.E = i * f2;
            this.B.forceFinished(true);
            this.B.fling(0, 0, 0, (int) f2, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE);
            return false;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V child, View directTargetChild, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(directTargetChild, "directTargetChild");
        Intrinsics.checkNotNullParameter(target, "target");
        this.v = i;
        BounceExpandBehavior<V>.a aVar = this.C;
        if (aVar != null) {
            aVar.f = true;
            QmiHandler.removeCallbacks2(aVar.g, aVar);
        }
        if ((i & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V child, View target, int i, int i2, int[] consumed, int i3) {
        View view;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        WeakReference<View> weakReference = this.x;
        if (weakReference != null) {
            view = weakReference.get();
        } else {
            view = null;
        }
        int top = child.getTop();
        if (target == view && top != 0) {
            if (top > 0) {
                int i4 = this.o;
                if (top <= i4 && i2 > 0) {
                    if (top <= i2) {
                        consumed[1] = top;
                        ViewCompat.offsetTopAndBottom(child, -top);
                    } else {
                        consumed[1] = i2;
                        ViewCompat.offsetTopAndBottom(child, -i2);
                    }
                } else if (top > i4 && i2 > 0) {
                    LJIILLIIL(child, top, i2, consumed);
                    int i5 = i2 - consumed[1];
                    if (i5 > 0) {
                        int top2 = child.getTop();
                        if (top2 <= i5) {
                            ViewCompat.offsetTopAndBottom(child, -top2);
                            consumed[1] = consumed[1] + top2;
                        } else {
                            ViewCompat.offsetTopAndBottom(child, -i5);
                            consumed[1] = i2;
                        }
                    }
                }
            } else {
                LJIILLIIL(child, top, i2, consumed);
            }
            LJIILJJIL(child);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0052, code lost:
    
        if (r12 > 0) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0070  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout r6, V r7, android.view.View r8, int r9, int r10, int r11, int r12, int r13) {
        /*
            Method dump skipped, instructions count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.dito.interact.BounceExpandBehavior.onNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int, int, int, int, int):void");
    }
}
