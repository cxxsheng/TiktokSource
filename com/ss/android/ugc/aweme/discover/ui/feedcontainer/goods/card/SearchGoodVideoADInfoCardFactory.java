package com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card;

/* loaded from: classes12.dex */
public final class SearchGoodVideoADInfoCardFactory extends SearchGoodVideoADCardFactory {
    public static volatile SearchGoodVideoADInfoCardFactory LIZLLL;
    public final String LIZJ = "1050";

    public static SearchGoodVideoADInfoCardFactory LIZIZ() {
        if (LIZLLL == null) {
            synchronized (SearchGoodVideoADInfoCardFactory.class) {
                if (LIZLLL == null) {
                    LIZLLL = new SearchGoodVideoADInfoCardFactory();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.SearchGoodVideoADCardFactory, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return this.LIZJ;
    }
}
