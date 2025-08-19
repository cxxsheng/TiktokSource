package com.ss.android.ugc.aweme.familiar.innerview.titlebar.rightentrance;

import X.C19362310iI;
import X.C986103ma;
import X.InterfaceC20637815iX;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarTitleBarRightEntrance;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class FamiliarTitleBarRightEntranceDefaultImpl implements IFamiliarTitleBarRightEntrance {
    public static volatile FamiliarTitleBarRightEntranceDefaultImpl LIZ;

    public static FamiliarTitleBarRightEntranceDefaultImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (FamiliarTitleBarRightEntranceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new FamiliarTitleBarRightEntranceDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTitleBarRightEntrance
    public final void LIZ(InterfaceC20637815iX titleBarForm) {
        Intrinsics.checkNotNullParameter(titleBarForm, "titleBarForm");
        C986103ma.LIZ("IFamiliarTitleBarRightEntrance", "默认实现");
        if (C19362310iI.LIZIZ.LJIIIIZZ()) {
            titleBarForm.E0();
            titleBarForm.D0();
        } else {
            titleBarForm.z0();
            titleBarForm.x0();
        }
    }
}
