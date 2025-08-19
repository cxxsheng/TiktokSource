package com.ss.android.ugc.aweme.feed.ui.seekbar.popview;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "进度条长按倍速引导")
/* loaded from: classes6.dex */
public final class VRDetailDoubleClickTrigger implements Trigger {
    public static final VRDetailDoubleClickTrigger LIZ = new VRDetailDoubleClickTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
