package com.ss.android.ugc.aweme.frontier.ws;

import android.app.Application;
import com.ss.android.ugc.MonsterSingleTon;

/* loaded from: classes21.dex */
public final class WsActivityListenerServiceImpl implements WsActivityListenerService {
    public static volatile WsActivityListenerServiceImpl singletonServiceImplInstanceOfSPI;

    public static WsActivityListenerServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (WsActivityListenerServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new WsActivityListenerServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsActivityListenerService
    public Application.ActivityLifecycleCallbacks getActivityLifecycleCallbacks() {
        return new WsActivityLifecycleCallbacks();
    }

    public static WsActivityListenerService createWsActivityListenerServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(WsActivityListenerService.class, z);
        if (serviceFromMap != null) {
            return (WsActivityListenerService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }
}
