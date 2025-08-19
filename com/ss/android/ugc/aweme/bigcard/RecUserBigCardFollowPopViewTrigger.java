package com.ss.android.ugc.aweme.bigcard;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "推人大卡片关注")
/* loaded from: classes33.dex */
public final class RecUserBigCardFollowPopViewTrigger implements Trigger {
    public static final RecUserBigCardFollowPopViewTrigger LIZ = new RecUserBigCardFollowPopViewTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
