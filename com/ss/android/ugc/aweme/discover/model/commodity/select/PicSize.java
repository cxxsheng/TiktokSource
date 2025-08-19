package com.ss.android.ugc.aweme.discover.model.commodity.select;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class PicSize implements Serializable {

    @SerializedName("height")
    public Float height;

    @SerializedName("width")
    public Float width;

    public final Float getHeight() {
        return this.height;
    }

    public final Float getWidth() {
        return this.width;
    }

    public PicSize() {
        Float fValueOf = Float.valueOf(0.0f);
        this.width = fValueOf;
        this.height = fValueOf;
    }

    public final void setHeight(Float f) {
        this.height = f;
    }

    public final void setWidth(Float f) {
        this.width = f;
    }
}
