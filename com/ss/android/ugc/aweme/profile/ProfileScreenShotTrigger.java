package com.ss.android.ugc.aweme.profile;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "Profile 页截屏")
/* loaded from: classes33.dex */
public final class ProfileScreenShotTrigger implements Trigger {
    public static final ProfileScreenShotTrigger LIZ = new ProfileScreenShotTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
