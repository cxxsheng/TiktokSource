package com.ss.android.ugc.aweme.frontier.ws;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.frontier.ws.connect.NetDetectManager;
import com.ss.android.ugc.aweme.frontier.ws.connect.TTNetDetectListener;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class WsExperimentServiceImpl implements WsExperimentService {
    public static volatile WsExperimentServiceImpl singletonServiceImplInstanceOfSPI;

    public static WsExperimentServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (WsExperimentServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new WsExperimentServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsExperimentService
    public void connectWsOnMessageSend(boolean z, String method) {
        Intrinsics.checkNotNullParameter(method, "method");
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.WsExperimentService
    public TTNetDetectListener getTTNetDetectListener() {
        return NetDetectManager.Companion.getInstance();
    }

    public static WsExperimentService createWsExperimentServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(WsExperimentService.class, z);
        if (serviceFromMap != null) {
            return (WsExperimentService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }
}
