package com.ss.android.ugc.aweme.search.cachalot.factory;

/* loaded from: classes12.dex */
public final class SearchWebViewCardFactoryNormal extends SearchWebViewCardFactory {
    public static volatile SearchWebViewCardFactoryNormal LJ;
    public final String LIZLLL = "999";

    public static SearchWebViewCardFactoryNormal LIZIZ() {
        if (LJ == null) {
            synchronized (SearchWebViewCardFactoryNormal.class) {
                if (LJ == null) {
                    LJ = new SearchWebViewCardFactoryNormal();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.search.cachalot.factory.SearchWebViewCardFactory, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return this.LIZLLL;
    }
}
