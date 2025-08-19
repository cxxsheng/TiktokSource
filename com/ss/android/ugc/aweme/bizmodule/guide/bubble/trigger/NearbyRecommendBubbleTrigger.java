package com.ss.android.ugc.aweme.bizmodule.guide.bubble.trigger;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "同城生活服务气泡")
/* loaded from: classes19.dex */
public final class NearbyRecommendBubbleTrigger implements Trigger {
    public static final NearbyRecommendBubbleTrigger LIZ = new NearbyRecommendBubbleTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
