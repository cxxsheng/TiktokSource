package com.ss.android.ugc.aweme.profile.viewmodel;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "个人页切换头部页面到我的主页")
/* loaded from: classes6.dex */
public final class ProfileHeaderPopViewTrigger implements Trigger {
    static {
        new ProfileHeaderPopViewTrigger();
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[]{"ProfilePopViewTrigger"};
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
