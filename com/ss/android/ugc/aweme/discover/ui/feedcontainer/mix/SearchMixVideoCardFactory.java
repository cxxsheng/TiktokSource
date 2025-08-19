package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC878530YRs;
import X.C01AP;
import X.C1019520cWp;
import X.C862290XlQ;
import X.C869150XwU;
import android.content.Context;
import android.view.ViewGroup;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.search.utils.SearchInternal;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.Collection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class SearchMixVideoCardFactory extends AbstractC878530YRs<SearchMixFeed> {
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
        return "140160";
    }

    @Override // X.C0Z1K, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final boolean doAsyncPreloadBeforeCreateCard(CachalotContext cachalotContext, Function0<Boolean> canContinue) {
        Collection collectionLIZ;
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(canContinue, "canContinue");
        Context context = cachalotContext.LIZJ;
        if (C862290XlQ.LIZ) {
            collectionLIZ = SearchInternal.LIZIZ();
        } else {
            collectionLIZ = SearchInternal.LIZ(false);
        }
        return C1019520cWp.LIZ(context, collectionLIZ, canContinue);
    }

    @Override // X.C0Z1K, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getViewType(CachalotContext cachalotContext, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        if (C862290XlQ.LIZ && !C01AP.LIZ) {
            return "video_card_new";
        }
        return "video_card";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (C862290XlQ.LIZ) {
            return new C869150XwU(cachalotContext, parent, getCardType());
        }
        return new MixVideoCard(cachalotContext, parent, getCardType());
    }
}
