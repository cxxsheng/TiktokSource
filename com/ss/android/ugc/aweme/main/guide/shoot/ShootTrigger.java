package com.ss.android.ugc.aweme.main.guide.shoot;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "首页50+用户活动复制口令后点击去拍摄")
/* loaded from: classes19.dex */
public final class ShootTrigger implements Trigger {
    public static final ShootTrigger LIZ = new ShootTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
