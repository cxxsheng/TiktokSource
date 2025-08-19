package com.bytedance.android.ug.legacy.undertake_frame;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "素材承接框架，对话框承接触发器")
/* loaded from: classes19.dex */
public final class UndertakeFrameDialogTrigger implements Trigger {
    public static final UndertakeFrameDialogTrigger LIZ = new UndertakeFrameDialogTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[]{"UndertakeFrameDialogTrigger"};
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
