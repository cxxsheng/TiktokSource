package com.bytedance.android.shopping.sku.inner.function.base;

import X.C0E62;
import X.C0E66;
import X.C0E67;
import X.InterfaceC351700Djp;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import com.bytedance.android.shopping.sku.inner.container.SkuYataFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuYataPreviewImgFunction extends AbsASyncHandleFunction {
    public final SkuYataFragment LIZ;

    public SkuYataPreviewImgFunction(SkuYataFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
        SkuCommonLog.LIZJ("SkuSelfFun-selfPreviewImg", "selfPreviewImg");
        FragmentActivity activity = this.LIZ.getActivity();
        if (activity == null) {
            chainNextCallback.invoke(C0E67.LIZ(false, false, "localContext is null", null, null, 57));
            return;
        }
        InterfaceC351700Djp skuCommonAbility = this.LIZ.getSkuCommonAbility();
        SkuYataFragment skuYataFragment = this.LIZ;
        View viewLJIJJLI = input.LJIJJLI();
        if (viewLJIJJLI == null) {
            viewLJIJJLI = this.LIZ.getView();
            Intrinsics.checkNotNull(viewLJIJJLI);
        }
        skuCommonAbility.LJJI(activity, skuYataFragment, skuYataFragment, input, viewLJIJJLI, new ALambdaS891S0100000_7(this, 468));
        chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
    }
}
