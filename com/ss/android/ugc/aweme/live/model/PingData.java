package com.ss.android.ugc.aweme.live.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class PingData implements Serializable {

    @SerializedName("delivery")
    public Long delivery;

    @SerializedName("duration")
    public long duration;

    @SerializedName("need_delivery_notice")
    public Boolean needDeliveryNotice;

    @SerializedName("ret_type")
    public int retType = 1;

    public final Long getDelivery() {
        return this.delivery;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final Boolean getNeedDeliveryNotice() {
        return this.needDeliveryNotice;
    }

    public final int getRetType() {
        return this.retType;
    }

    public final void setDelivery(Long l) {
        this.delivery = l;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setNeedDeliveryNotice(Boolean bool) {
        this.needDeliveryNotice = bool;
    }

    public final void setRetType(int i) {
        this.retType = i;
    }
}
