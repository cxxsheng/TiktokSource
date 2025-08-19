package com.ss.android.ugc.aweme.services.composer.flow.result;

import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.ugc.aweme.CommentEditOutData;

/* loaded from: classes5.dex */
public final class CommentEditFlowResult implements IFlowResult {
    public final CommentEditOutData commentEditOutData;
    public final boolean fromBackClick;

    public final CommentEditOutData getCommentEditOutData() {
        return this.commentEditOutData;
    }

    public final boolean getFromBackClick() {
        return this.fromBackClick;
    }

    public CommentEditFlowResult(CommentEditOutData commentEditOutData, boolean z) {
        this.commentEditOutData = commentEditOutData;
        this.fromBackClick = z;
    }
}
