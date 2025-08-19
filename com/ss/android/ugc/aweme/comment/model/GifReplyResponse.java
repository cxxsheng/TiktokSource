package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes18.dex */
public final class GifReplyResponse extends BaseCommentResponse {

    @SerializedName("stickers")
    public List<GifReply> gifReplyList;
}
