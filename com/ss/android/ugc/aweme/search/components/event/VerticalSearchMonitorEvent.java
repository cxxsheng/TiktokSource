package com.ss.android.ugc.aweme.search.components.event;

import X.C1IUN;
import com.ss.android.ugc.aweme.search.mob.BaseMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class VerticalSearchMonitorEvent extends BaseMobEvent<VerticalSearchMonitorEvent> {
    public VerticalSearchMonitorEvent() {
        super("general_to_vertical_search_monitor");
        LJJI("search_session_id", C1IUN.LIZJ.getSearchSessionId());
    }

    public final void LJJJJI(String eventKey) {
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        LJJI("event", eventKey);
    }

    public final void LJJJJIZL(String requestType) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        LJJI("request_type", requestType);
    }

    public final void LJJJJJ(String tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        LJJI("tab_type", tabType);
    }
}
