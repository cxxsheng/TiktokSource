package com.ss.android.ugc.aweme.search.music;

import X.AbstractC878530YRs;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.discover.model.SearchMusic;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchMusicTopCardCardFactory extends AbstractC878530YRs<SearchMusic> {
    public static volatile SearchMusicTopCardCardFactory LIZIZ;

    public static SearchMusicTopCardCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (SearchMusicTopCardCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchMusicTopCardCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "8107392";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new SearchMusicTopCard(cachalotContext);
    }
}
