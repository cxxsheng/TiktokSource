package com.ss.android.ugc.aweme.discover.hotspot_ai;

import X.AbstractC878530YRs;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class HotSpotDynamicTabCardFactory extends AbstractC878530YRs<SearchMixFeed> {
    public static volatile HotSpotDynamicTabCardFactory LIZIZ;

    public static HotSpotDynamicTabCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (HotSpotDynamicTabCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new HotSpotDynamicTabCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "888903";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new HotSpotDynamicTabCard(parent, cachalotContext);
    }
}
