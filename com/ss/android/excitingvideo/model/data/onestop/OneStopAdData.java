package com.ss.android.excitingvideo.model.data.onestop;

import com.google.gson.annotations.SerializedName;
import com.ss.android.mannor_data.model.AdData;

/* loaded from: classes40.dex */
public final class OneStopAdData extends AdData {

    @SerializedName("is_fallback_ad")
    public boolean isFallbackAd;

    @SerializedName("is_local_clue_ad")
    public boolean isLocalClueAd;

    @SerializedName("local_asset_type")
    public int localAssetType;

    public final int getLocalAssetType() {
        return this.localAssetType;
    }

    public final boolean isFallbackAd() {
        return this.isFallbackAd;
    }

    public final boolean isLocalClueAd() {
        return this.isLocalClueAd;
    }

    public final void setFallbackAd(boolean z) {
        this.isFallbackAd = z;
    }

    public final void setLocalAssetType(int i) {
        this.localAssetType = i;
    }

    public final void setLocalClueAd(boolean z) {
        this.isLocalClueAd = z;
    }
}
