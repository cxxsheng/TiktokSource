package com.ss.android.ugc.aweme.main.manager;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;
import com.ss.android.ugc.aweme.pizza.TriggerIdentify;
import com.ss.android.ugc.aweme.pizza.TriggerIdentifyValue;

@TriggerDescription(description = "后台切换前台、3秒后")
@TriggerIdentify(identify = TriggerIdentifyValue.HOOT_BOOT)
/* loaded from: classes33.dex */
public final class AppForegroundTrigger implements Trigger {
    public static final AppForegroundTrigger LIZ = new AppForegroundTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
