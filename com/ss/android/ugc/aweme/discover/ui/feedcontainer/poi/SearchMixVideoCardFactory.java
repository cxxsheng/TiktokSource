package com.ss.android.ugc.aweme.discover.ui.feedcontainer.poi;

import X.AbstractC878530YRs;
import X.C1019520cWp;
import X.C869130XwS;
import android.view.ViewGroup;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.search.utils.SearchInternal;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchMixVideoCardFactory extends AbstractC878530YRs<SearchMixFeed> {
    public static volatile SearchMixVideoCardFactory LIZIZ;

    public static SearchMixVideoCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (SearchMixVideoCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchMixVideoCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "9038208";
    }

    @Override // X.C0Z1K, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getViewType(CachalotContext cachalotContext, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        return "life_video_card";
    }

    @Override // X.C0Z1K, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final boolean doAsyncPreloadBeforeCreateCard(CachalotContext cachalotContext, Function0<Boolean> canContinue) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(canContinue, "canContinue");
        return C1019520cWp.LIZ(cachalotContext.LIZJ, SearchInternal.LIZ(false), canContinue);
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C869130XwS(cachalotContext, parent, "9038208");
    }
}
