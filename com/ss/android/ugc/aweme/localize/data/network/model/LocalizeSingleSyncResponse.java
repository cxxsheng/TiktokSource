package com.ss.android.ugc.aweme.localize.data.network.model;

import X.C377120Ejj;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes54.dex */
public final class LocalizeSingleSyncResponse extends C377120Ejj implements Serializable {

    @SerializedName("has_more")
    public final boolean hasMore;

    @SerializedName("paging_param")
    public final String pagingParam;

    @SerializedName("row_datas")
    public final List<JsonObject> rowDataList;

    @SerializedName("should_clear_table")
    public int shouldClearTable = 1;

    @SerializedName("sync_type")
    public final int syncType;

    @SerializedName("table_meta")
    public final String tableMeta;

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final String getPagingParam() {
        return this.pagingParam;
    }

    public final List<JsonObject> getRowDataList() {
        return this.rowDataList;
    }

    public final int getShouldClearTable() {
        return this.shouldClearTable;
    }

    public final int getSyncType() {
        return this.syncType;
    }

    public final String getTableMeta() {
        return this.tableMeta;
    }

    public final void setShouldClearTable(int i) {
        this.shouldClearTable = i;
    }
}
