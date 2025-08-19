package com.ss.android.ugc.aweme.closefriends.popview;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "密友时刻消费页")
/* loaded from: classes33.dex */
public final class CloseFriendsFeedTrigger implements Trigger {
    public static final CloseFriendsFeedTrigger LIZ = new CloseFriendsFeedTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
