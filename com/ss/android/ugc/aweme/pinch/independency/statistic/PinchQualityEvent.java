package com.ss.android.ugc.aweme.pinch.independency.statistic;

import X.AbstractC20793016Ib;
import X.C8398039t;
import X.InterfaceC1992507kW;
import com.bytedance.common.profilesdk.ProfileManager;

/* loaded from: classes28.dex */
public final class PinchQualityEvent extends AbstractC20793016Ib<PinchQualityEvent> {
    public long LJIJJ;
    public long LJIJJLI;
    public long LJIL;
    public long LJJ;
    public long LJJI;
    public boolean LJJIFFI;
    public boolean LJJII;

    public PinchQualityEvent() {
        super("pinch_quality");
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
        String str;
        String str2;
        if (this.LJJIFFI) {
            str = "pause";
        } else {
            str = "play";
        }
        LIZLLL("enter_status", str);
        String strValueOf = String.valueOf(this.LJIJJLI);
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        LJ("start_time", strValueOf, c8398039t);
        LJ("bmp_time", String.valueOf(this.LJIJJ), c8398039t);
        LJ("create_time", String.valueOf(this.LJIL), c8398039t);
        LJ("surface_time", String.valueOf(this.LJJ), c8398039t);
        if (this.LJJII) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        LIZLLL("has_cover", str2);
        LJ("duration", String.valueOf(this.LJJI), c8398039t);
    }
}
