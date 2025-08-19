package com.ss.android.ugc.aweme.live.util.ai;

import X.AbstractC8318036r;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.LogLogicFeatures;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes12.dex */
public final class LiveLogLogicFeatureProviderService implements LogLogicFeatures {
    public static volatile LiveLogLogicFeatureProviderService LIZIZ;

    public static LiveLogLogicFeatureProviderService LIZIZ() {
        if (LIZIZ == null) {
            synchronized (LiveLogLogicFeatureProviderService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LiveLogLogicFeatureProviderService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.LogLogicFeatures
    public final List<AbstractC8318036r> LIZ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
