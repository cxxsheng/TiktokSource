package com.ss.android.ugc.aweme.profile;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;
import com.ss.android.ugc.aweme.pizza.TriggerIdentify;
import com.ss.android.ugc.aweme.pizza.TriggerIdentifyValue;

@TriggerDescription(description = "除第一次外进主态个人页")
@TriggerIdentify(identify = TriggerIdentifyValue.ENTER_PROFILE)
/* loaded from: classes33.dex */
public final class ProfilePopViewTriggerAfterOnce implements Trigger {
    public static final ProfilePopViewTriggerAfterOnce LIZ = new ProfilePopViewTriggerAfterOnce();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
