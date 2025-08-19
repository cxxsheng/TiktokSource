package com.bytedance.android.shopping.anchorv3.commentv2.api;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes38.dex */
public final class SliceCellData implements Serializable {

    @SerializedName("biz_data")
    public String bizData;

    @SerializedName("config")
    public SliceCellDataConfig config;

    @SerializedName("extra_params")
    public Map<String, String> extraParams;

    @SerializedName("mob_params")
    public Map<String, String> mobParams;

    @SerializedName("type")
    public int type = SliceDataTypeEnum.TYPE_DEFAULT.getType();

    public final String getBizData() {
        return this.bizData;
    }

    public final SliceCellDataConfig getConfig() {
        return this.config;
    }

    public final Map<String, String> getExtraParams() {
        return this.extraParams;
    }

    public final Map<String, String> getMobParams() {
        return this.mobParams;
    }

    public final int getType() {
        return this.type;
    }

    public final void setBizData(String str) {
        this.bizData = str;
    }

    public final void setConfig(SliceCellDataConfig sliceCellDataConfig) {
        this.config = sliceCellDataConfig;
    }

    public final void setExtraParams(Map<String, String> map) {
        this.extraParams = map;
    }

    public final void setMobParams(Map<String, String> map) {
        this.mobParams = map;
    }

    public final void setType(int i) {
        this.type = i;
    }
}
