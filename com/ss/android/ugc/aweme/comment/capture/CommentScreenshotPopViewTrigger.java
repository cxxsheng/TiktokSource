package com.ss.android.ugc.aweme.comment.capture;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;

/* loaded from: classes18.dex */
public final class CommentScreenshotPopViewTrigger implements Trigger {
    public static final CommentScreenshotPopViewTrigger LIZ = new CommentScreenshotPopViewTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
