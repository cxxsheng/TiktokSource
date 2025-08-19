package com.ss.android.ugc.aweme.profile.tab.entertainment;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "切换到个人页新节目tab")
/* loaded from: classes33.dex */
public final class EntertainmentTabPopTrigger implements Trigger {
    public static final EntertainmentTabPopTrigger LIZ = new EntertainmentTabPopTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
