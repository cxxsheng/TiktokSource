package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.commerce;

import X.AbstractC8145030a;
import X.C842703Aw;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.global.GlobalFeatureProviderService;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes12.dex */
public final class CommerceGlobalFeatureProviderService implements GlobalFeatureProviderService {
    public static volatile CommerceGlobalFeatureProviderService LIZIZ;

    public static CommerceGlobalFeatureProviderService LIZIZ() {
        if (LIZIZ == null) {
            synchronized (CommerceGlobalFeatureProviderService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CommerceGlobalFeatureProviderService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.global.GlobalFeatureProviderService
    public final Map<String, AbstractC8145030a> LIZ() {
        C842703Aw c842703Aw = C842703Aw.c;
        c842703Aw.getClass();
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(C842703Aw.d, c842703Aw));
    }
}
