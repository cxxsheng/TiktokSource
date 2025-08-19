package com.ss.android.ugc.aweme.search.mob.anchor;

import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import com.ss.android.ugc.aweme.search.mob.anchor.BaseAnchorMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class BaseAnchorMobEvent<T extends BaseAnchorMobEvent<T>> extends BaseSearchMobEvent<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAnchorMobEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    public final void LJLJL(String str) {
        LJJI("anchor_type", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.anchor.BaseAnchorMobEvent");
    }

    public final void LJLJLJ(String str) {
        LJJI("prop_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.anchor.BaseAnchorMobEvent");
    }
}
