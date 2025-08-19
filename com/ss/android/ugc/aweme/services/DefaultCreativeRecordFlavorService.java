package com.ss.android.ugc.aweme.services;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes12.dex */
public final class DefaultCreativeRecordFlavorService implements ICreativeRecordFlavorService {
    public static volatile DefaultCreativeRecordFlavorService singletonServiceImplInstanceOfSPI;

    public static DefaultCreativeRecordFlavorService createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (DefaultCreativeRecordFlavorService.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new DefaultCreativeRecordFlavorService();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.services.ICreativeRecordFlavorService
    public int getRecordPermissionGuideTitleResId() {
        return R.string.__res_0x7f117479;
    }

    public static ICreativeRecordFlavorService createICreativeRecordFlavorServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICreativeRecordFlavorService.class, z);
        if (serviceFromMap != null) {
            return (ICreativeRecordFlavorService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }
}
