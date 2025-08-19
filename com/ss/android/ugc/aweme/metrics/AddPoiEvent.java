package com.ss.android.ugc.aweme.metrics;

import X.AbstractC20793016Ib;
import X.C8398039t;
import X.InterfaceC1992507kW;

/* loaded from: classes38.dex */
public final class AddPoiEvent extends AbstractC20793016Ib {
    public String LJIJJ;
    public String LJIJJLI;
    public String LJIL;
    public String LJJ;
    public String LJJI;
    public String LJJIFFI;

    public AddPoiEvent() {
        super("add_poi");
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
        String str = this.LJIJJ;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        LJ("enter_from", str, c8398039t);
        LJ("position_privilege", this.LJIJJLI, c8398039t);
        LJ("content_type", this.LJIL, c8398039t);
        LJ("content_source", this.LJJ, c8398039t);
        LJ("creation_id", this.LJJI, c8398039t);
        LJ("shoot_way", this.LJJIFFI, c8398039t);
    }
}
