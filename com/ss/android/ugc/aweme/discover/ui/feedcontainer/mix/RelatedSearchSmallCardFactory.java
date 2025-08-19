package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC878530YRs;
import X.C884890Ygm;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class RelatedSearchSmallCardFactory extends AbstractC878530YRs<SearchMixFeed> {
    public static volatile RelatedSearchSmallCardFactory LIZJ;
    public final String LIZIZ = "1000006";

    public static RelatedSearchSmallCardFactory LIZ() {
        if (LIZJ == null) {
            synchronized (RelatedSearchSmallCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new RelatedSearchSmallCardFactory();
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
        return new C884890Ygm(parent, cachalotContext);
    }
}
