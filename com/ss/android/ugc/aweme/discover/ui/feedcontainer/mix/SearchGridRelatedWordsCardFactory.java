package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC878530YRs;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.discover.model.SearchAwemeFeed;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchGridRelatedWordsCardFactory extends AbstractC878530YRs<SearchAwemeFeed> {
    public static volatile SearchGridRelatedWordsCardFactory LIZIZ;

    public static SearchGridRelatedWordsCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (SearchGridRelatedWordsCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchGridRelatedWordsCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "9689472";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new SearchGridRelatedWordsCard(parent, cachalotContext);
    }
}
