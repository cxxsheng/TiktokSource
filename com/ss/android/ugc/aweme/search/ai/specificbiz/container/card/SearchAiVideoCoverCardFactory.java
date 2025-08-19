package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card;

import X.AbstractC878530YRs;
import X.C1203410hJQ;
import android.view.ViewGroup;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchAiVideoCoverCardFactory extends AbstractC878530YRs<C1203410hJQ> {
    public static volatile SearchAiVideoCoverCardFactory LIZIZ;

    public static SearchAiVideoCoverCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (SearchAiVideoCoverCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchAiVideoCoverCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "105604";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new SearchAiVideoCoverCard(cachalotContext);
    }
}
