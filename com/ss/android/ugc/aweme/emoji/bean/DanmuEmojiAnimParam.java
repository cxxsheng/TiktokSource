package com.ss.android.ugc.aweme.emoji.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes24.dex */
public final class DanmuEmojiAnimParam implements Serializable {

    @SerializedName("anim_max_count")
    public int animMaxCount;

    @SerializedName("decoration_column_count_max")
    public int decorationColumnCountMax;

    @SerializedName("decoration_max_row_count")
    public int decorationMaxRowCount;

    @SerializedName("enable_decoration_anim")
    public int enableDecorationAnim = 1;

    @SerializedName("track_item_max_count")
    public int trackItemMaxCount;

    @SerializedName("track_item_min_count")
    public int trackItemMinCount;

    public final int getAnimMaxCount() {
        return this.animMaxCount;
    }

    public final int getDecorationColumnCountMax() {
        return this.decorationColumnCountMax;
    }

    public final int getDecorationMaxRowCount() {
        return this.decorationMaxRowCount;
    }

    public final int getEnableDecorationAnim() {
        return this.enableDecorationAnim;
    }

    public final int getTrackItemMaxCount() {
        return this.trackItemMaxCount;
    }

    public final int getTrackItemMinCount() {
        return this.trackItemMinCount;
    }

    public final void setAnimMaxCount(int i) {
        this.animMaxCount = i;
    }

    public final void setDecorationColumnCountMax(int i) {
        this.decorationColumnCountMax = i;
    }

    public final void setDecorationMaxRowCount(int i) {
        this.decorationMaxRowCount = i;
    }

    public final void setEnableDecorationAnim(int i) {
        this.enableDecorationAnim = i;
    }

    public final void setTrackItemMaxCount(int i) {
        this.trackItemMaxCount = i;
    }

    public final void setTrackItemMinCount(int i) {
        this.trackItemMinCount = i;
    }
}
