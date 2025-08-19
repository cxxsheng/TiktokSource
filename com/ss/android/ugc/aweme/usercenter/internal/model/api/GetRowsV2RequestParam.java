package com.ss.android.ugc.aweme.usercenter.internal.model.api;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes54.dex */
public final class GetRowsV2RequestParam extends BaseRequestParam {

    @SerializedName("ids")
    public final List<String> ids;

    @SerializedName("sync_params")
    public final String syncParam;

    @SerializedName("table_name")
    public final String tableName;

    public final List<String> getIds() {
        return this.ids;
    }

    public final String getSyncParam() {
        return this.syncParam;
    }

    public final String getTableName() {
        return this.tableName;
    }

    public GetRowsV2RequestParam(String str, String str2, List<String> list) {
        this.tableName = str;
        this.syncParam = str2;
        this.ids = list;
    }
}
