package com.ss.android.ugc.aweme.share;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;
import com.ss.android.ugc.aweme.pizza.TriggerIdentify;
import com.ss.android.ugc.aweme.pizza.TriggerIdentifyValue;

@TriggerDescription(description = "发布成功")
@TriggerIdentify(identify = TriggerIdentifyValue.PUBLISH_SUCCESS)
/* loaded from: classes33.dex */
public final class PublishSuccessPopViewTrigger implements Trigger {
    public static final PublishSuccessPopViewTrigger LIZ = new PublishSuccessPopViewTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
