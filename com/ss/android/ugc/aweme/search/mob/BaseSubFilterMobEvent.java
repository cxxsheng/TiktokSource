package com.ss.android.ugc.aweme.search.mob;

import com.ss.android.ugc.aweme.search.mob.BaseSubFilterMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class BaseSubFilterMobEvent<T extends BaseSubFilterMobEvent<T>> extends BaseFilterMobEvent<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSubFilterMobEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    public final void LJLLLL(String str) {
        LJJI("filter_option_word_position", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSubFilterMobEvent");
    }

    public final void LJLLLLLL(String str) {
        LJJI("word_position", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSubFilterMobEvent");
    }
}
