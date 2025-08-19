package com.ss.android.ugc.aweme.compliance.business;

import com.bytedance.kmp.basic_ability.service.IKmpGuestModeArktsService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;

/* loaded from: classes12.dex */
public final class GuestModeKmpServiceImpl implements IKmpGuestModeArktsService {
    public static volatile GuestModeKmpServiceImpl LIZ;

    public static GuestModeKmpServiceImpl LJJLIIJ() {
        if (LIZ == null) {
            synchronized (GuestModeKmpServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new GuestModeKmpServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.kmp.basic_ability.service.IKmpGuestModeArktsService
    public final boolean isGuestMode() {
        return ComplianceServiceProvider.businessService().isGuestMode();
    }
}
