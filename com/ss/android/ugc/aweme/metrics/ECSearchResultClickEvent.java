package com.ss.android.ugc.aweme.metrics;

import X.C16EO;
import X.C1992407kV;
import X.InterfaceC1992507kW;

/* loaded from: classes16.dex */
public final class ECSearchResultClickEvent extends CommonMetricsEvent<ECSearchResultClickEvent> {
    public String LJJJJZ;
    public Integer LJJJJZI;
    public String LJJJLIIL;
    public String LJJJLL;
    public String LJJJLZIJ;
    public String LJJJZ;
    public String LJJL;
    public String LJJLI;
    public Integer LJJLIIIIJ;

    public ECSearchResultClickEvent() {
        super("search_result_inner_click");
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
        String string;
        LJ("enter_from", this.LIZJ, InterfaceC1992507kW.LIZ);
        String str = this.LJJJJZ;
        C1992407kV c1992407kV = InterfaceC1992507kW.LIZIZ;
        LJ("button_type", str, c1992407kV);
        LJ("token_type", this.LJJJLIIL, c1992407kV);
        LIZLLL("search_id", this.LJJJLL);
        LIZLLL("search_keyword", this.LJJJZ);
        LIZLLL("anchor_search_id", this.LJJL);
        LIZLLL("anchor_search_result_id", this.LJJLI);
        Integer num = this.LJJLIIIIJ;
        String string2 = null;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        LIZLLL("anchor_rank", string);
        Integer num2 = this.LJJJJZI;
        if (num2 != null) {
            string2 = num2.toString();
        }
        LIZLLL("is_aladdin", string2);
        LIZLLL("impr_id", this.LJJJLZIJ);
        if (C16EO.LJJJJIZL(this.LIZJ)) {
            LIZJ(this.LJJJLZIJ);
        }
    }
}
