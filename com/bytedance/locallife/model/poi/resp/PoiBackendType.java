package com.bytedance.locallife.model.poi.resp;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes45.dex */
public class PoiBackendType implements Serializable {

    @SerializedName("code")
    public String code;

    @SerializedName("desc")
    public String desc;

    @SerializedName("name")
    public String name;

    public PoiBackendType() {
    }

    public String getCode() {
        return this.code;
    }

    public String getName() {
        return this.name;
    }

    public PoiBackendType(String str, String str2) {
        this.code = str;
        this.name = str2;
    }
}
