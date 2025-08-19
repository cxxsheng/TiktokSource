package com.ss.android.ugc.aweme.goldbooster_api;

import com.ss.android.ugc.MonsterSingleTon;

/* loaded from: classes12.dex */
public final class HomeEntranceMobServiceDummy implements IHomeEntranceMobService {
    public static volatile HomeEntranceMobServiceDummy LIZ;

    public static HomeEntranceMobServiceDummy LIZIZ() {
        if (LIZ == null) {
            synchronized (HomeEntranceMobServiceDummy.class) {
                if (LIZ == null) {
                    LIZ = new HomeEntranceMobServiceDummy();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IHomeEntranceMobService
    public final void mobEntranceBottomEvent(String str) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IHomeEntranceMobService
    public final void mobEntranceTopRightEvent(String str) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IHomeEntranceMobService
    public final void mobLuckyBagEntranceInVisibleEvent() {
    }

    public static IHomeEntranceMobService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomeEntranceMobService.class, false);
        if (serviceFromMap != null) {
            return (IHomeEntranceMobService) serviceFromMap;
        }
        return LIZIZ();
    }
}
