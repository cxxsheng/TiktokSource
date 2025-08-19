package com.ss.android.ugc.aweme.poi.ugc;

import X.C1174604bt;
import X.C1906430zbK;
import X.C1914620zoX;
import X.C2226408h9;
import com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin;
import com.bytedance.ies.ugc.aweme.dito.core.manager.DitoActionManager;
import com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin;
import com.ss.android.ugc.aweme.newdetail.PoiDetailActionProvider;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poidetail.comment.plugin.PoiBusinessUgcFlowFeedMobPlugin;
import com.ss.android.ugc.aweme.poidetail.comment.plugin.PoiBusinessUgcSameUserRequestErrorHandlerPlugin;
import com.ss.android.ugc.aweme.poidetail.comment.plugin.PoiBusinessUgcToolbarTitlePlugin;
import com.ss.android.ugc.aweme.poidetail.comment.plugin.PoiBusinessUgcVideoPlayPlugin;
import com.ss.android.ugc.aweme.poidetail.container.plugin.business.PoiBusinessDitoParamsPlugin;
import com.ss.android.ugc.aweme.poidetail.container.plugin.business.PoiBusinessVideoEventPlugin;
import com.ss.android.ugc.aweme.poidetail.container.plugin.perf.PoiPerfAsyncInflaterPlugin;
import com.ss.android.ugc.aweme.poidetail.container.plugin.perf.PoiPerfGsonOptPlugin;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiUgcRateListScenePlugin extends AbsDitoLifeCyclePlugin {
    public final C2226408h9 d = new C2226408h9();

    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin, X.InterfaceC1911420zjN
    public final String getName() {
        return "ugc_list_scene_plugin";
    }

    public final PoiBundle LJIILL() {
        Object obj = LJ().z.get("poi_bundle");
        if (obj instanceof PoiBundle) {
            return (PoiBundle) obj;
        }
        return null;
    }

    public final PoiDetail LJIILLIIL() {
        Object obj = LJ().z.get("poi_detail");
        if (obj instanceof PoiDetail) {
            return (PoiDetail) obj;
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final void LJFF() {
        super.LJFF();
        LJ().g.LJJIJIIJI().observeForever(new C1174604bt(new ALambdaS921S0100000_37(this, 429)));
        DitoActionManager ditoActionManager = LJ().i;
        PoiDetailActionProvider poiDetailActionProvider = new PoiDetailActionProvider(LJ());
        ditoActionManager.getClass();
        ditoActionManager.LIZ.add(poiDetailActionProvider);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final List<AbsDitoPlugin> LIZLLL() {
        List<AbsDitoPlugin> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new UgcRateListFmpPlugin(), new UgcRateListMobPlugin(), new UgcRateListLynxOptimizePlugin(), new UgcRateListOrderHandlerPlugin(), new UgcRateListToolTipsPlugin(), new PoiBusinessUgcToolbarTitlePlugin());
        listMutableListOf.add(new PoiBusinessDitoParamsPlugin());
        listMutableListOf.add(new PoiBusinessVideoEventPlugin());
        listMutableListOf.add(new PoiBusinessUgcFlowFeedMobPlugin());
        listMutableListOf.add(new PoiPerfGsonOptPlugin());
        listMutableListOf.add(new PoiPerfAsyncInflaterPlugin());
        listMutableListOf.add(new PoiBusinessUgcVideoPlayPlugin());
        listMutableListOf.add(new PoiBusinessUgcSameUserRequestErrorHandlerPlugin());
        return listMutableListOf;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIIIZZ(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        C1914620zoX.LIZ = 0;
        C1914620zoX.LIZIZ = false;
    }
}
