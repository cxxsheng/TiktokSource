package com.ss.android.ugc.aweme.specact.pendant.debug;

import X.C1108560eqR;
import com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider;
import com.ss.android.ugc.aweme.specact.pendant.manager.Reason;

/* loaded from: classes47.dex */
public final class PendantDiagnose implements UgDebugTextInfoViewProvider {
    public static volatile PendantDiagnose LIZ;

    public static PendantDiagnose LIZ() {
        if (LIZ == null) {
            synchronized (PendantDiagnose.class) {
                if (LIZ == null) {
                    LIZ = new PendantDiagnose();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider
    public final String debugTitle() {
        return "挂件诊断";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider
    public final String entry() {
        return "universal_pendant";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider
    public final String infoText() {
        Reason reason = C1108560eqR.LIZ;
        return C1108560eqR.LIZ.getDesc();
    }
}
