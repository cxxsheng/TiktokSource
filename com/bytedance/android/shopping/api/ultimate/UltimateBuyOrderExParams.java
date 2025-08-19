package com.bytedance.android.shopping.api.ultimate;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes53.dex */
public final class UltimateBuyOrderExParams implements Serializable {

    @SerializedName("cj_info")
    public final String cjInfo;

    @SerializedName("mega_object")
    public final String megaObjectJsonString;

    @SerializedName("query_params")
    public final Map<String, String> queryParams;

    public final String getCjInfo() {
        return this.cjInfo;
    }

    public final String getMegaObjectJsonString() {
        return this.megaObjectJsonString;
    }

    public final Map<String, String> getQueryParams() {
        return this.queryParams;
    }

    public UltimateBuyOrderExParams() {
        this(null, null, null);
    }

    public UltimateBuyOrderExParams(Map<String, String> map, String str, String str2) {
        this.queryParams = map;
        this.megaObjectJsonString = str;
        this.cjInfo = str2;
    }
}
