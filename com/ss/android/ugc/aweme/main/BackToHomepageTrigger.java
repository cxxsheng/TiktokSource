package com.ss.android.ugc.aweme.main;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.ss.android.ugc.aweme.pizza.TriggerIdentify;
import com.ss.android.ugc.aweme.pizza.TriggerIdentifyValue;

@TriggerIdentify(identify = TriggerIdentifyValue.BACK_TO_HOMEPAGE)
/* loaded from: classes33.dex */
public final class BackToHomepageTrigger implements Trigger {
    public static final BackToHomepageTrigger LIZ = new BackToHomepageTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        MainPopViewTrigger mainPopViewTrigger = MainPopViewTrigger.LIZ;
        mainPopViewTrigger.getClass();
        return new String[]{C0LNW.LIZ(mainPopViewTrigger)};
    }
}
