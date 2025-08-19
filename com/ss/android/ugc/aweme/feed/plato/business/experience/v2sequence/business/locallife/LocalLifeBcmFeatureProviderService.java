package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.locallife;

import X.AbstractC8145030a;
import X.C1015970cR6;
import X.C803702yG;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.global.GlobalFeatureProviderService;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes12.dex */
public final class LocalLifeBcmFeatureProviderService implements GlobalFeatureProviderService {
    public static volatile LocalLifeBcmFeatureProviderService LIZIZ;

    public static LocalLifeBcmFeatureProviderService LIZIZ() {
        if (LIZIZ == null) {
            synchronized (LocalLifeBcmFeatureProviderService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LocalLifeBcmFeatureProviderService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.global.GlobalFeatureProviderService
    public final Map<String, AbstractC8145030a> LIZ() {
        C1015970cR6 c1015970cR6 = C1015970cR6.c;
        c1015970cR6.getClass();
        C803702yG c803702yG = C803702yG.c;
        c803702yG.getClass();
        return MapsKt__MapsKt.mapOf(TuplesKt.to(C1015970cR6.d, c1015970cR6), TuplesKt.to(C803702yG.d, c803702yG));
    }
}
