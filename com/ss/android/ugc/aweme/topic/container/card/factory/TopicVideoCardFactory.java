package com.ss.android.ugc.aweme.topic.container.card.factory;

import X.AbstractC878530YRs;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.topic.container.card.data.TopicVideoCardStruct;
import com.ss.android.ugc.aweme.topic.container.card.impl.TopicSingleVideoCardImpl;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TopicVideoCardFactory extends AbstractC878530YRs<TopicVideoCardStruct> {
    public static volatile TopicVideoCardFactory LIZJ;
    public final String LIZIZ = "3002";

    public static TopicVideoCardFactory LIZ() {
        if (LIZJ == null) {
            synchronized (TopicVideoCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new TopicVideoCardFactory();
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
        return new TopicSingleVideoCardImpl(cachalotContext, parent);
    }
}
