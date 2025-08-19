package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC878530YRs;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MixSingleCommentCardFactory extends AbstractC878530YRs<SearchMixFeed> {
    public static volatile MixSingleCommentCardFactory LIZIZ;

    public static MixSingleCommentCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (MixSingleCommentCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MixSingleCommentCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "641233234";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MixSingleCommentCard(parent, cachalotContext);
    }
}
