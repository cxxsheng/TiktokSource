package com.ss.android.ugc.aweme.comment.popview;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "进入图评内流页面")
/* loaded from: classes18.dex */
public final class OnEnterImageFlowTrigger implements Trigger {
    public static final OnEnterImageFlowTrigger LIZ = new OnEnterImageFlowTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
