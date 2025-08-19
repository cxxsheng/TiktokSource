package com.ss.android.ugc.aweme.miniluna.idl.album;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes42.dex */
public final class NetAlbumStats {

    @SerializedName("count_collected")
    public int countCollected;

    @SerializedName("count_only_vip_playable")
    public int countOnlyVipPlayable;

    @SerializedName("count_shared")
    public int countShared;

    @SerializedName("total_count_purchased")
    public int totalCountPurchased;

    public final int getCountCollected() {
        return this.countCollected;
    }

    public final int getCountOnlyVipPlayable() {
        return this.countOnlyVipPlayable;
    }

    public final int getCountShared() {
        return this.countShared;
    }

    public final int getTotalCountPurchased() {
        return this.totalCountPurchased;
    }

    public final void setCountCollected(int i) {
        this.countCollected = i;
    }

    public final void setCountOnlyVipPlayable(int i) {
        this.countOnlyVipPlayable = i;
    }

    public final void setCountShared(int i) {
        this.countShared = i;
    }

    public final void setTotalCountPurchased(int i) {
        this.totalCountPurchased = i;
    }
}
