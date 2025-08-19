package com.ss.android.ugc.aweme.search.cachalot.factory;

/* loaded from: classes12.dex */
public final class SearchLynxCardFactoryNormal extends SearchLynxCardFactory {
    public static volatile SearchLynxCardFactoryNormal LJ;
    public final String LIZLLL = "999";

    public static SearchLynxCardFactoryNormal LIZJ() {
        if (LJ == null) {
            synchronized (SearchLynxCardFactoryNormal.class) {
                if (LJ == null) {
                    LJ = new SearchLynxCardFactoryNormal();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.search.cachalot.factory.SearchLynxCardFactory, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return this.LIZLLL;
    }
}
