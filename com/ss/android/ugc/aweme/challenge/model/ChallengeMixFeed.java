package com.ss.android.ugc.aweme.challenge.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;

/* loaded from: classes22.dex */
public final class ChallengeMixFeed {

    @SerializedName("dynamic_patch")
    public DynamicPatch dynamicPatch;

    @SerializedName("dynamic_type")
    public int dynamicType;

    @SerializedName("type")
    public int feedType;
    public LogPbBean mLogPbBean;

    public final DynamicPatch LIZ() {
        return this.dynamicPatch;
    }

    public final int LIZIZ() {
        return this.feedType;
    }

    public final LogPbBean LIZJ() {
        return this.mLogPbBean;
    }

    public final boolean LIZLLL() {
        if (this.feedType == 999) {
            return true;
        }
        return false;
    }

    public final void LJ(LogPbBean logPbBean) {
        this.mLogPbBean = logPbBean;
    }
}
