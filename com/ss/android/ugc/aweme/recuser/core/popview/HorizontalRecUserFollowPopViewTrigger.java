package com.ss.android.ugc.aweme.recuser.core.popview;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "横向推人卡片关注")
/* loaded from: classes33.dex */
public final class HorizontalRecUserFollowPopViewTrigger implements Trigger {
    public static final HorizontalRecUserFollowPopViewTrigger LIZ = new HorizontalRecUserFollowPopViewTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
