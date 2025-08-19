package com.ss.android.ugc.push.permission_dialog.popview;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;
import com.ss.android.ugc.aweme.pizza.TriggerIdentify;
import com.ss.android.ugc.aweme.pizza.TriggerIdentifyValue;

@TriggerDescription(description = "评论后触发权限引导弹窗专用")
@TriggerIdentify(identify = TriggerIdentifyValue.AFTER_COMMENT_FOR_PUSH)
/* loaded from: classes33.dex */
public final class AfterCommentPushGuideTrigger implements Trigger {
    public static final AfterCommentPushGuideTrigger LIZ = new AfterCommentPushGuideTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
