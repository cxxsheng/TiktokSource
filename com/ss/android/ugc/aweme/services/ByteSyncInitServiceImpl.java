package com.ss.android.ugc.aweme.services;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.legoImp.task.ByteSyncInitTask;
import com.ss.android.ugc.aweme.search.IByteSyncInitService;

/* loaded from: classes37.dex */
public class ByteSyncInitServiceImpl implements IByteSyncInitService {
    public static volatile ByteSyncInitServiceImpl singletonServiceImplInstanceOfSPI;

    public static ByteSyncInitServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (ByteSyncInitServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new ByteSyncInitServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.search.IByteSyncInitService
    public void initByteSyncSdk() {
        ByteSyncInitTask byteSyncInitTask = new ByteSyncInitTask();
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (!ByteSyncInitTask.d) {
            synchronized (ByteSyncInitTask.e) {
                if (!ByteSyncInitTask.d) {
                    byteSyncInitTask.LIZ(applicationContext);
                    ByteSyncInitTask.d = true;
                }
            }
        }
    }

    public static IByteSyncInitService createIByteSyncInitServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IByteSyncInitService.class, z);
        if (serviceFromMap != null) {
            return (IByteSyncInitService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }
}
