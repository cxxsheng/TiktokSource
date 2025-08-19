package com.ss.android.ugc.aweme.comment.param;

import java.io.Serializable;

/* loaded from: classes18.dex */
public final class NotLoginParam implements Serializable {
    public int commentLimitCount;
    public boolean isCommentInputBarDisable;
    public boolean isCommentPanelDisable;
    public boolean isShowLoginGuide;
    public boolean isUpScrollLoginGuide;

    public final int getCommentLimitCount() {
        return this.commentLimitCount;
    }

    public final boolean isCommentInputBarDisable() {
        return this.isCommentInputBarDisable;
    }

    public final boolean isCommentPanelDisable() {
        return this.isCommentPanelDisable;
    }

    public final boolean isShowLoginGuide() {
        return this.isShowLoginGuide;
    }

    public final boolean isUpScrollLoginGuide() {
        return this.isUpScrollLoginGuide;
    }

    public final void clear() {
        this.isCommentInputBarDisable = false;
        this.isShowLoginGuide = false;
        this.isCommentPanelDisable = false;
        this.commentLimitCount = 0;
        this.isUpScrollLoginGuide = false;
    }

    public final void setCommentInputBarDisable(boolean z) {
        this.isCommentInputBarDisable = z;
    }

    public final void setCommentLimitCount(int i) {
        this.commentLimitCount = i;
    }

    public final void setCommentPanelDisable(boolean z) {
        this.isCommentPanelDisable = z;
    }

    public final void setShowLoginGuide(boolean z) {
        this.isShowLoginGuide = z;
    }

    public final void setUpScrollLoginGuide(boolean z) {
        this.isUpScrollLoginGuide = z;
    }
}
