package com.bytedance.locallife.poi.poidetail.container.plugin.perf;

import X.C1018920cVr;
import X.C1906380zbF;
import X.C1913890znM;
import X.InterfaceC1913920znP;
import X.InterfaceC1914290zo0;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiPerfAsyncInflaterPlugin extends PoiDetailBizContainerPlugin {
    public final C1018920cVr d = new C1018920cVr();

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        C1018920cVr c1018920cVr = this.d;
        InterfaceC1914290zo0 interfaceC1914290zo0 = c1018920cVr.LIZ;
        if (interfaceC1914290zo0 != null) {
            interfaceC1914290zo0.clearCache();
        }
        c1018920cVr.LIZ = null;
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        C1913890znM c1913890znMLIZ;
        List<Integer> listLIZ;
        FragmentActivity fragmentActivityRequireActivity;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        InterfaceC1913920znP interfaceC1913920znPLJIJI = LJIJI();
        if (interfaceC1913920znPLJIJI != null && (c1913890znMLIZ = interfaceC1913920znPLJIJI.LIZ()) != null && (listLIZ = c1913890znMLIZ.LIZ()) != null) {
            LJI().A.put("inflater_manager", this.d);
            DitoFragment ditoFragmentLJFF = LJFF();
            if (ditoFragmentLJFF != null && (fragmentActivityRequireActivity = ditoFragmentLJFF.requireActivity()) != null) {
                C1018920cVr c1018920cVr = this.d;
                c1018920cVr.getClass();
                if (c1018920cVr.LIZ == null) {
                    c1018920cVr.LIZ = HostServiceUtilsKt.LJIIJ().LIZ(fragmentActivityRequireActivity);
                }
                InterfaceC1914290zo0 interfaceC1914290zo0 = c1018920cVr.LIZ;
                if (interfaceC1914290zo0 != null) {
                    interfaceC1914290zo0.LIZIZ(listLIZ);
                }
            }
        }
    }
}
