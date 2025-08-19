package com.bytedance.android.shopping.buynow.ultimate.func;

import X.C0E62;
import X.C0E66;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuCheckPayNotificationResponse;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SelfToastFunction extends AbsASyncHandleFunction {
    public final BuyNowViewModel LIZ;

    public SelfToastFunction(BuyNowViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = viewModel;
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
        this.LIZ.d.LJI(input, new ALambdaS891S0100000_7(chainNextCallback, (Function1<? super SkuCheckPayNotificationResponse, Unit>) 289));
    }
}
