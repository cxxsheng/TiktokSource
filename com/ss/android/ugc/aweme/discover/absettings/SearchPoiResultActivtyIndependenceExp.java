package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("search_poi_result_activity_independence_enable")
/* loaded from: classes20.dex */
public final class SearchPoiResultActivtyIndependenceExp {
    public static final SearchPoiResultActivtyIndependenceExp INSTANCE = new SearchPoiResultActivtyIndependenceExp();

    @Group(isDefault = true, value = "开启")
    public static final int LIZ = 1;
    public static final int LIZIZ = ABManager.getInstance().getIntValue(true, "search_poi_result_activity_independence_enable", 31744, 1);

    public final boolean isOpen() {
        if (LIZIZ == LIZ) {
            return true;
        }
        return false;
    }
}
