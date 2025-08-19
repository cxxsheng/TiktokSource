package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.card;

import X.AbstractC878530YRs;
import X.C777702u4;
import android.view.ViewGroup;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchAiOriginalCommentListCardFactory extends AbstractC878530YRs<C777702u4> {
    public static volatile SearchAiOriginalCommentListCardFactory LIZJ;
    public final String LIZIZ = "222686";

    public static SearchAiOriginalCommentListCardFactory LIZ() {
        if (LIZJ == null) {
            synchronized (SearchAiOriginalCommentListCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new SearchAiOriginalCommentListCardFactory();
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
        return new SearchAiOriginalCommentListCard(cachalotContext, parent);
    }
}
