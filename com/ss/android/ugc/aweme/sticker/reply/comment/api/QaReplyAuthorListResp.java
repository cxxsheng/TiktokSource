package com.ss.android.ugc.aweme.sticker.reply.comment.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.ugc.aweme.ReplyAuthorInfo;
import java.util.List;

/* loaded from: classes47.dex */
public final class QaReplyAuthorListResp extends BaseResponse {

    @SerializedName("author_avatar_list")
    public List<ReplyAuthorInfo> authorAvatarList;

    @SerializedName("total")
    public int total;

    public final List<ReplyAuthorInfo> getAuthorAvatarList() {
        return this.authorAvatarList;
    }

    public final int getTotal() {
        return this.total;
    }

    public final void setAuthorAvatarList(List<ReplyAuthorInfo> list) {
        this.authorAvatarList = list;
    }

    public final void setTotal(int i) {
        this.total = i;
    }
}
