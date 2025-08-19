package com.ss.android.ugc.aweme.familiar.ui.popview;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "切换到朋友页")
/* loaded from: classes33.dex */
public final class FamiliarPopViewTrigger implements Trigger {
    public static final FamiliarPopViewTrigger LIZ = new FamiliarPopViewTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[]{"EnterHomeTrigger"};
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
