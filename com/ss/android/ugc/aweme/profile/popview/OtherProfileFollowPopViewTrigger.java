package com.ss.android.ugc.aweme.profile.popview;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;
import com.ss.android.ugc.aweme.pizza.TriggerIdentify;
import com.ss.android.ugc.aweme.pizza.TriggerIdentifyValue;

@TriggerDescription(description = "他人页点击关注")
@TriggerIdentify(identify = TriggerIdentifyValue.PROFILE_CLICK_FOLLOW)
/* loaded from: classes33.dex */
public final class OtherProfileFollowPopViewTrigger implements Trigger {
    public static final OtherProfileFollowPopViewTrigger LIZ = new OtherProfileFollowPopViewTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
