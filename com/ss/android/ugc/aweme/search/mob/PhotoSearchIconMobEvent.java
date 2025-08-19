package com.ss.android.ugc.aweme.search.mob;

import com.ss.android.ugc.aweme.search.mob.PhotoSearchIconMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class PhotoSearchIconMobEvent<T extends PhotoSearchIconMobEvent<T>> extends BaseSearchMobEvent<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoSearchIconMobEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
