package com.ss.android.ugc.aweme.familiar.ui.popview;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "朋友页切换视频")
/* loaded from: classes33.dex */
public final class FamiliarFeedPageSelected implements Trigger {
    public static final FamiliarFeedPageSelected LIZ = new FamiliarFeedPageSelected();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[]{"EnterHomeTrigger"};
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
