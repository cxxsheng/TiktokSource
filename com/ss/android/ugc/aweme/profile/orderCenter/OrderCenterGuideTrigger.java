package com.ss.android.ugc.aweme.profile.orderCenter;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "在首页Feed上面的引导")
/* loaded from: classes22.dex */
public final class OrderCenterGuideTrigger implements Trigger {
    public static final OrderCenterGuideTrigger LIZ = new OrderCenterGuideTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
