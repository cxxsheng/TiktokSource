package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.mlvideo.global;

import X.AbstractC8145030a;
import X.C03D3;
import X.C03D4;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.global.GlobalFeatureProviderService;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes12.dex */
public final class MLGlobalFeatureProviderService implements GlobalFeatureProviderService {
    public static volatile MLGlobalFeatureProviderService LIZIZ;

    public static MLGlobalFeatureProviderService LIZIZ() {
        if (LIZIZ == null) {
            synchronized (MLGlobalFeatureProviderService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MLGlobalFeatureProviderService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.global.GlobalFeatureProviderService
    public final Map<String, AbstractC8145030a> LIZ() {
        MLFeedCountInLifeProvider mLFeedCountInLifeProvider = MLFeedCountInLifeProvider.c;
        mLFeedCountInLifeProvider.getClass();
        C03D4 c03d4 = C03D4.c;
        c03d4.getClass();
        C03D3 c03d3 = C03D3.c;
        c03d3.getClass();
        return MapsKt__MapsKt.mapOf(TuplesKt.to(MLFeedCountInLifeProvider.g, mLFeedCountInLifeProvider), TuplesKt.to(C03D4.e, c03d4), TuplesKt.to(C03D3.e, c03d3));
    }
}
