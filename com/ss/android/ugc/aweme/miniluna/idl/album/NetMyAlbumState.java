package com.ss.android.ugc.aweme.miniluna.idl.album;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes35.dex */
public final class NetMyAlbumState {

    @SerializedName("count_purchased")
    public Integer countPurchased;

    @SerializedName("is_collected")
    public Boolean isCollected;

    public final Integer getCountPurchased() {
        return this.countPurchased;
    }

    public final Boolean isCollected() {
        return this.isCollected;
    }

    public final void setCollected(Boolean bool) {
        this.isCollected = bool;
    }

    public final void setCountPurchased(Integer num) {
        this.countPurchased = num;
    }

    public NetMyAlbumState(Boolean bool) {
        this.isCollected = bool;
    }
}
