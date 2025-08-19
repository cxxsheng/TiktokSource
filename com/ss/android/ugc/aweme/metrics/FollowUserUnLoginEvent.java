package com.ss.android.ugc.aweme.metrics;

import X.C16EO;
import X.C1992407kV;
import X.C1992607kX;
import X.C8398039t;
import X.InterfaceC1992507kW;
import android.text.TextUtils;
import org.json.JSONException;

/* loaded from: classes45.dex */
public final class FollowUserUnLoginEvent extends CommonMetricsEvent<FollowUserUnLoginEvent> {
    public String LJJJJZ;
    public String LJJJJZI;
    public String LJJJLIIL;
    public String LJJJLL;
    public String LJJJLZIJ;
    public String LJJJZ;
    public String LJJL;
    public int LJJLI;

    public FollowUserUnLoginEvent() {
        super("unlogin_follow");
        this.LJII = true;
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() throws JSONException {
        LJII();
        String str = this.LJJJJZ;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        LJ("previous_page", str, c8398039t);
        LJ("previous_page_position", this.LJJJJZI, c8398039t);
        LJ("enter_method", this.LJJJZ, c8398039t);
        String str2 = this.LJJJLIIL;
        C1992407kV c1992407kV = InterfaceC1992507kW.LIZIZ;
        LJ("to_user_id", str2, c1992407kV);
        LJ("group_id", this.LJJJLL, c1992407kV);
        LJ("author_id", this.LJJJLIIL, c1992407kV);
        LJ("request_id", this.LJJJLZIJ, c1992407kV);
        LJ("enter_type", null, c8398039t);
        if (!TextUtils.isEmpty(null)) {
            LJ("enter_from_request", null, c1992407kV);
        }
        if (C16EO.LJJJJIZL(this.LIZJ) || "homepage_hot".equals(this.LJJJJZ)) {
            LIZJ(this.LJJJLZIJ);
        }
        if (!TextUtils.equals(this.LIZ, "follow_cancel")) {
            TextUtils.equals(this.LIZ, "unlogin_follow");
        }
        if (C1992607kX.LIZIZ().LIZJ(this.LJJJLL)) {
            LJ("previous_page", "push", c8398039t);
            LJ("o_url", C1992607kX.LIZIZ().LIZ(), c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJJL)) {
            LJ("impr_type", this.LJJL, c8398039t);
        }
        LIZLLL("author_id", String.valueOf(this.LJJLI));
    }
}
