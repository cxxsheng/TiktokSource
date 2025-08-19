package com.ss.android.ugc.aweme.property;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes32.dex */
public final class WeakNetworkAlbumAutoFilmConfigModel {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("weak_speed_config")
    public int weakSpeedConfig = 300;

    @SerializedName("weak_type_config")
    public int weakTypeConfig = -1000;

    @SerializedName("adjust_order_range")
    public int adjustOrderRange = 10;

    public final int getAdjustOrderRange() {
        return this.adjustOrderRange;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getWeakSpeedConfig() {
        return this.weakSpeedConfig;
    }

    public final int getWeakTypeConfig() {
        return this.weakTypeConfig;
    }

    public final void setAdjustOrderRange(int i) {
        this.adjustOrderRange = i;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setWeakSpeedConfig(int i) {
        this.weakSpeedConfig = i;
    }

    public final void setWeakTypeConfig(int i) {
        this.weakTypeConfig = i;
    }
}
