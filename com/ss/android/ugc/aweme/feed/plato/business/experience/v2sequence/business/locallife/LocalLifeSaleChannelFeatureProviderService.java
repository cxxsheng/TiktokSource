package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.locallife;

import X.AbstractC8145030a;
import X.C881003Pp;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.global.GlobalFeatureProviderService;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes12.dex */
public final class LocalLifeSaleChannelFeatureProviderService implements GlobalFeatureProviderService {
    public static volatile LocalLifeSaleChannelFeatureProviderService LIZIZ;

    public static LocalLifeSaleChannelFeatureProviderService LIZIZ() {
        if (LIZIZ == null) {
            synchronized (LocalLifeSaleChannelFeatureProviderService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LocalLifeSaleChannelFeatureProviderService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.global.GlobalFeatureProviderService
    public final Map<String, AbstractC8145030a> LIZ() {
        C881003Pp c881003Pp = C881003Pp.c;
        c881003Pp.getClass();
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(C881003Pp.d, c881003Pp));
    }
}
