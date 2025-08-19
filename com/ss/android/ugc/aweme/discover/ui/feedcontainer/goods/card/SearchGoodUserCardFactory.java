package com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card;

/* loaded from: classes12.dex */
public final class SearchGoodUserCardFactory extends SearchUserShopCardFactory {
    public static volatile SearchGoodUserCardFactory LJ;
    public final String LIZLLL = "1032";

    public static SearchGoodUserCardFactory LIZIZ() {
        if (LJ == null) {
            synchronized (SearchGoodUserCardFactory.class) {
                if (LJ == null) {
                    LJ = new SearchGoodUserCardFactory();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.SearchUserShopCardFactory, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return this.LIZLLL;
    }
}
