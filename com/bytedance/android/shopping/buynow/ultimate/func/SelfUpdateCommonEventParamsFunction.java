package com.bytedance.android.shopping.buynow.ultimate.func;

import X.C0E62;
import X.C0E66;
import X.C0E67;
import X.C352810Dlc;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SelfUpdateCommonEventParamsFunction extends AbsASyncHandleFunction {
    public final BuyNowViewModel LIZ;

    public SelfUpdateCommonEventParamsFunction(BuyNowViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = viewModel;
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
        C352810Dlc.LJ(this.LIZ.c, "runtime_error", "SelfUpdateCommonEventParamsFunction-doExecuteAsync", new ALambdaS532S0200000_7(input, this, 92));
        chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
    }
}
