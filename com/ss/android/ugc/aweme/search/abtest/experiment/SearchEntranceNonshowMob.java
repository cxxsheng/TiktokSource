package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_entrance_nonshow_mob")
/* loaded from: classes20.dex */
public final class SearchEntranceNonshowMob {
    public static final SearchEntranceNonshowMob INSTANCE = new SearchEntranceNonshowMob();
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "search_entrance_nonshow_mob", 31744, 0);

    public final boolean enable() {
        if (LIZ == 1) {
            return true;
        }
        return false;
    }
}
