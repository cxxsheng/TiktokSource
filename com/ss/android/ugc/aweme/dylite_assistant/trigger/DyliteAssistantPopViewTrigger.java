package com.ss.android.ugc.aweme.dylite_assistant.trigger;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "福袋小助手触发Trigger，在推荐Tab下停留X分钟会尝试触发")
/* loaded from: classes19.dex */
public final class DyliteAssistantPopViewTrigger implements Trigger {
    public static final DyliteAssistantPopViewTrigger LIZ = new DyliteAssistantPopViewTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
