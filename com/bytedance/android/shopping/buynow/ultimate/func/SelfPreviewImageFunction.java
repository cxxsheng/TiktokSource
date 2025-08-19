package com.bytedance.android.shopping.buynow.ultimate.func;

import X.C0E62;
import X.C0E66;
import X.C0E67;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import com.bytedance.android.shopping.buynow.container.BuyNowFragment;
import com.bytedance.android.shopping.sku.common.ability.SkuCommonAbility;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SelfPreviewImageFunction extends AbsASyncHandleFunction {
    public final BuyNowFragment LIZ;
    public final YaTaInstance LIZIZ;

    public SelfPreviewImageFunction(BuyNowFragment fragment, YaTaInstance yaTaInstance) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
        this.LIZIZ = yaTaInstance;
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
        if (this.LIZIZ == null) {
            chainNextCallback.invoke(C0E67.LIZ(false, false, "yataInstance is null", null, null, 57));
            return;
        }
        SkuCommonAbility skuCommonAbility = this.LIZ.xV().d;
        FragmentActivity fragmentActivityRequireActivity = this.LIZ.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        BuyNowFragment buyNowFragment = this.LIZ;
        View viewLJIJJLI = input.LJIJJLI();
        if (viewLJIJJLI == null) {
            viewLJIJJLI = this.LIZ.getView();
            Intrinsics.checkNotNull(viewLJIJJLI);
        }
        skuCommonAbility.LJJI(fragmentActivityRequireActivity, buyNowFragment, buyNowFragment, input, viewLJIJJLI, new ALambdaS891S0100000_7(this, 287));
        chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
    }
}
