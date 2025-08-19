package com.bytedance.ies.ugc.aweme.dito.plugin;

import X.AbstractC1913480zmh;
import X.C1906200zax;
import Y.AObjectS174S0100000_37;
import Y.AObjectS90S0200000_37;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoLynxModelDataOptimizePlugin extends AbsDitoPlugin {
    public final List<C1906200zax> d = new ArrayList();
    public final AbstractC1913480zmh e;

    public DitoLynxModelDataOptimizePlugin() {
        Dito dito = Dito.LIZ;
        this.e = (AbstractC1913480zmh) Dito.LIZ().LIZ(AbstractC1913480zmh.class);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin, X.InterfaceC1911420zjN
    public final void LIZJ(DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        super.LIZJ(ditoViewModel);
        ditoViewModel.g.LJJLIIIJILLIZJL().observeForever(new AObjectS90S0200000_37(this, ditoViewModel, 0));
        ditoViewModel.g.LJJLIL(0, "LYNX_DATA_DECODE_ACTION").observeForever(new AObjectS174S0100000_37(this, 12));
    }
}
