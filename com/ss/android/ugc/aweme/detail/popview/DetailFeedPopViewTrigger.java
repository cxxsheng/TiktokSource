package com.ss.android.ugc.aweme.detail.popview;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;
import com.ss.android.ugc.aweme.pizza.TriggerIdentify;
import com.ss.android.ugc.aweme.pizza.TriggerIdentifyValue;

@TriggerDescription(description = "进入视频详情页")
@TriggerIdentify(identify = TriggerIdentifyValue.DETAIL_FEED)
/* loaded from: classes33.dex */
public final class DetailFeedPopViewTrigger implements Trigger {
    public static final DetailFeedPopViewTrigger LIZ = new DetailFeedPopViewTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
