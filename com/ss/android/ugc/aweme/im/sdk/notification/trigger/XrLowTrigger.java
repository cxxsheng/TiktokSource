package com.ss.android.ugc.aweme.im.sdk.notification.trigger;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;
import com.ss.android.ugc.aweme.pizza.TriggerIdentify;
import com.ss.android.ugc.aweme.pizza.TriggerIdentifyValue;

@TriggerDescription(description = "音视频站内横幅-低优")
@TriggerIdentify(identify = TriggerIdentifyValue.INNER_PUSH)
/* loaded from: classes33.dex */
public final class XrLowTrigger implements Trigger {
    public static final XrLowTrigger LIZ = new XrLowTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
