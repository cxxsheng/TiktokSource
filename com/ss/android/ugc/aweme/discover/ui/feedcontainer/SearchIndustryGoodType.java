package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.AbstractC739802nx;

/* loaded from: classes12.dex */
public final class SearchIndustryGoodType extends AbstractC739802nx {
    public static volatile SearchIndustryGoodType LIZ;

    public static SearchIndustryGoodType LIZ() {
        if (LIZ == null) {
            synchronized (SearchIndustryGoodType.class) {
                if (LIZ == null) {
                    LIZ = new SearchIndustryGoodType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "146";
    }
}
