package com.ss.android.ugc.aweme.poidetail.comment.plugin;

import X.C1002310c54;
import X.C1908960zfP;
import X.C1909080zfb;
import X.C1EBH;
import Y.ASListenerS25S0100000_37;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.interact.AbstractInteractBehavior;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedHead;
import com.ss.android.ugc.aweme.poidetail.comment.plugin.PoiBusinessUgcFlowFeedMobPlugin;
import com.ss.android.ugc.aweme.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiBusinessUgcFlowFeedMobPlugin extends PoiDetailBizContainerPlugin {
    public boolean d;

    public final boolean LJIIZILJ() {
        Boolean bool;
        Object obj = LJ().z.get("isSlideDownReportOpen");
        if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void LJIJ() {
        String str;
        String str2;
        String str3;
        HashMap<String, String> map;
        PoiUgcFeedHead poiUgcFeedHead;
        String str4;
        if (LJIIZILJ() && this.d) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            PoiBundle poiBundleLJIILL = LJIILL();
            Integer numValueOf = null;
            if (poiBundleLJIILL != null) {
                str = poiBundleLJIILL.poiId;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("poi_id", str);
            PoiBundle poiBundleLJIILL2 = LJIILL();
            String str5 = "";
            if (poiBundleLJIILL2 == null || (str2 = poiBundleLJIILL2.serviceType) == null) {
                str2 = "";
            }
            eventMapBuilderNewBuilder.appendParam("service_type", str2);
            PoiBundle poiBundleLJIILL3 = LJIILL();
            if (poiBundleLJIILL3 == null || (str3 = poiBundleLJIILL3.awemeid) == null) {
                str3 = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", str3);
            PoiBundle poiBundleLJIILL4 = LJIILL();
            if (poiBundleLJIILL4 != null && (str4 = poiBundleLJIILL4.authorId) != null) {
                str5 = str4;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", str5);
            PoiBundle poiBundleLJIILL5 = LJIILL();
            if (poiBundleLJIILL5 != null) {
                map = poiBundleLJIILL5.ugcMobParams;
            } else {
                map = null;
            }
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
            DitoViewModel viewModel = LJ();
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) viewModel.r).get("body");
            if (copyOnWriteArrayList != null) {
                ArrayList arrayList = new ArrayList();
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof C1909080zfb) {
                        arrayList.add(next);
                    }
                }
                BaseDitoModel baseDitoModel = (BaseDitoModel) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
                if (baseDitoModel != null && (poiUgcFeedHead = (PoiUgcFeedHead) baseDitoModel.LIZJ()) != null) {
                    numValueOf = Integer.valueOf(poiUgcFeedHead.getValidCount());
                }
            }
            eventMapBuilderNewBuilder.appendParam("valid_comment_cnt", numValueOf);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("slide_on_poi_comment_area", mapBuilder);
            this.d = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.poidetail.container.plugin.PoiDetailBizContainerPlugin
    public final void LJIILLIIL(C1908960zfP data) {
        Intrinsics.checkNotNullParameter(data, "data");
        DitoFragment ditoFragmentLIZIZ = LIZIZ();
        if (ditoFragmentLIZIZ != null) {
            RecyclerView recyclerView = ditoFragmentLIZIZ.l;
            if (recyclerView != null) {
                recyclerView.addOnScrollListener(new ASListenerS25S0100000_37(this, 17));
            }
            AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW = ditoFragmentLIZIZ.dW();
            if (abstractInteractBehaviorDW != null) {
                ((ArrayList) abstractInteractBehaviorDW.h).add(new C1EBH() { // from class: X.0zgP
                    public boolean LIZ;

                    @Override // X.C1EBH
                    public final void LIZ() {
                        this.LIZ = false;
                    }

                    @Override // X.C1EBH
                    public final void LIZIZ(int i) {
                        if (!this.LIZ) {
                            this.LIZ = true;
                            PoiBusinessUgcFlowFeedMobPlugin poiBusinessUgcFlowFeedMobPlugin = this.LIZIZ;
                            if (poiBusinessUgcFlowFeedMobPlugin.LJIIZILJ()) {
                                poiBusinessUgcFlowFeedMobPlugin.d = true;
                                return;
                            }
                            return;
                        }
                        if (i <= 0) {
                            return;
                        }
                        this.LIZIZ.LJIJ();
                    }
                });
            }
        }
    }
}
