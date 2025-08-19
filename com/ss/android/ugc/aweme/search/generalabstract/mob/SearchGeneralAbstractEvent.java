package com.ss.android.ugc.aweme.search.generalabstract.mob;

import com.ss.android.ugc.aweme.search.api.mob.BaseSearchMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchGeneralAbstractEvent extends BaseSearchMobEvent<SearchGeneralAbstractEvent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchGeneralAbstractEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
