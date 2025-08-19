package com.ss.android.ugc.aweme.c2_base.constant;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "推荐双列首屏点击引导")
/* loaded from: classes33.dex */
public final class CardClickGuideTrigger implements Trigger {
    public static final CardClickGuideTrigger LIZ = new CardClickGuideTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
