package com.ss.android.ugc.asve.recorder.duet;

import com.ss.android.vesdk.VEDuetLayout;

/* loaded from: classes9.dex */
public interface IDuetController {
    void LIZ(String str, String str2, boolean z, boolean z2, long j);

    void LIZIZ();

    void LIZJ();

    void LIZLLL(VEDuetLayout vEDuetLayout);

    void LJ();

    void duetSwitchMain(boolean z, String str, String str2);

    public static final class DefaultImpls {
        public static /* synthetic */ void duetSwitchMain$default(IDuetController iDuetController, boolean z, String str, String str2, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    str = null;
                }
                if ((i & 4) != 0) {
                    str2 = null;
                }
                iDuetController.duetSwitchMain(z, str, str2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: duetSwitchMain");
        }
    }
}
