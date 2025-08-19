package com.ss.android.ugc.aweme.backflow.luckyfissonreflow;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "UG 活动回流承接弹窗")
/* loaded from: classes21.dex */
public final class LuckyFissonReflowTrigger implements Trigger {
    public static final LuckyFissonReflowTrigger LIZ = new LuckyFissonReflowTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[]{"EnterHomeTrigger"};
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
