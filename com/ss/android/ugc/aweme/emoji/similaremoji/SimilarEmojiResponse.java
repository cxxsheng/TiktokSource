package com.ss.android.ugc.aweme.emoji.similaremoji;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SimilarEmojiResponse implements Serializable {

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("similar_stickers")
    public List<SimilarEmojiStruct> similarEmojis;

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("status_msg")
    public String statusMsg = "";

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final List<SimilarEmojiStruct> getSimilarEmojis() {
        return this.similarEmojis;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public final void setSimilarEmojis(List<SimilarEmojiStruct> list) {
        this.similarEmojis = list;
    }

    public final void setStatusCode(int i) {
        this.statusCode = i;
    }

    public final void setStatusMsg(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.statusMsg = str;
    }
}
