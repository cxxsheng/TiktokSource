package com.ss.android.ugc.aweme.socialnotice.fans;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "进入粉丝通知页")
/* loaded from: classes6.dex */
public final class FansDetailTrigger implements Trigger {
    public static final FansDetailTrigger LIZ = new FansDetailTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
