package com.ss.android.ugc.aweme.commercialize.service;

import com.ss.android.ugc.MonsterSingleTon;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public final class AdCommonClickExtraParamsService implements IAdCommonClickExtraParamsService {
    public static volatile AdCommonClickExtraParamsService LIZJ;
    public final Map<String, Long> LIZ = new LinkedHashMap();
    public final Map<String, Long> LIZIZ = new LinkedHashMap();

    public static AdCommonClickExtraParamsService LJFF() {
        if (LIZJ == null) {
            synchronized (AdCommonClickExtraParamsService.class) {
                if (LIZJ == null) {
                    LIZJ = new AdCommonClickExtraParamsService();
                }
            }
        }
        return LIZJ;
    }

    public static IAdCommonClickExtraParamsService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdCommonClickExtraParamsService.class, false);
        if (serviceFromMap != null) {
            return (IAdCommonClickExtraParamsService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdCommonClickExtraParamsService
    public final Long LIZJ(String str) {
        if (str != null && str.length() != 0) {
            return (Long) ((LinkedHashMap) this.LIZ).get(str);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdCommonClickExtraParamsService
    public final Long LIZLLL(String str) {
        if (str != null && str.length() != 0) {
            return (Long) ((LinkedHashMap) this.LIZIZ).get(str);
        }
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdCommonClickExtraParamsService
    public final void LIZ(long j, String str) {
        if (str != null && str.length() != 0) {
            this.LIZIZ.put(str, Long.valueOf(j));
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IAdCommonClickExtraParamsService
    public final void LIZIZ(long j, String str) {
        if (str != null && str.length() != 0) {
            this.LIZ.put(str, Long.valueOf(j));
        }
    }
}
