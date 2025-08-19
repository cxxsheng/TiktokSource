package com.ss.android.ugc.aweme.feed.trigger;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "Feed 视频点赞/取消点赞后触发")
/* loaded from: classes33.dex */
public final class FeedDiggTrigger implements Trigger {
    public static final FeedDiggTrigger LIZ = new FeedDiggTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
