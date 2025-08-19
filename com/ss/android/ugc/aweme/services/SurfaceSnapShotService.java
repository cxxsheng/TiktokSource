package com.ss.android.ugc.aweme.services;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.snapshot.SurfaceSnapShotServiceImpl;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SurfaceSnapShotService implements ISurfaceSnapShotService {
    public static final SurfaceSnapShotService INSTANCE = new SurfaceSnapShotService();
    public final /* synthetic */ ISurfaceSnapShotService $$delegate_0;

    @Override // com.ss.android.ugc.aweme.services.ISurfaceSnapShotService
    public void appendInfo(HashMap<String, String> map, String str) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.$$delegate_0.appendInfo(map, str);
    }

    @Override // com.ss.android.ugc.aweme.services.ISurfaceSnapShotService
    public boolean isV3Enable() {
        return this.$$delegate_0.isV3Enable();
    }

    public SurfaceSnapShotService() {
        ISurfaceSnapShotService iSurfaceSnapShotServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISurfaceSnapShotService.class, false);
        if (serviceFromMap != null) {
            iSurfaceSnapShotServiceLIZ = (ISurfaceSnapShotService) serviceFromMap;
        } else {
            iSurfaceSnapShotServiceLIZ = SurfaceSnapShotServiceImpl.LIZ();
        }
        this.$$delegate_0 = iSurfaceSnapShotServiceLIZ;
    }
}
