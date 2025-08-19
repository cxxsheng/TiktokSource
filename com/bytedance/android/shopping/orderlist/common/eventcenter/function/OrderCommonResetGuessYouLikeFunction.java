package com.bytedance.android.shopping.orderlist.common.eventcenter.function;

import X.C0E16;
import X.C0E62;
import X.C0E64;
import X.C0E66;
import X.C0E67;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderCommonResetGuessYouLikeFunction extends C0E64 {
    public final C0E16 LIZ;

    public OrderCommonResetGuessYouLikeFunction(C0E16 ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.LIZ = ability;
    }

    @Override // X.C0E64
    public final C0E66 LIZJ(C0E62 input) {
        Intrinsics.checkNotNullParameter(input, "input");
        OrderCommonErrorMonitorKt.LIZJ(this.LIZ.LJI(), "OrderCommonResetGuessYouLikeFunction-doExecuteSync", new ALambdaS838S0100000_7(this, 774));
        return C0E67.LIZJ(false, null, null, 7);
    }
}
