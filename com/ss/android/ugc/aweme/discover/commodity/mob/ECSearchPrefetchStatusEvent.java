package com.ss.android.ugc.aweme.discover.commodity.mob;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;

/* loaded from: classes20.dex */
public final class ECSearchPrefetchStatusEvent extends BaseSearchMobEvent<ECSearchPrefetchStatusEvent> {
    public ECSearchPrefetchStatusEvent() {
        super("ecsearch_prefetch_status");
    }

    public final void LJLJL(boolean z) {
        String str;
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        LJJI("is_predict", str);
    }

    public final void LJLJLJ(boolean z) {
        String str;
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        LJJI("is_saas", str);
    }
}
