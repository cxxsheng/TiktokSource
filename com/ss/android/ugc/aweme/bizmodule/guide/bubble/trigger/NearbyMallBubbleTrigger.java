package com.ss.android.ugc.aweme.bizmodule.guide.bubble.trigger;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "同城到店气泡")
/* loaded from: classes33.dex */
public final class NearbyMallBubbleTrigger implements Trigger {
    public static final NearbyMallBubbleTrigger LIZ = new NearbyMallBubbleTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
