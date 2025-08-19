package com.ss.android.ugc.aweme.search.mob;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class SearchBarClickMobEvent extends BaseSearchMobEvent<SearchBarClickMobEvent> {
    public SearchBarClickMobEvent() {
        this(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchBarClickMobEvent(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public /* synthetic */ SearchBarClickMobEvent(int i) {
        this("search_bar_click");
    }
}
