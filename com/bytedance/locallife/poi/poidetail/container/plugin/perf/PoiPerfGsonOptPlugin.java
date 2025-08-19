package com.bytedance.locallife.poi.poidetail.container.plugin.perf;

import X.C1906380zbF;
import X.C1913890znM;
import X.InterfaceC1913920znP;
import Y.AOSubscribeS375S0200000_37;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiPerfGsonOptPlugin extends PoiDetailBizContainerPlugin {
    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        C1913890znM c1913890znMLIZ;
        List<Class<?>> listLIZIZ;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        InterfaceC1913920znP interfaceC1913920znPLJIJI = LJIJI();
        if (interfaceC1913920znPLJIJI != null && (c1913890znMLIZ = interfaceC1913920znPLJIJI.LIZ()) != null && (listLIZIZ = c1913890znMLIZ.LIZIZ()) != null) {
            Iterator<Class<?>> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                Observable.create(new AOSubscribeS375S0200000_37(it.next(), this, 3)).subscribeOn(Schedulers.io()).subscribe();
            }
        }
    }
}
