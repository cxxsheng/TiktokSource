package com.ss.android.ugc.aweme.search.mob;

import X.C0YR2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;

/* loaded from: classes15.dex */
public final class SearchLiveDurationMobEvent extends SearchLiveMobEvent<SearchLiveDurationMobEvent> {
    public final Aweme LJJIFFI;
    public final ItemMobParam LJJII;

    @Override // com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent, X.AbstractC20793016Ib
    public final void LJIIJ() {
        Map<String, String> mapLJ;
        super.LJIIJ();
        Aweme aweme = this.LJJIFFI;
        if (aweme != null) {
            mapLJ = C0YR2.LJ(aweme, "search_live_duration", this.LIZJ, this.LJJII);
        } else {
            mapLJ = null;
        }
        appendExtraParams(mapLJ);
    }

    public SearchLiveDurationMobEvent(Aweme aweme, ItemMobParam itemMobParam) {
        super("search_live_duration");
        this.LJJIFFI = aweme;
        this.LJJII = itemMobParam;
    }
}
