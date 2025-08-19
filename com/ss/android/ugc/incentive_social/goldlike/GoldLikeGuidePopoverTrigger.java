package com.ss.android.ugc.incentive_social.goldlike;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "视频播放进度超过50%或者任务页跳转朋友页时触发")
/* loaded from: classes14.dex */
public final class GoldLikeGuidePopoverTrigger implements Trigger {
    public static final GoldLikeGuidePopoverTrigger LIZ = new GoldLikeGuidePopoverTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
