package com.ss.android.ugc.aweme.search.mob;

import com.ss.android.ugc.aweme.search.mob.ReturnToTopMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public abstract class ReturnToTopMobEvent<T extends ReturnToTopMobEvent<T>> extends BaseSearchMobEvent<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReturnToTopMobEvent(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
