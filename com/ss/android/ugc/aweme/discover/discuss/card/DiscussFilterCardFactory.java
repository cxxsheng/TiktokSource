package com.ss.android.ugc.aweme.discover.discuss.card;

import X.AbstractC878530YRs;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.discover.discuss.model.DiscussFilterModel;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DiscussFilterCardFactory extends AbstractC878530YRs<DiscussFilterModel> {
    public static volatile DiscussFilterCardFactory LIZIZ;

    public static DiscussFilterCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (DiscussFilterCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new DiscussFilterCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "500983";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new DiscussFilterCard(parent, cachalotContext);
    }
}
