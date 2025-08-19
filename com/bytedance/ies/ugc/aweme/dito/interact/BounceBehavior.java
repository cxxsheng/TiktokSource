package com.bytedance.ies.ugc.aweme.dito.interact;

import X.InterpolatorC2281271EAw;
import X.InterpolatorC2281291EAy;
import Y.AUListenerS231S0100000_49;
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
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class BounceBehavior<V extends View> extends AbstractInteractBehavior<V> {
    public static final /* synthetic */ int E = 0;
    public ValueAnimator A;
    public float B;
    public int C;
    public ValueAnimator D;
    public int j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7660m;
    public final boolean n;
    public int o;
    public int p;
    public boolean q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public WeakReference<V> f7661t;
    public WeakReference<View> u;
    public final InterpolatorC2281271EAw v;
    public final OverScroller w;
    public BounceBehavior<V>.a x;
    public final int y;
    public int z;

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedFling(CoordinatorLayout coordinatorLayout, V child, View target, float f, float f2, boolean z) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.interact.AbstractInteractBehavior
    public final boolean LJI() {
        if (this.e == 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onDetachedFromLayoutParams() {
        super.onDetachedFromLayoutParams();
        this.f7661t = null;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.interact.AbstractInteractBehavior
    public final void LJIIIZ() {
        V v;
        WeakReference<V> weakReference = this.f7661t;
        if (weakReference != null && (v = weakReference.get()) != null) {
            ViewCompat.offsetTopAndBottom(v, -v.getTop());
            LJIIL(v.getTop(), v);
        }
    }

    public final class a implements Runnable {
        public CallbackRunnable _d_p;
        public final int a;
        public final float b;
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
            int i2 = (int) (this.c + (this.b * r2) + (this.a * 0.5d * d * d));
            BounceBehavior.this.LJIIZILJ(i2);
            if (this.d < this.e && Math.abs(i2) < BounceBehavior.this.j * 2) {
                QmiHandler.removeCallbacks2(this.g, this);
                this.g.postDelayed(this, 16);
            } else {
                BounceBehavior.this.LJIILLIIL();
            }
        }

        public a(float f, int i) {
            int i2;
            this.b = f;
            this.c = i;
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "BounceBehavior$BounceAnimRunnable_<init>_mHandler");
            this.g = transmitHandler;
            if (f < 0.0f) {
                i2 = 90000;
            } else {
                i2 = -90000;
            }
            this.a = i2;
            this.e = (int) (((-f) / i2) * 1000);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.interact.AbstractInteractBehavior
    public final void LJIIJ() {
        V v;
        ValueAnimator valueAnimator = this.D;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.D = null;
        WeakReference<V> weakReference = this.f7661t;
        if (weakReference == null || (v = weakReference.get()) == null || v.getTop() == this.o) {
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(v.getTop(), this.o);
        this.D = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        }
        ValueAnimator valueAnimator2 = this.D;
        if (valueAnimator2 != null) {
            valueAnimator2.setDuration(200L);
        }
        ValueAnimator valueAnimator3 = this.D;
        if (valueAnimator3 != null) {
            valueAnimator3.addUpdateListener(new AUListenerS234S0200000_49(v, this, 1));
        }
        ValueAnimator valueAnimator4 = this.D;
        if (valueAnimator4 != null) {
            valueAnimator4.start();
        }
    }

    public final void LJIILLIIL() {
        ValueAnimator valueAnimator = this.A;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.z, 0);
        this.A = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        }
        ValueAnimator valueAnimator2 = this.A;
        if (valueAnimator2 != null) {
            valueAnimator2.setDuration(250L);
        }
        ValueAnimator valueAnimator3 = this.A;
        if (valueAnimator3 != null) {
            valueAnimator3.addUpdateListener(new AUListenerS231S0100000_49(this, 10));
        }
        ValueAnimator valueAnimator4 = this.A;
        if (valueAnimator4 != null) {
            valueAnimator4.start();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onAttachedToLayoutParams(CoordinatorLayout.LayoutParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.onAttachedToLayoutParams(params);
        this.f7661t = null;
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

    public final void LJIIZILJ(int i) {
        V v;
        WeakReference<V> weakReference = this.f7661t;
        if (weakReference != null && (v = weakReference.get()) != null) {
            int top = v.getTop();
            this.z = i;
            if (this.r == 0) {
                ViewCompat.offsetTopAndBottom(v, (((int) (this.j * this.v.getInterpolation(Math.abs(i / this.y)))) + this.o) - top);
            } else {
                ViewCompat.offsetTopAndBottom(v, ((int) ((-this.j) * this.v.getInterpolation(Math.abs(i / this.y)))) - top);
            }
            LJIIL(v.getTop(), v);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BounceBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = 1500;
        this.k = true;
        this.l = true;
        this.n = true;
        this.v = new InterpolatorC2281271EAw();
        this.w = new OverScroller(context.getApplicationContext(), new InterpolatorC2281291EAy());
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        this.y = this.j * 3;
    }

    public final void LJIILL(int i, View view) {
        int i2;
        int top = view.getTop();
        if (i >= 0) {
            i2 = (i - top) + this.o;
        } else {
            i2 = i - top;
        }
        float f = i2 / this.j;
        InterpolatorC2281271EAw interpolatorC2281271EAw = this.v;
        float fAbs = Math.abs(f);
        interpolatorC2281271EAw.getClass();
        int iLog = (int) (((((float) Math.log(1 - fAbs)) / ((float) Math.log(0.4f))) / 2) * this.y);
        this.z = iLog;
        if (f < 0.0f) {
            iLog = -iLog;
        }
        this.z = iLog;
        ViewCompat.offsetTopAndBottom(view, -i);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout parent, V child, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        if (ViewCompat.getFitsSystemWindows(parent) && !ViewCompat.getFitsSystemWindows(child)) {
            child.setFitsSystemWindows(true);
        }
        if (this.f7661t == null) {
            this.f7661t = new WeakReference<>(child);
            if (ViewCompat.getImportantForAccessibility(child) == 0) {
                ViewCompat.setImportantForAccessibility(child, 1);
            }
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
        this.u = new WeakReference<>(findScrollingChild(child));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onStopNestedScroll(CoordinatorLayout coordinatorLayout, V child, View target, int i) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        super.onStopNestedScroll(coordinatorLayout, child, target, i);
        if (this.z != 0) {
            LJIILLIIL();
        }
    }

    public final void LJIILJJIL(View view, int i, int i2, int[] iArr) {
        if (i < 0 && i2 < 0) {
            if (i <= i2) {
                iArr[1] = i2;
                LJIILL(i2, view);
                return;
            } else {
                iArr[1] = i;
                LJIILL(i, view);
                return;
            }
        }
        int i3 = this.o;
        if (i <= i3 || i2 <= 0) {
            return;
        }
        if (i - i3 >= i2) {
            iArr[1] = i2;
            LJIILL(i2, view);
        } else {
            iArr[1] = i - i3;
            LJIILL(i - i3, view);
        }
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
            this.C = i;
            this.B = i * f2;
            this.w.forceFinished(true);
            this.w.fling(0, 0, 0, (int) f2, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE, Integer.MIN_VALUE, UserPublishActiveness.INVALID_VALUE);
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
        this.s = i;
        ValueAnimator valueAnimator = this.A;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        BounceBehavior<V>.a aVar = this.x;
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
        WeakReference<View> weakReference = this.u;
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
                    LJIILJJIL(child, top, i2, consumed);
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
                LJIILJJIL(child, top, i2, consumed);
            }
            LJIIL(child.getTop(), child);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0056, code lost:
    
        if (r12 > 0) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0074  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout r6, V r7, android.view.View r8, int r9, int r10, int r11, int r12, int r13) {
        /*
            Method dump skipped, instructions count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.dito.interact.BounceBehavior.onNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int, int, int, int, int):void");
    }
}
