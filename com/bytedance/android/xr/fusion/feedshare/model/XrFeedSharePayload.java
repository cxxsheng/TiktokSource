package com.bytedance.android.xr.fusion.feedshare.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes31.dex */
public final class XrFeedSharePayload {

    @SerializedName("cmd")
    public Integer cmd;

    @SerializedName("fid")
    public String fid;

    @SerializedName("ids")
    public List<String> ids;

    @SerializedName("to")
    public String to;

    @SerializedName("ts")
    public Long ts;

    @SerializedName("type")
    public Integer type;

    @SerializedName("v")
    public Integer v;

    public final Integer getCmd() {
        return this.cmd;
    }

    public final String getFid() {
        return this.fid;
    }

    public final List<String> getIds() {
        return this.ids;
    }

    public final String getTo() {
        return this.to;
    }

    public final Long getTs() {
        return this.ts;
    }

    public final Integer getType() {
        return this.type;
    }

    public final Integer getV() {
        return this.v;
    }

    public final void setCmd(Integer num) {
        this.cmd = num;
    }

    public final void setFid(String str) {
        this.fid = str;
    }

    public final void setIds(List<String> list) {
        this.ids = list;
    }

    public final void setTo(String str) {
        this.to = str;
    }

    public final void setTs(Long l) {
        this.ts = l;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public final void setV(Integer num) {
        this.v = num;
    }
}
