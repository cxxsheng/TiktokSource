package com.bytedance.locallife.groupon.fence;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes20.dex */
public final class CustomColorConfig {

    @SerializedName("end")
    public String endColor;

    @SerializedName("end_pointx")
    public float endPointX;

    @SerializedName("end_pointy")
    public float endPointY;

    @SerializedName("mid")
    public String midColor;

    @SerializedName("start")
    public String startColor;

    @SerializedName("start_pointx")
    public float startPointX;

    @SerializedName("start_pointy")
    public float startPointY;

    public final String getEndColor() {
        return this.endColor;
    }

    public final float getEndPointX() {
        return this.endPointX;
    }

    public final float getEndPointY() {
        return this.endPointY;
    }

    public final String getMidColor() {
        return this.midColor;
    }

    public final String getStartColor() {
        return this.startColor;
    }

    public final float getStartPointX() {
        return this.startPointX;
    }

    public final float getStartPointY() {
        return this.startPointY;
    }

    public CustomColorConfig() {
        this(null, null, null, 0.0f, 0.0f, 1.0f, 1.0f);
    }

    public final void setEndColor(String str) {
        this.endColor = str;
    }

    public final void setEndPointX(float f) {
        this.endPointX = f;
    }

    public final void setEndPointY(float f) {
        this.endPointY = f;
    }

    public final void setMidColor(String str) {
        this.midColor = str;
    }

    public final void setStartColor(String str) {
        this.startColor = str;
    }

    public final void setStartPointX(float f) {
        this.startPointX = f;
    }

    public final void setStartPointY(float f) {
        this.startPointY = f;
    }

    public CustomColorConfig(String str, String str2, String str3, float f, float f2, float f3, float f4) {
        this.startColor = str;
        this.midColor = str2;
        this.endColor = str3;
        this.startPointX = f;
        this.startPointY = f2;
        this.endPointX = f3;
        this.endPointY = f4;
    }
}
