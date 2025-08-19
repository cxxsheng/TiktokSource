package com.ss.android.ugc.aweme.specact.pendant.debug;

import X.C1108560eqR;
import com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider;
import com.ss.android.ugc.aweme.specact.pendant.manager.Reason;

/* loaded from: classes47.dex */
public final class PendantCapsuleText implements UgDebugTextInfoViewProvider {
    public static volatile PendantCapsuleText LIZ;

    public static PendantCapsuleText LIZ() {
        if (LIZ == null) {
            synchronized (PendantCapsuleText.class) {
                if (LIZ == null) {
                    LIZ = new PendantCapsuleText();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider
    public final String debugTitle() {
        return "挂件盖亚文案信息";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider
    public final String entry() {
        return "universal_pendant";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider
    public final String infoText() {
        Reason reason = C1108560eqR.LIZ;
        return C1108560eqR.LIZIZ;
    }
}
