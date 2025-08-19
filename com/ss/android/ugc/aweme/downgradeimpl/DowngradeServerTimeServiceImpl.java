package com.ss.android.ugc.aweme.downgradeimpl;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.goldbooster_api.time.IServerTimeService;

/* loaded from: classes19.dex */
public final class DowngradeServerTimeServiceImpl implements IServerTimeService {
    public static volatile DowngradeServerTimeServiceImpl LIZ;

    public static DowngradeServerTimeServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (DowngradeServerTimeServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DowngradeServerTimeServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.time.IServerTimeService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.time.IServerTimeService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.time.IServerTimeService
    public final void getServerTime() {
    }

    public static IServerTimeService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IServerTimeService.class, false);
        if (serviceFromMap != null) {
            return (IServerTimeService) serviceFromMap;
        }
        return LIZLLL();
    }
}
