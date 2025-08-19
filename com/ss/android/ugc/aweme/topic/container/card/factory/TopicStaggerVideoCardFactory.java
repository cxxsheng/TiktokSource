package com.ss.android.ugc.aweme.topic.container.card.factory;

import X.AbstractC878530YRs;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.topic.container.card.data.TopicVideoCardStruct;
import com.ss.android.ugc.aweme.topic.container.card.impl.TopicStaggerVideoCardImpl;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TopicStaggerVideoCardFactory extends AbstractC878530YRs<TopicVideoCardStruct> {
    public static volatile TopicStaggerVideoCardFactory LIZJ;
    public final String LIZIZ = "3003";

    public static TopicStaggerVideoCardFactory LIZ() {
        if (LIZJ == null) {
            synchronized (TopicStaggerVideoCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new TopicStaggerVideoCardFactory();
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
        return new TopicStaggerVideoCardImpl(cachalotContext, parent);
    }
}
