package com.bytedance.android.shopping.sku.inner.function.base;

import X.C0E62;
import X.C0E66;
import X.C0E67;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import com.bytedance.android.shopping.sku.inner.container.SkuYataFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuYataCalCurSkuIdToUpdateFunction extends AbsASyncHandleFunction {
    public final SkuYataFragment LIZ;

    public SkuYataCalCurSkuIdToUpdateFunction(SkuYataFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
        SkuCommonLog.LIZJ("SkuSelfFun-selfCalCurSkuIdToUpdate", "selfCalCurSkuIdToUpdate");
        this.LIZ.getSkuCommonAbility().LJIILLIIL(input, AFLambdaS359S0000000_7.get$arr$(279));
        chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
    }
}
