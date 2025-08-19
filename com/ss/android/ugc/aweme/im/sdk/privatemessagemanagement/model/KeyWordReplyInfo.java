package com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes31.dex */
public class KeyWordReplyInfo implements Serializable {

    @SerializedName("keyword_list")
    public List<String> keyWordList;

    @SerializedName("reply_id")
    public final int replyId;

    @SerializedName("reply_text")
    public String replyText;

    @SerializedName("reply_type")
    public final int replyType;

    @SerializedName("status")
    public int status;

    public final List<String> getKeyWordList() {
        return this.keyWordList;
    }

    public final int getReplyId() {
        return this.replyId;
    }

    public final String getReplyText() {
        return this.replyText;
    }

    public final int getReplyType() {
        return this.replyType;
    }

    public final int getStatus() {
        return this.status;
    }

    public final boolean isReviewState() {
        if (this.status == KeyWordReplyStatusEnum.Reviewing.getValue()) {
            return true;
        }
        return false;
    }

    public final void setKeyWordList(List<String> list) {
        this.keyWordList = list;
    }

    public final void setReplyText(String str) {
        this.replyText = str;
    }

    public final void setStatus(int i) {
        this.status = i;
    }
}
