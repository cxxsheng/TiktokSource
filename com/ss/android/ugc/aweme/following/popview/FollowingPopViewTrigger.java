package com.ss.android.ugc.aweme.following.popview;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "进入主态关注列表")
/* loaded from: classes6.dex */
public final class FollowingPopViewTrigger implements Trigger {
    public static final FollowingPopViewTrigger LIZ = new FollowingPopViewTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
