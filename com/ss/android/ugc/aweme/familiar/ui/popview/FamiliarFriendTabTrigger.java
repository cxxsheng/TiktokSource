package com.ss.android.ugc.aweme.familiar.ui.popview;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "朋友页多tab下，切换到朋友tab时")
/* loaded from: classes33.dex */
public final class FamiliarFriendTabTrigger implements Trigger {
    public static final FamiliarFriendTabTrigger LIZ = new FamiliarFriendTabTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
