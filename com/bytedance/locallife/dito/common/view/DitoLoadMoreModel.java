package com.bytedance.locallife.dito.common.view;

import X.C1910330zhc;
import X.C1912220zkf;
import X.C2262808n1;
import Y.AObjectS135S0300000_37;
import Y.AObjectS174S0100000_37;
import Y.AObjectS90S0200000_37;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoLoadMoreModel extends BaseDitoModel<C2262808n1> {
    public final MutableLiveData<Integer> LJIIIZ;
    public final AObjectS174S0100000_37 LJIIJ;
    public final AObjectS90S0200000_37 LJIIJJI;
    public final AObjectS135S0300000_37 LJIIL;
    public boolean LJIILIIL;

    @Override // com.bytedance.locallife.dito.model.BaseDitoModel
    public final void LJII() {
        C1912220zkf.LJIILJJIL(this.LIZ, 0L, new ALambdaS868S0100000_37(this, 163));
    }

    @Override // com.bytedance.locallife.dito.model.BaseDitoModel
    public final void LJI() {
        super.LJI();
        C1912220zkf.LJIILJJIL(this.LIZ, 0L, new ALambdaS868S0100000_37(this, 162));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DitoLoadMoreModel(DitoViewModel viewModel, C1910330zhc treeNode) {
        super(viewModel, treeNode);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        final MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        C1912220zkf.LJIILJJIL(viewModel, 0L, new Function0<Unit>() { // from class: com.bytedance.locallife.dito.common.view.DitoLoadMoreModel$requestState$1$1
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
        this.LJIIIZ = mutableLiveData;
        this.LJIIJ = new AObjectS174S0100000_37(this, 20);
        this.LJIIJJI = new AObjectS90S0200000_37(this, viewModel, 4);
        this.LJIIL = new AObjectS135S0300000_37(treeNode, viewModel, this, 2);
    }

    public static Pair LJIIJ(C1910330zhc c1910330zhc, String str) {
        String type;
        C1910330zhc c1910330zhc2 = c1910330zhc.LIZJ;
        if (c1910330zhc2 != null) {
            if (Intrinsics.areEqual(c1910330zhc2.LIZIZ, str)) {
                return new Pair(c1910330zhc, c1910330zhc2);
            }
            DitoNode ditoNode = c1910330zhc2.LIZ;
            if (ditoNode != null) {
                type = ditoNode.getType();
            } else {
                type = null;
            }
            if (Intrinsics.areEqual(type, "group")) {
                return LJIIJ(c1910330zhc2, str);
            }
        }
        return null;
    }
}
