package com.ss.android.ugc.aweme.search.ai.specificbiz.mob;

import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiTrendingEvent;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class SearchAiTrendingEvent<T extends SearchAiTrendingEvent<T>> extends BaseSearchMobEvent<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiTrendingEvent(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
