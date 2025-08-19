package com.ss.android.ugc.aweme.bizmodule.c2feed.feed.card;

import X.C1002310c54;
import X.C972830bJW;
import X.C979750bUg;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.ugc.aweme.NearbyFeedDualAnchorInfoStruct;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2AnchorMob {
    public static final C972830bJW<NearbyC2AnchorMob> LIZJ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(123));
    public final NearbyPageType LIZ;
    public final Set<String> LIZIZ;

    public NearbyC2AnchorMob(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZIZ = new HashSet();
    }

    public final void LIZ(String id, NearbyFeedDualAnchorInfoStruct nearbyFeedDualAnchorInfoStruct) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(id, "id");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("aweme_id", id);
        if (nearbyFeedDualAnchorInfoStruct != null) {
            numValueOf = Integer.valueOf(nearbyFeedDualAnchorInfoStruct.getType());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("type", numValueOf);
        eventMapBuilderNewBuilder.appendParam("page_type", C979750bUg.LIZLLL(this.LIZ));
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("nearby_feed_dual_anchor_click", mapBuilder);
    }

    public final void LIZIZ(String id, NearbyFeedDualAnchorInfoStruct nearbyFeedDualAnchorInfoStruct) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(id, "id");
        if (((HashSet) this.LIZIZ).contains(id)) {
            return;
        }
        ((HashSet) this.LIZIZ).add(id);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("aweme_id", id);
        if (nearbyFeedDualAnchorInfoStruct != null) {
            numValueOf = Integer.valueOf(nearbyFeedDualAnchorInfoStruct.getType());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("type", numValueOf);
        eventMapBuilderNewBuilder.appendParam("page_type", C979750bUg.LIZLLL(this.LIZ));
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("nearby_feed_dual_anchor_show", mapBuilder);
    }
}
