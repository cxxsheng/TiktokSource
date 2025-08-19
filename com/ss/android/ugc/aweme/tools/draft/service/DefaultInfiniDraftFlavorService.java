package com.ss.android.ugc.aweme.tools.draft.service;

import com.ss.android.ugc.aweme.social.camera.service.InfiniDraftFlavorService;

/* loaded from: classes12.dex */
public final class DefaultInfiniDraftFlavorService implements InfiniDraftFlavorService {
    public static volatile DefaultInfiniDraftFlavorService LIZ;

    public static DefaultInfiniDraftFlavorService LIZJ() {
        if (LIZ == null) {
            synchronized (DefaultInfiniDraftFlavorService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultInfiniDraftFlavorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.InfiniDraftFlavorService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.social.camera.service.InfiniDraftFlavorService
    public final Integer LIZ(Integer num) {
        int iIntValue;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 8;
        }
        return Integer.valueOf(iIntValue);
    }
}
