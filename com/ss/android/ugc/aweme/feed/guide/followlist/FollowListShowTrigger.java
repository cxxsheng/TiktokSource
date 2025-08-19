package com.ss.android.ugc.aweme.feed.guide.followlist;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "在关注页添加关注列表的新用户时")
/* loaded from: classes33.dex */
public final class FollowListShowTrigger implements Trigger {
    public static final FollowListShowTrigger LIZ = new FollowListShowTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
