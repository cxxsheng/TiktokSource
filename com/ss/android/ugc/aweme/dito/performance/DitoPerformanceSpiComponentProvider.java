package com.ss.android.ugc.aweme.dito.performance;

import X.InterfaceC1911420zjN;
import X.InterfaceC1915970zqi;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.provider.IDitoSpiComponentProvider;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes32.dex */
public final class DitoPerformanceSpiComponentProvider implements IDitoSpiComponentProvider {
    public static volatile DitoPerformanceSpiComponentProvider LIZ;

    public static DitoPerformanceSpiComponentProvider LIZ() {
        if (LIZ == null) {
            synchronized (DitoPerformanceSpiComponentProvider.class) {
                if (LIZ == null) {
                    LIZ = new DitoPerformanceSpiComponentProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.provider.IDitoSpiComponentProvider
    public final List<InterfaceC1911420zjN> getPlugins() {
        Dito dito = Dito.LIZ;
        InterfaceC1915970zqi interfaceC1915970zqi = (InterfaceC1915970zqi) Dito.LIZ().LIZ(InterfaceC1915970zqi.class);
        if (interfaceC1915970zqi != null && interfaceC1915970zqi.enable()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new DitoPluginPerformancePlugin());
            arrayList.add(new DitoComponentPerformancePlugin());
            arrayList.add(new DitoActionPerformancePlugin());
            arrayList.add(new DitoPagePerformancePlugin());
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
