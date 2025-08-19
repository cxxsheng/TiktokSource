package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes45.dex */
public final class GenreType implements Serializable {

    @SerializedName("carrier_type")
    public String carrierType;

    @SerializedName("media_type")
    public String mediaType;

    public final String getCarrierType() {
        return this.carrierType;
    }

    public final String getMediaType() {
        return this.mediaType;
    }

    public final void setCarrierType(String str) {
        this.carrierType = str;
    }

    public final void setMediaType(String str) {
        this.mediaType = str;
    }
}
