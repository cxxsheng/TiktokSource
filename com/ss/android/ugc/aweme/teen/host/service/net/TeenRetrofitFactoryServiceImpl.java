package com.ss.android.ugc.aweme.teen.host.service.net;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.teen.api.ITeenRetrofitFactoryService;
import com.ss.android.ugc.aweme.teen.host.service.net.interceptor.TeenApiMonitorInterceptor;

/* loaded from: classes22.dex */
public final class TeenRetrofitFactoryServiceImpl implements ITeenRetrofitFactoryService {
    public static volatile TeenRetrofitFactoryServiceImpl LIZ;

    public static TeenRetrofitFactoryServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (TeenRetrofitFactoryServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new TeenRetrofitFactoryServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenRetrofitFactoryService
    public final TeenRetrofitFactory LIZIZ() {
        return TeenRetrofitFactory.INSTANCE;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.ITeenRetrofitFactoryService
    public final TeenApiMonitorInterceptor LIZ() {
        return new TeenApiMonitorInterceptor();
    }

    public static ITeenRetrofitFactoryService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITeenRetrofitFactoryService.class, false);
        if (serviceFromMap != null) {
            return (ITeenRetrofitFactoryService) serviceFromMap;
        }
        return LIZLLL();
    }
}
