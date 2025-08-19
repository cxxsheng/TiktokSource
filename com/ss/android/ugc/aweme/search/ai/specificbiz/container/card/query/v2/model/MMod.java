package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes14.dex */
public final class MMod implements Serializable {

    @SerializedName("xmax")
    public float xmax;

    @SerializedName("xmin")
    public float xmin;

    @SerializedName("ymax")
    public float ymax;

    @SerializedName("ymin")
    public float ymin;

    public final float getXmax() {
        return this.xmax;
    }

    public final float getXmin() {
        return this.xmin;
    }

    public final float getYmax() {
        return this.ymax;
    }

    public final float getYmin() {
        return this.ymin;
    }

    public final void setXmax(float f) {
        this.xmax = f;
    }

    public final void setXmin(float f) {
        this.xmin = f;
    }

    public final void setYmax(float f) {
        this.ymax = f;
    }

    public final void setYmin(float f) {
        this.ymin = f;
    }
}
