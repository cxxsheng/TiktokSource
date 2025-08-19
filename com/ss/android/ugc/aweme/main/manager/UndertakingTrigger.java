package com.ss.android.ugc.aweme.main.manager;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "导量、渠道拉新拉活后触发")
/* loaded from: classes19.dex */
public final class UndertakingTrigger implements Trigger {
    public static final UndertakingTrigger LIZ = new UndertakingTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
