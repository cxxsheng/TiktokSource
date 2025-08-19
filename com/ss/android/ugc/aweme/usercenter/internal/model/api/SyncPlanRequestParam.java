package com.ss.android.ugc.aweme.usercenter.internal.model.api;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes45.dex */
public final class SyncPlanRequestParam implements Serializable {

    @SerializedName("params")
    public final Map<String, Object> params;

    @SerializedName("table_metas")
    public final Map<String, String> tableMetas;

    public final Map<String, Object> getParams() {
        return this.params;
    }

    public final Map<String, String> getTableMetas() {
        return this.tableMetas;
    }

    public SyncPlanRequestParam(Map<String, String> map, Map<String, ? extends Object> map2) {
        this.tableMetas = map;
        this.params = map2;
    }
}
