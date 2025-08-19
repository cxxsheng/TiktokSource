package com.ss.android.ugc.aweme.profile;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "notice页点击感谢点赞cell进入个人页-展示弹窗")
/* loaded from: classes33.dex */
public final class ThanksDiggDialogTrigger implements Trigger {
    public static final ThanksDiggDialogTrigger LIZ = new ThanksDiggDialogTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
