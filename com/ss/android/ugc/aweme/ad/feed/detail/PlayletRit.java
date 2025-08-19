package com.ss.android.ugc.aweme.ad.feed.detail;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes17.dex */
public final class PlayletRit implements Serializable {

    @SerializedName("block_rit")
    public final int blockAdRit;

    @SerializedName("normal_rit")
    public final int notBlockAdRit;

    public final int getBlockAdRit() {
        return this.blockAdRit;
    }

    public final int getNotBlockAdRit() {
        return this.notBlockAdRit;
    }

    public PlayletRit() {
        int i = PlayletRitSettings.LIZ;
        this.blockAdRit = PlayletRitSettings.LIZ;
        this.notBlockAdRit = PlayletRitSettings.LIZIZ;
    }
}
