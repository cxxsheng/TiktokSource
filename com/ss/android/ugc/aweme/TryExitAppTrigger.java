package com.ss.android.ugc.aweme;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;
import com.ss.android.ugc.aweme.pizza.TriggerIdentify;
import com.ss.android.ugc.aweme.pizza.TriggerIdentifyValue;

@TriggerDescription(description = "在首页，第一次back键尝试退出App时触发")
@TriggerIdentify(identify = TriggerIdentifyValue.TRY_EXIT_APP)
/* loaded from: classes33.dex */
public final class TryExitAppTrigger implements Trigger {
    public static final TryExitAppTrigger LIZ = new TryExitAppTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
