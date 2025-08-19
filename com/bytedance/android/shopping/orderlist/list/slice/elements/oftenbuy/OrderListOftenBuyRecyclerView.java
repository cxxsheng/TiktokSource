package com.bytedance.android.shopping.orderlist.list.slice.elements.oftenbuy;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS117S0110000_1;
import kotlin.jvm.internal.ALambdaS53S0010000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class OrderListOftenBuyRecyclerView extends RecyclerView {
    public OrderListOftenBuyRecyclerView() {
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ("OrderListOftenBuyRecyclerView", new ALambdaS832S0100000_1(ev, 43));
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        OrderCommonLog.LIZ("OrderListOftenBuyRecyclerView", new ALambdaS53S0010000_1(zDispatchTouchEvent, 1));
        return zDispatchTouchEvent;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ("OrderListOftenBuyRecyclerView", new ALambdaS832S0100000_1(e, 44));
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(e);
        OrderCommonLog.LIZ("OrderListOftenBuyRecyclerView", new ALambdaS117S0110000_1(e, zOnInterceptTouchEvent, 4));
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, e, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sh.ord1.lis.sl.ele.oftenbuy.OrderListOftenBuyRecyclerView", "com_bytedance_android_shopping_orderlist_list_slice_elements_oftenbuy_OrderListOftenBuyRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ("OrderListOftenBuyRecyclerView", new ALambdaS832S0100000_1(e, 45));
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(e));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, e, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sh.ord1.lis.sl.ele.oftenbuy.OrderListOftenBuyRecyclerView", "com_bytedance_android_shopping_orderlist_list_slice_elements_oftenbuy_OrderListOftenBuyRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderListOftenBuyRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
