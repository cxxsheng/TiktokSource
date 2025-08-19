package com.ss.android.ugc.aweme.crossplatform;

import X.C1532150pre;
import X.C531750KmY;
import com.ss.android.ugc.MonsterSingleTon;

/* loaded from: classes5.dex */
public class CrossPlatformServiceImpl implements ICrossPlatformService {
    public static volatile CrossPlatformServiceImpl LIZ;

    public static CrossPlatformServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (CrossPlatformServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CrossPlatformServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.crossplatform.ICrossPlatformService
    public final String getGeckoAccessKey() {
        return C1532150pre.LJ.LIZ();
    }

    public static ICrossPlatformService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICrossPlatformService.class, false);
        if (serviceFromMap != null) {
            return (ICrossPlatformService) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.crossplatform.ICrossPlatformService
    public final String LIZ(String str) {
        C531750KmY.LIZ.getClass();
        return C531750KmY.LIZJ(str);
    }
}
