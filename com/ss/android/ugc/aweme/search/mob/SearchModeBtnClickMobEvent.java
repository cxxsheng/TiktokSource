package com.ss.android.ugc.aweme.search.mob;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class SearchModeBtnClickMobEvent extends BaseSearchMobEvent<SearchModeBtnClickMobEvent> {
    public /* synthetic */ SearchModeBtnClickMobEvent(int i) {
        this("search_mode_btn_click");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchModeBtnClickMobEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
