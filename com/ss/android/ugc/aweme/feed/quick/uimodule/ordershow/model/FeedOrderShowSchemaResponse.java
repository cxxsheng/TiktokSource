package com.ss.android.ugc.aweme.feed.quick.uimodule.ordershow.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes36.dex */
public final class FeedOrderShowSchemaResponse implements Serializable {

    @SerializedName("data")
    public FeedOrderPublishSchemaInfo cardInfo;

    @SerializedName("st")
    public Integer status = 0;

    @SerializedName("msg")
    public String statusMsg;

    public final FeedOrderPublishSchemaInfo getCardInfo() {
        return this.cardInfo;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final void setCardInfo(FeedOrderPublishSchemaInfo feedOrderPublishSchemaInfo) {
        this.cardInfo = feedOrderPublishSchemaInfo;
    }

    public final void setStatus(Integer num) {
        this.status = num;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }
}
