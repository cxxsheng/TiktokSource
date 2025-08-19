package com.ss.android.ugc.aweme.innerpush.mob;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;

/* loaded from: classes40.dex */
public final class InnerPushAccessPopViewMonitor {
    public static final InnerPushAccessPopViewMonitor INSTANCE = new InnerPushAccessPopViewMonitor();

    public final void report(boolean z, boolean z2, int i) {
        Object obj;
        HashMap map = new HashMap();
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_xr", obj);
        if (!z2) {
            str = "0";
        }
        map.put("is_force", str);
        map.put("end_reason", String.valueOf(i));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("inner_push_access_pop_view", map, "com.ss.android.ugc.aweme.innerpush.mob.InnerPushAccessPopViewMonitor", "com.ss.android.ugc.aweme.innerpush.mob.InnerPushAccessPopViewMonitor", "report", "(ZZI)V", "0");
    }
}
