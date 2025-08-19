package com.ss.android.ugc.aweme.socialnotice.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes44.dex */
public final class AdditionalDigg implements Serializable {

    @SerializedName("cid")
    public String cid;

    @SerializedName("merge_count")
    public Integer mergeCount;

    public final String getCid() {
        return this.cid;
    }

    public final Integer getMergeCount() {
        return this.mergeCount;
    }

    public final void setCid(String str) {
        this.cid = str;
    }

    public final void setMergeCount(Integer num) {
        this.mergeCount = num;
    }
}
