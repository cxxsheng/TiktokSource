package com.ss.android.ugc.aweme.marketing.impl.xelement;

import com.ss.android.ugc.aweme.marketing.api.IMarketingXProviderService;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class MarketingXProviderService implements IMarketingXProviderService {
    public static volatile MarketingXProviderService LIZ;

    public static MarketingXProviderService LIZ() {
        if (LIZ == null) {
            synchronized (MarketingXProviderService.class) {
                if (LIZ == null) {
                    LIZ = new MarketingXProviderService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.marketing.api.IMarketingXProviderService
    public final List<Object> getBehaviors() {
        return new ArrayList();
    }
}
