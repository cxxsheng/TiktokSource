package com.bytedance.android.ug.legacy.material.settings;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;
import com.ss.android.ugc.aweme.pizza.TriggerIdentify;
import com.ss.android.ugc.aweme.pizza.TriggerIdentifyValue;

@TriggerDescription(description = "首页切换feed时")
@TriggerIdentify(identify = TriggerIdentifyValue.FEED_CHANGED)
/* loaded from: classes33.dex */
public final class XFeedTrigger implements Trigger {
    public static final XFeedTrigger LIZ = new XFeedTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[]{"EnterHomeTrigger"};
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
