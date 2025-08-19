package com.ss.android.ugc.aweme.usercenter.internal.model.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCRowStruct;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes54.dex */
public final class UCSyncResponse extends UCBaseSyncResp implements Serializable {

    @SerializedName("has_more")
    public final boolean hasMore;

    @SerializedName("paging_param")
    public final String pagingParam;

    @SerializedName("row_datas")
    public final List<UCRowStruct> rowDataList;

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

    public final List<UCRowStruct> getRowDataList() {
        return this.rowDataList;
    }

    public final int getSyncType() {
        return this.syncType;
    }

    public final String getTableMeta() {
        return this.tableMeta;
    }
}
