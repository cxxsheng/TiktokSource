package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.guide;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "用户同一视频重复播放x次")
/* loaded from: classes28.dex */
public final class AutoPlayDisableGuideTrigger implements Trigger {
    public static final AutoPlayDisableGuideTrigger LIZ = new AutoPlayDisableGuideTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
