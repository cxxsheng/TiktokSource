package com.bytedance.android.shopping.orderlist.search.container;

import X.AbstractC361840E0l;
import android.view.View;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.common.widgets.state.OrderCommonBallLoadingView;
import com.bytedance.android.shopping.orderlist.common.widgets.state.OrderCommonHeadBarView;
import com.bytedance.android.shopping.orderlist.common.widgets.state.OrderCommonMaskView;
import com.bytedance.android.shopping.orderlist.common.widgets.state.OrderCommonShopSkeletonLoadingView;
import com.bytedance.android.shopping.orderlist.search.widget.linkedlist.OrderSearchResultLinkedScrollView;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderSearchResultStateController extends AbstractC361840E0l {
    public final OrderSearchResultActivity LJII;

    public final void LJ() {
        OrderCommonErrorMonitorKt.LIZJ(this.LJII.j4().d, "OrderListStateController-showUpScreenSuccess", new ALambdaS838S0100000_7(this, 914));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderSearchResultStateController(OrderSearchResultActivity activity, OrderSearchResultLinkedScrollView linkedScrollView, OrderCommonHeadBarView headBarView, View headMakeUpView, OrderCommonShopSkeletonLoadingView shopSkeletonLoadingView, OrderCommonBallLoadingView ballLoadingView, OrderCommonMaskView maskView) {
        super(linkedScrollView, headBarView, headMakeUpView, shopSkeletonLoadingView, ballLoadingView, maskView);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(linkedScrollView, "linkedScrollView");
        Intrinsics.checkNotNullParameter(headBarView, "headBarView");
        Intrinsics.checkNotNullParameter(headMakeUpView, "headMakeUpView");
        Intrinsics.checkNotNullParameter(shopSkeletonLoadingView, "shopSkeletonLoadingView");
        Intrinsics.checkNotNullParameter(ballLoadingView, "ballLoadingView");
        Intrinsics.checkNotNullParameter(maskView, "maskView");
        this.LJII = activity;
    }
}
