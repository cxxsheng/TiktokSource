package com.ss.android.ugc.aweme.feed.screenshot_panel.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SlidableLinearLayout extends LinearLayout {
    public boolean a;
    public boolean b;
    public int c;
    public int d;
    public int e;
    public PopupWindow f;
    public boolean g;
    public int h;
    public int i;
    public int j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10077m;
    public Function0<Unit> n;

    public final PopupWindow getPopupWindow() {
        return this.f;
    }

    public final int getScreenWidth() {
        return this.j;
    }

    public final boolean getShowOnLeft() {
        return this.g;
    }

    public final int getShowX() {
        return this.h;
    }

    public final int getShowY() {
        return this.i;
    }

    public final ValueAnimator getDismissAnimator() {
        Object value = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ValueAnimator) value;
    }

    public final ValueAnimator getResetAnimator() {
        Object value = this.f10077m.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ValueAnimator) value;
    }

    public final VelocityTracker getTracker() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (VelocityTracker) value;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getTracker().recycle();
    }

    public final void setPopupWindow(PopupWindow popupWindow) {
        this.f = popupWindow;
    }

    public final void setScreenWidth(int i) {
        this.j = i;
    }

    public final void setShowOnLeft(boolean z) {
        this.g = z;
    }

    public final void setShowX(int i) {
        this.h = i;
    }

    public final void setShowY(int i) {
        this.i = i;
    }

    public final void setDismissListener(Function0<Unit> dismissListener) {
        Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
        this.n = dismissListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            r3 = 0
            if (r7 == 0) goto L14
            int r1 = r7.getAction()
            if (r1 == 0) goto L3c
            r2 = 1
            if (r1 == r2) goto L39
            r0 = 2
            if (r1 == r0) goto L1f
            r0 = 3
            if (r1 == r0) goto L39
        L12:
            boolean r3 = r6.a
        L14:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto L70
            boolean r5 = r0.booleanValue()
            goto L4c
        L1f:
            float r0 = r7.getX()
            int r1 = (int) r0
            int r0 = r6.d
            int r1 = r1 - r0
            int r1 = java.lang.Math.abs(r1)
            int r0 = r6.c
            if (r1 < r0) goto L12
            float r0 = r7.getX()
            int r0 = (int) r0
            r6.d = r0
            r6.a = r2
            goto L12
        L39:
            r6.a = r3
            goto L12
        L3c:
            r6.a = r3
            float r0 = r7.getX()
            int r0 = (int) r0
            r6.d = r0
            boolean r0 = super.onInterceptTouchEvent(r7)
            r6.a = r0
            goto L12
        L4c:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L63
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L63
            if (r0 == 0) goto L6f
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L63
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L63
            if (r0 == 0) goto L6f
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> L63
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L63
            return r5
        L63:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.scr7.ui.SlidableLinearLayout"
            java.lang.String r0 = "com_ss_android_ugc_aweme_feed_screenshot_panel_ui_SlidableLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L6f:
            return r5
        L70:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.screenshot_panel.ui.SlidableLinearLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0114  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.screenshot_panel.ui.SlidableLinearLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlidableLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = true;
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(353));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 289));
        this.f10077m = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 290));
        this.c = ViewConfiguration.get(context).getScaledTouchSlop();
    }
}
