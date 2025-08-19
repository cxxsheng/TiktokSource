package com.ss.android.ugc.aweme.search.mob;

import X.C0YR2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;

/* loaded from: classes15.dex */
public final class SearchResultShowVideoMobEvent extends BaseSearchResultMobEvent<SearchResultShowVideoMobEvent> {
    public static final /* synthetic */ int LJJIII = 0;
    public final Aweme LJJII;

    @Override // com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent, X.AbstractC20793016Ib
    public final void LJIIJ() {
        Map<String, String> mapLJ;
        super.LJIIJ();
        Aweme aweme = this.LJJII;
        if (aweme != null) {
            mapLJ = C0YR2.LJ(aweme, "search_result_show_video", this.LIZJ, this.LJJIFFI);
        } else {
            mapLJ = null;
        }
        appendExtraParams(mapLJ);
    }

    public SearchResultShowVideoMobEvent(Aweme aweme, ItemMobParam itemMobParam) {
        super(itemMobParam, "search_result_show_video");
        this.LJJII = aweme;
    }
}
