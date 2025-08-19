package com.bytedance.android.shopping.store.home;

import X.C357840Dtj;
import X.C363000E4x;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.android.ec.store.widget.ECOverScrollExpandBehavior;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public final class ECShopAppBarSnapBehavior extends ECOverScrollExpandBehavior {
    public final int a;
    public CoordinatorLayout b;
    public boolean c;
    public boolean d;
    public final boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    @Override // com.bytedance.android.ec.store.widget.ECOverScrollExpandBehavior
    public final void recover() {
        super.recover();
    }

    @Override // com.bytedance.android.ec.store.widget.ECOverScrollExpandBehavior
    public final int applyAdjust(int i) {
        return super.applyAdjust(i);
    }

    @Override // com.bytedance.android.ec.store.widget.ECOverScrollExpandBehavior
    public final void initOnce(View coordinator) {
        Intrinsics.checkNotNullParameter(coordinator, "coordinator");
        super.initOnce(coordinator);
        if (this.b == null) {
            CoordinatorLayout coordinatorLayout = null;
            if (coordinator instanceof CoordinatorLayout) {
                coordinatorLayout = (CoordinatorLayout) coordinator;
            }
            this.b = coordinatorLayout;
            boolean z = C363000E4x.LIZ(coordinator, AFLambdaS378S0000000_20.get$arr$(22)) instanceof AppBarLayout;
        }
    }

    @Override // com.bytedance.android.ec.store.widget.ECOverScrollExpandBehavior
    public final void adjustTarget(int i, int i2) {
        super.adjustTarget(i, i2);
    }

    @Override // com.bytedance.android.ec.store.widget.ControllableAppBarSnapBehavior
    public final boolean snapToBoundaryIfNeed(CoordinatorLayout coordinatorLayout, AppBarLayout abl) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(abl, "abl");
        currentOffset();
        if (this.c) {
            return true;
        }
        return super.snapToBoundaryIfNeed(coordinatorLayout, abl);
    }

    public ECShopAppBarSnapBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 16;
        C357840Dtj.LIZIZ(120);
        C357840Dtj.LIZIZ(150);
        C357840Dtj.LIZIZ(40);
        this.e = true;
        this.i = -1;
        this.k = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0081  */
    @Override // com.bytedance.android.ec.store.widget.ControllableAppBarSnapBehavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout r8, com.google.android.material.appbar.AppBarLayout r9, android.view.MotionEvent r10) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            r7 = this;
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "child"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            int r1 = r10.getActionMasked()
            r4 = 0
            r2 = 1
            if (r1 == r2) goto L81
            r0 = 2
            if (r1 == r0) goto L22
            r0 = 3
            if (r1 == r0) goto L81
        L1d:
            boolean r0 = super.onTouchEvent(r8, r9, r10)
            return r0
        L22:
            int r5 = r7.i
            if (r5 >= 0) goto L7a
            r5 = 0
        L27:
            float r0 = r10.getRawY()
            int r0 = (int) r0
            r7.i = r0
            int r0 = r7.j
            int r0 = r0 + r5
            r7.j = r0
            int r6 = r7.currentOffset()
            int r1 = r7.j
            int r0 = r7.getTouchSlop()
            if (r1 < r0) goto L1d
            int r1 = java.lang.Math.abs(r6)
            int r0 = java.lang.Math.abs(r4)
            if (r1 >= r0) goto L1d
            int r0 = java.lang.Math.abs(r6)
            float r3 = (float) r0
            int r0 = java.lang.Math.abs(r4)
            float r1 = (float) r0
            r0 = 1063675494(0x3f666666, float:0.9)
            float r1 = r1 * r0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L66
            int r1 = java.lang.Math.abs(r6)
            int r1 = r1 + r5
            int r0 = java.lang.Math.abs(r4)
            if (r1 < r0) goto L1d
        L66:
            boolean r0 = r8 instanceof X.C1388605Ov
            if (r0 == 0) goto L72
            r0 = r8
            X.05Ov r0 = (X.C1388605Ov) r0
            if (r0 == 0) goto L72
            r0.setTouchStoreInfoAreaSnapToheadEnable(r2)
        L72:
            int r0 = r7.getSnapToHeadHeight()
            r7.snapTo(r0, r8, r9)
            return r2
        L7a:
            float r0 = r10.getRawY()
            int r0 = (int) r0
            int r5 = r5 - r0
            goto L27
        L81:
            r0 = -1
            r7.i = r0
            r7.j = r4
            r7.currentOffset()
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.home.ECShopAppBarSnapBehavior.onTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout, com.google.android.material.appbar.AppBarLayout, android.view.MotionEvent):boolean");
    }

    @Override // com.bytedance.android.ec.store.widget.ECOverScrollExpandBehavior, com.bytedance.android.ec.store.widget.ControllableAppBarSnapBehavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final /* bridge */ /* synthetic */ void onStopNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
        onStopNestedScroll(coordinatorLayout, (CoordinatorLayout) view, view2, i);
    }

    @Override // com.bytedance.android.ec.store.widget.ECOverScrollExpandBehavior, com.bytedance.android.ec.store.widget.ControllableAppBarSnapBehavior, com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    public final void onStopNestedScroll(final CoordinatorLayout coordinatorLayout, final AppBarLayout abl, final View target, final int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(abl, "abl");
        Intrinsics.checkNotNullParameter(target, "target");
        this.f = false;
        this.g = false;
        int iCurrentOffset = currentOffset();
        if (this.d) {
            if (Math.abs(iCurrentOffset) < Math.abs(0) * 0.5d && Math.abs(iCurrentOffset) > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!this.c && z) {
                this.c = true;
                ValueAnimator duration = ValueAnimator.ofInt(iCurrentOffset, 0).setDuration(200L);
                duration.setInterpolator(new DecelerateInterpolator());
                duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.1CV6
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) throws NoSuchMethodException, SecurityException {
                        Integer num;
                        Object animatedValue = null;
                        if (valueAnimator != null) {
                            animatedValue = valueAnimator.getAnimatedValue();
                        }
                        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
                            this.a.snapTo(num.intValue(), coordinatorLayout, abl);
                        }
                    }
                });
                TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.1CV5
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) throws NoSuchMethodException, SecurityException {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.a.snapTo(0, coordinatorLayout, abl);
                        this.a.c = false;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.a.c = false;
                        ViewCompat.stopNestedScroll(target, i);
                    }
                });
                duration.start();
            }
        }
        if (this.d || this.k) {
            Math.abs(iCurrentOffset);
            Math.abs(0);
        }
        if (i == 0) {
            this.d = false;
            this.k = false;
            this.h = false;
        }
        super.onStopNestedScroll(coordinatorLayout, abl, target, i);
    }

    @Override // com.bytedance.android.ec.store.widget.ECOverScrollExpandBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final /* bridge */ /* synthetic */ boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, View view, View view2, float f, float f2) {
        return onNestedPreFling(coordinatorLayout, (AppBarLayout) view, view2, f, f2);
    }

    @Override // com.bytedance.android.ec.store.widget.ECOverScrollExpandBehavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, AppBarLayout child, View target, float f, float f2) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        return super.onNestedPreFling(coordinatorLayout, child, target, f, f2);
    }

    @Override // com.bytedance.android.ec.store.widget.ECOverScrollExpandBehavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final /* bridge */ /* synthetic */ void onNestedPreScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
        onNestedPreScroll(coordinatorLayout, (CoordinatorLayout) view, view2, i, i2, iArr, i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006b A[PHI: r5
      0x006b: PHI (r5v3 boolean) = (r5v1 boolean), (r5v1 boolean), (r5v4 boolean) binds: [B:27:0x0054, B:28:0x0056, B:37:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.ec.store.widget.ECOverScrollExpandBehavior, com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onNestedPreScroll(androidx.coordinatorlayout.widget.CoordinatorLayout r7, com.google.android.material.appbar.AppBarLayout r8, android.view.View r9, int r10, int r11, int[] r12, int r13) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            r6 = this;
            java.lang.String r0 = "coordinatorLayout"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "child"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "target"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "consumed"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r3 = 1
            if (r13 != 0) goto L1d
            boolean r0 = r6.h
            if (r0 != 0) goto L1d
            r6.h = r3
        L1d:
            int r2 = r6.currentOffset()
            r4 = 0
            if (r11 <= 0) goto L32
            int r1 = java.lang.Math.abs(r2)
            int r0 = java.lang.Math.abs(r4)
            if (r1 != r0) goto L32
            boolean r0 = r6.f
            if (r0 != 0) goto L67
        L32:
            java.lang.Math.abs(r2)
            if (r11 >= 0) goto L67
            int r1 = java.lang.Math.abs(r11)
            int r0 = r6.a
            if (r1 <= r0) goto L43
            if (r13 != 0) goto L43
            r6.d = r3
        L43:
            if (r2 != 0) goto L67
            if (r13 != 0) goto L67
            boolean r0 = r6.g
            if (r0 == 0) goto L67
            boolean r0 = r6.isExpand()
            if (r0 != 0) goto L67
            r5 = 1
        L52:
            int r0 = r2 - r11
            if (r0 < 0) goto L6b
            if (r13 != r3) goto L6b
            r1 = 1
        L59:
            boolean r0 = r6.c
            if (r0 != 0) goto L6d
            if (r5 != 0) goto L61
            if (r1 == 0) goto L6d
        L61:
            r12[r3] = r11
            androidx.core.view.ViewCompat.stopNestedScroll(r9, r13)
            return
        L67:
            r5 = 0
            if (r11 >= 0) goto L6b
            goto L52
        L6b:
            r1 = 0
            goto L59
        L6d:
            if (r11 <= 0) goto L93
            boolean r0 = r6.e
            if (r0 != 0) goto L93
            int r1 = r6.getTopAndBottomOffset()
            int r1 = r1 - r11
            int r0 = r6.getSnapToHeadHeight()
            if (r1 > r0) goto L93
            int r0 = r6.getSnapToHeadHeight()
            int r1 = r2 - r0
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r11, r4)
            int r0 = kotlin.ranges.RangesKt.coerceAtMost(r0, r1)
            int r2 = r2 - r0
            r6.snapTo(r2, r7, r8)
            r12[r3] = r0
            return
        L93:
            r6.f = r3
            r6.g = r3
            super.onNestedPreScroll(r7, r8, r9, r10, r11, r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.home.ECShopAppBarSnapBehavior.onNestedPreScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, com.google.android.material.appbar.AppBarLayout, android.view.View, int, int, int[], int):void");
    }

    @Override // com.bytedance.android.ec.store.widget.ControllableAppBarSnapBehavior, com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    public final void onNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout child, View target, int i, int i2, int i3, int i4, int i5) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (i4 < 0 && !canScrollVertically(target) && i5 == 1 && Math.abs(currentOffset()) <= Math.abs(0)) {
            ViewCompat.stopNestedScroll(target, i5);
        } else {
            super.onNestedScroll(coordinatorLayout, child, target, i, i2, i3, i4, i5);
        }
    }
}
