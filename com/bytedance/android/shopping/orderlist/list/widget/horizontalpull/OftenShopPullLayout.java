package com.bytedance.android.shopping.orderlist.list.widget.horizontalpull;

import X.C0E2G;
import X.C0E2P;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.common.widgets.touch.TouchHelper;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OftenShopPullLayout extends C0E2G {
    public float e;
    public float f;
    public float g;
    public boolean h;
    public Integer i;
    public C0E2P j;
    public final TouchHelper k;

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return true;
    }

    public final void setEasyPullListener(C0E2P c0e2p) {
        this.j = c0e2p;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        boolean z;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.h) {
            return true;
        }
        this.k.LIZ(ev, null);
        TouchHelper.TouchIntent touchIntent = this.k.LIZLLL;
        if (touchIntent == TouchHelper.TouchIntent.DOWN_STATE) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (touchIntent != TouchHelper.TouchIntent.V_MOVING_DOWN && touchIntent != TouchHelper.TouchIntent.V_MOVING_UP) {
            if ((touchIntent == TouchHelper.TouchIntent.H_MOVING_LEFT || touchIntent == TouchHelper.TouchIntent.H_MOVING_RIGHT) && LIZ()) {
                Lazy lazy = OrderCommonLog.LIZ;
                OrderCommonLog.LIZ("OftenShopPullLayout", AFLambdaS303S0000000_7.get$arr$(591));
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        } else {
            Lazy lazy2 = OrderCommonLog.LIZ;
            OrderCommonLog.LIZ("OftenShopPullLayout", AFLambdaS303S0000000_7.get$arr$(590));
            getParent().requestDisallowInterceptTouchEvent(false);
        }
        Lazy lazy3 = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ("OftenShopPullLayout", new ALambdaS838S0100000_7(ev, 880));
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a9  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) throws java.lang.Exception {
        /*
            r6 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            kotlin.Lazy r0 = com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog.LIZ
            kotlin.jvm.internal.ALambdaS838S0100000_7 r1 = new kotlin.jvm.internal.ALambdaS838S0100000_7
            r0 = 881(0x371, float:1.235E-42)
            r1.<init>(r7, r0)
            java.lang.String r3 = "OftenShopPullLayout"
            com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog.LIZ(r3, r1)
            int r0 = r7.getAction()
            r4 = 0
            if (r0 == 0) goto L73
            r2 = 2
            if (r0 != r2) goto L79
            com.bytedance.android.shopping.orderlist.common.widgets.touch.TouchHelper r0 = r6.k
            com.bytedance.android.shopping.orderlist.common.widgets.touch.TouchHelper$TouchIntent r1 = r0.LIZLLL
            com.bytedance.android.shopping.orderlist.common.widgets.touch.TouchHelper$TouchIntent r0 = com.bytedance.android.shopping.orderlist.common.widgets.touch.TouchHelper.TouchIntent.H_MOVING_RIGHT
            if (r1 != r0) goto L46
            boolean r2 = r6.LIZ()
            if (r2 == 0) goto L31
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r6.i = r0
        L31:
            kotlin.jvm.internal.ALambdaS56S0010000_7 r1 = new kotlin.jvm.internal.ALambdaS56S0010000_7
            r0 = 1
            r1.<init>(r2, r0)
            com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog.LIZ(r3, r1)
            r4 = r2
        L3b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            if (r0 == 0) goto La9
            boolean r5 = r0.booleanValue()
            goto L85
        L46:
            com.bytedance.android.shopping.orderlist.common.widgets.touch.TouchHelper$TouchIntent r0 = com.bytedance.android.shopping.orderlist.common.widgets.touch.TouchHelper.TouchIntent.H_MOVING_LEFT
            if (r1 != r0) goto L60
            boolean r4 = r6.LIZIZ()
            if (r4 == 0) goto L56
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r6.i = r0
        L56:
            kotlin.jvm.internal.ALambdaS56S0010000_7 r1 = new kotlin.jvm.internal.ALambdaS56S0010000_7
            r0 = 2
            r1.<init>(r4, r0)
            com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog.LIZ(r3, r1)
            goto L3b
        L60:
            r0 = -1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6.i = r0
            r0 = 593(0x251, float:8.31E-43)
            kotlin.jvm.internal.AFLambdaS303S0000000_7 r0 = kotlin.jvm.internal.AFLambdaS303S0000000_7.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS303S0000000_7 r0 = (kotlin.jvm.internal.AFLambdaS303S0000000_7) r0
            com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog.LIZ(r3, r0)
            goto L3b
        L73:
            float r0 = r7.getX()
            r6.g = r0
        L79:
            r0 = 594(0x252, float:8.32E-43)
            kotlin.jvm.internal.AFLambdaS303S0000000_7 r0 = kotlin.jvm.internal.AFLambdaS303S0000000_7.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS303S0000000_7 r0 = (kotlin.jvm.internal.AFLambdaS303S0000000_7) r0
            com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog.LIZ(r3, r0)
            goto L3b
        L85:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L9c
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L9c
            if (r0 == 0) goto La8
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L9c
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L9c
            if (r0 == 0) goto La8
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> L9c
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L9c
            return r5
        L9c:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.ord1.lis.w.horizontalpull.OftenShopPullLayout"
            java.lang.String r0 = "com_bytedance_android_shopping_orderlist_list_widget_horizontalpull_OftenShopPullLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        La8:
            return r5
        La9:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.orderlist.list.widget.horizontalpull.OftenShopPullLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0144  */
    @Override // X.C0E2G, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.orderlist.list.widget.horizontalpull.OftenShopPullLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OftenShopPullLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = -1;
        this.k = new TouchHelper(context);
    }
}
