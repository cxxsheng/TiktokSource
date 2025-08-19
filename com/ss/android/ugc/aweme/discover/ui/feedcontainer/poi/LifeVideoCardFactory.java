package com.ss.android.ugc.aweme.discover.ui.feedcontainer.poi;

import X.AbstractC878530YRs;
import X.C869130XwS;
import android.view.ViewGroup;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LifeVideoCardFactory extends AbstractC878530YRs<SearchMixFeed> {
    public static volatile LifeVideoCardFactory LIZIZ;

    public static LifeVideoCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (LifeVideoCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LifeVideoCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "3947264";
    }

    @Override // X.C0Z1K, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getViewType(CachalotContext cachalotContext, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        return "life_video_card";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C869130XwS(cachalotContext, parent, null);
    }
}
