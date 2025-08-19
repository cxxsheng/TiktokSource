package com.ss.android.ugc.aweme.search.mob;

import X.C0YR2;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class BaseSearchResultMobEvent<T extends BaseSearchMobEvent<T>> extends BaseSearchMobEvent<T> {
    public final ItemMobParam LJJIFFI;

    @Override // com.ss.android.ugc.aweme.search.mob.BaseMobEvent
    public final void LJIJJLI() {
        String event = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(event, "event");
        appendExtraParams(C0YR2.LJ(null, event, this.LIZJ, this.LJJIFFI));
    }

    public final void LJLJL(Integer num) {
        LJJI("aladdin_rank", String.valueOf(num));
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
    }

    public final void LJLJLJ(String str) {
        LJJI("aladdin_words", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
    }

    public final void LJLJLLL(String str) {
        LJJI("card_type", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
    }

    public final void LJLL(String str) {
        LJJI("ec_card_status", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
    }

    public final void LJLLI(String param) {
        Intrinsics.checkNotNullParameter(param, "param");
        LJJI("is_aladdin", param);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
    }

    public final void LJLLILLLL(String str) {
        LJJI("list_item_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
    }

    public final void LJLLJ(String str) {
        LJJI("list_result_type", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
    }

    public final void LJLLL(String str) {
        LJJI("music_tag_info", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
    }

    public final void LJLLLL(String str) {
        LJJI("product_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
    }

    public void LJLLLLLL(String str) {
        LJJI("relation_tag", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
    }

    public final void LJLZ(String str) {
        LJJI("result_source", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
    }

    public final void LJZ(String str) {
        LJJI("token_type", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSearchResultMobEvent(ItemMobParam itemMobParam, String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LJJIFFI = itemMobParam;
    }
}
