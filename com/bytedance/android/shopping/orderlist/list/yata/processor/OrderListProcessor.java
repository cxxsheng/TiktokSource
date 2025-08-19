package com.bytedance.android.shopping.orderlist.list.yata.processor;

import X.AbstractC362200E1v;
import X.C0E6Y;
import X.C357680DtT;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import com.bytedance.android.shopping.orderlist.list.viewmodel.OrderListViewModel;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderListProcessor extends AbstractC362200E1v {
    public final OrderListFragment LIZ;
    public final OrderListViewModel LIZIZ;

    @Override // X.AbstractC362200E1v
    public final void LIZIZ(C357680DtT modifier) {
        String strLJIJ;
        boolean z;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        C0E6Y c0e6y = modifier.LIZ;
        if (c0e6y != null) {
            strLJIJ = c0e6y.LJIJ();
        } else {
            strLJIJ = null;
        }
        if (Intrinsics.areEqual(strLJIJ, "newer_coupon")) {
            z = true;
        } else {
            if (Intrinsics.areEqual(strLJIJ, "order_list_tabbar")) {
                OrderCommonErrorMonitorKt.LIZJ(this.LIZIZ.c, "OrderListProcessor-order_list_tabbar", new ALambdaS838S0100000_7(modifier, 892));
            }
            z = false;
        }
        this.LIZ.zV().b.LIZLLL = z;
    }

    public OrderListProcessor(OrderListFragment fragment, OrderListViewModel viewModel) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = fragment;
        this.LIZIZ = viewModel;
    }
}
