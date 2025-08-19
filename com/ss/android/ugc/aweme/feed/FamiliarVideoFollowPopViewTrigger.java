package com.ss.android.ugc.aweme.feed;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "未关熟人视频在底部 button 和 头像 + 上关注")
/* loaded from: classes33.dex */
public final class FamiliarVideoFollowPopViewTrigger implements Trigger {
    public static final FamiliarVideoFollowPopViewTrigger LIZ = new FamiliarVideoFollowPopViewTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
