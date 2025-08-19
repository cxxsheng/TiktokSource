package com.ss.android.ugc.aweme.search.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.core.view.NestedScrollingChild3;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class NestedFrameLayout extends FrameLayout implements NestedScrollingChild3, NestedScrollingParent3 {
    public final int a;
    public NestedScrollingParentHelper b;
    public NestedScrollingChildHelper c;
    public boolean d;
    public int e;
    public float f;
    public final int[] g;
    public final int[] h;

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        return true;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final void stopNestedScroll() {
        getScrollingChildHelper().stopNestedScroll();
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return getScrollingParentHelper().getNestedScrollAxes();
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().isNestedScrollingEnabled();
    }

    private final NestedScrollingChildHelper getScrollingChildHelper() {
        if (this.c == null) {
            this.c = new NestedScrollingChildHelper(this);
        }
        NestedScrollingChildHelper nestedScrollingChildHelper = this.c;
        Intrinsics.checkNotNull(nestedScrollingChildHelper);
        return nestedScrollingChildHelper;
    }

    private final NestedScrollingParentHelper getScrollingParentHelper() {
        if (this.b == null) {
            this.b = new NestedScrollingParentHelper(this);
        }
        NestedScrollingParentHelper nestedScrollingParentHelper = this.b;
        Intrinsics.checkNotNull(nestedScrollingParentHelper);
        return nestedScrollingParentHelper;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void setNestedScrollingEnabled(boolean z) {
        getScrollingChildHelper().setNestedScrollingEnabled(z);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean hasNestedScrollingParent(int i) {
        return getScrollingChildHelper().hasNestedScrollingParent(i);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final void stopNestedScroll(int i) {
        getScrollingChildHelper().stopNestedScroll(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008c  */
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
            int r5 = r7.getAction()
            r4 = 2
            r2 = 0
            if (r5 == 0) goto L5b
            r1 = -1
            r3 = 1
            if (r5 == r3) goto L53
            if (r5 == r4) goto L23
            r0 = 3
            if (r5 == r0) goto L53
        L16:
            boolean r2 = r6.d
        L18:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto L8c
            boolean r5 = r0.booleanValue()
            goto L6d
        L23:
            int r0 = r6.e
            if (r0 == r1) goto L18
            int r0 = r7.findPointerIndex(r0)
            float r2 = r7.getY(r0)
            float r0 = r6.f
            float r0 = r2 - r0
            float r1 = java.lang.Math.abs(r0)
            int r0 = r6.a
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L16
            int r0 = r6.getNestedScrollAxes()
            r4 = r4 & r0
            if (r4 != 0) goto L16
            r6.d = r3
            r6.f = r2
            android.view.ViewParent r0 = r6.getParent()
            if (r0 == 0) goto L16
            r0.requestDisallowInterceptTouchEvent(r3)
            goto L16
        L53:
            r6.e = r1
            r6.d = r2
            r6.stopNestedScroll()
            goto L16
        L5b:
            float r0 = r7.getY()
            r6.f = r0
            int r0 = r7.getPointerId(r2)
            r6.e = r0
            r6.d = r2
            r6.startNestedScroll(r4, r2)
            goto L16
        L6d:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L7f
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L7f
            if (r0 == 0) goto L8b
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L7f
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L7f
            if (r0 == 0) goto L8b
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L7f
            return r5
        L7f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sea.com.v.NestedFrameLayout"
            java.lang.String r0 = "com_ss_android_ugc_aweme_search_common_view_NestedFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L8b:
            return r5
        L8c:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.view.NestedFrameLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 196
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.view.NestedFrameLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View target, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
        getScrollingParentHelper().onStopNestedScroll(target, i);
        stopNestedScroll(i);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean startNestedScroll(int i, int i2) {
        return getScrollingChildHelper().startNestedScroll(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setNestedScrollingEnabled(true);
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.e = -1;
        this.g = new int[2];
        this.h = new int[2];
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        getScrollingParentHelper().onNestedScrollAccepted(child, target, i, i2);
        startNestedScroll(2, i2);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return getScrollingChildHelper().dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        dispatchNestedPreScroll(i, i2, consumed, null, i3);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return getScrollingChildHelper().dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(target, "target");
        getScrollingChildHelper().dispatchNestedScroll(i, i2, i3, i4, null, i5);
    }

    @Override // androidx.core.view.NestedScrollingChild3
    public final void dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] consumed) {
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        getScrollingChildHelper().dispatchNestedScroll(i, i2, i3, i4, iArr, i5, consumed);
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5, int[] consumed) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        getScrollingChildHelper().dispatchNestedScroll(i, i2, i3, i4, null, i5, consumed);
    }
}
