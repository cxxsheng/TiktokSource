package com.ss.android.ugc.aweme.discover.commodity.api;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class ChunkInfo implements Serializable {

    @SerializedName("chunk_name")
    public String chunkName;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Object extra;

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("status_msg")
    public String statusMsg;

    @SerializedName("time_cost")
    public long timeCost;

    public final String getChunkName() {
        return this.chunkName;
    }

    public final Object getExtra() {
        return this.extra;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final long getTimeCost() {
        return this.timeCost;
    }

    public final void setChunkName(String str) {
        this.chunkName = str;
    }

    public final void setExtra(Object obj) {
        this.extra = obj;
    }

    public final void setStatusCode(int i) {
        this.statusCode = i;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }

    public final void setTimeCost(long j) {
        this.timeCost = j;
    }
}
