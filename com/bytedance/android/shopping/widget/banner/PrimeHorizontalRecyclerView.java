package com.bytedance.android.shopping.widget.banner;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PrimeHorizontalRecyclerView extends RecyclerView {
    public Function0<Unit> a;
    public final int b;
    public float c;
    public float d;
    public boolean e;

    public final Function0<Unit> getTouchCallback() {
        return this.a;
    }

    public final void setTouchCallback(Function0<Unit> function0) {
        this.a = function0;
    }

    public final void LJIJJLI(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 2) {
                float fAbs = Math.abs(motionEvent.getX() - this.c);
                float fAbs2 = Math.abs(motionEvent.getY() - this.d);
                int i = this.b;
                if (fAbs >= i || fAbs2 >= i) {
                    this.e = true;
                    double d = fAbs2;
                    if (Math.sqrt((d * d) + (fAbs * fAbs)) > fAbs * 2) {
                        getParent().requestDisallowInterceptTouchEvent(false);
                        setNestedScrollingEnabled(true);
                        return;
                    } else {
                        Function0<Unit> function0 = this.a;
                        if (function0 == null) {
                            return;
                        }
                        function0.invoke();
                        return;
                    }
                }
                return;
            }
            return;
        }
        this.c = motionEvent.getX();
        this.d = motionEvent.getY();
        getParent().requestDisallowInterceptTouchEvent(true);
        setNestedScrollingEnabled(false);
        this.e = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0050  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r1 = r7.getActionMasked()
            r0 = 1
            if (r1 == r0) goto L29
            int r1 = r7.getActionMasked()
            r0 = 3
            if (r1 == r0) goto L29
            boolean r0 = r6.e
            if (r0 != 0) goto L2c
            r6.LJIJJLI(r7)
            boolean r0 = super.onInterceptTouchEvent(r7)
        L1e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L50
            boolean r5 = r0.booleanValue()
            goto L31
        L29:
            r0 = 0
            r6.e = r0
        L2c:
            boolean r0 = super.onInterceptTouchEvent(r7)
            goto L1e
        L31:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L43
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L43
            if (r0 == 0) goto L4f
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L43
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L43
            if (r0 == 0) goto L4f
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L43
            return r5
        L43:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.w.ban.PrimeHorizontalRecyclerView"
            java.lang.String r0 = "com_bytedance_android_shopping_widget_banner_PrimeHorizontalRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L4f:
            return r5
        L50:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.widget.banner.PrimeHorizontalRecyclerView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0050  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r1 = r7.getActionMasked()
            r0 = 1
            if (r1 == r0) goto L29
            int r1 = r7.getActionMasked()
            r0 = 3
            if (r1 == r0) goto L29
            boolean r0 = r6.e
            if (r0 != 0) goto L2c
            r6.LJIJJLI(r7)
            boolean r0 = super.onTouchEvent(r7)
        L1e:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L50
            boolean r5 = r0.booleanValue()
            goto L31
        L29:
            r0 = 0
            r6.e = r0
        L2c:
            boolean r0 = super.onTouchEvent(r7)
            goto L1e
        L31:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L43
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L43
            if (r0 == 0) goto L4f
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L43
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L43
            if (r0 == 0) goto L4f
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L43
            return r5
        L43:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.w.ban.PrimeHorizontalRecyclerView"
            java.lang.String r0 = "com_bytedance_android_shopping_widget_banner_PrimeHorizontalRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L4f:
            return r5
        L50:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.widget.banner.PrimeHorizontalRecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PrimeHorizontalRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrimeHorizontalRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = ViewConfiguration.get(context).getScaledTouchSlop();
    }
}
