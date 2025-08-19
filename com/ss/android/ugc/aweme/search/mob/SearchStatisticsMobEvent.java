package com.ss.android.ugc.aweme.search.mob;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class SearchStatisticsMobEvent extends BaseSearchMobEvent<SearchStatisticsMobEvent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchStatisticsMobEvent(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
        this.LJII = true;
    }
}
