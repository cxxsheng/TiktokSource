package com.ss.android.ugc.aweme.service.defaultimpl;

import com.ss.android.ugc.aweme.service.IDuoshanInteractionService;

/* loaded from: classes12.dex */
public final class DuoshanInteractionServiceDefaultImpl implements IDuoshanInteractionService {
    public static volatile DuoshanInteractionServiceDefaultImpl LIZ;

    public static DuoshanInteractionServiceDefaultImpl LIZ() {
        if (LIZ == null) {
            synchronized (DuoshanInteractionServiceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new DuoshanInteractionServiceDefaultImpl();
                }
            }
        }
        return LIZ;
    }
}
