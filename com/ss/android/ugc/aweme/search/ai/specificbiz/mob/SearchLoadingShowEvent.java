package com.ss.android.ugc.aweme.search.ai.specificbiz.mob;

import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchLoadingShowEvent extends BaseSearchMobEvent<SearchLoadingShowEvent> {
    public SearchLoadingShowEvent() {
        super("search_loading_show");
    }

    public final void LJLJL(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        LJJI("show_type", type);
    }
}
