package com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service;

import com.bytedance.kmp.basic_ability.service.IKmpTeenModeArktsService;

/* loaded from: classes12.dex */
public final class TeenModeKmpServiceImpl implements IKmpTeenModeArktsService {
    public static volatile TeenModeKmpServiceImpl LIZ;

    public static TeenModeKmpServiceImpl LJJLIIJ() {
        if (LIZ == null) {
            synchronized (TeenModeKmpServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new TeenModeKmpServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.kmp.basic_ability.service.IKmpTeenModeArktsService
    public final boolean isTeenMode() {
        return TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn();
    }
}
