package com.ss.android.ugc.aweme.di;

import X.AbstractC1863360yTr;
import X.C2247111CqY;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IImEntranceService;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;

/* loaded from: classes31.dex */
public class IMServiceEntrance implements IImEntranceService {
    public static volatile IMServiceEntrance LIZ;

    public static IMServiceEntrance LIZ() {
        if (LIZ == null) {
            synchronized (IMServiceEntrance.class) {
                if (LIZ == null) {
                    LIZ = new IMServiceEntrance();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.providedservices.IImEntranceService
    public final void init(IIMInternalService iIMInternalService) {
        iIMInternalService.initialize(ApplicationHolder.getApplication(), new C2247111CqY(), new AbstractC1863360yTr() { // from class: X.0yTq
        });
    }
}
