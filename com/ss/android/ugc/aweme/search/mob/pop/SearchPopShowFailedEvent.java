package com.ss.android.ugc.aweme.search.mob.pop;

import com.ss.android.ugc.aweme.search.mob.BaseMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class SearchPopShowFailedEvent extends BaseMobEvent<SearchPopShowFailedEvent> {
    public SearchPopShowFailedEvent() {
        super("search_pop_show_failed");
    }

    public final void LJJJJI(String trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        LJJI("trigger", trigger);
    }
}
