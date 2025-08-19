package com.ss.android.ugc.aweme.services;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.poi.service.IPoiConflictWithTagService;
import com.ss.android.ugc.aweme.settings.PoiAnchorConflictWithTagExperiment;
import kotlin.Lazy;

/* loaded from: classes12.dex */
public final class PoiConflictWithTagServiceImpl implements IPoiConflictWithTagService {
    public static volatile PoiConflictWithTagServiceImpl singletonServiceImplInstanceOfSPI;

    public static PoiConflictWithTagServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (PoiConflictWithTagServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new PoiConflictWithTagServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.poi.service.IPoiConflictWithTagService
    public boolean enableExperiment() {
        Lazy lazy = PoiAnchorConflictWithTagExperiment.LIZ;
        if (((Number) PoiAnchorConflictWithTagExperiment.LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    public static IPoiConflictWithTagService createIPoiConflictWithTagServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPoiConflictWithTagService.class, z);
        if (serviceFromMap != null) {
            return (IPoiConflictWithTagService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }
}
