package com.ss.android.ugc.aweme.teen.quality;

import com.ss.android.ugc.aweme.teen.api.quality.ITeenQualityService;
import com.ss.android.ugc.aweme.teen.common.settings.TeenColdLaunchDelayExp;
import com.ss.android.ugc.aweme.teen.common.settings.TeenColdLaunchOptExp;
import com.ss.android.ugc.aweme.teen.common.settings.TeenColdLaunchOptExpV2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenQualityServiceImpl implements ITeenQualityService {
    public static volatile TeenQualityServiceImpl LIZ;

    public static TeenQualityServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (TeenQualityServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new TeenQualityServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.api.quality.ITeenQualityService
    public final boolean LIZ() {
        return TeenColdLaunchOptExpV2.INSTANCE.getEnable();
    }

    @Override // com.ss.android.ugc.aweme.teen.api.quality.ITeenQualityService
    public final boolean LIZIZ() {
        return TeenColdLaunchOptExp.INSTANCE.getEnable();
    }

    @Override // com.ss.android.ugc.aweme.teen.api.quality.ITeenQualityService
    public final boolean LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return TeenColdLaunchDelayExp.LIZ(key);
    }
}
