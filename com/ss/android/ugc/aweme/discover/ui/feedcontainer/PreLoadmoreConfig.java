package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class PreLoadmoreConfig implements Serializable {

    @SerializedName("pre_loadmore_reason")
    public String preLoadmoreReason;

    @SerializedName("pre_loadmore_remain_rank")
    public Integer preLoadmoreRemainRank;

    public final String getPreLoadmoreReason() {
        return this.preLoadmoreReason;
    }

    public final Integer getPreLoadmoreRemainRank() {
        return this.preLoadmoreRemainRank;
    }

    public final void setPreLoadmoreReason(String str) {
        this.preLoadmoreReason = str;
    }

    public final void setPreLoadmoreRemainRank(Integer num) {
        this.preLoadmoreRemainRank = num;
    }
}
