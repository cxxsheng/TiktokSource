package com.bytedance.android.shopping.orderlist.common.yata.abilities;

import X.C0E1V;
import X.C0E6E;
import X.C0E6Y;
import X.C352290Dkm;
import X.C352370Dku;
import X.C353200DmF;
import X.C357800Dtf;
import X.C358600Dux;
import X.C363140E5l;
import X.HandlerC361130Dz2;
import X.InterfaceC362060E1h;
import X.InterfaceC363520E6x;
import android.view.View;
import com.bytedance.android.ec.yata.common.popup.IPopupConfig;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import com.bytedance.android.ec.yata.store.node.RenderNode;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonThreadUtils;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderCommonYataPageCallbackImpl implements InterfaceC363520E6x {
    public final InterfaceC362060E1h LIZ;
    public final C0E1V LIZIZ;
    public final CopyOnWriteArrayList<Function0<Unit>> LIZJ;

    @Override // X.C0E6N
    public final void LIZIZ(C0E6Y c0e6y, IPopupConfig iPopupConfig, Map<String, ? extends View> map) {
    }

    @Override // X.C0E6N
    public final void LIZJ(C0E6Y c0e6y, IPopupConfig iPopupConfig, Map<String, ? extends View> map) {
    }

    @Override // X.C0E70
    @Deprecated(message = "老版的临时过渡的接口方法，SDK不再深度维护，最好不要使用")
    public final void LIZLLL(RenderNode renderNode) {
    }

    @Override // X.C0E6N
    public final void LJFF(C0E6Y c0e6y, IPopupConfig iPopupConfig, Map<String, ? extends View> map) {
    }

    @Override // X.C0E7B
    public final void LJI(C357800Dtf c357800Dtf) {
    }

    @Override // X.C0E6N
    public final void LJIIIIZZ(C0E6Y c0e6y, IPopupConfig iPopupConfig, Map<String, ? extends View> map) {
    }

    @Override // X.C0E6N
    public final void LJIIJJI(C0E6Y c0e6y, IPopupConfig iPopupConfig) {
    }

    @Override // X.C0E7B
    public final void LJIIL(C357800Dtf c357800Dtf, C352290Dkm c352290Dkm) {
    }

    @Override // X.C0E70
    public final void LIZ() {
        this.LIZIZ.LIZ();
    }

    @Override // X.C0E7F
    public final void LJII(YataStoreData storeData) {
        Intrinsics.checkNotNullParameter(storeData, "storeData");
        Strategy strategy = storeData.LIZJ;
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListYataPageCallbackImpl", new ALambdaS838S0100000_7(strategy, 815));
    }

    @Override // X.InterfaceC363150E5m
    public final void LJIILIIL(C358600Dux model) {
        C0E6E source = C0E6E.LIZIZ;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(model, "model");
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListYataPageCallbackImpl", new ALambdaS838S0100000_7((Strategy) source, 813));
        HandlerC361130Dz2 handlerC361130Dz2 = OrderCommonThreadUtils.LIZ;
        OrderCommonThreadUtils.LIZJ(new ALambdaS281S0300000_7(this, source, model, 55));
    }

    public OrderCommonYataPageCallbackImpl(InterfaceC362060E1h pageCallback, C0E1V viewHolderCallback) {
        Intrinsics.checkNotNullParameter(pageCallback, "pageCallback");
        Intrinsics.checkNotNullParameter(viewHolderCallback, "viewHolderCallback");
        this.LIZ = pageCallback;
        this.LIZIZ = viewHolderCallback;
        this.LIZJ = new CopyOnWriteArrayList<>();
    }

    @Override // X.C0E7F
    public final void LJIIIZ(YataStoreData storeData, Object obj) {
        Intrinsics.checkNotNullParameter(storeData, "storeData");
        Strategy strategy = storeData.LIZJ;
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListYataPageCallbackImpl", new ALambdaS838S0100000_7(strategy, 816));
        HandlerC361130Dz2 handlerC361130Dz2 = OrderCommonThreadUtils.LIZ;
        OrderCommonThreadUtils.LIZJ(new ALambdaS532S0200000_7(this, strategy, 158));
    }

    @Override // X.InterfaceC363150E5m
    public final void LJIILL(Strategy source, Object obj, C358600Dux model, C363140E5l c363140E5l, C352370Dku responseInfo, C353200DmF c353200DmF) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(responseInfo, "responseInfo");
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListYataPageCallbackImpl", new ALambdaS838S0100000_7(source, 814));
        HandlerC361130Dz2 handlerC361130Dz2 = OrderCommonThreadUtils.LIZ;
        OrderCommonThreadUtils.LIZJ(new ALambdaS128S0400000_7(this, source, obj, model, 24));
    }
}
