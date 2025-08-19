package com.bytedance.android.shopping.orderlist.list.widget.headrefresh;

import X.C0E05;
import X.C0E2O;
import X.C0E2S;
import X.C0E2U;
import X.C357840Dtj;
import X.HandlerC361130Dz2;
import X.InterfaceC362180E1t;
import android.content.Context;
import android.widget.Scroller;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.shopping.orderlist.common.monitor.business.OrderCommonBusinessMonitor;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonThreadUtils;
import com.bytedance.android.shopping.orderlist.common.widgets.state.OrderCommonRefreshSloganView;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import com.bytedance.android.shopping.orderlist.list.container.OrderListRefreshHelper;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderListHeadRefreshHelper implements InterfaceC362180E1t {
    public final OrderListFragment LIZ;
    public final OrderListHeadRefreshLayout LIZIZ;
    public final OrderCommonRefreshSloganView LIZJ;
    public final Scroller LIZLLL;
    public final int LJ;
    public final int LJFF;
    public boolean LJI;

    @Override // X.InterfaceC362180E1t
    public final boolean LIZJ() {
        return this.LJI;
    }

    @Override // X.InterfaceC362180E1t
    public final boolean LJI() {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.LIZIZ) < 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC362180E1t
    public final void LJ() {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListHeadHelper", AFLambdaS303S0000000_7.get$arr$(576));
        LJII(null);
    }

    @Override // X.InterfaceC362180E1t
    public final void computeScroll() {
        if (this.LIZLLL.computeScrollOffset()) {
            OrderListHeadRefreshLayout orderListHeadRefreshLayout = this.LIZIZ;
            orderListHeadRefreshLayout.scrollTo(orderListHeadRefreshLayout.getScrollX(), this.LIZLLL.getCurrY());
            this.LIZIZ.invalidate();
        }
    }

    @Override // X.InterfaceC362180E1t
    public final void LIZLLL() {
        boolean z;
        OrderListRefreshHelper orderListRefreshHelper;
        C0E05 c0e05;
        OrderCommonBusinessMonitor orderCommonBusinessMonitor;
        if (!LJI()) {
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZ("OrderListHeadHelper", AFLambdaS303S0000000_7.get$arr$(579));
            return;
        }
        Lazy lazy2 = OrderCommonLog.LIZ;
        OrderCommonLog.LIZ("OrderListHeadHelper", AFLambdaS303S0000000_7.get$arr$(580));
        if (Math.abs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.LIZIZ)) > this.LJ) {
            z = true;
        } else {
            z = false;
        }
        OrderListFragment orderListFragment = this.LIZ;
        OrderListRefreshHelper orderListRefreshHelper2 = orderListFragment.G;
        if (orderListRefreshHelper2 != null && orderListRefreshHelper2.LJFF && (c0e05 = orderListFragment.I) != null && (orderCommonBusinessMonitor = c0e05.LIZJ) != null) {
            orderCommonBusinessMonitor.LIZ("headRefresh");
        }
        if (z && (orderListRefreshHelper = this.LIZ.G) != null && !orderListRefreshHelper.LJFF) {
            OrderCommonLog.LIZ("OrderListHeadHelper", AFLambdaS303S0000000_7.get$arr$(581));
            if (this.LJI) {
                OrderCommonLog.LIZJ("OrderListHeadHelper", AFLambdaS303S0000000_7.get$arr$(583));
                return;
            } else {
                this.LJI = true;
                C0E2S.LIZIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new C0E2U[]{C0E2S.LIZ("执行Head动画效果", new ALambdaS944S0100000_7(this, 122)), C0E2S.LIZ("执行Head接口请求", new ALambdaS944S0100000_7(this, 123)), C0E2S.LIZ("刷新Yata", new ALambdaS944S0100000_7(this, 124))}));
                return;
            }
        }
        OrderCommonLog.LIZ("OrderListHeadHelper", AFLambdaS303S0000000_7.get$arr$(582));
        LJII(null);
    }

    @Override // X.InterfaceC362180E1t
    public final void LIZ(DownLinkDataResponse data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListHeadHelper", AFLambdaS303S0000000_7.get$arr$(577));
        LJII(new ALambdaS532S0200000_7(this, data, 173));
    }

    @Override // X.InterfaceC362180E1t
    public final void LJFF(int i) {
        OrderCommonRefreshSloganView orderCommonRefreshSloganView;
        String str;
        if (i < 0) {
            OrderCommonRefreshSloganView orderCommonRefreshSloganView2 = this.LIZJ;
            if (orderCommonRefreshSloganView2 != null) {
                if (this.LJI) {
                    str = "正在加载";
                } else {
                    str = "下拉刷新";
                }
                orderCommonRefreshSloganView2.LIZ(str);
                return;
            }
            return;
        }
        if (i != 0 || (orderCommonRefreshSloganView = this.LIZJ) == null) {
            return;
        }
        orderCommonRefreshSloganView.LIZIZ("");
    }

    public final void LJII(Function0<Unit> function0) {
        HandlerC361130Dz2 handlerC361130Dz2 = OrderCommonThreadUtils.LIZ;
        OrderCommonThreadUtils.LIZJ(new ALambdaS838S0100000_7(this, 878));
        OrderCommonThreadUtils.LIZ(this.LIZIZ, this.LJFF, new ALambdaS532S0200000_7(this, (OrderListHeadRefreshHelper) function0, (Function0<Unit>) 172));
    }

    @Override // X.InterfaceC362180E1t
    public final int LIZIZ(C0E2O moveToMoveInfo) {
        float fMax;
        Intrinsics.checkNotNullParameter(moveToMoveInfo, "moveToMoveInfo");
        int i = 1;
        if (moveToMoveInfo.LIZLLL > moveToMoveInfo.LIZIZ) {
            fMax = Math.max(0.3f, (500 - Math.abs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.LIZIZ))) / 500.0f);
        } else {
            fMax = 0.8f;
        }
        int iAbs = (int) (fMax * Math.abs(moveToMoveInfo.LIZIZ - moveToMoveInfo.LIZLLL));
        if (moveToMoveInfo.LIZLLL > moveToMoveInfo.LIZIZ) {
            i = -1;
        }
        return iAbs * i;
    }

    public OrderListHeadRefreshHelper(Context context, OrderListFragment fragment, OrderListHeadRefreshLayout container, OrderCommonRefreshSloganView orderCommonRefreshSloganView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = fragment;
        this.LIZIZ = container;
        this.LIZJ = orderCommonRefreshSloganView;
        this.LIZLLL = new Scroller(context);
        this.LJ = C357840Dtj.LIZIZ(60);
        this.LJFF = 300;
    }
}
