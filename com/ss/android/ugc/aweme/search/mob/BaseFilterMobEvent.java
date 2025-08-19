package com.ss.android.ugc.aweme.search.mob;

import X.C877210YMq;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.mob.BaseFilterMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class BaseFilterMobEvent<T extends BaseFilterMobEvent<T>> extends BaseSearchMobEvent<BaseFilterMobEvent<T>> {
    @Override // com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent
    public final /* bridge */ /* synthetic */ BaseSearchMobEvent LJLIIIL(String str) {
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFilterMobEvent(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    public final void LJLJL(String str) {
        LJJI("filter_option", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseFilterMobEvent");
    }

    public final void LJLJLJ(String str) {
        LJJI("filter_option_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseFilterMobEvent");
    }

    public final void LJLJLLL(String str) {
        LJJI("filter_option_type", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseFilterMobEvent");
    }

    public final void LJLL(String str) {
        LJJI("filter_option_word_list", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseFilterMobEvent");
    }

    public final void LJLLI(String str) {
        LJJI("is_hidden", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseFilterMobEvent");
    }

    public final void LJLLILLLL(String str) {
        LJJI("position", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseFilterMobEvent");
    }

    public final void LJLLL(String str) {
        LJJI("status", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseFilterMobEvent");
    }

    public final void LJLLJ(String str) {
        if (str == null) {
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ == null || (str = iSearchBusinessServiceLIZIZ.getTabName()) == null) {
                str = "";
            }
        }
        super.LJLIIIL(str);
    }
}
