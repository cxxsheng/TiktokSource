package com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card;

/* loaded from: classes12.dex */
public final class SearchGoodLiveAdInfoCardFactory extends SearchGoodLiveAdCardFactory {
    public static volatile SearchGoodLiveAdInfoCardFactory LIZLLL;
    public final String LIZJ = "1051";

    public static SearchGoodLiveAdInfoCardFactory LIZIZ() {
        if (LIZLLL == null) {
            synchronized (SearchGoodLiveAdInfoCardFactory.class) {
                if (LIZLLL == null) {
                    LIZLLL = new SearchGoodLiveAdInfoCardFactory();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.SearchGoodLiveAdCardFactory, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return this.LIZJ;
    }
}
