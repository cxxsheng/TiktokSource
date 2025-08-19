package com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card;

import X.AbstractC878530YRs;
import X.C1184390gok;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchGoodFilterSortCardFactoryNew extends AbstractC878530YRs<SearchAggregateCommodity> {
    public static volatile SearchGoodFilterSortCardFactoryNew LIZIZ;

    public static SearchGoodFilterSortCardFactoryNew LIZ() {
        if (LIZIZ == null) {
            synchronized (SearchGoodFilterSortCardFactoryNew.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchGoodFilterSortCardFactoryNew();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "1060";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C1184390gok(parent, cachalotContext);
    }
}
