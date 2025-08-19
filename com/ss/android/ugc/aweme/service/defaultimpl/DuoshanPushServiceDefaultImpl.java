package com.ss.android.ugc.aweme.service.defaultimpl;

import X.C821750W5i;
import android.app.Activity;
import com.ss.android.ugc.aweme.service.IDuoshanPushService;

/* loaded from: classes12.dex */
public final class DuoshanPushServiceDefaultImpl implements IDuoshanPushService {
    public static volatile DuoshanPushServiceDefaultImpl LIZ;

    public static DuoshanPushServiceDefaultImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (DuoshanPushServiceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new DuoshanPushServiceDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IDuoshanPushService
    public final void LIZ(Activity activity, C821750W5i c821750W5i) {
    }
}
