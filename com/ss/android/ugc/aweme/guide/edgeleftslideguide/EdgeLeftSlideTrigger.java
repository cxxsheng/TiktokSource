package com.ss.android.ugc.aweme.guide.edgeleftslideguide;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;
import com.ss.android.ugc.aweme.pizza.TriggerIdentify;
import com.ss.android.ugc.aweme.pizza.TriggerIdentifyValue;

@TriggerDescription(description = "单列Feed首次滑动视频显示侧滑引导")
@TriggerIdentify(identify = TriggerIdentifyValue.SLIDE_TO_PROFILE_GUIDE)
/* loaded from: classes33.dex */
public final class EdgeLeftSlideTrigger implements Trigger {
    public static final EdgeLeftSlideTrigger LIZ = new EdgeLeftSlideTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
