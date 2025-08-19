package com.ss.android.ugc.aweme.miniluna.idl.playlist;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes42.dex */
public final class NetPlaylistState {

    @SerializedName("count_collected")
    public int countCollected;

    @SerializedName("count_commented")
    public int countCommented;

    @SerializedName("count_only_vip_playable")
    public int countOnlyVipPlayable;

    @SerializedName("count_played")
    public int countPlayed;

    @SerializedName("count_shared")
    public int countShared;

    public final int getCountCollected() {
        return this.countCollected;
    }

    public final int getCountCommented() {
        return this.countCommented;
    }

    public final int getCountOnlyVipPlayable() {
        return this.countOnlyVipPlayable;
    }

    public final int getCountPlayed() {
        return this.countPlayed;
    }

    public final int getCountShared() {
        return this.countShared;
    }

    public final void setCountCollected(int i) {
        this.countCollected = i;
    }

    public final void setCountCommented(int i) {
        this.countCommented = i;
    }

    public final void setCountOnlyVipPlayable(int i) {
        this.countOnlyVipPlayable = i;
    }

    public final void setCountPlayed(int i) {
        this.countPlayed = i;
    }

    public final void setCountShared(int i) {
        this.countShared = i;
    }
}
