package com.ss.android.ugc.aweme.usercenter.internal.model.api;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes54.dex */
public final class UCSyncMsgsResponse extends UCBaseSyncResp implements Serializable {

    @SerializedName("has_more")
    public final boolean hasMore;

    @SerializedName("msg_payloads")
    public final List<SyncMsgPayload> payloads;

    @SerializedName("report_params")
    public final String reportParams;

    @SerializedName("report_table")
    public final String reportTable;

    @SerializedName("sync_params")
    public final String syncParams;

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final List<SyncMsgPayload> getPayloads() {
        return this.payloads;
    }

    public final String getReportParams() {
        return this.reportParams;
    }

    public final String getReportTable() {
        return this.reportTable;
    }

    public final String getSyncParams() {
        return this.syncParams;
    }
}
