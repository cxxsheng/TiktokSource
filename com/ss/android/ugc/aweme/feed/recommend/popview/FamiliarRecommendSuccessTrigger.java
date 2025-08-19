package com.ss.android.ugc.aweme.feed.recommend.popview;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;

/* loaded from: classes33.dex */
public final class FamiliarRecommendSuccessTrigger implements Trigger {
    public static final FamiliarRecommendSuccessTrigger LIZ = new FamiliarRecommendSuccessTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
