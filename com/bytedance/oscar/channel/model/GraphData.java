package com.bytedance.oscar.channel.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes14.dex */
public final class GraphData {

    @SerializedName("pre_id")
    public int preId;
    public BaseInfo base_info = new BaseInfo();
    public Info info = new Info();

    @SerializedName("did")
    public String did = "";

    public final BaseInfo getBase_info() {
        return this.base_info;
    }

    public final String getDid() {
        return this.did;
    }

    public final Info getInfo() {
        return this.info;
    }

    public final int getPreId() {
        return this.preId;
    }

    public final void setBase_info(BaseInfo baseInfo) {
        this.base_info = baseInfo;
    }

    public final void setDid(String str) {
        this.did = str;
    }

    public final void setInfo(Info info) {
        this.info = info;
    }

    public final void setPreId(int i) {
        this.preId = i;
    }
}
