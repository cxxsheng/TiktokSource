package com.ss.android.ugc.aweme.poidetail.container.plugin;

import X.C1908960zfP;
import X.C510960Ju7;
import com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class PoiDetailBizContainerPlugin extends AbsDitoLifeCyclePlugin {
    public void LJIILLIIL(C1908960zfP data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public final PoiBundle LJIILL() {
        Object obj = LJ().z.get("poi_bundle");
        if (obj instanceof PoiBundle) {
            return (PoiBundle) obj;
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public void LJFF() {
        super.LJFF();
        LIZ().LJJ().observeForever(new C510960Ju7(new ALambdaS915S0100000_31(this, 195)));
        LIZ().LJJI().observeForever(new C510960Ju7(new ALambdaS915S0100000_31(this, 196)));
        LJ().g.LJJIJIIJI().observeForever(new C510960Ju7(new ALambdaS921S0100000_37(this, 447)));
    }
}
