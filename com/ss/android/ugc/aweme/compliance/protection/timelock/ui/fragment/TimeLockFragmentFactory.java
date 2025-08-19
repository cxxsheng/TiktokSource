package com.ss.android.ugc.aweme.compliance.protection.timelock.ui.fragment;

import X.C1313740kBN;
import X.C1313750kBO;
import X.C1315450kE8;
import X.C1315460kE9;
import X.C1315470kEA;
import X.C1315480kEB;
import X.C1315520kEF;
import X.C1315530kEG;
import X.C1315540kEH;
import X.C819790Vz4;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.fragment.TeenOpenFragment;
import com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockRuler;

/* loaded from: classes22.dex */
public final class TimeLockFragmentFactory {
    public static Fragment LIZJ(int i) {
        if (i == 0) {
            return C1313750kBO.LIZ(C1315450kE8.class).LIZ();
        }
        return C1313750kBO.LIZ(C1315460kE9.class).LIZ();
    }

    public static Fragment LIZLLL(boolean z) {
        C1313740kBN c1313740kBNLIZ = C1313750kBO.LIZ(C1315540kEH.class);
        c1313740kBNLIZ.LIZIZ.putBoolean("from_change_pwd", z);
        return c1313740kBNLIZ.LIZ();
    }

    public static Fragment LIZIZ(int i) {
        if (TimeLockRuler.isTeenModeON() && i == 1) {
            C1313740kBN c1313740kBNLIZ = C1313750kBO.LIZ(C1315530kEG.class);
            c1313740kBNLIZ.LIZIZ.putInt("type_close", i);
            return c1313740kBNLIZ.LIZ();
        }
        C1313740kBN c1313740kBNLIZ2 = C1313750kBO.LIZ(C1315520kEF.class);
        c1313740kBNLIZ2.LIZIZ.putInt("type_close", i);
        return c1313740kBNLIZ2.LIZ();
    }

    public static Fragment LIZ(int i, boolean z) {
        if (i == 0) {
            return new C1313740kBN(C1315470kEA.class).LIZ();
        }
        if (z) {
            C819790Vz4 c819790Vz4 = C819790Vz4.LIZ;
            if (C819790Vz4.LIZIZ() == IParentalPlatformService.Role.PARENT) {
                return new C1313740kBN(C1315480kEB.class).LIZ();
            }
        }
        return new C1313740kBN(TeenOpenFragment.class).LIZ();
    }
}
