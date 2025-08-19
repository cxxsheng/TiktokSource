package com.bytedance.android.shopping.orderlist.list.starter;

import X.C0D25;
import X.C0D4I;
import X.C0E05;
import X.C361690Dzw;
import X.HandlerC361130Dz2;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.ec.base.router.IECRouter;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.opt.asynctask.ShoppingAsyncTask;
import com.bytedance.android.shopping.orderlist.common.controller.OrderListPreloadController;
import com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.FirstScreenPoint;
import com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.OrderCommonFirstScreenMonitor;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonThreadUtils;
import com.bytedance.android.shopping.orderlist.list.container.OrderListActivity;
import com.bytedance.android.shopping.orderlist.list.network.OrderListRequestViewModel;
import com.bytedance.android.shopping.orderlist.list.starter.OrderListStarter;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class NativeOrderListRouter implements IECRouter {
    @Override // com.bytedance.android.ec.base.router.IECRouter
    public final String schema() {
        return "ecom_order_list";
    }

    @Override // com.bytedance.android.ec.base.router.IECRouter
    public final boolean supportDeepLink() {
        return IECRouter.DefaultImpls.supportDeepLink(this);
    }

    @Override // com.bytedance.android.ec.base.router.IECRouter
    public final boolean open(Context context, Uri uri, boolean z) {
        boolean z2;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor2;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor3;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor4;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor5;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor6;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("NativeOrderListRouter", new ALambdaS832S0100000_1(uri, 46));
        String string = OrderListPreloadController.LJ;
        if (string.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 || !OrderListPreloadController.LIZIZ(OrderListPreloadController.LJFF, null)) {
            OrderListPreloadController.LIZLLL = null;
            OrderListPreloadController.LJ = "";
            OrderListPreloadController.LJI = null;
            OrderListPreloadController.LJFF = null;
            OrderListPreloadController.LJII = null;
            OrderListPreloadController.LJIIIIZZ = 0L;
            OrderListPreloadController.LJIIIZ = 0L;
            OrderListPreloadController.LJIIJ = 0L;
            OrderListPreloadController.LIZ = false;
            string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        OrderListStarter orderListStarter = new OrderListStarter(string);
        OrderListStarterHolder.INSTANCE.put(string, orderListStarter);
        OrderCommonLog.LIZJ(orderListStarter.c, new ALambdaS832S0100000_1(uri, 47));
        C0D25.LIZ.getClass();
        C0D25.LIZ(context);
        C0E05 c0e05LIZIZ = C361690Dzw.LIZIZ(orderListStarter.b, "yata_order_list", MonitorScenes.FPS_SCENE_ORDER_LIST, uri);
        orderListStarter.d = c0e05LIZIZ;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor7 = c0e05LIZIZ.LIZ;
        if (orderCommonFirstScreenMonitor7 != null) {
            orderCommonFirstScreenMonitor7.LJ(MonitorScenes.EC_PERF_PAGE_START_ORDER_LIST);
        }
        C0E05 c0e05 = orderListStarter.d;
        if (c0e05 != null && (orderCommonFirstScreenMonitor6 = c0e05.LIZ) != null) {
            orderCommonFirstScreenMonitor6.LIZ(FirstScreenPoint.INITIAL);
        }
        C0E05 c0e052 = orderListStarter.d;
        if (c0e052 != null && (orderCommonFirstScreenMonitor5 = c0e052.LIZ) != null) {
            orderCommonFirstScreenMonitor5.LIZ(FirstScreenPoint.C_PAGE_INIT);
        }
        HandlerC361130Dz2 handlerC361130Dz2 = OrderCommonThreadUtils.LIZ;
        OrderCommonThreadUtils.LIZIZ(new ALambdaS532S0200000_7(orderListStarter, context, 169));
        C0E05 c0e053 = orderListStarter.d;
        if (c0e053 != null && (orderCommonFirstScreenMonitor4 = c0e053.LIZ) != null) {
            orderCommonFirstScreenMonitor4.LIZ(FirstScreenPoint.PARSE_SCHEMA_START);
        }
        orderListStarter.f = OrderListStarter.Companion.LIZ(uri);
        C0E05 c0e054 = orderListStarter.d;
        if (c0e054 != null && (orderCommonFirstScreenMonitor3 = c0e054.LIZ) != null) {
            orderCommonFirstScreenMonitor3.LIZ(FirstScreenPoint.PARSE_SCHEMA_END);
        }
        String sessionId = orderListStarter.b;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        OrderListRequestViewModel orderListRequestViewModel = new OrderListRequestViewModel(sessionId);
        OrderListRequestViewModel.x.put(sessionId, orderListRequestViewModel);
        orderListStarter.e = orderListRequestViewModel;
        OrderListParams orderListParams = orderListStarter.f;
        orderListRequestViewModel.i = C361690Dzw.LIZ(orderListRequestViewModel.b);
        orderListRequestViewModel.j = orderListParams;
        C0E05 c0e055 = orderListStarter.d;
        if (c0e055 != null && (orderCommonFirstScreenMonitor2 = c0e055.LIZ) != null) {
            orderCommonFirstScreenMonitor2.LIZ(FirstScreenPoint.CONTAINER_INIT_START);
        }
        C0E05 c0e056 = orderListStarter.d;
        if (c0e056 != null && (orderCommonFirstScreenMonitor = c0e056.LIZ) != null) {
            orderCommonFirstScreenMonitor.LIZ(FirstScreenPoint.T_CONTAINER_INIT);
        }
        orderListStarter.LIZ();
        OrderListActivity.Companion.LIZ(context, orderListStarter.f, orderListStarter.b, uri);
        ShoppingAsyncTask.INSTANCE.run(new C0D4I(context));
        return true;
    }
}
