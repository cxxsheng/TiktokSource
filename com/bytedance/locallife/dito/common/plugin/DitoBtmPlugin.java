package com.bytedance.locallife.dito.common.plugin;

import X.C1015680cQd;
import X.C1906380zbF;
import X.C1912680zlP;
import X.InterfaceC1912670zlO;
import androidx.lifecycle.Observer;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoBtmPlugin extends AbsDitoLifeCyclePlugin {
    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        Dito dito = Dito.LIZ;
        final InterfaceC1912670zlO interfaceC1912670zlOLIZIZ = C1912680zlP.LIZIZ();
        if (interfaceC1912670zlOLIZIZ != null) {
            final String strLIZJ = ((C1015680cQd) interfaceC1912670zlOLIZIZ).LIZJ(LJFF());
            if (strLIZJ != null && strLIZJ.length() != 0) {
                Intrinsics.checkNotNull(strLIZJ);
                LJ().LJIIJ().observeForever(new Observer() { // from class: X.0zlN
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        C1909570zgO it = (C1909570zgO) obj;
                        Intrinsics.checkNotNullParameter(it, "it");
                        Integer numLIZ = interfaceC1912670zlOLIZIZ.LIZ();
                        if (numLIZ != null) {
                            String str = strLIZJ;
                            it.LIZ.setTag(numLIZ.intValue(), str);
                        }
                    }
                });
            }
        }
    }
}
