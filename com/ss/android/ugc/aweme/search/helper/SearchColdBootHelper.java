package com.ss.android.ugc.aweme.search.helper;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;

/* loaded from: classes20.dex */
public final class SearchColdBootHelper {
    public static final SearchColdBootHelper INSTANCE = new SearchColdBootHelper();

    public final String getLaunchTypeValue() {
        if (RouteMonitor.LJJJJLL().isColdBoot()) {
            return ProfileManager.VERSION;
        }
        return "0";
    }
}
