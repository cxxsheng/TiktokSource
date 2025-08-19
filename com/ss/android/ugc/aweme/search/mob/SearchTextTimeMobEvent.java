package com.ss.android.ugc.aweme.search.mob;

import X.C1992407kV;
import X.C8398039t;
import X.InterfaceC1992507kW;
import com.ss.android.ugc.aweme.metrics.CommonMetricsEvent;

/* loaded from: classes15.dex */
public final class SearchTextTimeMobEvent extends CommonMetricsEvent<SearchTextTimeMobEvent> {
    public String LJJJJZ;
    public Long LJJJJZI;
    public String LJJJLIIL;
    public String LJJJLL;

    public SearchTextTimeMobEvent() {
        super("search_text_time");
        this.LJII = true;
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
        String str = this.LJJJJZ;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        LJ("enter_from", str, c8398039t);
        LJ("duration", String.valueOf(this.LJJJJZI), c8398039t);
        LJ("token_type", this.LJJJLIIL, c8398039t);
        LJ("search_keyword", this.LJJJLL, c8398039t);
        String str2 = this.LJJIL;
        C1992407kV c1992407kV = InterfaceC1992507kW.LIZIZ;
        LJ("sector", str2, c1992407kV);
        LJ("search_result_id", this.LJJIIZI, c1992407kV);
    }
}
