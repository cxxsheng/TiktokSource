package com.ss.android.ugc.incentive_social.socialgold;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "当日首次命中评论激励引导时触发")
/* loaded from: classes14.dex */
public final class ShareGuidePopoverTrigger implements Trigger {
    public static final ShareGuidePopoverTrigger LIZ = new ShareGuidePopoverTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
