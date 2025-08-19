package com.bytedance.android.shopping.orderlist.list.container;

import X.C0E0N;
import X.C0E1G;
import X.InterfaceC360590DyA;
import X.InterfaceC361880E0p;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.common.yata.abilities.OrderCommonYataPageCallbackImpl;
import com.bytedance.android.shopping.orderlist.list.slice.elements.tab.OrderListTabLayout;
import com.bytedance.android.shopping.orderlist.list.tracker.OrderListTracker;
import com.bytedance.android.shopping.orderlist.list.viewmodel.OrderListViewModel;
import com.bytedance.android.shopping.orderlist.list.widget.linkedlist.OrderListLinkedScrollView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS29S1201000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS63S0001000_4;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderListRefreshHelper implements InterfaceC361880E0p {
    public final OrderListFragment LIZ;
    public final OrderListViewModel LIZIZ;
    public final YaTaInstance LIZJ;
    public final OrderListLinkedScrollView LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final List<C0E1G> LJI;
    public final List<InterfaceC360590DyA> LJII;
    public OrderListTabLayout LJIIIIZZ;

    public final void LJ() {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListRefreshHelper", AFLambdaS303S0000000_7.get$arr$(538));
        this.LJFF = false;
    }

    public final void LJI() {
        OrderCommonErrorMonitorKt.LIZJ(this.LIZIZ.c, "OrderListRefreshHelper-showGULByLoadMore", new ALambdaS838S0100000_7(this, 851));
    }

    @Override // X.InterfaceC361880E0p
    public final OrderCommonYataPageCallbackImpl LIZ() {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListRefreshHelper", AFLambdaS303S0000000_7.get$arr$(541));
        return (OrderCommonYataPageCallbackImpl) ((C0E0N) this.LIZ.o.getValue()).LJI.getValue();
    }

    @Override // X.InterfaceC361880E0p
    public final boolean LIZIZ() {
        Object objLJIIIIZZ;
        YaTaInstance yaTaInstance = this.LIZJ;
        if (yaTaInstance != null) {
            objLJIIIIZZ = yaTaInstance.LJIIIIZZ("has_more");
            if (objLJIIIIZZ == null) {
            }
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZJ("OrderListRefreshHelper", new ALambdaS838S0100000_7(objLJIIIIZZ, 846));
            return Intrinsics.areEqual(objLJIIIIZZ, Boolean.TRUE);
        }
        objLJIIIIZZ = null;
        OrderCommonErrorMonitorKt.LIZ(this.LIZIZ.c, "GLOBAL_DATA_ERROR", "OrderListRefreshHelper-needLoadMore: hasMore is null", MapsKt__MapsKt.emptyMap());
        Lazy lazy2 = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListRefreshHelper", new ALambdaS838S0100000_7(objLJIIIIZZ, 846));
        return Intrinsics.areEqual(objLJIIIIZZ, Boolean.TRUE);
    }

    @Override // X.InterfaceC361880E0p
    public final void LIZJ(OrderListRequestType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        OrderCommonErrorMonitorKt.LIZJ(this.LIZIZ.c, "OrderListRefreshHelper-doRequest", new ALambdaS532S0200000_7(this, type, 162));
    }

    public final void LJFF(int i) {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListRefreshHelper", new ALambdaS63S0001000_4(i, 7));
        OrderListFragment orderListFragment = this.LIZ;
        OrderListRequestType orderListRequestType = OrderListRequestType.CLICK_TAB_REQUEST;
        orderListFragment.getClass();
        Intrinsics.checkNotNullParameter(orderListRequestType, "<set-?>");
        orderListFragment.q = orderListRequestType;
        OrderCommonErrorMonitorKt.LIZJ(this.LIZIZ.c, "OrderListRefreshHelper-changeTabInner", new ALambdaS29S1201000_7(this, OrderListTracker.ChangeTabType.CLICK, i, "clickChangeTab", 1));
    }

    @Override // X.InterfaceC361880E0p
    public final void LIZLLL(OrderListRequestType type, DownLinkDataResponse downLinkDataResponse, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(downLinkDataResponse, "downLinkDataResponse");
        OrderCommonErrorMonitorKt.LIZJ(this.LIZIZ.c, "OrderListRefreshHelper-doRefreshYataUI", new ALambdaS128S0400000_7(downLinkDataResponse, (DownLinkDataResponse) type, (OrderListRequestType) this, (OrderListRefreshHelper) function0, (Function0<Unit>) 26));
    }

    public OrderListRefreshHelper(OrderListFragment fragment, OrderListViewModel viewModel, YaTaInstance yaTaInstance, OrderListLinkedScrollView linkedScrollView, OrderListStickyController stickyController) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(linkedScrollView, "linkedScrollView");
        Intrinsics.checkNotNullParameter(stickyController, "stickyController");
        this.LIZ = fragment;
        this.LIZIZ = viewModel;
        this.LIZJ = yaTaInstance;
        this.LIZLLL = linkedScrollView;
        this.LJ = true;
        this.LJI = new ArrayList();
        this.LJII = new ArrayList();
    }
}
