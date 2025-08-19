package com.ss.android.ugc.aweme.feed.older_guide;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "50+的用户推荐页或朋友页双关作者首次完播视频时")
/* loaded from: classes33.dex */
public final class OlderGuideTrigger implements Trigger {
    public static final OlderGuideTrigger LIZ = new OlderGuideTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
