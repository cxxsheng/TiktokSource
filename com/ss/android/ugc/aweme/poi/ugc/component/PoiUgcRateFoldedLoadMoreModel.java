package com.ss.android.ugc.aweme.poi.ugc.component;

import X.C1910320zhb;
import X.C2175608Xn;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PoiUgcRateFoldedLoadMoreModel extends BaseDitoModel<C2175608Xn> {
    @Override // com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel
    public final void LJI() {
        super.LJI();
        DitoExtUtilsKt.LJIILJJIL(this.LIZ, 0L, new ALambdaS835S0100000_4(this, 629));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiUgcRateFoldedLoadMoreModel(DitoViewModel viewModel, C1910320zhb treeNode) {
        super(viewModel, treeNode);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
    }
}
