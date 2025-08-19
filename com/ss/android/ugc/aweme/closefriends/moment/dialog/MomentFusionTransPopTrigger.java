package com.ss.android.ugc.aweme.closefriends.moment.dialog;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "时刻日常融合-进入时刻视频详情页")
/* loaded from: classes33.dex */
public final class MomentFusionTransPopTrigger implements Trigger {
    public static final MomentFusionTransPopTrigger LIZ = new MomentFusionTransPopTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
