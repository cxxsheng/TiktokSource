package com.ss.android.ugc.aweme.search.mob;

/* loaded from: classes15.dex */
public final class EnterPersonalDetailMobEvent extends BaseSearchResultMobEvent<EnterPersonalDetailMobEvent> {
    public EnterPersonalDetailMobEvent(ItemMobParam itemMobParam) {
        super(itemMobParam, "enter_personal_detail");
    }

    @Override // com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent
    public final void LJLLLLLL(String str) {
        LJJI("relation_tag", str);
    }
}
