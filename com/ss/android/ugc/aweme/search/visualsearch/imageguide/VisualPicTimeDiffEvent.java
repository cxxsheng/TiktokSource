package com.ss.android.ugc.aweme.search.visualsearch.imageguide;

import X.C1IUN;

/* loaded from: classes20.dex */
public final class VisualPicTimeDiffEvent extends VisualSearchImageGuideEvent<VisualPicTimeDiffEvent> {
    @Override // com.ss.android.ugc.aweme.search.visualsearch.imageguide.VisualSearchImageGuideEvent
    public final boolean LJLJL() {
        return false;
    }

    public VisualPicTimeDiffEvent() {
        super("visual_pic_timediff");
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.imageguide.VisualSearchImageGuideEvent, com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent, X.AbstractC20793016Ib
    public final void LJIIJ() {
        super.LJIIJ();
        LJJI("search_session_id", C1IUN.LIZJ.getSearchSessionId());
    }
}
