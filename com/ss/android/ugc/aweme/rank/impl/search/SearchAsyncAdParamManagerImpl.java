package com.ss.android.ugc.aweme.rank.impl.search;

import X.C890640Yq3;
import com.ss.android.ugc.aweme.rank.api.search.ISearchAsyncParamManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchAsyncAdParamManagerImpl implements ISearchAsyncParamManager {
    public static volatile SearchAsyncAdParamManagerImpl LIZ;

    public static SearchAsyncAdParamManagerImpl LIZ() {
        if (LIZ == null) {
            synchronized (SearchAsyncAdParamManagerImpl.class) {
                if (LIZ == null) {
                    LIZ = new SearchAsyncAdParamManagerImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.rank.api.search.ISearchAsyncParamManager
    public final void setLastSearchFeedRequestTimeStamp(long j) {
        C890640Yq3.LIZIZ = j;
    }

    @Override // com.ss.android.ugc.aweme.rank.api.search.ISearchAsyncParamManager
    public final void setLatestSatiParamForPitaya(String str) {
        C890640Yq3.LIZ = str;
    }

    @Override // com.ss.android.ugc.aweme.rank.api.search.ISearchAsyncParamManager
    public final void updateKeywordAndSatiParam(String str) {
        if (str == null || !Intrinsics.areEqual(str, C890640Yq3.LIZJ)) {
            C890640Yq3.LIZJ = str;
            C890640Yq3.LIZ = null;
        }
    }
}
