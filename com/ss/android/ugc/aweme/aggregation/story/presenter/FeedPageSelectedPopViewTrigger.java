package com.ss.android.ugc.aweme.aggregation.story.presenter;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "feed页/详情页消费到24Story时")
/* loaded from: classes6.dex */
public final class FeedPageSelectedPopViewTrigger implements Trigger {
    public static final FeedPageSelectedPopViewTrigger LIZ = new FeedPageSelectedPopViewTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
