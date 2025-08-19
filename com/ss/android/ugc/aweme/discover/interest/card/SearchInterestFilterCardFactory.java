package com.ss.android.ugc.aweme.discover.interest.card;

import X.AbstractC878530YRs;
import X.C407700Frx;
import android.view.ViewGroup;
import com.google.gson.JsonObject;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class SearchInterestFilterCardFactory extends AbstractC878530YRs<C407700Frx> {
    public static volatile SearchInterestFilterCardFactory LIZJ;
    public final String LIZIZ = "798393";

    public static SearchInterestFilterCardFactory LIZ() {
        if (LIZJ == null) {
            synchronized (SearchInterestFilterCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new SearchInterestFilterCardFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // X.C0Z1K, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getViewType(CachalotContext cachalotContext, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        return "798393";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return this.LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new SearchInterestFilterCard(parent, cachalotContext);
    }
}
