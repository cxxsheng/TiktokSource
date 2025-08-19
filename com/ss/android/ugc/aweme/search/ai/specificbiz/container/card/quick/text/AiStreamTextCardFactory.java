package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text;

import X.AbstractC878530YRs;
import X.C1207210hPY;
import android.view.ViewGroup;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AiStreamTextCardFactory extends AbstractC878530YRs<C1207210hPY> {
    public static volatile AiStreamTextCardFactory LIZIZ;

    public static AiStreamTextCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (AiStreamTextCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AiStreamTextCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "737614";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        long jCurrentTimeMillis = System.currentTimeMillis();
        AiTextCard aiTextCard = new AiTextCard(cachalotContext, parent);
        aiTextCard.o = Long.valueOf(jCurrentTimeMillis);
        aiTextCard.p = Long.valueOf(System.currentTimeMillis());
        return aiTextCard;
    }
}
