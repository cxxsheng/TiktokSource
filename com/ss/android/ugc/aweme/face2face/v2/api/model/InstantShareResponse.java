package com.ss.android.ugc.aweme.face2face.v2.api.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;

/* loaded from: classes45.dex */
public final class InstantShareResponse extends BaseResponse implements Serializable {

    @SerializedName("share_id")
    public final String shareId;

    public final String getShareId() {
        return this.shareId;
    }
}
