package com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card;

/* loaded from: classes12.dex */
public final class SearchGoodADInfoCardFactory extends SearchGoodADCardFactory {
    public static volatile SearchGoodADInfoCardFactory LJI;
    public final String LJFF = "1049";

    public static SearchGoodADInfoCardFactory LIZJ() {
        if (LJI == null) {
            synchronized (SearchGoodADInfoCardFactory.class) {
                if (LJI == null) {
                    LJI = new SearchGoodADInfoCardFactory();
                }
            }
        }
        return LJI;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.SearchGoodADCardFactory, com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.SearchGoodCardFactory, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return this.LJFF;
    }
}
