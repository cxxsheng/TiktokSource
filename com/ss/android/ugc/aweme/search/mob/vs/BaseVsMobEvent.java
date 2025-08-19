package com.ss.android.ugc.aweme.search.mob.vs;

import com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.vs.BaseVsMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class BaseVsMobEvent<T extends BaseVsMobEvent<T>> extends BaseSearchResultMobEvent<T> {
    public final void LJZI() {
        LJJI("enter_from_merge", "search_result_live");
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.vs.BaseVsMobEvent");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseVsMobEvent(ItemMobParam itemMobParam, String event) {
        super(itemMobParam, event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
