package com.ss.android.ugc.aweme.feed.feature;

import X.C030A;
import X.C030B;
import X.InterfaceC803402yD;
import com.ss.android.ugc.aweme.feed.model.FeedNegativeFeedbackChecker;
import com.ss.android.ugc.aweme.feed.service.IFeatureProviderService;
import java.util.Collection;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RecommendFeatureProvider implements IFeatureProviderService {
    public static RecommendFeatureProvider LIZIZ() {
        return new RecommendFeatureProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeatureProviderService
    public final Collection<C030B> LIZ() {
        return C030A.LIZ(TuplesKt.to("recommend_feed_skipped_id_list_total", new InterfaceC803402yD() { // from class: X.03OT
            @Override // X.InterfaceC803402yD
            public final Object LIZ(String name, C02FP c02fp) {
                Intrinsics.checkNotNullParameter(name, "name");
                FeedNegativeFeedbackChecker.Companion.getClass();
                return FeedNegativeFeedbackChecker.skippedIdList;
            }
        }), TuplesKt.to("recommend_feed_disliked_id_list_total", new InterfaceC803402yD() { // from class: X.03OU
            @Override // X.InterfaceC803402yD
            public final Object LIZ(String name, C02FP c02fp) {
                Intrinsics.checkNotNullParameter(name, "name");
                FeedNegativeFeedbackChecker.Companion.getClass();
                return FeedNegativeFeedbackChecker.dislikedIdList;
            }
        }));
    }
}
