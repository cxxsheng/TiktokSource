package com.ss.android.ugc.aweme.commerce.sdk.weaknet;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public final class ECWeakNetConfig {

    @SerializedName("weak_net_level")
    public Integer level = 4;

    @SerializedName("weak_net_opt_open")
    public int open;

    public final Integer getLevel() {
        return this.level;
    }

    public final int getOpen() {
        return this.open;
    }

    public final void setLevel(Integer num) {
        this.level = num;
    }

    public final void setOpen(int i) {
        this.open = i;
    }
}
