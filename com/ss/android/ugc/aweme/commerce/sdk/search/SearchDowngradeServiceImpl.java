package com.ss.android.ugc.aweme.commerce.sdk.search;

import com.ss.android.ugc.aweme.commerce.sdk.downgrade.ECDowngradeStrategyAbility;
import com.ss.android.ugc.aweme.commerce.service.search.ISearchDowngradeService;

/* loaded from: classes47.dex */
public final class SearchDowngradeServiceImpl implements ISearchDowngradeService {
    public static volatile SearchDowngradeServiceImpl LIZ;

    public static SearchDowngradeServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (SearchDowngradeServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SearchDowngradeServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.search.ISearchDowngradeService
    public final boolean needDowngrade() {
        return ECDowngradeStrategyAbility.INSTANCE.isECNeedDowngrade("search");
    }
}
