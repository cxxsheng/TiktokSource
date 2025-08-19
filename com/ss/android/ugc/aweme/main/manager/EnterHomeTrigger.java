package com.ss.android.ugc.aweme.main.manager;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;
import com.ss.android.ugc.aweme.pizza.TriggerIdentify;
import com.ss.android.ugc.aweme.pizza.TriggerIdentifyValue;

@TriggerDescription(description = "Feed首刷完成后")
@TriggerIdentify(identify = TriggerIdentifyValue.COLD_BOOT)
/* loaded from: classes33.dex */
public final class EnterHomeTrigger implements Trigger {
    public static final EnterHomeTrigger LIZ = new EnterHomeTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
