package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC878530YRs;
import X.C01AP;
import X.C869150XwU;
import android.view.ViewGroup;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class MixPhotosCardFactory extends AbstractC878530YRs<SearchMixFeed> {
    public static volatile MixPhotosCardFactory LIZIZ;

    public static MixPhotosCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (MixPhotosCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MixPhotosCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "6462592";
    }

    @Override // X.C0Z1K, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getViewType(CachalotContext cachalotContext, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        return "video_card";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (C01AP.LIZ) {
            return new C869150XwU(cachalotContext, parent, null);
        }
        return new MixVideoCard(cachalotContext, parent, null);
    }
}
