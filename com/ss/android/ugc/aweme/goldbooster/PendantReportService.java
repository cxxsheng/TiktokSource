package com.ss.android.ugc.aweme.goldbooster;

import com.ss.android.ugc.aweme.goldbooster_api.IPendantReportService;
import com.ss.android.ugc.pendant_base.impl.PendantTypeService;

/* loaded from: classes19.dex */
public final class PendantReportService implements IPendantReportService {
    public Integer curEarnEcomCoinStatus;

    public Integer getEarnEcomCoinStatus() {
        if (this.curEarnEcomCoinStatus != null) {
            return PendantTypeService.LJIIJ().LIZ();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IPendantReportService
    public void setEarnEcomCoinStatus(Integer num) {
        this.curEarnEcomCoinStatus = num;
    }
}
