package com.bytedance.android.shopping.store.moments.dto;

import X.C0NJH;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class LynxConfigDTO implements Serializable {
    public static final C0NJH Companion = new Object() { // from class: X.0NJH
    };

    @SerializedName("fixed_height")
    public double fixedHeight;

    @SerializedName("lynx_schema")
    public String lynxSchema;

    @SerializedName("predict_height")
    public double predictHeight;

    public final double getFixedHeight() {
        return this.fixedHeight;
    }

    public final String getLynxSchema() {
        return this.lynxSchema;
    }

    public final double getPredictHeight() {
        return this.predictHeight;
    }

    public final void setFixedHeight(double d) {
        this.fixedHeight = d;
    }

    public final void setLynxSchema(String str) {
        this.lynxSchema = str;
    }

    public final void setPredictHeight(double d) {
        this.predictHeight = d;
    }
}
