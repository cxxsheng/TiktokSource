package com.ss.android.ugc.aweme.poi.bean;

import X.C20778616Cn;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiRateItem extends BaseFlowFeed {
    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public final int getFeedType() {
        return 65454;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public final void setFeedType(int i) {
    }

    public PoiRateItem(C20778616Cn poiRate) {
        Intrinsics.checkNotNullParameter(poiRate, "poiRate");
    }
}
