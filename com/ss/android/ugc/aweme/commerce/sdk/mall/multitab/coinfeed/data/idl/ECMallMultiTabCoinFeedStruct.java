package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.coinfeed.data.idl;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes33.dex */
public final class ECMallMultiTabCoinFeedStruct implements Serializable {

    @SerializedName("feed")
    public MallCoinFeed feed;

    @SerializedName("status_code")
    public Integer statusCode;

    @SerializedName("status_msg")
    public String statusMsg = "";

    public final MallCoinFeed getFeed() {
        return this.feed;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final void setFeed(MallCoinFeed mallCoinFeed) {
        this.feed = mallCoinFeed;
    }

    public final void setStatusCode(Integer num) {
        this.statusCode = num;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }
}
