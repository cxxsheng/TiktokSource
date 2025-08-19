package com.ss.android.ugc.aweme.search.ai.specificbiz.mob;

import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchResultClickEvent extends BaseSearchMobEvent<SearchResultClickEvent> {
    public SearchResultClickEvent() {
        super("search_result_click");
    }

    public final void LJLJL(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        LJJI("button_type", type);
    }
}
