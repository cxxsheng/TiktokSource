package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.ss.android.ugc.aweme.discover.model.SearchChallenge;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchChallengeDataType implements CachalotCardDataType {
    public static volatile SearchChallengeDataType LIZ;

    public static SearchChallengeDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchChallengeDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchChallengeDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "2";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return SearchChallenge.class;
    }
}
