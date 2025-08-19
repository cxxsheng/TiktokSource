package com.ss.android.ugc.aweme.bizmodule.c2feed.feed.mob;

import X.InterfaceC1002360c59;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.service.IETKitService;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NearbyC2FeedETKitService implements IETKitService {
    public static volatile NearbyC2FeedETKitService LIZ;

    public static NearbyC2FeedETKitService LIZIZ() {
        if (LIZ == null) {
            synchronized (NearbyC2FeedETKitService.class) {
                if (LIZ == null) {
                    LIZ = new NearbyC2FeedETKitService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.service.IETKitService
    public final List<InterfaceC1002360c59> LIZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1002360c59[]{new InterfaceC1002360c59() { // from class: X.0br7
            @Override // X.InterfaceC1002360c59
            public final void LIZ(Context context, C1002320c55 trackModel) {
                String str;
                Intrinsics.checkNotNullParameter(trackModel, "trackModel");
                if (Intrinsics.areEqual(trackModel.LIZ, "life_finish_payment_page_show") && C983290baO.LJFF) {
                    Object obj = trackModel.LIZIZ.get("poi_id");
                    String str2 = null;
                    if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        str = null;
                    }
                    C983290baO.LJI = str;
                    Object obj2 = trackModel.LIZIZ.get("product_id");
                    if (obj2 instanceof String) {
                        str2 = (String) obj2;
                    }
                    C983290baO.LJII = str2;
                }
            }
        }, new InterfaceC1002360c59() { // from class: X.0cQ5
            @Override // X.InterfaceC1002360c59
            public final void LIZ(Context context, C1002320c55 trackModel) {
                Intrinsics.checkNotNullParameter(trackModel, "trackModel");
                NearbyPageType nearbyPageType = C1000010c1M.LIZ;
                if (C1015350cQ6.LIZ.getEnableOutGrouponCheck()) {
                    C1015410cQC.LIZ(trackModel);
                } else {
                    if (nearbyPageType == null) {
                        return;
                    }
                    C1015410cQC.LIZ(trackModel);
                }
            }
        }});
    }
}
