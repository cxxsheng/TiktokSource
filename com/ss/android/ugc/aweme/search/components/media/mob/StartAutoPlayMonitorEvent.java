package com.ss.android.ugc.aweme.search.components.media.mob;

import com.ss.android.ugc.aweme.search.mob.BaseMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class StartAutoPlayMonitorEvent extends BaseMobEvent<StartAutoPlayMonitorEvent> {
    public StartAutoPlayMonitorEvent() {
        super("search_start_auto_play_monitor");
    }

    public final void LJJJJI(int i) {
        LJJI("display_position", String.valueOf(i));
    }

    public final void LJJJJIZL(String str) {
        if (str == null) {
            str = "";
        }
        LJJI("doc_id", str);
    }

    public final void LJJJJJ(String eventKey) {
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        LJJI("event", eventKey);
    }

    public final void LJJJJJL(int i) {
        LJJI("page_index", String.valueOf(i));
    }

    public final void LJJJJL(String searchId) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        LJJI("search_id", searchId);
    }
}
