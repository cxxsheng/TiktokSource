package com.ss.android.ugc.aweme.services;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.property.BeautyModel;
import com.ss.android.ugc.aweme.services.settings.IFetchSettingService;

/* loaded from: classes9.dex */
public final class FetchSettingServiceImpl implements IFetchSettingService {
    public static volatile FetchSettingServiceImpl singletonServiceImplInstanceOfSPI;

    public static FetchSettingServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (FetchSettingServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new FetchSettingServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.services.settings.IFetchSettingService
    public int getBeautyModel() {
        return BeautyModel.LIZ();
    }

    public static IFetchSettingService createIFetchSettingServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFetchSettingService.class, z);
        if (serviceFromMap != null) {
            return (IFetchSettingService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }
}
