package com.bytedance.android.shopping.anchorv3.commentv2.api;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes38.dex */
public final class CommentFirstFrameData implements Serializable {

    @SerializedName("head_mixed_list")
    public CommentResponse data;

    public final CommentResponse getData() {
        return this.data;
    }

    public final void setData(CommentResponse commentResponse) {
        this.data = commentResponse;
    }
}
