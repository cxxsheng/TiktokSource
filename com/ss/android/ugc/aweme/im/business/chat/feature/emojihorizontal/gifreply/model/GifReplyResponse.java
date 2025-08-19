package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes29.dex */
public final class GifReplyResponse implements Serializable {

    @SerializedName("stickers")
    public List<GifReplyBean> gifReplyEmojis;

    @SerializedName("log_pb")
    public final LogPbBean logPb;

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("status_msg")
    public String statusMsg = "";

    public final List<GifReplyBean> getGifReplyEmojis() {
        return this.gifReplyEmojis;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final void setGifReplyEmojis(List<GifReplyBean> list) {
        this.gifReplyEmojis = list;
    }

    public final void setStatusCode(int i) {
        this.statusCode = i;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }
}
