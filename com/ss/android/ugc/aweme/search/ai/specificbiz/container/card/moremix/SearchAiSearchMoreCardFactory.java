package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.moremix;

import X.AbstractC878530YRs;
import X.C1031310cpq;
import android.view.ViewGroup;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchAiSearchMoreCardFactory extends AbstractC878530YRs<SearchAISearchMoreCardModel> {
    public static volatile SearchAiSearchMoreCardFactory LIZIZ;

    public static SearchAiSearchMoreCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (SearchAiSearchMoreCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchAiSearchMoreCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "999888";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C1031310cpq(cachalotContext);
    }
}
