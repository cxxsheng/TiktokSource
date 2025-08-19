package com.ss.android.ugc.aweme.base.module.keysegment;

import com.ss.android.ugc.aweme.search.api.mob.BaseSearchMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoKeySegmentMobEvent extends BaseSearchMobEvent<SearchVideoKeySegmentMobEvent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchVideoKeySegmentMobEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
