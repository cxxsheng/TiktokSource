package com.ss.android.ugc.aweme.search.card;

import X.AbstractC878530YRs;
import X.C777802u5;
import android.view.ViewGroup;
import com.google.gson.JsonObject;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class LoadMoreCardFactory extends AbstractC878530YRs<C777802u5> {
    public static volatile LoadMoreCardFactory LIZJ;
    public final String LIZIZ = "775615";

    public static LoadMoreCardFactory LIZ() {
        if (LIZJ == null) {
            synchronized (LoadMoreCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new LoadMoreCardFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // X.C0Z1K, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getViewType(CachalotContext cachalotContext, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        return "775615";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return this.LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ClickToLoadMoreCard(parent, cachalotContext);
    }
}
