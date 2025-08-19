package com.ss.android.ugc.aweme.profile.clonex;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "虚拟形象-头像切换引导弹窗")
/* loaded from: classes33.dex */
public final class CloneXGuideChangeAvatarTrigger implements Trigger {
    public static final CloneXGuideChangeAvatarTrigger LIZ = new CloneXGuideChangeAvatarTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
