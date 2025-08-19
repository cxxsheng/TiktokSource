package com.bytedance.ies.ugc.aweme.dito.view;

import X.C1910320zhb;
import X.C2262708n0;
import Y.AObjectS118S0300000_4;
import Y.AObjectS144S0100000_4;
import Y.AObjectS66S0200000_4;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class DitoLoadMoreModel extends BaseDitoModel<C2262708n0> {
    public final MutableLiveData<Integer> LJIIIIZZ;
    public final AObjectS144S0100000_4 LJIIIZ;
    public final AObjectS66S0200000_4 LJIIJ;
    public final AObjectS118S0300000_4 LJIIJJI;
    public boolean LJIIL;

    @Override // com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel
    public final void LJII() {
        DitoExtUtilsKt.LJIILJJIL(this.LIZ, 0L, new ALambdaS835S0100000_4(this, 78));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel
    public final void LJI() {
        super.LJI();
        DitoExtUtilsKt.LJIILJJIL(this.LIZ, 0L, new ALambdaS835S0100000_4(this, 77));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DitoLoadMoreModel(DitoViewModel viewModel, C1910320zhb treeNode) {
        super(viewModel, treeNode);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        final MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        DitoExtUtilsKt.LJIILJJIL(viewModel, 0L, new Function0<Unit>() { // from class: com.bytedance.ies.ugc.aweme.dito.view.DitoLoadMoreModel$requestState$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                mutableLiveData.setValue(1);
                return Unit.INSTANCE;
            }
        });
        this.LJIIIIZZ = mutableLiveData;
        this.LJIIIZ = new AObjectS144S0100000_4(this, 19);
        this.LJIIJ = new AObjectS66S0200000_4(this, viewModel, 0);
        this.LJIIJJI = new AObjectS118S0300000_4(treeNode, viewModel, this, 0);
    }

    public static Pair LJIIJ(C1910320zhb c1910320zhb, String str) {
        String type;
        C1910320zhb c1910320zhb2 = c1910320zhb.LIZJ;
        if (c1910320zhb2 != null) {
            if (Intrinsics.areEqual(c1910320zhb2.LIZIZ, str)) {
                return new Pair(c1910320zhb, c1910320zhb2);
            }
            DitoNode ditoNode = c1910320zhb2.LIZ;
            if (ditoNode != null) {
                type = ditoNode.getType();
            } else {
                type = null;
            }
            if (Intrinsics.areEqual(type, "group")) {
                return LJIIJ(c1910320zhb2, str);
            }
        }
        return null;
    }
}
