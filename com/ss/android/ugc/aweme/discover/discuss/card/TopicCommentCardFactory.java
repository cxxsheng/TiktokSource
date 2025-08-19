package com.ss.android.ugc.aweme.discover.discuss.card;

import X.AbstractC878530YRs;
import X.C0YQ7;
import android.view.ViewGroup;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.search.abtest.experiment.MergeSearchCommonCardExperiment;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class TopicCommentCardFactory extends AbstractC878530YRs<C0YQ7> {
    public static volatile TopicCommentCardFactory LIZJ;
    public final String LIZIZ = "100017";

    public static TopicCommentCardFactory LIZ() {
        if (LIZJ == null) {
            synchronized (TopicCommentCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new TopicCommentCardFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // X.C0Z1K, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getViewType(CachalotContext cachalotContext, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        return "TopicCommentCard";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return this.LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Lazy lazy = MergeSearchCommonCardExperiment.LIZ;
        if (MergeSearchCommonCardExperiment.LIZIZ) {
            return new TopicCommentCardV1(parent, cachalotContext);
        }
        return new TopicCommentCard(parent, cachalotContext);
    }
}
