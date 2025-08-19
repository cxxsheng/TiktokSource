package com.ss.android.ugc.aweme.main.manager;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "冷启后音量键click监听")
/* loaded from: classes33.dex */
public final class VolumeChangeTrigger implements Trigger {
    public static final VolumeChangeTrigger LIZ = new VolumeChangeTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[]{"EnterHomeTrigger"};
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
