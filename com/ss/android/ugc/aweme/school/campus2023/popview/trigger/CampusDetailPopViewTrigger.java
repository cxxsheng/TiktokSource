package com.ss.android.ugc.aweme.school.campus2023.popview.trigger;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "进入校园详情页")
/* loaded from: classes18.dex */
public final class CampusDetailPopViewTrigger implements Trigger {
    public static final CampusDetailPopViewTrigger LIZ = new CampusDetailPopViewTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
