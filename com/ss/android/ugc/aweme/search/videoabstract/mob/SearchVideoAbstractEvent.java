package com.ss.android.ugc.aweme.search.videoabstract.mob;

import com.ss.android.ugc.aweme.search.api.mob.BaseSearchMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class SearchVideoAbstractEvent extends BaseSearchMobEvent<SearchVideoAbstractEvent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchVideoAbstractEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
