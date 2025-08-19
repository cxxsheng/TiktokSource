package com.bytedance.android.shopping.orderlist.common.eventcenter.function;

import X.C0E16;
import X.C0E62;
import X.C0E64;
import X.C0E66;
import X.C0E67;
import android.app.Activity;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderCommonSetStatusBarFunction extends C0E64 {
    public final Activity LIZ;
    public final C0E16 LIZIZ;

    @Override // X.C0E64
    public final C0E66 LIZJ(C0E62 input) {
        Intrinsics.checkNotNullParameter(input, "input");
        OrderCommonErrorMonitorKt.LIZJ(this.LIZIZ.LJI(), "OrderCommonSetStatusBarFunction-doExecuteSync", new ALambdaS532S0200000_7(input, this, 150));
        return C0E67.LIZJ(false, null, null, 7);
    }

    public OrderCommonSetStatusBarFunction(Activity activity, C0E16 ability) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.LIZ = activity;
        this.LIZIZ = ability;
    }
}
