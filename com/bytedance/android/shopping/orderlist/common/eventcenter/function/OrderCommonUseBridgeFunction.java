package com.bytedance.android.shopping.orderlist.common.eventcenter.function;

import X.C0E16;
import X.C0E19;
import X.C0E62;
import X.C0E66;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderCommonUseBridgeFunction extends AbsASyncHandleFunction {
    public final C0E16 LIZ;
    public final YaTaInstance LIZIZ;
    public final C0E19 LIZJ;

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
        OrderCommonErrorMonitorKt.LIZJ(this.LIZ.LJI(), "OrderCommonUseBridgeFunction-doExecuteASync", new ALambdaS281S0300000_7(input, (C0E62) chainNextCallback, (Function1<? super C0E66, Unit>) this, (OrderCommonUseBridgeFunction) 51));
    }

    public OrderCommonUseBridgeFunction(C0E16 ability, YaTaInstance yaTaInstance, C0E19 bridgeLynxComponent) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(bridgeLynxComponent, "bridgeLynxComponent");
        this.LIZ = ability;
        this.LIZIZ = yaTaInstance;
        this.LIZJ = bridgeLynxComponent;
    }
}
