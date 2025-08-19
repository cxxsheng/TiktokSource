package com.bytedance.android.shopping.orderlist.common.eventcenter.function;

import X.C0E16;
import X.C0E62;
import X.C0E66;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderCommonDoOnceFunction extends AbsASyncHandleFunction {
    public final C0E16 LIZ;
    public final List<String> LIZIZ;

    public OrderCommonDoOnceFunction(C0E16 ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.LIZ = ability;
        this.LIZIZ = new ArrayList();
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
        OrderCommonErrorUtils.LIZIZ(this.LIZ.LJI(), "OrderCommonDoOnceFunction-doExecuteASync", new ALambdaS281S0300000_7(input, (C0E62) this, (OrderCommonDoOnceFunction) chainNextCallback, (Function1<? super C0E66, Unit>) 49), new ALambdaS838S0100000_7((Function1) chainNextCallback, 767));
    }
}
