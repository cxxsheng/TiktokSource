package com.ss.android.ugc.aweme.metrics;

import X.AbstractC20793016Ib;
import X.C8398039t;
import X.InterfaceC1992507kW;

/* loaded from: classes24.dex */
public class ChooseFilterEvent extends AbstractC20793016Ib {
    public String LJIJJ;
    public String LJIJJLI;
    public String LJIL;

    public ChooseFilterEvent() {
        super("choose_filter");
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
        String str = this.LJIJJ;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        LJ("content_type", str, c8398039t);
        LJ("enter_from", this.LJIJJLI, c8398039t);
        LJ("filter_name", this.LJIL, c8398039t);
    }
}
