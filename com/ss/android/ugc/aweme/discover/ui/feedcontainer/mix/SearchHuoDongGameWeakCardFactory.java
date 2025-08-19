package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

/* loaded from: classes12.dex */
public final class SearchHuoDongGameWeakCardFactory extends SearchGameWeakCardFactory {
    public static volatile SearchHuoDongGameWeakCardFactory LIZJ;

    public static SearchHuoDongGameWeakCardFactory LIZIZ() {
        if (LIZJ == null) {
            synchronized (SearchHuoDongGameWeakCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new SearchHuoDongGameWeakCardFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchGameWeakCardFactory, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "5929600";
    }
}
