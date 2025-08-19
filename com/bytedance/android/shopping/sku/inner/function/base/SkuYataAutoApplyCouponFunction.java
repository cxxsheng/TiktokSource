package com.bytedance.android.shopping.sku.inner.function.base;

import X.C0E62;
import X.C0E66;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import com.bytedance.android.shopping.sku.common.monitor.error.SkuRunCatchExtKt;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import com.bytedance.android.shopping.sku.inner.container.SkuYataFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuYataAutoApplyCouponFunction extends AbsASyncHandleFunction {
    public final SkuYataFragment LIZ;

    public SkuYataAutoApplyCouponFunction(SkuYataFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
        SkuCommonLog.LIZJ("SkuSelfFun-selfAutoApplyCoupon", "selfAutoApplyCoupon");
        SkuRunCatchExtKt.LIZIZ(this.LIZ.getViewModel().a.getMonitorId(), "SkuSelfFun-selfAutoApplyCoupon", new ALambdaS281S0300000_7(this, (SkuYataAutoApplyCouponFunction) input, (C0E62) chainNextCallback, (Function1<? super C0E66, Unit>) 71), new ALambdaS838S0100000_7((Function1) chainNextCallback, 973));
    }
}
