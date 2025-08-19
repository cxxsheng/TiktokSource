package com.ss.android.ugc.aweme.main;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "切换到首页")
/* loaded from: classes19.dex */
public final class MainPopViewTrigger implements Trigger {
    public static final MainPopViewTrigger LIZ = new MainPopViewTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[]{"EnterHomeTrigger"};
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
