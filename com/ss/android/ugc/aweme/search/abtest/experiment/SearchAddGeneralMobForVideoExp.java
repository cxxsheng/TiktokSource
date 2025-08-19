package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_add_general_mob_for_video")
/* loaded from: classes.dex */
public final class SearchAddGeneralMobForVideoExp {
    public static final boolean isOpen;

    static {
        new SearchAddGeneralMobForVideoExp();
        isOpen = ABManager.getInstance().getBooleanValue(true, "search_add_general_mob_for_video", 31744, true);
    }
}
