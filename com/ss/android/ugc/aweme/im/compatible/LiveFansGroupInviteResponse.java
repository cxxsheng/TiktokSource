package com.ss.android.ugc.aweme.im.compatible;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class LiveFansGroupInviteResponse implements Serializable {

    @SerializedName("data")
    public LiveFansGroupInviteList data;

    public final LiveFansGroupInviteList getData() {
        return this.data;
    }

    public final void setData(LiveFansGroupInviteList liveFansGroupInviteList) {
        this.data = liveFansGroupInviteList;
    }
}
