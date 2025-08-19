package com.ss.android.ugc.aweme.feed.cocreate.panel.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;

/* loaded from: classes17.dex */
public final class SceneUserModel extends BaseResponse implements Serializable {

    @SerializedName("aweme_count")
    public final int awemeCount;

    @SerializedName("sec_uid")
    public final String secUid;

    @SerializedName("uid")
    public final String uid;

    public final int getAwemeCount() {
        return this.awemeCount;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final String getUid() {
        return this.uid;
    }
}
