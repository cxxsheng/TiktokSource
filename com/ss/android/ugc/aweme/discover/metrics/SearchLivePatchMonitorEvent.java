package com.ss.android.ugc.aweme.discover.metrics;

import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchLivePatchMonitorEvent extends BaseSearchMobEvent<SearchLivePatchMonitorEvent> {
    public SearchLivePatchMonitorEvent() {
        super("search_live_patch_monitor");
    }

    public final void LJLJL(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        LJJI("event", eventName);
    }
}
