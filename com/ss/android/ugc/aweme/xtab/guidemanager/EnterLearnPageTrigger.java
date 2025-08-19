package com.ss.android.ugc.aweme.xtab.guidemanager;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "首次进入学习页")
/* loaded from: classes38.dex */
public final class EnterLearnPageTrigger implements Trigger {
    public static final EnterLearnPageTrigger LIZ = new EnterLearnPageTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
