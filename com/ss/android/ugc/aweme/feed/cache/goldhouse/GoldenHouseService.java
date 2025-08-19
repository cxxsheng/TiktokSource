package com.ss.android.ugc.aweme.feed.cache.goldhouse;

import com.ss.android.ugc.aweme.feed.service.IGoldenHouseService;

/* loaded from: classes36.dex */
public final class GoldenHouseService implements IGoldenHouseService {
    public static volatile GoldenHouseService LIZ;

    public static GoldenHouseService LIZIZ() {
        if (LIZ == null) {
            synchronized (GoldenHouseService.class) {
                if (LIZ == null) {
                    LIZ = new GoldenHouseService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IGoldenHouseService
    public final void LIZ() {
        GoldenHouse.LIZ().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IGoldenHouseService
    public final boolean isEnabled() {
        ABConfig.LIZ.getClass();
        return ABConfig.LIZLLL();
    }
}
