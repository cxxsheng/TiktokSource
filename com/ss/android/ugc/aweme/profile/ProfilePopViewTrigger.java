package com.ss.android.ugc.aweme.profile;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;
import com.ss.android.ugc.aweme.pizza.TriggerIdentify;
import com.ss.android.ugc.aweme.pizza.TriggerIdentifyValue;

@TriggerDescription(description = "切换到个人页")
@TriggerIdentify(identify = TriggerIdentifyValue.ENTER_PROFILE)
/* loaded from: classes33.dex */
public final class ProfilePopViewTrigger implements Trigger {
    public static final ProfilePopViewTrigger LIZ = new ProfilePopViewTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[]{"EnterHomeTrigger"};
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
