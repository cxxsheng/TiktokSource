package com.ss.android.ugc.aweme.discover.ui.feedcontainer.experience;

import X.AbstractC878530YRs;
import X.C1184440gop;
import X.C1184450goq;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.SearchCloudTabConfigSettings;
import com.ss.android.ugc.aweme.search.abtest.experiment.MergeSearchCommonCardExperiment;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Factory extends AbstractC878530YRs<SearchMixFeed> {
    public static volatile Factory LIZIZ;

    public static Factory LIZ() {
        if (LIZIZ == null) {
            synchronized (Factory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new Factory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "1280";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext context, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (MergeSearchCommonCardExperiment.LIZIZ && SearchCloudTabConfigSettings.LIZLLL(context)) {
            return new C1184450goq(parent, context);
        }
        return new C1184440gop(parent, context);
    }
}
