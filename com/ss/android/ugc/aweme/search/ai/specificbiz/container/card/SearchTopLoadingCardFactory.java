package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card;

import X.AbstractC878530YRs;
import android.view.ViewGroup;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchTopLoadingCardFactory extends AbstractC878530YRs<String> {
    public static volatile SearchTopLoadingCardFactory LIZIZ;

    public static SearchTopLoadingCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (SearchTopLoadingCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchTopLoadingCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "666982";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new SearchTopLoadingCard(cachalotContext);
    }
}
