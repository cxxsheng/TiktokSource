package com.bytedance.android.shopping.orderlist.list.widget.horizontalpull;

import X.C0E26;
import X.C0E2G;
import X.C0E2M;
import X.C0E2Q;
import X.C357840Dtj;
import X.C359520DwR;
import X.C361670Dzu;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import com.bytedance.android.ec.core.utils.AnimatorUtilsKt;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.common.widgets.touch.TouchHelper;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import com.bytedance.android.shopping.orderlist.list.container.OrderListRefreshHelper;
import com.bytedance.android.shopping.orderlist.list.viewmodel.OrderListViewModel;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PageHorizontalPullLayout extends C0E2G {
    public OrderListFragment e;
    public OrderListRefreshHelper f;
    public OrderListViewModel g;
    public float h;
    public float i;
    public float j;
    public final int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Integer f7210m;
    public ValueAnimator n;
    public C0E2M o;
    public final VelocityTracker p;
    public final int q;
    public final TouchHelper r;

    public final void LIZLLL() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            ValueAnimator valueAnimator2 = this.n;
            if (valueAnimator2 != null) {
                AnimatorUtilsKt.doOnEnd(valueAnimator2, new ALambdaS891S0100000_7(this, 438));
                return;
            }
            return;
        }
        LJ();
    }

    public final void LJ() {
        Iterator<Map.Entry<View, C0E2Q>> it = getChildViews().entrySet().iterator();
        while (it.hasNext()) {
            it.next().getKey().setX(r0.getValue().LIZ);
        }
        this.h = 0.0f;
        this.i = 0.0f;
    }

    public final void setEasyPullListener(C0E2M c0e2m) {
        this.o = c0e2m;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        C359520DwR.LIZIZ(ev, this);
        if (this.l) {
            return true;
        }
        this.r.LIZ(ev, null);
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ("PageHorizontalPullLayout", new ALambdaS838S0100000_7(ev, 884));
        return super.dispatchTouchEvent(ev);
    }

    public final boolean LIZJ(Integer num) {
        Boolean boolValueOf;
        C361670Dzu c361670Dzu;
        C0E26 c0e26;
        C361670Dzu c361670Dzu2;
        C0E26 c0e262;
        OrderListViewModel orderListViewModel = this.g;
        Boolean boolValueOf2 = null;
        if (orderListViewModel != null && (c361670Dzu2 = orderListViewModel.b) != null && (c0e262 = c361670Dzu2.LJFF) != null) {
            boolValueOf = Boolean.valueOf(c0e262.LJI);
        } else {
            boolValueOf = null;
        }
        if (num != null && num.intValue() == 0 && (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) || boolValueOf == null)) {
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZ("PageHorizontalPullLayout", new ALambdaS835S0100000_4(boolValueOf, 53));
            return true;
        }
        OrderListViewModel orderListViewModel2 = this.g;
        if (orderListViewModel2 != null && (c361670Dzu = orderListViewModel2.b) != null && (c0e26 = c361670Dzu.LJFF) != null) {
            boolValueOf2 = Boolean.valueOf(c0e26.LJII);
        }
        if (num != null && num.intValue() == 2) {
            if (Intrinsics.areEqual(boolValueOf2, Boolean.TRUE) || boolValueOf2 == null) {
                Lazy lazy2 = OrderCommonLog.LIZ;
                OrderCommonLog.LIZ("PageHorizontalPullLayout", new ALambdaS835S0100000_4(boolValueOf2, 54));
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00da  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r9) throws java.lang.Exception {
        /*
            r8 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            int r0 = r9.getAction()
            r3 = 0
            java.lang.String r2 = "PageHorizontalPullLayout"
            if (r0 == 0) goto La2
            r6 = 2
            if (r0 != r6) goto La8
            com.bytedance.android.shopping.orderlist.common.widgets.touch.TouchHelper r0 = r8.r
            com.bytedance.android.shopping.orderlist.common.widgets.touch.TouchHelper$TouchIntent r1 = r0.LIZLLL
            com.bytedance.android.shopping.orderlist.common.widgets.touch.TouchHelper$TouchIntent r0 = com.bytedance.android.shopping.orderlist.common.widgets.touch.TouchHelper.TouchIntent.H_MOVING_RIGHT
            r7 = 1
            if (r1 != r0) goto L9f
            r0 = 1
        L1b:
            r5 = -1
            if (r0 == 0) goto L56
            android.graphics.Point r4 = new android.graphics.Point
            float r0 = r9.getRawX()
            int r1 = (int) r0
            float r0 = r9.getRawY()
            int r0 = (int) r0
            r4.<init>(r1, r0)
            android.view.View r0 = X.C359520DwR.LIZ(r5, r4, r8)
            if (r0 != 0) goto L56
            boolean r4 = r8.LIZ()
            if (r4 == 0) goto L3f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r8.f7210m = r0
        L3f:
            kotlin.Lazy r0 = com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog.LIZ
            kotlin.jvm.internal.ALambdaS56S0010000_7 r1 = new kotlin.jvm.internal.ALambdaS56S0010000_7
            r0 = 3
            r1.<init>(r4, r0)
            com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog.LIZ(r2, r1)
            r3 = r4
        L4b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto Lda
            boolean r5 = r0.booleanValue()
            goto Lb6
        L56:
            com.bytedance.android.shopping.orderlist.common.widgets.touch.TouchHelper r0 = r8.r
            com.bytedance.android.shopping.orderlist.common.widgets.touch.TouchHelper$TouchIntent r1 = r0.LIZLLL
            com.bytedance.android.shopping.orderlist.common.widgets.touch.TouchHelper$TouchIntent r0 = com.bytedance.android.shopping.orderlist.common.widgets.touch.TouchHelper.TouchIntent.H_MOVING_LEFT
            if (r1 != r0) goto L8b
            android.graphics.Point r4 = new android.graphics.Point
            float r0 = r9.getRawX()
            int r1 = (int) r0
            float r0 = r9.getRawY()
            int r0 = (int) r0
            r4.<init>(r1, r0)
            android.view.View r0 = X.C359520DwR.LIZ(r7, r4, r8)
            if (r0 != 0) goto L8b
            boolean r3 = r8.LIZIZ()
            if (r3 == 0) goto L7f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            r8.f7210m = r0
        L7f:
            kotlin.Lazy r0 = com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog.LIZ
            kotlin.jvm.internal.ALambdaS56S0010000_7 r1 = new kotlin.jvm.internal.ALambdaS56S0010000_7
            r0 = 4
            r1.<init>(r3, r0)
            com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog.LIZ(r2, r1)
            goto L4b
        L8b:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r8.f7210m = r0
            kotlin.Lazy r0 = com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog.LIZ
            r0 = 596(0x254, float:8.35E-43)
            kotlin.jvm.internal.AFLambdaS303S0000000_7 r0 = kotlin.jvm.internal.AFLambdaS303S0000000_7.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS303S0000000_7 r0 = (kotlin.jvm.internal.AFLambdaS303S0000000_7) r0
            com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog.LIZ(r2, r0)
            goto L4b
        L9f:
            r0 = 0
            goto L1b
        La2:
            float r0 = r9.getX()
            r8.j = r0
        La8:
            kotlin.Lazy r0 = com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog.LIZ
            r0 = 597(0x255, float:8.37E-43)
            kotlin.jvm.internal.AFLambdaS303S0000000_7 r0 = kotlin.jvm.internal.AFLambdaS303S0000000_7.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS303S0000000_7 r0 = (kotlin.jvm.internal.AFLambdaS303S0000000_7) r0
            com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog.LIZ(r2, r0)
            goto L4b
        Lb6:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lcd
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lcd
            if (r0 == 0) goto Ld9
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lcd
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lcd
            if (r0 == 0) goto Ld9
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)     // Catch: java.lang.Exception -> Lcd
            defpackage.v2.LIZIZ(r5, r9, r8)     // Catch: java.lang.Exception -> Lcd
            return r5
        Lcd:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.ord1.lis.w.horizontalpull.PageHorizontalPullLayout"
            java.lang.String r0 = "com_bytedance_android_shopping_orderlist_list_widget_horizontalpull_PageHorizontalPullLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Ld9:
            return r5
        Lda:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.orderlist.list.widget.horizontalpull.PageHorizontalPullLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0153  */
    @Override // X.C0E2G, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.orderlist.list.widget.horizontalpull.PageHorizontalPullLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageHorizontalPullLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = C357840Dtj.LIZIZ(90);
        this.f7210m = -1;
        this.p = VelocityTracker.obtain();
        this.q = (int) (context.getResources().getDisplayMetrics().density * 400.0f);
        this.r = new TouchHelper(context);
    }
}
