package com.ss.android.ugc.aweme.commerce.sdk.marketing;

import com.bytedance.android.shopping.api.host.IECMarketingService;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;

/* loaded from: classes25.dex */
public final class ECMarketingService implements IECMarketingService {
    public static final ECMarketingService INSTANCE = new ECMarketingService();

    @Override // com.bytedance.android.shopping.api.host.IECMarketingService
    public String getPeakInfo(final Integer num) {
        if (num == null) {
            return null;
        }
        return (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.commerce.sdk.marketing.ECMarketingService.getPeakInfo.1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                Integer num2 = num;
                if (num2 == null || num2.intValue() != 1) {
                    return 1;
                }
                return 0;
            }
        }).second;
    }
}
