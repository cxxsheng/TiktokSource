package com.ss.android.ugc.aweme.compliance.protection.serviceimpl;

import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionLegoService;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.lego.SyncAntiAddictionSettingRequest;

/* loaded from: classes21.dex */
public final class AntiAddictionLegoService implements IAntiAddictionLegoService {
    public static volatile AntiAddictionLegoService LIZ;

    public static AntiAddictionLegoService LIZIZ() {
        if (LIZ == null) {
            synchronized (AntiAddictionLegoService.class) {
                if (LIZ == null) {
                    LIZ = new AntiAddictionLegoService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionLegoService
    public final SyncAntiAddictionSettingRequest LIZ() {
        return new SyncAntiAddictionSettingRequest();
    }
}
