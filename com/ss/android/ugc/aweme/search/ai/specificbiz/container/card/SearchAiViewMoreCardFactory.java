package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card;

import X.AbstractC878530YRs;
import X.C1194610h5E;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchAiViewMoreCardFactory extends AbstractC878530YRs<AiCardClientDataHolder> {
    public static volatile SearchAiViewMoreCardFactory LIZIZ;

    public static SearchAiViewMoreCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (SearchAiViewMoreCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchAiViewMoreCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "999890";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C1194610h5E(cachalotContext);
    }
}
