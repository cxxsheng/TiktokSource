package com.ss.android.ugc.aweme.comment.trigger;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.Trigger;

@PopViewDescription(description = "评论面板消失时触发")
/* loaded from: classes18.dex */
public final class CommentListHiddenTrigger implements Trigger {
    public static final CommentListHiddenTrigger LIZ = new CommentListHiddenTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
