package com.ss.android.ugc.aweme.commerce.sdk.anchor.ab;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class ShopAnchorTouchConfig implements Serializable {

    @SerializedName("comment_anchor")
    public int commentAnchorValue;

    @SerializedName("feed_anchor")
    public int feedAnchorValue;

    public final int getCommentAnchorValue() {
        return this.commentAnchorValue;
    }

    public final int getFeedAnchorValue() {
        return this.feedAnchorValue;
    }

    public final void setCommentAnchorValue(int i) {
        this.commentAnchorValue = i;
    }

    public final void setFeedAnchorValue(int i) {
        this.feedAnchorValue = i;
    }
}
