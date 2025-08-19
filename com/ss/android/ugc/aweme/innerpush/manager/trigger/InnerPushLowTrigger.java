package com.ss.android.ugc.aweme.innerpush.manager.trigger;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;
import com.ss.android.ugc.aweme.pizza.TriggerIdentify;
import com.ss.android.ugc.aweme.pizza.TriggerIdentifyValue;

@TriggerDescription(description = "站内横幅-低优")
@TriggerIdentify(identify = TriggerIdentifyValue.INNER_PUSH)
/* loaded from: classes33.dex */
public final class InnerPushLowTrigger implements Trigger {
    public static final InnerPushLowTrigger INSTANCE = new InnerPushLowTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public String getTag() {
        return C0LNW.LIZ(this);
    }
}
