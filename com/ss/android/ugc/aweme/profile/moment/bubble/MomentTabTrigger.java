package com.ss.android.ugc.aweme.profile.moment.bubble;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "进入到主态时刻tab")
/* loaded from: classes14.dex */
public final class MomentTabTrigger implements Trigger {
    public static final MomentTabTrigger LIZ = new MomentTabTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
