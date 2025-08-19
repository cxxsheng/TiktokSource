package com.ss.android.ugc.aweme.search.ai.specificbiz.mob;

import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiViewMoreButtonEvent;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class SearchAiViewMoreButtonEvent<T extends SearchAiViewMoreButtonEvent<T>> extends BaseSearchMobEvent<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiViewMoreButtonEvent(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
