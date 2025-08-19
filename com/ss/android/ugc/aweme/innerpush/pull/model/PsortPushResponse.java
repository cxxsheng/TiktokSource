package com.ss.android.ugc.aweme.innerpush.pull.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;

/* loaded from: classes44.dex */
public final class PsortPushResponse extends BaseResponse implements Serializable {

    @SerializedName("data")
    public PsortPushMessage data;

    public final PsortPushMessage getData() {
        return this.data;
    }

    public final void setData(PsortPushMessage psortPushMessage) {
        this.data = psortPushMessage;
    }
}
