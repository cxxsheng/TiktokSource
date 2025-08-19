package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2;

import X.AbstractC878530YRs;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchAiQueryCardFactory extends AbstractC878530YRs<SearchAiQueryData> {
    public static volatile SearchAiQueryCardFactory LIZJ;
    public final String LIZIZ = "999666";

    public static SearchAiQueryCardFactory LIZ() {
        if (LIZJ == null) {
            synchronized (SearchAiQueryCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new SearchAiQueryCardFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return this.LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new SearchAiQueryCard(cachalotContext, parent);
    }
}
