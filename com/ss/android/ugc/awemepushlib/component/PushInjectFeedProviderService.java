package com.ss.android.ugc.awemepushlib.component;

import X.AbstractC8145030a;
import X.C1138070fc2;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.global.GlobalFeatureProviderService;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes12.dex */
public final class PushInjectFeedProviderService implements GlobalFeatureProviderService {
    public static volatile PushInjectFeedProviderService LIZIZ;

    public static PushInjectFeedProviderService LIZIZ() {
        if (LIZIZ == null) {
            synchronized (PushInjectFeedProviderService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PushInjectFeedProviderService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.global.GlobalFeatureProviderService
    public final Map<String, AbstractC8145030a> LIZ() {
        C1138070fc2 c1138070fc2 = C1138070fc2.c;
        c1138070fc2.getClass();
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(C1138070fc2.e, c1138070fc2));
    }
}
