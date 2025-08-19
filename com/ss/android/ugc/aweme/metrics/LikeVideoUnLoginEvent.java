package com.ss.android.ugc.aweme.metrics;

import X.AbstractC20793016Ib;
import X.C16EO;
import X.C1992407kV;
import X.C1992607kX;
import X.C8398039t;
import X.InterfaceC1992507kW;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import org.json.JSONException;

/* loaded from: classes45.dex */
public final class LikeVideoUnLoginEvent extends CommonMetricsEvent<LikeVideoUnLoginEvent> {
    public String LJJJJZ;
    public String LJJJJZI;
    public String LJJJLIIL;
    public String LJJJLL;
    public int LJJJLZIJ;
    public int LJJJZ;
    public int LJJL;
    public int LJJLI;
    public int LJJLIIIIJ;

    public LikeVideoUnLoginEvent() {
        super("unlogin_like");
        this.LJII = true;
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() throws JSONException {
        LJII();
        String str = this.LJJJJZ;
        C1992407kV c1992407kV = InterfaceC1992507kW.LIZIZ;
        LJ("group_id", str, c1992407kV);
        LJ("author_id", this.LJJJJZI, c1992407kV);
        LJ("request_id", this.LJJJLIIL, c1992407kV);
        if (C16EO.LJJJJIZL(this.LIZJ)) {
            LIZJ(this.LJJJLIIL);
        }
        if (!TextUtils.equals(this.LIZ, "like_cancel")) {
            TextUtils.equals(this.LIZ, "unlogin_like");
        }
        if (C1992607kX.LIZIZ().LIZJ(this.LJJJJZ)) {
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            LJ("previous_page", "push", c8398039t);
            LJ("o_url", C1992607kX.LIZIZ().LIZ(), c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJJJLL)) {
            LJ("enter_method", this.LJJJLL, InterfaceC1992507kW.LIZ);
        }
        String strValueOf = String.valueOf(this.LJJJLZIJ);
        C8398039t c8398039t2 = InterfaceC1992507kW.LIZ;
        LJ("is_first", strValueOf, c8398039t2);
        LJ("is_login_notify", String.valueOf(this.LJJJZ), c8398039t2);
        LIZLLL("aweme_type", String.valueOf(this.LJJLI));
        if (this.LJJLIIIIJ == 1) {
            LIZLLL("is_note", ProfileManager.VERSION);
        }
    }

    public final void LJJJJIZL(Aweme aweme) {
        String strLJJIIZ;
        LJIJJLI(aweme);
        if (aweme != null) {
            this.LJJJJZ = aweme.getAid();
            this.LJJJJZI = AbstractC20793016Ib.LJIILL(aweme);
            if (TextUtils.isEmpty(C16EO.LJJIIZ(this.LJJL, aweme))) {
                strLJJIIZ = aweme.getRequestId();
            } else {
                strLJJIIZ = C16EO.LJJIIZ(this.LJJL, aweme);
            }
            this.LJJJLIIL = strLJJIIZ;
            this.LJJLI = aweme.getAwemeType();
            this.LJJLIIIIJ = aweme.publishWay;
        }
    }
}
