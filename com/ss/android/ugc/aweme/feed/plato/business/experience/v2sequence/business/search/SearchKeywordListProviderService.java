package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.search;

import X.AbstractC8145030a;
import X.C03PR;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.global.GlobalFeatureProviderService;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes12.dex */
public final class SearchKeywordListProviderService implements GlobalFeatureProviderService {
    public static volatile SearchKeywordListProviderService LIZIZ;

    public static SearchKeywordListProviderService LIZIZ() {
        if (LIZIZ == null) {
            synchronized (SearchKeywordListProviderService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchKeywordListProviderService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.global.GlobalFeatureProviderService
    public final Map<String, AbstractC8145030a> LIZ() {
        C03PR c03pr = C03PR.c;
        c03pr.getClass();
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(C03PR.f, c03pr));
    }
}
