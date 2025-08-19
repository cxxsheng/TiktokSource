package com.ss.android.ugc.aweme.im.sdk.providedservices;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.service.IInternalMessageSplitService;

/* loaded from: classes12.dex */
public final class InternalMessageSplitService implements IInternalMessageSplitService {
    public static volatile InternalMessageSplitService singletonServiceImplInstanceOfSPI;

    public static InternalMessageSplitService createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (InternalMessageSplitService.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new InternalMessageSplitService();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IInternalMessageSplitService
    public boolean isImPageSplitToFamiliar() {
        return false;
    }

    public static IInternalMessageSplitService createIInternalMessageSplitServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IInternalMessageSplitService.class, z);
        if (serviceFromMap != null) {
            return (IInternalMessageSplitService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }
}
