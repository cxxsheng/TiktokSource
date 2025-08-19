package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.popview;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "有防沉迷视频时")
/* loaded from: classes28.dex */
public final class AntiAddictionPopViewTrigger implements Trigger {
    public static final AntiAddictionPopViewTrigger LIZ = new AntiAddictionPopViewTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
