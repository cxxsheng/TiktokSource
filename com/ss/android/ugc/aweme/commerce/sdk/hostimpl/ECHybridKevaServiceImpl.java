package com.ss.android.ugc.aweme.commerce.sdk.hostimpl;

import com.bytedance.android.ec.hybrid.hostapi.IECHybridKevaService;
import com.bytedance.keva.Keva;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECHybridKevaServiceImpl implements IECHybridKevaService {
    public static volatile ECHybridKevaServiceImpl LIZ;

    public static ECHybridKevaServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (ECHybridKevaServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ECHybridKevaServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.ec.hybrid.hostapi.IECHybridKevaService
    public final Map<String, Object> LIZ(Keva keva, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        Intrinsics.checkNotNullParameter(map, "map");
        Map<String, Object> mapBuildNewMap = keva.buildNewMap(map);
        Intrinsics.checkNotNullExpressionValue(mapBuildNewMap, "buildNewMap(...)");
        return mapBuildNewMap;
    }
}
