package com.ss.android.ugc.aweme.platform.collect.func;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.platform.collect.api.ICollectService;
import com.ss.android.ugc.aweme.platform.collect.imp.aweme.AwemeCollectEventManager;

/* loaded from: classes19.dex */
public final class CollectServiceImp implements ICollectService {
    public static volatile CollectServiceImp LIZIZ;

    public static CollectServiceImp LIZLLL() {
        if (LIZIZ == null) {
            synchronized (CollectServiceImp.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CollectServiceImp();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.platform.collect.api.ICollectService
    public final AwemeCollectEventManager LIZ() {
        return AwemeCollectEventManager.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.platform.collect.api.ICollectService
    public final void LIZIZ() {
    }

    public static ICollectService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICollectService.class, false);
        if (serviceFromMap != null) {
            return (ICollectService) serviceFromMap;
        }
        return LIZLLL();
    }
}
