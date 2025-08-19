package com.bytedance.android.shopping.orderlist.search.container;

import X.C0E0K;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.common.yata.abilities.OrderCommonYataPageCallbackImpl;
import com.bytedance.android.shopping.orderlist.search.viewmodel.OrderSearchResultViewModel;
import com.bytedance.android.shopping.orderlist.search.widget.linkedlist.OrderSearchResultLinkedScrollView;
import com.bytedance.android.shopping.orderlist.search.yata.ability.OrderSearchResultDefaultAbilityProvider;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderSearchResultRefreshHelper implements C0E0K {
    public final OrderSearchResultActivity LIZ;
    public final OrderSearchResultViewModel LIZIZ;
    public final YaTaInstance LIZJ;
    public final OrderSearchResultLinkedScrollView LIZLLL;
    public boolean LJ;

    @Override // X.C0E0K
    public final void LJIIIIZZ() {
        this.LJ = true;
        LJFF();
    }

    @Override // X.C0E0K
    public final void LJ() {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderSearchResultRefreshHelper", AFLambdaS303S0000000_7.get$arr$(626));
    }

    @Override // X.C0E0K
    public final void LJI() {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderSearchResultRefreshHelper", AFLambdaS303S0000000_7.get$arr$(628));
    }

    @Override // X.C0E0K
    public final void LJFF() {
        OrderCommonErrorMonitorKt.LIZJ(this.LIZIZ.d, "OrderSearchResultRefreshHelper-showGULByLoadMore", new ALambdaS838S0100000_7(this, 912));
    }

    @Override // X.C0E0K
    public final void LJII() {
        OrderCommonErrorMonitorKt.LIZJ(this.LIZIZ.d, "OrderSearchResultRefreshHelper-checkQueryWhenAppear", new ALambdaS838S0100000_7(this, 906));
    }

    @Override // X.C0E0K
    public final OrderCommonYataPageCallbackImpl LIZ() {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderSearchResultRefreshHelper", AFLambdaS303S0000000_7.get$arr$(629));
        return (OrderCommonYataPageCallbackImpl) ((OrderSearchResultDefaultAbilityProvider) this.LIZ.i.getValue()).LJFF.getValue();
    }

    @Override // X.C0E0K
    public final boolean LIZIZ() {
        Object objLJIIIIZZ;
        YaTaInstance yaTaInstance = this.LIZJ;
        if (yaTaInstance != null) {
            objLJIIIIZZ = yaTaInstance.LJIIIIZZ("has_more");
            if (objLJIIIIZZ == null) {
            }
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZJ("OrderSearchResultRefreshHelper", new ALambdaS838S0100000_7(objLJIIIIZZ, 909));
            return Intrinsics.areEqual(objLJIIIIZZ, Boolean.TRUE);
        }
        objLJIIIIZZ = null;
        OrderCommonErrorMonitorKt.LIZ(this.LIZIZ.d, "GLOBAL_DATA_ERROR", "OrderSearchResultRefreshHelper-needLoadMore: hasMore is null", MapsKt__MapsKt.emptyMap());
        Lazy lazy2 = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderSearchResultRefreshHelper", new ALambdaS838S0100000_7(objLJIIIIZZ, 909));
        return Intrinsics.areEqual(objLJIIIIZZ, Boolean.TRUE);
    }

    @Override // X.C0E0K
    public final void LIZLLL(OrderSearchRequestType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        OrderCommonErrorMonitorKt.LIZJ(this.LIZIZ.d, "OrderSearchResultRefreshHelper-showGULForErrorState", new ALambdaS532S0200000_7(this, type, 179));
    }

    @Override // X.C0E0K
    public final void LIZJ(OrderSearchRequestType type, DownLinkDataResponse downLinkDataResponse) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(downLinkDataResponse, "downLinkDataResponse");
        OrderCommonErrorMonitorKt.LIZJ(this.LIZIZ.d, "OrderSearchResultRefreshHelper-doRefreshYataUI", new ALambdaS281S0300000_7(downLinkDataResponse, type, this, 62));
    }

    @Override // X.C0E0K
    public final void LJIIIZ(OrderSearchRequestType type, Function1<? super DownLinkDataResponse, Unit> function1, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(type, "type");
        OrderCommonErrorMonitorKt.LIZJ(this.LIZIZ.d, "OrderSearchResultRefreshHelper-doRequest", new ALambdaS128S0400000_7(this, (OrderSearchResultRefreshHelper) type, (OrderSearchRequestType) function1, (Function1<? super DownLinkDataResponse, Unit>) function0, (Function0<Unit>) 28));
    }

    public OrderSearchResultRefreshHelper(OrderSearchResultActivity activity, OrderSearchResultViewModel viewModel, YaTaInstance yaTaInstance, OrderSearchResultLinkedScrollView linkedScrollView) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(linkedScrollView, "linkedScrollView");
        this.LIZ = activity;
        this.LIZIZ = viewModel;
        this.LIZJ = yaTaInstance;
        this.LIZLLL = linkedScrollView;
        this.LJ = true;
    }
}
