package com.ss.android.ugc.aweme.search.mob;

import java.util.List;

/* loaded from: classes15.dex */
public class SearchResultClickMobEvent extends BaseSearchResultMobEvent<SearchResultClickMobEvent> {
    public static final /* synthetic */ int LJJII = 0;

    public SearchResultClickMobEvent(ItemMobParam itemMobParam) {
        super(itemMobParam, "search_result_click");
    }

    public final void LJZI(String str) {
        LJJI("button_type", str);
    }

    public final void LJZL(List list) {
        boolean z;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            LJJI("coupon_service_tag", "");
        }
        LJJI("coupon_service_tag", String.valueOf(list));
    }
}
