package com.ss.android.ugc.aweme.feed.plato.business.pad.keyboardControl.popview;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "连接键盘")
/* loaded from: classes33.dex */
public final class ShowKeyboardControllerGuideTrigger implements Trigger {
    public static final ShowKeyboardControllerGuideTrigger LIZ = new ShowKeyboardControllerGuideTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
