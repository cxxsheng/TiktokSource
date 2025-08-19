package com.bytedance.android.livesdk.livecommerce.network.response;

import com.bytedance.android.ec.model.ECApiData;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes7.dex */
public final class ECFloatWindowDetailResponse extends ECApiData {

    @SerializedName("data")
    public final ECFloatWindowDetail data;

    public final ECFloatWindowDetail LIZ() {
        return this.data;
    }
}
