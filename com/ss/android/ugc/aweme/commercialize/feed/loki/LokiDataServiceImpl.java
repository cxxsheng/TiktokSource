package com.ss.android.ugc.aweme.commercialize.feed.loki;

import X.C1567810qnA;
import X.C1568020qnV;
import X.InterfaceC1519340pWz;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.loki.ILokiDataService;
import java.util.Map;

/* loaded from: classes26.dex */
public final class LokiDataServiceImpl implements ILokiDataService {
    public static volatile LokiDataServiceImpl LIZ;

    public static LokiDataServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (LokiDataServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LokiDataServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.loki.ILokiDataService
    public final C1567810qnA LIZ() {
        return new C1567810qnA();
    }

    @Override // com.ss.android.ugc.aweme.loki.ILokiDataService
    public final Map<String, Class<? extends InterfaceC1519340pWz>> u1() {
        return C1568020qnV.LIZ();
    }

    public static ILokiDataService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILokiDataService.class, false);
        if (serviceFromMap != null) {
            return (ILokiDataService) serviceFromMap;
        }
        return LIZJ();
    }
}
