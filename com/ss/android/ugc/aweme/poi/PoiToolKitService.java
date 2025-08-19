package com.ss.android.ugc.aweme.poi;

import X.C3120012t;
import X.C3155014c;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.poi.service.IPoiToolKitService;

/* loaded from: classes38.dex */
public final class PoiToolKitService implements IPoiToolKitService {
    public static volatile PoiToolKitService LIZ;

    public static PoiToolKitService LIZLLL() {
        if (LIZ == null) {
            synchronized (PoiToolKitService.class) {
                if (LIZ == null) {
                    LIZ = new PoiToolKitService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiToolKitService
    public final boolean LIZ() {
        return C3120012t.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiToolKitService
    public final boolean LIZJ() {
        return C3155014c.LIZ();
    }

    public static IPoiToolKitService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPoiToolKitService.class, false);
        if (serviceFromMap != null) {
            return (IPoiToolKitService) serviceFromMap;
        }
        return LIZLLL();
    }
}
