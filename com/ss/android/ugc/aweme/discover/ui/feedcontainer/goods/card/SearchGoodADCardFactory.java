package com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card;

/* loaded from: classes12.dex */
public class SearchGoodADCardFactory extends SearchGoodCardFactory {
    public static volatile SearchGoodADCardFactory LJ;
    public final String LIZLLL = "1026";

    public static SearchGoodADCardFactory LIZIZ() {
        if (LJ == null) {
            synchronized (SearchGoodADCardFactory.class) {
                if (LJ == null) {
                    LJ = new SearchGoodADCardFactory();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.SearchGoodCardFactory, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public String getCardType() {
        return this.LIZLLL;
    }
}
