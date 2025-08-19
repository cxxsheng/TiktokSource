package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common;

import X.C098S;
import X.C19287610Rb;
import X.C19288310Ri;
import X.C19290810Sh;
import X.C19291410Sn;
import X.C19291610Sp;
import X.C1DZD;
import X.InterfaceC19307810Yv;
import X.InterfaceC2263511Dbu;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.social.experiment.ProfilePageAbilityInitDowngrade;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProfilePostRunnableComponent extends AbsTabComponent implements InterfaceC2263511Dbu {
    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "ProfilePostRunnableComponent";
    }

    @Override // X.InterfaceC2263511Dbu
    public final void LJJIIZ() {
        C1DZD c1dzdPy;
        C19291610Sp c19291610Sp;
        InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
        if (interfaceC19307810Yv != null && (c1dzdPy = interfaceC19307810Yv.py()) != null && Intrinsics.areEqual(c1dzdPy.isMyProfile(), Boolean.TRUE)) {
            C19290810Sh c19290810ShLIZIZ = C19287610Rb.LIZIZ(this.b);
            if (c19290810ShLIZIZ != null && (c19291610Sp = c19290810ShLIZIZ.b) != null) {
                c19291610Sp.LIZ();
                return;
            }
            return;
        }
        C19291410Sn c19291410SnLIZLLL = C19288310Ri.LIZLLL(this.b);
        if (c19291410SnLIZLLL == null) {
            return;
        }
        if (((Boolean) ProfilePageAbilityInitDowngrade.LIZ.getValue()).booleanValue()) {
            c19291410SnLIZLLL.LIZJ();
        }
        C19291610Sp c19291610Sp2 = c19291410SnLIZLLL.b;
        if (c19291610Sp2 == null) {
            return;
        }
        c19291610Sp2.LIZ();
    }

    @Override // X.InterfaceC2263511Dbu
    public final void X1() {
        Boolean boolIsMyProfile;
        C19291610Sp c19291610Sp;
        C1DZD c1dzdPy;
        InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
        if (interfaceC19307810Yv != null && (c1dzdPy = interfaceC19307810Yv.py()) != null) {
            boolIsMyProfile = c1dzdPy.isMyProfile();
        } else {
            boolIsMyProfile = null;
        }
        if (C098S.LIZIZ(boolIsMyProfile)) {
            C19290810Sh c19290810ShLIZIZ = C19287610Rb.LIZIZ(this.b);
            if (c19290810ShLIZIZ != null && (c19291610Sp = c19290810ShLIZIZ.b) != null) {
                c19291610Sp.LIZ();
                return;
            }
            return;
        }
        C19291410Sn c19291410SnLIZLLL = C19288310Ri.LIZLLL(this.b);
        if (c19291410SnLIZLLL == null) {
            return;
        }
        if (((Boolean) ProfilePageAbilityInitDowngrade.LIZ.getValue()).booleanValue()) {
            c19291410SnLIZLLL.LIZJ();
        }
        C19291610Sp c19291610Sp2 = c19291410SnLIZLLL.b;
        if (c19291610Sp2 == null) {
            return;
        }
        c19291610Sp2.LIZ();
    }
}
