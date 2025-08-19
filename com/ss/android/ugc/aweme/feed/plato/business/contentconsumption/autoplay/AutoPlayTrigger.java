package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "auto_play")
/* loaded from: classes28.dex */
public final class AutoPlayTrigger implements Trigger {
    public static final AutoPlayTrigger LIZ = new AutoPlayTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
