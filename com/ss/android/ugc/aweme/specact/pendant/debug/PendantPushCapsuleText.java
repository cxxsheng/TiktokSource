package com.ss.android.ugc.aweme.specact.pendant.debug;

import X.C1108560eqR;
import com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider;
import com.ss.android.ugc.aweme.specact.pendant.manager.Reason;

/* loaded from: classes47.dex */
public final class PendantPushCapsuleText implements UgDebugTextInfoViewProvider {
    public static volatile PendantPushCapsuleText LIZ;

    public static PendantPushCapsuleText LIZ() {
        if (LIZ == null) {
            synchronized (PendantPushCapsuleText.class) {
                if (LIZ == null) {
                    LIZ = new PendantPushCapsuleText();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider
    public final String debugTitle() {
        return "挂件推送文案信息";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider
    public final String entry() {
        return "universal_pendant";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider
    public final String infoText() {
        Reason reason = C1108560eqR.LIZ;
        return C1108560eqR.LIZJ;
    }
}
