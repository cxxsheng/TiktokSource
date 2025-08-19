package com.bytedance.android.shopping.orderlist.common.widgets.state;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.orderlist.common.utils.InflaterPriority;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonViewUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class OrderCommonShopSkeletonLoadingView extends ConstraintLayout {
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ord1.com.wid.sta3.OrderCommonShopSkeletonLoadingView", "com_bytedance_android_shopping_orderlist_common_widgets_state_OrderCommonShopSkeletonLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OrderCommonShopSkeletonLoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderCommonShopSkeletonLoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        OrderCommonViewUtils.LIZIZ(InflaterPriority.CONTEXT_ORIGIN_ASYNC, "OrderCommonOrderSkeletonLoadingView", context, R.layout.__res_0x7f0d2763, this);
    }
}
