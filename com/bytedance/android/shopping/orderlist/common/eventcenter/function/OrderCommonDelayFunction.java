package com.bytedance.android.shopping.orderlist.common.eventcenter.function;

import X.C0E16;
import X.C0E62;
import X.C0E66;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderCommonDelayFunction extends AbsASyncHandleFunction {
    public final C0E16 LIZ;

    public OrderCommonDelayFunction(C0E16 ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.LIZ = ability;
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
        OrderCommonErrorUtils.LIZIZ(this.LIZ.LJI(), "OrderCommonDelayFunction-doExecuteASync", new ALambdaS281S0300000_7(input, (C0E62) this, (OrderCommonDelayFunction) chainNextCallback, (Function1<? super C0E66, Unit>) 48), new ALambdaS838S0100000_7((Function1) chainNextCallback, 766));
    }
}
