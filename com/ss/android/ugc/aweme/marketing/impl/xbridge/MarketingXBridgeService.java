package com.ss.android.ugc.aweme.marketing.impl.xbridge;

import X.C1120860fAH;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.ss.android.ugc.aweme.marketing.api.IMarketingXBridgeService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* loaded from: classes12.dex */
public final class MarketingXBridgeService implements IMarketingXBridgeService {
    public static volatile MarketingXBridgeService LIZ;

    public static MarketingXBridgeService LIZIZ() {
        if (LIZ == null) {
            synchronized (MarketingXBridgeService.class) {
                if (LIZ == null) {
                    LIZ = new MarketingXBridgeService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.marketing.api.IMarketingXBridgeService
    public final List<Class<? extends IDLXBridgeMethod>> LIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(C1120860fAH.class);
    }
}
