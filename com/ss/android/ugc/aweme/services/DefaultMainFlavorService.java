package com.ss.android.ugc.aweme.services;

import com.ss.android.ugc.MonsterSingleTon;

/* loaded from: classes12.dex */
public final class DefaultMainFlavorService implements IMainFlavorService {
    public static volatile DefaultMainFlavorService singletonServiceImplInstanceOfSPI;

    public static DefaultMainFlavorService createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (DefaultMainFlavorService.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new DefaultMainFlavorService();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.services.IMainFlavorService
    public boolean enablePoiPublishExtension() {
        return true;
    }

    public static IMainFlavorService createIMainFlavorServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMainFlavorService.class, z);
        if (serviceFromMap != null) {
            return (IMainFlavorService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }
}
