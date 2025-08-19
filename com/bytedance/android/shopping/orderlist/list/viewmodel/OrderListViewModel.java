package com.bytedance.android.shopping.orderlist.list.viewmodel;

import X.C0E05;
import X.C361670Dzu;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.shopping.orderlist.common.controller.OrderListPreloadController;
import com.bytedance.android.shopping.orderlist.list.network.OrderListRequestViewModel;
import com.bytedance.android.shopping.orderlist.list.tracker.OrderListTracker;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes53.dex */
public final class OrderListViewModel extends JediViewModel<OrderListState> {
    public PageFinder a;
    public final C361670Dzu b = new C361670Dzu(null, null, null, 262143);
    public final OrderListTracker c = new OrderListTracker(this);
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(568));
    public int e;

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new OrderListState(true);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        String str = this.b.LIZIZ;
        if (str != null) {
            C0E05.LJFF.remove(str);
        }
        OrderListRequestViewModel orderListRequestViewModel = (OrderListRequestViewModel) TypeIntrinsics.asMutableMap(OrderListRequestViewModel.x).remove(this.b.LIZIZ);
        if (orderListRequestViewModel != null) {
            OrderListPreloadController.LIZJ--;
            orderListRequestViewModel.LJLLILLLL();
        }
    }
}
