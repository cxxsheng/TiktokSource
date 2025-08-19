package com.ss.android.ugc.aweme.abtest;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public final class VolumeOptimizeConfig {

    @SerializedName("is_unify_volume")
    public boolean isUnifyVolume;

    @SerializedName("max_volume")
    public int maxVolume = 1000;

    @SerializedName("is_db_Linear")
    public boolean isDBLinear = true;

    public final int getMaxVolume() {
        return this.maxVolume;
    }

    public final boolean isDBLinear() {
        return this.isDBLinear;
    }

    public final boolean isUnifyVolume() {
        return this.isUnifyVolume;
    }

    public final void setDBLinear(boolean z) {
        this.isDBLinear = z;
    }

    public final void setMaxVolume(int i) {
        this.maxVolume = i;
    }

    public final void setUnifyVolume(boolean z) {
        this.isUnifyVolume = z;
    }
}
