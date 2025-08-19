package com.ss.android.ugc.aweme.search.router;

import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import com.ss.android.ugc.aweme.search.router.BaseSearchRouterMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class BaseSearchRouterMobEvent<T extends BaseSearchRouterMobEvent<T>> extends BaseSearchMobEvent<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSearchRouterMobEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
