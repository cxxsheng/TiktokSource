package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card;

import X.AbstractC878530YRs;
import X.C1207390hPq;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchAiLoadingCardFactory extends AbstractC878530YRs<AiCardClientDataHolder> {
    public static volatile SearchAiLoadingCardFactory LIZIZ;

    public static SearchAiLoadingCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (SearchAiLoadingCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchAiLoadingCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "999667";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C1207390hPq(cachalotContext, parent);
    }
}
