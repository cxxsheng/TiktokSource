package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC878530YRs;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchRecommendCellBAdCardFactory extends AbstractC878530YRs<SearchMixFeed> {
    public static volatile SearchRecommendCellBAdCardFactory LIZIZ;

    public static SearchRecommendCellBAdCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (SearchRecommendCellBAdCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchRecommendCellBAdCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "92928";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new SearchRecommendCellBCard(parent, cachalotContext);
    }
}
