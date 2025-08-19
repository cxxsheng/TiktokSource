package com.ss.android.ugc.aweme.lancet.refact;

import X.C802830VUo;
import com.ss.android.common.util.IServerClockTimeInvoker;
import com.ss.android.ugc.MonsterSingleTon;

/* loaded from: classes13.dex */
public class ServerClockTimeInvoker implements IServerClockTimeInvoker {
    public static volatile ServerClockTimeInvoker singletonServiceImplInstanceOfSPI;

    public static ServerClockTimeInvoker createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (ServerClockTimeInvoker.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new ServerClockTimeInvoker();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.common.util.IServerClockTimeInvoker
    public int invokeGetServerTime() {
        return C802830VUo.LIZ();
    }

    @Override // com.ss.android.common.util.IServerClockTimeInvoker
    public long invokeGetServerTimeMs() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = C802830VUo.LIZ;
        if (j > 0) {
            return (j + jCurrentTimeMillis) - C802830VUo.LIZIZ;
        }
        return jCurrentTimeMillis;
    }

    public static IServerClockTimeInvoker createIServerClockTimeInvokerbyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IServerClockTimeInvoker.class, z);
        if (serviceFromMap != null) {
            return (IServerClockTimeInvoker) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }
}
