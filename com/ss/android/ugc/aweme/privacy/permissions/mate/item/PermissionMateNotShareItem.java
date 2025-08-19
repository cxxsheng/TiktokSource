package com.ss.android.ugc.aweme.privacy.permissions.mate.item;

import X.C2255911DBi;
import X.C2255951DBm;
import X.C2255961DBn;
import X.C2255971DBo;
import X.C2255991DBq;
import X.C2256001DBr;
import X.C2256031DBu;
import X.C2256041DBv;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.privacy.experminent.MatePermissionPanelSettings;
import kotlin.jvm.internal.ALambdaS112S0110000_48;

/* loaded from: classes44.dex */
public final class PermissionMateNotShareItem extends BaseMatePermissionItemRegistry {
    public PermissionMateNotShareItem() {
        super(new C2255911DBi("mate_not_share"));
    }

    @Override // com.ss.android.ugc.aweme.privacy.permissions.mate.item.BaseMatePermissionItemRegistry
    public final Integer LJFF() {
        return Integer.valueOf(this.LIZJ.LIZJ);
    }

    @Override // X.InterfaceC2256051DBw
    public final C2256001DBr LIZJ() {
        C2255961DBn c2255961DBn = new C2255961DBn();
        c2255961DBn.LIZ = "不给谁看";
        c2255961DBn.LJFF = new C2255971DBo(R.drawable.__res_0x7f082f93, R.color.TextPrimary, R.drawable.__res_0x7f084e53);
        LJI(c2255961DBn, false);
        return new C2256001DBr(c2255961DBn, MatePermissionPanelSettings.LIZ().LJ());
    }

    @Override // com.ss.android.ugc.aweme.privacy.permissions.mate.item.BaseMatePermissionItemRegistry, X.C1DBP
    public final void LIZ(boolean z) {
        LJ(new ALambdaS112S0110000_48(this, z, 12));
    }

    public final void LJI(C2255961DBn c2255961DBn, boolean z) {
        String strLIZJ;
        String strRelease;
        c2255961DBn.LJ = z;
        int i = this.LIZJ.LIZJ;
        C2255951DBm c2255951DBmLJ = MatePermissionPanelSettings.LIZ().LJ();
        if (c2255951DBmLJ == null || (strLIZJ = c2255951DBmLJ.LIZJ()) == null) {
            strLIZJ = "";
        }
        boolean z2 = true;
        if (strLIZJ.length() > 0) {
            strRelease = C2255991DBq.LIZ(strLIZJ, String.valueOf(i));
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append(" 人");
            strRelease = StringBuilderCache.release(sb);
        }
        if (z || i > 0) {
            c2255961DBn.LIZ(C2256041DBv.LIZ);
            c2255961DBn.LIZIZ = strRelease;
        } else {
            c2255961DBn.LIZ(C2256031DBu.LIZ);
            c2255961DBn.LIZIZ = "";
        }
        if (strRelease.length() <= 0) {
            z2 = false;
        }
        c2255961DBn.LIZJ = z2;
    }
}
