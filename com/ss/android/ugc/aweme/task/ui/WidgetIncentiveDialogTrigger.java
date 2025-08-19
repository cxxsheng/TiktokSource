package com.ss.android.ugc.aweme.task.ui;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "在消息页停留一段时间后触发")
/* loaded from: classes19.dex */
public final class WidgetIncentiveDialogTrigger implements Trigger {
    public static final WidgetIncentiveDialogTrigger LIZ = new WidgetIncentiveDialogTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
