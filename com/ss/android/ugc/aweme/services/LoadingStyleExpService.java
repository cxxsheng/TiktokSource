package com.ss.android.ugc.aweme.services;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.MonsterSingleTon;

/* loaded from: classes12.dex */
public final class LoadingStyleExpService implements ILoadingStyleExpService {
    public static LoadingStyleExpService createNewServiceImplInstanceForSPI() {
        return new LoadingStyleExpService();
    }

    @Override // com.ss.android.ugc.aweme.services.ILoadingStyleExpService
    public boolean useExperimentV2() {
        long updateVersionCode = AppContextManager.INSTANCE.getUpdateVersionCode();
        if (updateVersionCode != 23900200 && updateVersionCode != 23900300 && updateVersionCode != 23900400 && updateVersionCode != 23900500 && updateVersionCode != 23909900 && updateVersionCode != 23800100 && updateVersionCode != 23800200 && updateVersionCode != 23800300 && updateVersionCode != 23800400 && updateVersionCode != 23800500 && updateVersionCode != 23809900 && updateVersionCode != 23700100 && updateVersionCode != 23700200 && updateVersionCode != 23700300 && updateVersionCode != 23700400 && updateVersionCode != 23700500 && updateVersionCode != 23709900 && updateVersionCode != 23500100 && updateVersionCode != 23500200 && updateVersionCode != 23500300 && updateVersionCode != 23500400 && updateVersionCode != 23500500 && updateVersionCode != 23509900 && updateVersionCode != 23600100 && updateVersionCode != 23600200 && updateVersionCode != 23600300 && updateVersionCode != 23600400 && updateVersionCode != 23600500 && updateVersionCode != 23609900) {
            return false;
        }
        return true;
    }

    public static ILoadingStyleExpService createILoadingStyleExpServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILoadingStyleExpService.class, z);
        if (serviceFromMap != null) {
            return (ILoadingStyleExpService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }
}
