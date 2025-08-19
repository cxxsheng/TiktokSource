package com.ss.android.ugc.aweme.teen.api.quality;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.teen.quality.TeenQualityServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class TeenQualityServiceProxy implements ITeenQualityService {
    public static final TeenQualityServiceProxy INSTANCE = new TeenQualityServiceProxy();
    public final /* synthetic */ ITeenQualityService LIZ;

    @Override // com.ss.android.ugc.aweme.teen.api.quality.ITeenQualityService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.teen.api.quality.ITeenQualityService
    public final boolean LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.teen.api.quality.ITeenQualityService
    public final boolean LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.LIZJ(key);
    }

    public TeenQualityServiceProxy() {
        ITeenQualityService iTeenQualityServiceLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITeenQualityService.class, false);
        if (serviceFromMap != null) {
            iTeenQualityServiceLIZLLL = (ITeenQualityService) serviceFromMap;
        } else {
            iTeenQualityServiceLIZLLL = TeenQualityServiceImpl.LIZLLL();
        }
        this.LIZ = iTeenQualityServiceLIZLLL;
    }
}
