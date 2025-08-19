package com.ss.android.ugc.aweme.feed.trigger;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "feed滑动trigger")
/* loaded from: classes33.dex */
public final class FeedSlideTrigger implements Trigger {
    public static final FeedSlideTrigger LIZ = new FeedSlideTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
