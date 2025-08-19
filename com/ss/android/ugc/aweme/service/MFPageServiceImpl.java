package com.ss.android.ugc.aweme.service;

import X.C1BKR;
import com.ss.android.ugc.aweme.ability.service.IMFPageService;

/* loaded from: classes42.dex */
public final class MFPageServiceImpl implements IMFPageService {
    public static volatile MFPageServiceImpl LIZ;

    public static MFPageServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (MFPageServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MFPageServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ability.service.IMFPageService
    public final String LIZ() {
        return C1BKR.LIZIZ.getEventType();
    }
}
