package com.ss.android.ugc.aweme.services.scheduledpublish;

import com.ss.android.ugc.MonsterSingleTon;

/* loaded from: classes11.dex */
public final class IScheduledPublishServiceImpl implements IScheduledPublishService {
    public static volatile IScheduledPublishServiceImpl singletonServiceImplInstanceOfSPI;

    public static IScheduledPublishServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (IScheduledPublishServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new IScheduledPublishServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.services.scheduledpublish.IScheduledPublishService
    public boolean enableScheduledPublish() {
        return ScheduledPublishShowLocationExperiment.INSTANCE.enableShow();
    }

    public static IScheduledPublishService createIScheduledPublishServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IScheduledPublishService.class, z);
        if (serviceFromMap != null) {
            return (IScheduledPublishService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }
}
