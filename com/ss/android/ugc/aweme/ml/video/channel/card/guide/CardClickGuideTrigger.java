package com.ss.android.ugc.aweme.ml.video.channel.card.guide;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "精选推荐双列首屏点击引导")
/* loaded from: classes28.dex */
public final class CardClickGuideTrigger implements Trigger {
    public static final CardClickGuideTrigger LIZ = new CardClickGuideTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[]{"ShowNewUserDialogTrigger"};
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
