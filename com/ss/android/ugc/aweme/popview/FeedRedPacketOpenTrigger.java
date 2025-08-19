package com.ss.android.ugc.aweme.popview;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "朋友红包专用for弹窗接入")
/* loaded from: classes33.dex */
public final class FeedRedPacketOpenTrigger implements Trigger {
    public static final FeedRedPacketOpenTrigger LIZ = new FeedRedPacketOpenTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
