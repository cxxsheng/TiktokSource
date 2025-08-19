package com.bytedance.locallife.pdp.plugin;

import X.C1018880cVn;
import X.C1906380zbF;
import X.InterfaceC1914290zo0;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class GoodsDetailAsyncInflaterPlugin extends AbsDitoLifeCyclePlugin {
    public final C1018880cVn d = new C1018880cVn();

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        C1018880cVn c1018880cVn = this.d;
        InterfaceC1914290zo0 interfaceC1914290zo0 = c1018880cVn.LIZ;
        if (interfaceC1914290zo0 != null) {
            interfaceC1914290zo0.clearCache();
        }
        c1018880cVn.LIZ = null;
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        FragmentActivity fragmentActivityRequireActivity;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJI().A.put("inflater_manager", this.d);
        DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF != null && (fragmentActivityRequireActivity = ditoFragmentLJFF.requireActivity()) != null) {
            C1018880cVn c1018880cVn = this.d;
            List<Integer> optimizeList = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.layout.__res_0x7f0d218b), Integer.valueOf(R.layout.__res_0x7f0d218e), Integer.valueOf(R.layout.__res_0x7f0d21a0)});
            c1018880cVn.getClass();
            Intrinsics.checkNotNullParameter(optimizeList, "optimizeList");
            if (c1018880cVn.LIZ == null) {
                c1018880cVn.LIZ = HostServiceUtilsKt.LJIIJ().LIZ(fragmentActivityRequireActivity);
            }
            InterfaceC1914290zo0 interfaceC1914290zo0 = c1018880cVn.LIZ;
            if (interfaceC1914290zo0 != null) {
                interfaceC1914290zo0.LIZIZ(optimizeList);
            }
        }
    }
}
