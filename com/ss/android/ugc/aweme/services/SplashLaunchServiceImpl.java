package com.ss.android.ugc.aweme.services;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.service.SplashLaunchService;

/* loaded from: classes12.dex */
public final class SplashLaunchServiceImpl implements SplashLaunchService {
    public static volatile SplashLaunchServiceImpl singletonServiceImplInstanceOfSPI;

    public static SplashLaunchServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (SplashLaunchServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new SplashLaunchServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.service.SplashLaunchService
    public String getSplashActivitySimpleName() {
        return "SplashActivity";
    }

    public static SplashLaunchService createSplashLaunchServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(SplashLaunchService.class, z);
        if (serviceFromMap != null) {
            return (SplashLaunchService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }
}
