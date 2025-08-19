package com.ss.android.ugc.aweme.ml.video.channel.feature;

import X.AbstractC8145030a;
import X.C803502yE;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.global.GlobalFeatureProviderService;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes12.dex */
public final class MLChannelGlobalFeatureProviderService implements GlobalFeatureProviderService {
    public static volatile MLChannelGlobalFeatureProviderService LIZIZ;

    public static MLChannelGlobalFeatureProviderService LIZIZ() {
        if (LIZIZ == null) {
            synchronized (MLChannelGlobalFeatureProviderService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MLChannelGlobalFeatureProviderService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.global.GlobalFeatureProviderService
    public final Map<String, AbstractC8145030a> LIZ() {
        C803502yE c803502yE = C803502yE.c;
        c803502yE.getClass();
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(C803502yE.d, c803502yE));
    }
}
