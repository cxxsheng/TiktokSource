package com.ss.android.ugc.aweme.search.mob;

import com.ss.android.ugc.aweme.search.mob.MainPictureFindSimilarEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class MainPictureFindSimilarEvent<T extends MainPictureFindSimilarEvent<T>> extends BaseSearchResultMobEvent<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainPictureFindSimilarEvent(String event) {
        super(null, event);
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public final void LJZI(String hasEntrance) {
        Intrinsics.checkNotNullParameter(hasEntrance, "hasEntrance");
        LJJI("has_compare_price_entrance", hasEntrance);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.MainPictureFindSimilarEvent");
    }

    public final void LJZL(String param) {
        Intrinsics.checkNotNullParameter(param, "param");
        LJJI("pitaya_params", param);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.MainPictureFindSimilarEvent");
    }
}
