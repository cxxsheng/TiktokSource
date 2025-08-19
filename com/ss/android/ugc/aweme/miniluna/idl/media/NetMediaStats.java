package com.ss.android.ugc.aweme.miniluna.idl.media;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes42.dex */
public final class NetMediaStats {

    @SerializedName("count_collected")
    public int countCollected;

    @SerializedName("count_comment")
    public int countComment;

    @SerializedName("count_played")
    public int countPlayed;

    @SerializedName("count_shared")
    public int countShared;

    public final int getCountCollected() {
        return this.countCollected;
    }

    public final int getCountComment() {
        return this.countComment;
    }

    public final int getCountPlayed() {
        return this.countPlayed;
    }

    public final int getCountShared() {
        return this.countShared;
    }

    public NetMediaStats() {
        this(0, 0, 0, 0);
    }

    public final void setCountCollected(int i) {
        this.countCollected = i;
    }

    public final void setCountComment(int i) {
        this.countComment = i;
    }

    public final void setCountPlayed(int i) {
        this.countPlayed = i;
    }

    public final void setCountShared(int i) {
        this.countShared = i;
    }

    public NetMediaStats(int i, int i2, int i3, int i4) {
        this.countComment = i;
        this.countCollected = i2;
        this.countPlayed = i3;
        this.countShared = i4;
    }
}
