package com.ss.android.ugc.aweme.feed.trigger;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "Feed 页面上关注成功后触发")
/* loaded from: classes19.dex */
public final class FeedFollowTrigger implements Trigger {
    public static final FeedFollowTrigger LIZ = new FeedFollowTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
