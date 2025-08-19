package com.bytedance.locallife.aweme.groupon.container.api;

import X.C976390bPG;
import com.bytedance.locallife.aweme.groupon.api.IGroupPageConfigService;
import com.bytedance.locallife.aweme.groupon.struct.PoiHalfScreenFilterConfig;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;

/* loaded from: classes17.dex */
public final class GroupPageConfigService implements IGroupPageConfigService {
    public static volatile GroupPageConfigService LIZ;

    public static GroupPageConfigService LIZIZ() {
        if (LIZ == null) {
            synchronized (GroupPageConfigService.class) {
                if (LIZ == null) {
                    LIZ = new GroupPageConfigService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.locallife.aweme.groupon.api.IGroupPageConfigService
    public final PoiHalfScreenFilterConfig LIZ() {
        C976390bPG c976390bPG = NearbyPageConfig.Companion;
        NearbyPageType nearbyPageType = NearbyPageType.TAB_GROUP_BUY;
        c976390bPG.getClass();
        NearbyPageConfig nearbyPageConfigLIZ = C976390bPG.LIZ(nearbyPageType);
        if (nearbyPageConfigLIZ != null) {
            return nearbyPageConfigLIZ.poiHalfScreenFilterConfig();
        }
        return null;
    }
}
