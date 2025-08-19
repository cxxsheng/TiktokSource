package com.ss.android.ugc.aweme.bizlogic.trigger;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "进入主态粉丝列表")
/* loaded from: classes6.dex */
public final class EnterSelfFansPageTrigger implements Trigger {
    public static final EnterSelfFansPageTrigger LIZ = new EnterSelfFansPageTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
