package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore;

import X.AbstractC878530YRs;
import X.C1208790hS6;
import X.C937203eh;
import android.view.ViewGroup;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class SearchDoubleFeedLoadMoreCardFactory extends AbstractC878530YRs<C1208790hS6> {
    public static volatile SearchDoubleFeedLoadMoreCardFactory LIZJ;
    public final String LIZIZ = "349494";

    public static SearchDoubleFeedLoadMoreCardFactory LIZ() {
        if (LIZJ == null) {
            synchronized (SearchDoubleFeedLoadMoreCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new SearchDoubleFeedLoadMoreCardFactory();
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
        return new C937203eh(cachalotContext, parent);
    }
}
