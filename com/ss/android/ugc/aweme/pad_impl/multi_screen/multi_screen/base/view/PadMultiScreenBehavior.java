package com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view;

import X.C109X;
import X.InterfaceC838980Wov;
import X.InterpolatorC838990Wow;
import X.RunnableC831910WdW;
import X.RunnableC838970Wou;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.PadMultiScreenBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class PadMultiScreenBehavior extends CoordinatorLayout.Behavior<FrameLayout> {
    public static final /* synthetic */ int v = 0;
    public final CoordinatorLayout a;
    public final View b;
    public final float c;
    public boolean d;
    public boolean e;
    public boolean f;
    public List<InterfaceC838980Wov> g;
    public float h;
    public float i;
    public float j;
    public float k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public final float f11509m;
    public VelocityTracker n;
    public final OverScroller o;
    public final RunnableC831910WdW p;
    public int q;
    public final int r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public int f11510t;
    public final RunnableC838970Wou u;

    public final void LJI() {
        C109X.LIZLLL("SplitScreenBottomSheet", "PadMultiScreenBehavior cancel");
        VelocityTracker velocityTracker = this.n;
        if (velocityTracker != null) {
            Intrinsics.checkNotNull(velocityTracker);
            velocityTracker.recycle();
            this.n = null;
        }
    }

    public final void LJIIJJI(boolean z) {
        float f;
        this.o.abortAnimation();
        TimonTransmit.android_view_View_removeCallbacks(this.a, this.p);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float width = this.b.getWidth();
        LJIIIIZZ(((int) (this.s * width)) - ((int) (width * f)));
    }

    public final void LJIIIIZZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dragTo dx=");
        sb.append(i);
        C109X.LIZLLL("SplitScreenBottomSheet", StringBuilderCache.release(sb));
        if (i != 0) {
            int width = this.b.getWidth();
            int measuredWidth = this.a.getMeasuredWidth();
            int left = this.b.getLeft();
            int i2 = i + left;
            if (i2 > measuredWidth) {
                i2 = measuredWidth;
            } else {
                int i3 = measuredWidth - width;
                if (i2 < i3) {
                    i2 = i3;
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("dragTo left=");
            sb2.append(i2);
            sb2.append(", parentWidth=");
            sb2.append(measuredWidth);
            sb2.append(", childWidth=");
            sb2.append(width);
            sb2.append(",oldLeft=");
            sb2.append(left);
            C109X.LIZLLL("SplitScreenBottomSheet", StringBuilderCache.release(sb2));
            ViewCompat.offsetLeftAndRight(this.b, i2 - left);
            float f = (measuredWidth - i2) / width;
            LJIIL(f);
            View view = this.b;
            int i4 = 0;
            if (f == 0.0f) {
                i4 = 4;
            }
            view.setVisibility(i4);
        }
    }

    public final void LJIIJ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openDrawer openState=");
        sb.append(this.f11510t);
        sb.append(", mFirstLayout=");
        sb.append(this.d);
        C109X.LIZLLL("SplitScreenBottomSheet", StringBuilderCache.release(sb));
        if (this.f11510t != 0) {
            return;
        }
        if (this.d) {
            LJIIL(1.0f);
            this.f11510t = 1;
        } else {
            this.f11510t = 2;
            LJIIIZ(0.0f, this.a.getMeasuredWidth() - this.b.getWidth());
        }
    }

    public final void LJIIL(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setDrawerViewOffset slideOffset=");
        sb.append(f);
        sb.append(", onScreenOffset=");
        sb.append(this.s);
        C109X.LIZLLL("SplitScreenBottomSheet", StringBuilderCache.release(sb));
        if (f == this.s) {
            return;
        }
        this.s = f;
        List<InterfaceC838980Wov> list = this.g;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ((InterfaceC838980Wov) it.next()).onDrawerSlide(this.b, f);
            }
        }
    }

    public final void LJII(MotionEvent motionEvent) {
        if (!this.e) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float fAbs = Math.abs(x - this.h);
            float fAbs2 = Math.abs(y - this.i);
            float f = x - this.h;
            float f2 = y - this.i;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkTouch openState=");
            sb.append(this.f11510t);
            C109X.LIZLLL("SplitScreenBottomSheet", StringBuilderCache.release(sb));
            if (this.f11510t == 1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("distanceY=");
                sb2.append(fAbs2);
                sb2.append(", distanceX=");
                sb2.append(fAbs);
                C109X.LIZLLL("SplitScreenBottomSheet", StringBuilderCache.release(sb2));
                if (x > this.h && 0.5f * fAbs > fAbs2 && fAbs > this.c) {
                    View view = this.b;
                    if (LJFF(view, false, (int) f, (int) f2, ((int) x) - view.getLeft(), (int) y)) {
                        this.j = x;
                        this.k = y;
                        this.e = false;
                        this.f = true;
                        return;
                    }
                    this.a.requestDisallowInterceptTouchEvent(true);
                    this.e = true;
                    LJIILIIL(1, false);
                    return;
                }
                return;
            }
            if (fAbs2 > this.c) {
                this.f = true;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [X.0Wou] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0WdW] */
    public PadMultiScreenBehavior(CoordinatorLayout parent, View drawerView) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(drawerView, "drawerView");
        this.a = parent;
        this.b = drawerView;
        InterpolatorC838990Wow interpolatorC838990Wow = new Interpolator() { // from class: X.0Wow
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }
        };
        this.d = true;
        this.p = new Runnable() { // from class: X.0WdW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIILIIL(0, false);
            }
        };
        float f = parent.getResources().getDisplayMetrics().density;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(parent.getContext());
        this.l = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f11509m = viewConfiguration.getScaledMinimumFlingVelocity();
        this.c = viewConfiguration.getScaledTouchSlop();
        ViewCompat.setImportantForAccessibility(parent, 1);
        this.o = new OverScroller(drawerView.getContext(), interpolatorC838990Wow);
        this.r = (int) (25 * f);
        this.u = new Runnable() { // from class: X.0Wou
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PadMultiScreenBehavior padMultiScreenBehavior = this.a;
                padMultiScreenBehavior.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("continueSettling deferCallbacks=");
                boolean z = true;
                sb.append(true);
                sb.append(", viewDragState=");
                sb.append(padMultiScreenBehavior.q);
                C109X.LIZLLL("SplitScreenBottomSheet", StringBuilderCache.release(sb));
                if (padMultiScreenBehavior.q == 2) {
                    boolean zComputeScrollOffset = padMultiScreenBehavior.o.computeScrollOffset();
                    int currX = padMultiScreenBehavior.o.getCurrX();
                    int left = currX - padMultiScreenBehavior.b.getLeft();
                    padMultiScreenBehavior.LJIIIIZZ(left);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("keepGoing=");
                    sb2.append(zComputeScrollOffset);
                    sb2.append(", x=");
                    sb2.append(currX);
                    sb2.append(", dx=");
                    sb2.append(left);
                    sb2.append(", finalX=");
                    sb2.append(padMultiScreenBehavior.o.getFinalX());
                    C109X.LIZLLL("SplitScreenBottomSheet", StringBuilderCache.release(sb2));
                    if (zComputeScrollOffset) {
                        if (currX == padMultiScreenBehavior.o.getFinalX()) {
                            padMultiScreenBehavior.o.abortAnimation();
                            ViewCompat.postOnAnimation(padMultiScreenBehavior.a, padMultiScreenBehavior.p);
                        }
                    } else {
                        ViewCompat.postOnAnimation(padMultiScreenBehavior.a, padMultiScreenBehavior.p);
                    }
                }
                if (padMultiScreenBehavior.q != 2) {
                    z = false;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("draggerSettle rightDraggerSettling=");
                sb3.append(z);
                C109X.LIZLLL("SplitScreenBottomSheet", StringBuilderCache.release(sb3));
                if (z) {
                    ViewCompat.postOnAnimation(this.a.a, this);
                }
            }
        };
    }

    public final void LJIIIZ(float f, int i) {
        int iAbs;
        int left = this.b.getLeft();
        int i2 = i - left;
        if (i2 == 0) {
            this.o.abortAnimation();
            LJIILIIL(0, false);
            return;
        }
        float fAbs = Math.abs(f);
        if (f > 0.0f) {
            iAbs = MathKt__MathJVMKt.roundToInt(1000 * Math.abs(i2 / fAbs)) * 4;
        } else {
            iAbs = ((Math.abs(i2) / this.b.getWidth()) + 1) * 100;
        }
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(256, RangesKt___RangesKt.coerceAtMost(iAbs, 600));
        C109X.LIZLLL("SplitScreenBottomSheet", "forceSettleCapturedViewAt startLeft=" + left + ", dx=" + i2 + ", duration=" + iCoerceAtLeast);
        this.o.startScroll(left, 0, i2, 0, iCoerceAtLeast);
        LJIILIIL(2, false);
        ViewCompat.postOnAnimation(this.a, this.u);
    }

    public final void LJIILIIL(int i, boolean z) {
        int i2;
        TimonTransmit.android_view_View_removeCallbacks(this.a, this.p);
        if (i != this.q || z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateDrawerState, origin state: ");
            sb.append(this.q);
            sb.append(", cur state: ");
            sb.append(i);
            C109X.LIZLLL("SplitScreenBottomSheet", StringBuilderCache.release(sb));
            this.q = i;
            if (i == 0) {
                if (this.s == 1.0f) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                this.f11510t = i2;
                List<InterfaceC838980Wov> list = this.g;
                if (list != null) {
                    Iterator it = ((ArrayList) list).iterator();
                    while (it.hasNext()) {
                        InterfaceC838980Wov interfaceC838980Wov = (InterfaceC838980Wov) it.next();
                        if (this.f11510t == 1) {
                            interfaceC838980Wov.onDrawerOpened(this.b);
                        } else {
                            interfaceC838980Wov.onDrawerClosed(this.b);
                        }
                    }
                }
            } else {
                int i3 = this.f11510t;
                if (i3 == 0) {
                    this.f11510t = 2;
                } else if (i3 == 1) {
                    this.f11510t = 3;
                }
            }
            List<InterfaceC838980Wov> list2 = this.g;
            if (list2 != null) {
                Iterator it2 = ((ArrayList) list2).iterator();
                while (it2.hasNext()) {
                    ((InterfaceC838980Wov) it2.next()).LIZ();
                }
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout parent, View child, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        parent.getMeasuredWidth();
        this.d = false;
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x005b, code lost:
    
        if (r7.f != false) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ac  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout r8, android.view.View r9, android.view.MotionEvent r10) {
        /*
            r7 = this;
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "child"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onInterceptTouchEvent action="
            r1.append(r0)
            int r0 = r10.getActionMasked()
            r1.append(r0)
            java.lang.String r0 = ", mIsBeingDragged="
            r1.append(r0)
            boolean r0 = r7.e
            r1.append(r0)
            java.lang.String r0 = ", mIsUnableToDrag="
            r1.append(r0)
            boolean r0 = r7.f
            r1.append(r0)
            java.lang.String r0 = ", x="
            r1.append(r0)
            float r0 = r10.getX()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r2 = "SplitScreenBottomSheet"
            X.C109X.LIZLLL(r2, r0)
            int r3 = r10.getActionMasked()
            r6 = 1
            r5 = 0
            if (r3 == r6) goto L5f
            r1 = 3
            if (r3 == r1) goto L5f
            if (r3 == 0) goto L6e
            boolean r0 = r7.e
            if (r0 != 0) goto L5e
            boolean r0 = r7.f
            if (r0 == 0) goto L6e
        L5d:
            r6 = 0
        L5e:
            return r6
        L5f:
            r7.e = r5
            r7.f = r5
            android.view.VelocityTracker r0 = r7.n
            if (r0 == 0) goto L6a
            r0.recycle()
        L6a:
            r0 = 0
            r7.n = r0
            goto L5d
        L6e:
            r4 = 2
            if (r3 == 0) goto Lb1
            if (r3 == r6) goto Lac
            if (r3 == r4) goto La8
            if (r3 == r1) goto Lac
        L77:
            android.view.VelocityTracker r0 = r7.n
            if (r0 != 0) goto L81
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r7.n = r0
        L81:
            android.view.VelocityTracker r0 = r7.n
            if (r0 == 0) goto L88
            r0.addMovement(r10)
        L88:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onInterceptTouchEvent mIsBeingDragged="
            r1.append(r0)
            boolean r0 = r7.e
            r1.append(r0)
            java.lang.String r0 = ", action="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C109X.LIZLLL(r2, r0)
            boolean r6 = r7.e
            return r6
        La8:
            r7.LJII(r10)
            goto L77
        Lac:
            r7.e = r5
            r7.f = r5
            goto L77
        Lb1:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ACTION_DOWN viewDragState="
            r1.append(r0)
            int r0 = r7.q
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C109X.LIZLLL(r2, r0)
            int r0 = r7.q
            if (r0 == r4) goto Ld1
            r7.e = r5
            r7.f = r5
            r7.LJI()
        Ld1:
            float r0 = r10.getX()
            r7.h = r0
            float r1 = r10.getY()
            r7.i = r1
            float r0 = r7.h
            r7.j = r0
            r7.k = r1
            goto L77
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.PadMultiScreenBehavior.onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x010b  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout r10, android.view.View r11, android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.PadMultiScreenBehavior.onTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    public static boolean LJFF(View view, boolean z, int i, int i2, int i3, int i4) {
        int i5;
        if (view instanceof ViewGroup) {
            int scrollX = view.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
                int i6 = i3 + scrollX;
                if (i6 >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() && i6 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight() && (i5 = i4 + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() && i5 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom()) {
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    if (LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, true, i, i2, i6 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft(), i5 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop())) {
                        return true;
                    }
                }
            }
        }
        if (z && view.canScrollHorizontally(-i)) {
            return true;
        }
        return false;
    }
}
