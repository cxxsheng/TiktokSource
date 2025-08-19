package com.ss.android.ugc.aweme.ad.comment.fragment.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class DiggResultModel implements Serializable {

    @SerializedName("code")
    public String code;

    @SerializedName("digg_count")
    public int diggCount;
    public FeedBackModel feedBackModel;

    @SerializedName("msg")
    public String msg;

    @SerializedName("user_digged")
    public boolean userDigged;

    public final String getCode() {
        return this.code;
    }

    public final int getDiggCount() {
        return this.diggCount;
    }

    public final FeedBackModel getFeedBackModel() {
        return this.feedBackModel;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final boolean getUserDigged() {
        return this.userDigged;
    }

    public final void setCode(String str) {
        this.code = str;
    }

    public final void setDiggCount(int i) {
        this.diggCount = i;
    }

    public final void setFeedBackModel(FeedBackModel feedBackModel) {
        this.feedBackModel = feedBackModel;
    }

    public final void setMsg(String str) {
        this.msg = str;
    }

    public final void setUserDigged(boolean z) {
        this.userDigged = z;
    }
}
