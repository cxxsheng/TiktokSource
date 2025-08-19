package com.ss.android.ugc.aweme.search.components.filter.mob;

import com.ss.android.ugc.aweme.search.components.filter.mob.TrendingMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class TrendingMobEvent<T extends TrendingMobEvent<T>> extends BaseFilterMobEvent<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrendingMobEvent(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public final void LJJIJIIJI(String str) {
        LJIJJLI("enter_from_second", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.TrendingMobEvent");
    }

    public final void LJJIJIIJIL(String str) {
        LJIJJLI("filter_parent_word", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.TrendingMobEvent");
    }

    public final void LJJIJIL(String str) {
        LJIJJLI("group_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.TrendingMobEvent");
    }

    public final void LJJIJL(String str) {
        LJIJJLI("query_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.TrendingMobEvent");
    }

    public final void LJJIJLIJ(String str) {
        LJIJJLI("raw_query", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.TrendingMobEvent");
    }

    public final void LJJIL(String str) {
        LJIJJLI("words_content", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.TrendingMobEvent");
    }

    @Override // com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent
    /* renamed from: LJJIZ, reason: merged with bridge method [inline-methods] */
    public final void LJJIJ(String str) {
        LJIJJLI("words_position", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.TrendingMobEvent");
    }

    public final void LJJJ(String str) {
        LJIJJLI("words_source", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.TrendingMobEvent");
    }
}
