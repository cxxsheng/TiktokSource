package com.ss.android.ugc.aweme.comment.popview;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "评论列表加载完成")
/* loaded from: classes18.dex */
public final class OnCommentListShowTrigger implements Trigger {
    public static final OnCommentListShowTrigger LIZ = new OnCommentListShowTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
