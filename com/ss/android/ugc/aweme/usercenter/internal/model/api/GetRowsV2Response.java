package com.ss.android.ugc.aweme.usercenter.internal.model.api;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes54.dex */
public final class GetRowsV2Response extends UCBaseSyncResp implements Serializable {

    @SerializedName("msg_payloads")
    public final List<SyncMsgPayload> payloads;

    @SerializedName("sync_params")
    public final String syncParams;

    public final List<SyncMsgPayload> getPayloads() {
        return this.payloads;
    }

    public final String getSyncParams() {
        return this.syncParams;
    }
}
