package com.ss.android.ugc.aweme.im.abtest;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes37.dex */
public final class ImMsgStateConfig implements Serializable {

    @SerializedName("msg_total_internal")
    public final long msgTotalInternal = 60;

    @SerializedName("msg_total_limit")
    public final long msgTotalLimit = 50;

    @SerializedName("msg_qps_internal")
    public final long msgQpsInternal = 60;

    @SerializedName("msg_qps_limit")
    public final long msgQpsLimit = 3;

    @SerializedName("msg_qps_level")
    public final long msgQpsLevel = 10;

    public final long getMsgQpsInternal() {
        return this.msgQpsInternal;
    }

    public final long getMsgQpsLevel() {
        return this.msgQpsLevel;
    }

    public final long getMsgQpsLimit() {
        return this.msgQpsLimit;
    }

    public final long getMsgTotalInternal() {
        return this.msgTotalInternal;
    }

    public final long getMsgTotalLimit() {
        return this.msgTotalLimit;
    }
}
