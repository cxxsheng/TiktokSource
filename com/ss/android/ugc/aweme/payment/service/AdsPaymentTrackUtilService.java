package com.ss.android.ugc.aweme.payment.service;

import X.C1691100u01;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.IAdsPaymentTrackUtilService;
import java.util.Map;

/* loaded from: classes13.dex */
public final class AdsPaymentTrackUtilService implements IAdsPaymentTrackUtilService {
    public static volatile AdsPaymentTrackUtilService LIZ;

    public static AdsPaymentTrackUtilService LIZIZ() {
        if (LIZ == null) {
            synchronized (AdsPaymentTrackUtilService.class) {
                if (LIZ == null) {
                    LIZ = new AdsPaymentTrackUtilService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IAdsPaymentTrackUtilService
    public final Map LIZ(Aweme aweme, String str, String str2, String str3, Map map, boolean z) {
        return C1691100u01.LIZ(aweme, str, str2, str3, null, z);
    }
}
