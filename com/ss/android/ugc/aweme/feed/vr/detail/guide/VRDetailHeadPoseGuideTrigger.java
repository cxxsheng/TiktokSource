package com.ss.android.ugc.aweme.feed.vr.detail.guide;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "VR详情页视角固定引导")
/* loaded from: classes6.dex */
public final class VRDetailHeadPoseGuideTrigger implements Trigger {
    public static final VRDetailHeadPoseGuideTrigger LIZ = new VRDetailHeadPoseGuideTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
