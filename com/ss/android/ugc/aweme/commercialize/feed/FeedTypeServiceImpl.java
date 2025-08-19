package com.ss.android.ugc.aweme.commercialize.feed;

import X.InterfaceC2401131IsO;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes40.dex */
public class FeedTypeServiceImpl implements IFeedTypeService {
    public static volatile FeedTypeServiceImpl singletonServiceImplInstanceOfSPI;

    public static FeedTypeServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (FeedTypeServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new FeedTypeServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedTypeService
    public InterfaceC2401131IsO getNonAdType() {
        return FeedType.NONE;
    }

    public InterfaceC2401131IsO getRawAdType() {
        return FeedType.RAW_AD;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFeedTypeService
    public InterfaceC2401131IsO valueOf(Aweme aweme) {
        return FeedType.valueOf(aweme);
    }

    public static IFeedTypeService createIFeedTypeServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedTypeService.class, z);
        if (serviceFromMap != null) {
            return (IFeedTypeService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }
}
