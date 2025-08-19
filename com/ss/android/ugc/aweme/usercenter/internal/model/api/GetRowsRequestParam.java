package com.ss.android.ugc.aweme.usercenter.internal.model.api;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes54.dex */
public final class GetRowsRequestParam extends BaseRequestParam {

    @SerializedName("ids")
    public final List<String> ids;

    @SerializedName("table_meta")
    public final String tableMeta;

    @SerializedName("table_name")
    public final String tableName;

    public final List<String> getIds() {
        return this.ids;
    }

    public final String getTableMeta() {
        return this.tableMeta;
    }

    public final String getTableName() {
        return this.tableName;
    }

    public GetRowsRequestParam(String str, String str2, List<String> list) {
        this.tableName = str;
        this.tableMeta = str2;
        this.ids = list;
    }
}
