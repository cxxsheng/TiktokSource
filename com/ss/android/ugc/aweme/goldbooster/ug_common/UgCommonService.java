package com.ss.android.ugc.aweme.goldbooster.ug_common;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.goldbooster.ug_common.common_service.UgLocalCacheService;
import com.ss.android.ugc.aweme.ug_common.IUgCommonService;

/* loaded from: classes19.dex */
public final class UgCommonService implements IUgCommonService {
    public static volatile UgCommonService LIZ;

    public static UgCommonService LJFF() {
        if (LIZ == null) {
            synchronized (UgCommonService.class) {
                if (LIZ == null) {
                    LIZ = new UgCommonService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ug_common.IUgCommonService
    public final void LIZ() {
        UgLocalCacheService ugLocalCacheService = UgLocalCacheService.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.ug_common.IUgCommonService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.ug_common.IUgCommonService
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.ug_common.IUgCommonService
    public final void LIZLLL() {
    }

    public static IUgCommonService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IUgCommonService.class, false);
        if (serviceFromMap != null) {
            return (IUgCommonService) serviceFromMap;
        }
        return LJFF();
    }
}
