package com.ss.android.ugc.aweme.metrics;

import X.C16EO;
import X.C8398039t;
import X.InterfaceC1992507kW;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;

/* loaded from: classes33.dex */
public class TabStayTimeEvent extends CommonMetricsEvent<TabStayTimeEvent> {
    public String LJJJJZ;
    public String LJJJJZI;
    public boolean LJJJLIIL;
    public boolean LJJJLL;
    public String LJJJLZIJ;
    public String LJJJZ;
    public String LJJL;

    public TabStayTimeEvent() {
        super("tab_stay_time");
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
        String str;
        String str2 = this.LJJJJZ;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        LJ("duration", str2, c8398039t);
        LJ("enter_from", this.LIZJ, c8398039t);
        LJ("author_id", C16EO.LIZJ(null), c8398039t);
        LJ("city_info", C16EO.LJI(), c8398039t);
        LJ("enter_method", null, c8398039t);
        boolean z = this.LJJJLIIL;
        String str3 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        LJ("is_self", str, c8398039t);
        if (!this.LJJJLL) {
            str3 = "0";
        }
        LJ("is_enterprise", str3, c8398039t);
        LJ("enterprise_tab_type", this.LJJJLZIJ, c8398039t);
        LJ("enterprise_tab_name", this.LJJJZ, c8398039t);
        LJ("ad_info", this.LJJL, c8398039t);
        if (!TextUtils.isEmpty(this.LJJJJZI)) {
            LJ("page_type", this.LJJJJZI, c8398039t);
        }
    }
}
