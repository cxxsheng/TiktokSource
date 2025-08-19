package com.ss.android.ugc.aweme.feed.desc.popview;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "推荐feed视频播放完成后")
/* loaded from: classes6.dex */
public final class VideoPlayCompletedTrigger implements Trigger {
    static {
        new VideoPlayCompletedTrigger();
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
