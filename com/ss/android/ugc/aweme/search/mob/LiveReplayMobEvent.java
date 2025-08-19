package com.ss.android.ugc.aweme.search.mob;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class LiveReplayMobEvent extends BaseSearchResultMobEvent<LiveReplayMobEvent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveReplayMobEvent(ItemMobParam itemMobParam, String event) {
        super(itemMobParam, event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
