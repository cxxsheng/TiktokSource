package com.ss.android.ugc.aweme.apibean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes12.dex */
public final class TagAweme extends Aweme {

    @SerializedName("feature_tag")
    public int tag = -1;

    public final int getTag() {
        return this.tag;
    }

    public final void setTag(int i) {
        this.tag = i;
    }
}
