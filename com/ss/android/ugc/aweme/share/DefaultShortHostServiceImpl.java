package com.ss.android.ugc.aweme.share;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.service.IShortHostService;

/* loaded from: classes38.dex */
public final class DefaultShortHostServiceImpl implements IShortHostService {
    public static volatile DefaultShortHostServiceImpl LIZ;

    public static DefaultShortHostServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (DefaultShortHostServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DefaultShortHostServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IShortHostService
    public final String belong() {
        return "aweme";
    }

    @Override // com.ss.android.ugc.aweme.service.IShortHostService
    public final String shortenShareHost() {
        return "https://lf.snssdk.com/";
    }

    public static IShortHostService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IShortHostService.class, false);
        if (serviceFromMap != null) {
            return (IShortHostService) serviceFromMap;
        }
        return LIZIZ();
    }
}
