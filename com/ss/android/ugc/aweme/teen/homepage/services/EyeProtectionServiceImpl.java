package com.ss.android.ugc.aweme.teen.homepage.services;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.teen.homepage.api.services.IEyeProtectionService;

/* loaded from: classes12.dex */
public final class EyeProtectionServiceImpl implements IEyeProtectionService {
    public static volatile EyeProtectionServiceImpl LIZ;

    public static EyeProtectionServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (EyeProtectionServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new EyeProtectionServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.homepage.api.services.IEyeProtectionService
    public final boolean shouldShowEyeProtectionDot() {
        return Keva.getRepo("EyeProtectionRepo").getBoolean("should_show_eye_protection_dot", true);
    }
}
