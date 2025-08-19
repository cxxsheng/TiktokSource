package com.ss.android.ugc.aweme.downgradeimpl;

import com.ss.android.ugc.aweme.goldbooster_api.IPendantReportService;

/* loaded from: classes12.dex */
public final class DowngradePendantReportServiceImpl implements IPendantReportService {
    public static volatile DowngradePendantReportServiceImpl LIZ;

    public static DowngradePendantReportServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (DowngradePendantReportServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DowngradePendantReportServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IPendantReportService
    public final void setEarnEcomCoinStatus(Integer num) {
    }
}
