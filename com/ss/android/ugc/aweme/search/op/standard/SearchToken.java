package com.ss.android.ugc.aweme.search.op.standard;

import com.ss.android.ugc.aweme.search.op.standard.SearchServiceToken;

/* loaded from: classes20.dex */
public final class SearchToken extends SearchServiceToken {
    public static final SearchToken LIZJ = new SearchToken();

    public static final class SearchTokenProvider implements SearchServiceToken.IProvider {
        public static volatile SearchTokenProvider LIZ;

        public static SearchTokenProvider LIZIZ() {
            if (LIZ == null) {
                synchronized (SearchTokenProvider.class) {
                    if (LIZ == null) {
                        LIZ = new SearchTokenProvider();
                    }
                }
            }
            return LIZ;
        }

        @Override // com.ss.android.ugc.aweme.search.op.standard.SearchServiceToken.IProvider
        public final SearchServiceToken LIZ() {
            return SearchToken.LIZJ;
        }
    }

    public SearchToken() {
        super("search");
    }
}
