package com.ss.android.ugc.aweme.school.campus2023.popview.trigger;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "校园认证成功")
/* loaded from: classes33.dex */
public final class CampusCertificationTrigger implements Trigger {
    public static final CampusCertificationTrigger LIZ = new CampusCertificationTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
