package com.ss.android.ugc.aweme.search.mob;

/* loaded from: classes15.dex */
public final class EnterMusicDetailMobEvent extends BaseSearchResultMobEvent<EnterMusicDetailMobEvent> {
    public EnterMusicDetailMobEvent(ItemMobParam itemMobParam) {
        super(itemMobParam, "enter_music_detail");
    }

    @Override // com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent
    public final void LJLLLLLL(String str) {
        LIZLLL("relation_tag", str);
    }
}
