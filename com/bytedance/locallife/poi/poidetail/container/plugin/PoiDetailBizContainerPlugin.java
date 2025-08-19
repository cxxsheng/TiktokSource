package com.bytedance.locallife.poi.poidetail.container.plugin;

import X.C1908520zeh;
import X.C1908940zfN;
import X.C1913900znN;
import X.InterfaceC1913920znP;
import Y.AObserverS267S0100000_37;
import com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class PoiDetailBizContainerPlugin extends AbsDitoLifeCyclePlugin {
    public void LJJ(C1908520zeh data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public void LJJI(C1908940zfN data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public void LJJII(C1908940zfN data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public void LJJIII(C1908520zeh data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public void LJJIIJ(C1908520zeh data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public final InterfaceC1913920znP LJIJI() {
        Object obj = LJI().A.get("ability_provider");
        if (obj instanceof InterfaceC1913920znP) {
            return (InterfaceC1913920znP) obj;
        }
        return null;
    }

    public final C1913900znN LJIJJ() {
        Object obj = LJI().A.get("PoiDetailNewPageParams");
        if (obj instanceof C1913900znN) {
            return (C1913900znN) obj;
        }
        return null;
    }

    public final PoiBundle LJIJJLI() {
        Object obj = LJI().A.get("poi_bundle");
        if (obj instanceof PoiBundle) {
            return (PoiBundle) obj;
        }
        return null;
    }

    public final PoiDetail LJIL() {
        Object obj = LJI().A.get("poi_detail");
        if (obj instanceof PoiDetail) {
            return (PoiDetail) obj;
        }
        return null;
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.locallife.dito.core.AbsDitoPlugin
    public void LJII() {
        super.LJII();
        LJ().LJJ().observeForever(new AObserverS267S0100000_37(this, 132));
        LJ().LJJI().observeForever(new AObserverS267S0100000_37(this, 133));
        LJI().g.LJJIJIIJI().observeForever(new AObserverS267S0100000_37(this, 134));
    }
}
