package com.ss.android.ugc.aweme.metrics;

import X.AbstractC20793016Ib;
import X.C8398039t;
import X.InterfaceC1992507kW;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;

/* loaded from: classes21.dex */
public class LaunchAppEvent extends AbstractC20793016Ib {
    public boolean LJIJJ;
    public String LJIJJLI;
    public String LJIL;
    public String LJJ;
    public String LJJI;
    public String LJJIFFI;

    public LaunchAppEvent() {
        super("launch_log");
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
        String str = this.LJIJJLI;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        LJ("launch_method", str, c8398039t);
        LJ("gd_label", this.LJIJJLI, c8398039t);
        LJ("push_id", null, c8398039t);
        LJ("enter_to", this.LJIL, c8398039t);
        LJ("red_badge_number", this.LJJ, c8398039t);
        LJ("is_cold_launch", this.LJJI, c8398039t);
        String str2 = "0";
        LIZLLL("is_share_link_launch", "0");
        if (!TextUtils.isEmpty(this.LJJIFFI)) {
            LJ("launch_from", this.LJJIFFI, c8398039t);
        }
        if (this.LJIJJ) {
            str2 = ProfileManager.VERSION;
        }
        LIZLLL("if_have_widget", str2);
    }
}
