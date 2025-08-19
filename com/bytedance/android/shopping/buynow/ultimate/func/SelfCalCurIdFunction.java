package com.bytedance.android.shopping.buynow.ultimate.func;

import X.C0E62;
import X.C0E66;
import X.C0E67;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import com.bytedance.android.shopping.buynow.container.BuyNowFragment;
import com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SelfCalCurIdFunction extends AbsASyncHandleFunction {
    public final BuyNowViewModel LIZ;
    public final BuyNowFragment LIZIZ;

    public SelfCalCurIdFunction(BuyNowFragment fragment, BuyNowViewModel buyNowViewModel) {
        Intrinsics.checkNotNullParameter(buyNowViewModel, "buyNowViewModel");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = buyNowViewModel;
        this.LIZIZ = fragment;
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
        this.LIZ.d.LJIILLIIL(input, new ALambdaS891S0100000_7(this, 286));
        chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
    }
}
