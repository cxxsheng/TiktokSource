package com.ss.android.ugc.aweme.detail.logs;

import X.AbstractC20793016Ib;
import X.C8398039t;
import X.InterfaceC1992507kW;

/* loaded from: classes22.dex */
public final class EnterFullscreenEvent extends AbstractC20793016Ib<EnterFullscreenEvent> {
    public String LJIJJ;
    public String LJIJJLI;
    public String LJIL;

    public EnterFullscreenEvent() {
        super("enter_fullscreen");
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
        String str = this.LJIJJ;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        LJ("enter_from", str, c8398039t);
        LJ("group_id", this.LJIJJLI, c8398039t);
        LJ("log_pb", this.LJIL, c8398039t);
    }
}
