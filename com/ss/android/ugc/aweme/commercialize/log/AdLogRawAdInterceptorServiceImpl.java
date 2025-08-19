package com.ss.android.ugc.aweme.commercialize.log;

import X.C12YP;
import X.InterfaceC970480bFj;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes35.dex */
public final class AdLogRawAdInterceptorServiceImpl implements IAdLogRawAdInterceptorService {
    public static volatile AdLogRawAdInterceptorServiceImpl LIZ;

    public static AdLogRawAdInterceptorServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (AdLogRawAdInterceptorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdLogRawAdInterceptorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IAdLogRawAdInterceptorService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdLogRawAdInterceptorService.class, false);
        if (serviceFromMap != null) {
            return (IAdLogRawAdInterceptorService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.log.IAdLogRawAdInterceptorService
    public final void LIZIZ(InterfaceC970480bFj interfaceC970480bFj) {
        C12YP.LIZIZ(interfaceC970480bFj);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.log.IAdLogRawAdInterceptorService
    public final void LIZ(InterfaceC970480bFj interfaceC970480bFj) {
        Object obj = C12YP.LIZ;
        if (interfaceC970480bFj != null) {
            ConcurrentHashMap<InterfaceC970480bFj, Object> concurrentHashMap = C12YP.LIZIZ;
            if (concurrentHashMap.containsKey(interfaceC970480bFj)) {
                concurrentHashMap.remove(interfaceC970480bFj);
            }
        }
    }
}
