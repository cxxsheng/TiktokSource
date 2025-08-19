package com.ss.android.ugc.aweme.search.mob;

import com.ss.android.ugc.aweme.search.mob.StoreEntranceMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class StoreEntranceMobEvent<T extends StoreEntranceMobEvent<T>> extends BaseMobEvent<T> {
    public static final /* synthetic */ int LJJIFFI = 0;

    public final void LJJJJIZL() {
        LJJI("EVENT_ORIGIN_FEATURE", "TEMAI");
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.StoreEntranceMobEvent");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreEntranceMobEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    public final void LJJJJI(String str) {
        LJJI("entrance_location", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.StoreEntranceMobEvent");
    }

    public final void LJJJJJ(String str) {
        LJJI("store_source_page", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.StoreEntranceMobEvent");
    }

    public final void LJJJJJL(String str) {
        LJJI("store_type", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.StoreEntranceMobEvent");
    }
}
