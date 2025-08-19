package com.ss.android.ugc.aweme.discover.ui.feedcontainer.poi;

import X.AbstractC878530YRs;
import X.C1188060guf;
import X.C1188070gug;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchContentFilterFactoryDataType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.SearchCloudTabConfigSettings;
import com.ss.android.ugc.aweme.search.abtest.experiment.MergeSearchCommonCardExperiment;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SearchContentFilterFactory extends AbstractC878530YRs<SearchContentFilterFactoryDataType> {
    public static volatile SearchContentFilterFactory LIZJ;
    public final String LIZIZ = "9356288";

    public static SearchContentFilterFactory LIZ() {
        if (LIZJ == null) {
            synchronized (SearchContentFilterFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new SearchContentFilterFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return this.LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (MergeSearchCommonCardExperiment.LIZIZ && SearchCloudTabConfigSettings.LIZLLL(cachalotContext)) {
            return new C1188060guf(cachalotContext, parent);
        }
        return new C1188070gug(cachalotContext, parent);
    }
}
