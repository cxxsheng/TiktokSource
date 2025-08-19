package com.ss.android.ugc.aweme.compliance.api.trigger;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;
import com.ss.android.ugc.aweme.pizza.TriggerIdentify;
import com.ss.android.ugc.aweme.pizza.TriggerIdentifyValue;

@TriggerDescription(description = "达到用户防沉迷使用阈值时")
@TriggerIdentify(identify = TriggerIdentifyValue.ANTI_ADDICTION_TIME_MANAGER)
/* loaded from: classes33.dex */
public final class AntiAddictionTimeManagerDialogTrigger implements Trigger {
    public static final AntiAddictionTimeManagerDialogTrigger LIZ = new AntiAddictionTimeManagerDialogTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
