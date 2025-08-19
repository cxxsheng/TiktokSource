package com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.trigger;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "通用订阅面板场景")
/* loaded from: classes6.dex */
public final class CommonSubscribePanelPopViewTrigger implements Trigger {
    public static final CommonSubscribePanelPopViewTrigger LIZ = new CommonSubscribePanelPopViewTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
