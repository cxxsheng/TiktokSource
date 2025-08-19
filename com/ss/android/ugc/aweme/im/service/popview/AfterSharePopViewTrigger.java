package com.ss.android.ugc.aweme.im.service.popview;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "分享到联系人")
/* loaded from: classes33.dex */
public final class AfterSharePopViewTrigger implements Trigger {
    public static final AfterSharePopViewTrigger LIZ = new AfterSharePopViewTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
