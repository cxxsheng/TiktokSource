package com.ss.android.ugc.aweme.comment.popview.rightguidepopview;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "评论右滑关闭引导")
/* loaded from: classes6.dex */
public final class OnCommentRightGuidTrigger implements Trigger {
    public static final OnCommentRightGuidTrigger LIZ = new OnCommentRightGuidTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
