package com.ss.android.ugc.aweme.im.sdk.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.service.model.LivePushMessage;
import java.io.Serializable;

/* loaded from: classes44.dex */
public final class LivePushResponse extends BaseResponse implements Serializable {

    @SerializedName("data")
    public LivePushMessage data;

    public final LivePushMessage getData() {
        return this.data;
    }

    public final void setData(LivePushMessage livePushMessage) {
        this.data = livePushMessage;
    }
}
