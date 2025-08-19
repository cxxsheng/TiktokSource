package com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes5.dex */
public abstract class Sticker implements Serializable {

    @SerializedName("rotate")
    public float rotate;

    @SerializedName("startTime")
    public int startTime;

    @SerializedName("scale")
    public float scale = 1.0f;

    @SerializedName("x")
    public float x = 0.5f;

    @SerializedName("y")
    public float y = 0.5f;

    @SerializedName("endTime")
    public int endTime = 2147483646;

    public final int getEndTime() {
        return this.endTime;
    }

    public final float getRotate() {
        return this.rotate;
    }

    public final float getScale() {
        return this.scale;
    }

    public final int getStartTime() {
        return this.startTime;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final void setEndTime(int i) {
        this.endTime = i;
    }

    public final void setRotate(float f) {
        this.rotate = f;
    }

    public final void setScale(float f) {
        this.scale = f;
    }

    public final void setStartTime(int i) {
        this.startTime = i;
    }

    public final void setX(float f) {
        this.x = f;
    }

    public final void setY(float f) {
        this.y = f;
    }

    public boolean checkValid(int i) {
        if (this.scale <= 0.0f) {
            this.scale = 1.0f;
        }
        float f = this.x;
        if (f < 0.0f || f > 1.0f) {
            this.x = 0.5f;
        }
        float f2 = this.y;
        if (f2 < 0.0f || f2 > 1.0f) {
            this.y = 0.5f;
        }
        int i2 = this.startTime;
        if (i2 < 0 || i2 >= this.endTime) {
            this.startTime = 0;
        }
        int i3 = this.endTime;
        if (i3 < 0 || i3 <= this.startTime) {
            this.endTime = 2147483646;
        }
        if (this.endTime == 2147483646) {
            this.endTime = i;
            return true;
        }
        return true;
    }
}
