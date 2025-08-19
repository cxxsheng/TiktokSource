package com.ss.android.ugc.aweme.im.sdk.group.msgfilter;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class RedPacketInfo implements Serializable {

    @SerializedName("anchor_id")
    public String anchorId;

    @SerializedName("create_ts")
    public Long createTime;

    @SerializedName("order_no")
    public String orderNo;

    public final String getAnchorId() {
        return this.anchorId;
    }

    public final Long getCreateTime() {
        return this.createTime;
    }

    public final String getOrderNo() {
        return this.orderNo;
    }

    public final void setAnchorId(String str) {
        this.anchorId = str;
    }

    public final void setCreateTime(Long l) {
        this.createTime = l;
    }

    public final void setOrderNo(String str) {
        this.orderNo = str;
    }
}
