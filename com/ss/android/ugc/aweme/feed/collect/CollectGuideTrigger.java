package com.ss.android.ugc.aweme.feed.collect;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "推荐feed出收藏引导气泡")
/* loaded from: classes22.dex */
public final class CollectGuideTrigger implements Trigger {
    public static final CollectGuideTrigger LIZ = new CollectGuideTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
