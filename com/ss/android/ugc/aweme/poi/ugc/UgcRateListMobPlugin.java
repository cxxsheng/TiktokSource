package com.ss.android.ugc.aweme.poi.ugc;

import X.C1490210om0;
import X.C1906430zbK;
import X.C864003Jb;
import com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class UgcRateListMobPlugin extends AbsDitoLifeCyclePlugin {
    public final C1490210om0 d = new C1490210om0();

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final void LJFF() {
        super.LJFF();
        LJ().g.LJJ().observeForever(new C864003Jb(new ALambdaS915S0100000_31(this, 192)));
    }

    public final PoiBundle LJIILL() {
        Object obj = LJ().z.get("poi_bundle");
        if (obj instanceof PoiBundle) {
            return (PoiBundle) obj;
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIIIZZ(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        PoiBundle poiBundleLJIILL = LJIILL();
        if (poiBundleLJIILL != null && poiBundleLJIILL.ugcSceneType == UgcSceneType.SPU_UGC_LIST.getValue()) {
            return;
        }
        this.d.LIZ(LJIILL(), null);
    }
}
