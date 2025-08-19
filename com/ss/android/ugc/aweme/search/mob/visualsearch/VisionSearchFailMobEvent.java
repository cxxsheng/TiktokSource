package com.ss.android.ugc.aweme.search.mob.visualsearch;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class VisionSearchFailMobEvent extends BaseSearchMobEvent<VisionSearchFailMobEvent> {
    public VisionSearchFailMobEvent() {
        super("vision_search_fail");
    }

    public final void LJLJL(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        LJJI("fail_type", type);
    }

    public final void LJLJLJ(boolean z) {
        String str;
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        LJJI("is_load_more", str);
    }

    public final void LJLL(String str) {
        if (str != null && str.length() != 0) {
            LJJI("tab_name", str);
        }
    }

    public final void LJLJLLL(VisualSearchParams visualSearchParams) {
        if (visualSearchParams == null) {
            return;
        }
        LJJIJIIJI(visualSearchParams.getEnterFrom());
        LJJJLL(visualSearchParams.getEnterFromSecond());
        LJJI("open_search_page", visualSearchParams.getOpenSearchPage());
    }
}
