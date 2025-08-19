package com.ss.android.ugc.aweme.im.sdk.group.msgfilter;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes6.dex */
public final class TransferGroupInfo implements Serializable {

    @SerializedName("create_ts")
    public String createTime;

    @SerializedName("is_third_party")
    public boolean isThirdParty;

    @SerializedName("order_no")
    public String orderNo;

    public final String getCreateTime() {
        return this.createTime;
    }

    public final String getOrderNo() {
        return this.orderNo;
    }

    public final boolean isThirdParty() {
        return this.isThirdParty;
    }

    public final void setCreateTime(String str) {
        this.createTime = str;
    }

    public final void setOrderNo(String str) {
        this.orderNo = str;
    }

    public final void setThirdParty(boolean z) {
        this.isThirdParty = z;
    }
}
