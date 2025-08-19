package com.bytedance.android.shopping.new_cart.eventcenter.event.invalidrecommend;

import X.C0E62;
import X.C0E64;
import X.C0E66;
import X.C0E67;
import com.bytedance.android.shopping.new_cart.utils.CartSettingUtils;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class RecommendShowTrackerFunction extends C0E64 {
    public final CartViewModel LIZ;

    public RecommendShowTrackerFunction(CartViewModel cartVM) {
        Intrinsics.checkNotNullParameter(cartVM, "cartVM");
        this.LIZ = cartVM;
    }

    @Override // X.C0E64
    public final C0E66 LIZJ(C0E62 input) {
        Intrinsics.checkNotNullParameter(input, "input");
        Lazy lazy = CartSettingUtils.LIZ;
        CartSettingUtils.LIZ(new ALambdaS532S0200000_7(input, this, 143));
        return C0E67.LIZJ(false, null, null, 7);
    }
}
