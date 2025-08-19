package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC878530YRs;
import X.C884970Ygu;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class SearchRelatedCardFactory extends AbstractC878530YRs<SearchMixFeed> {
    public static volatile SearchRelatedCardFactory LIZIZ;

    public static SearchRelatedCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (SearchRelatedCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchRelatedCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "6";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C884970Ygu(parent, cachalotContext);
    }
}
