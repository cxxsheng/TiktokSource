package com.ss.android.ugc.aweme.account.reminddialog;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "冷启时，判断已登录且是三无账号（没有可用登录方式了）")
/* loaded from: classes6.dex */
public final class RemindBindPhoneTrigger implements Trigger {
    public static final RemindBindPhoneTrigger LIZ = new RemindBindPhoneTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
