package com.bytedance.android.livesdk.livecommerce.network.response;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes32.dex */
public final class ECEnterRequestData implements Serializable {

    @SerializedName("toast")
    public final String toast;

    public final String getToast() {
        return this.toast;
    }
}
