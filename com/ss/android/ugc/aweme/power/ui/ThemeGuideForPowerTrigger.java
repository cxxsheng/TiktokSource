package com.ss.android.ugc.aweme.power.ui;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "手机低电量或发热")
/* loaded from: classes6.dex */
public final class ThemeGuideForPowerTrigger implements Trigger {
    public static final ThemeGuideForPowerTrigger LIZ = new ThemeGuideForPowerTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
