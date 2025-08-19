package com.ss.android.ugc.aweme.search.mob;

import com.ss.android.ugc.aweme.search.mob.BaseInstantAddressMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class BaseInstantAddressMobEvent<T extends BaseInstantAddressMobEvent<T>> extends BaseSearchMobEvent<BaseInstantAddressMobEvent<T>> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseInstantAddressMobEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
