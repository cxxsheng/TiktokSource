package com.bytedance.android.ug.legacy.desktopguide.guidestrategy.popview;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "进入抖音团购tab浏览5s")
/* loaded from: classes19.dex */
public final class NearbyToHomeGuideWith5SecondDealyTrigger implements Trigger {
    public static final NearbyToHomeGuideWith5SecondDealyTrigger LIZ = new NearbyToHomeGuideWith5SecondDealyTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
