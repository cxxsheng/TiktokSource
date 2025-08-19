package com.ss.android.ugc.aweme.poi.ugc;

import X.C863903Ja;
import com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin;
import com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poidetail.comment.plugin.PoiBusinessUgcFlowFeedMobPlugin;
import com.ss.android.ugc.aweme.poidetail.comment.plugin.PoiBusinessUgcOrderHandlerPlugin;
import com.ss.android.ugc.aweme.poidetail.comment.plugin.PoiBusinessUgcVideoPlayPlugin;
import com.ss.android.ugc.aweme.poidetail.container.plugin.business.PoiBusinessVideoEventPlugin;
import com.ss.android.ugc.aweme.poidetail.container.plugin.perf.PoiPerfGsonOptPlugin;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS921S0100000_37;

/* loaded from: classes32.dex */
public final class CommentTabUgcRateListScenePlugin extends AbsDitoLifeCyclePlugin {
    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin, X.InterfaceC1911420zjN
    public final String getName() {
        return "ugc_list_scene_plugin";
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final void LJFF() {
        super.LJFF();
        LJ().g.LJJIJIIJI().observeForever(new C863903Ja(new ALambdaS921S0100000_37(this, 426)));
    }

    public final PoiDetail LJIILL() {
        Object obj = LJ().z.get("poi_detail");
        if (obj instanceof PoiDetail) {
            return (PoiDetail) obj;
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final List<AbsDitoPlugin> LIZLLL() {
        List<AbsDitoPlugin> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new CommentTabRateFmpPlugin());
        listMutableListOf.add(new PoiBusinessVideoEventPlugin());
        listMutableListOf.add(new PoiBusinessUgcFlowFeedMobPlugin());
        listMutableListOf.add(new PoiPerfGsonOptPlugin());
        listMutableListOf.add(new PoiBusinessUgcVideoPlayPlugin());
        listMutableListOf.add(new PoiBusinessUgcOrderHandlerPlugin());
        return listMutableListOf;
    }
}
