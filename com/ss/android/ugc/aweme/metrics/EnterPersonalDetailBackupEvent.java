package com.ss.android.ugc.aweme.metrics;

import X.AbstractC20793016Ib;
import X.C16EO;
import X.C1992407kV;
import X.C8398039t;
import X.InterfaceC1992507kW;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import org.json.JSONException;

/* loaded from: classes38.dex */
public class EnterPersonalDetailBackupEvent extends AbstractC20793016Ib {
    public String LJIJJ;
    public String LJIJJLI;
    public String LJIL;
    public String LJJ;

    public EnterPersonalDetailBackupEvent() {
        super("enter_personal_detail_backup");
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() throws JSONException {
        LJII();
        String str = this.LJIJJLI;
        C1992407kV c1992407kV = InterfaceC1992507kW.LIZIZ;
        LJ("group_id", str, c1992407kV);
        LJ("to_user_id", this.LJIJJ, c1992407kV);
        String str2 = this.LIZJ;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        LJ("enter_from", str2, c8398039t);
        LJ("enter_method", this.LJIL, c8398039t);
        LJ("request_id", this.LJJ, c1992407kV);
        if (C16EO.LJJJJIZL(this.LIZJ)) {
            LIZJ(this.LJIJJLI);
        }
    }

    public final void LJIJJLI(Aweme aweme) {
        if (aweme != null) {
            this.LJIJJLI = aweme.getAid();
            this.LJJ = aweme.getRequestId();
            this.LJIJJ = aweme.getAuthorUid();
        }
        LJIIL(aweme);
    }
}
