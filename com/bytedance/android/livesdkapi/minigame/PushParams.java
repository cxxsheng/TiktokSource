package com.bytedance.android.livesdkapi.minigame;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes8.dex */
public final class PushParams implements Serializable {

    @SerializedName("defaultBitrate")
    public int defaultBitrate;

    @SerializedName("fps")
    public int fps;

    @SerializedName("gopSec")
    public float gopSec;

    @SerializedName("height")
    public int height;

    @SerializedName("maxBitrate")
    public int maxBitrate;

    @SerializedName("minBitrate")
    public int minBitrate;

    @SerializedName("width")
    public int width;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.width), Integer.valueOf(this.height), Integer.valueOf(this.defaultBitrate), Integer.valueOf(this.minBitrate), Integer.valueOf(this.maxBitrate), Integer.valueOf(this.fps), Float.valueOf(this.gopSec)};
    }

    public final PushParams copy(int i, int i2, int i3, int i4, int i5, int i6, float f) {
        return new PushParams(i, i2, i3, i4, i5, i6, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PushParams) {
            return CheckNpe.checkEqual(((PushParams) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PushParams:%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getDefaultBitrate() {
        return this.defaultBitrate;
    }

    public final int getFps() {
        return this.fps;
    }

    public final float getGopSec() {
        return this.gopSec;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getMaxBitrate() {
        return this.maxBitrate;
    }

    public final int getMinBitrate() {
        return this.minBitrate;
    }

    public final int getWidth() {
        return this.width;
    }

    public PushParams() {
        this(0, 0, 0, 0, 0, 0, 0.0f);
    }

    public final void setDefaultBitrate(int i) {
        this.defaultBitrate = i;
    }

    public final void setFps(int i) {
        this.fps = i;
    }

    public final void setGopSec(float f) {
        this.gopSec = f;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setMaxBitrate(int i) {
        this.maxBitrate = i;
    }

    public final void setMinBitrate(int i) {
        this.minBitrate = i;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public PushParams(int i, int i2, int i3, int i4, int i5, int i6, float f) {
        this.width = i;
        this.height = i2;
        this.defaultBitrate = i3;
        this.minBitrate = i4;
        this.maxBitrate = i5;
        this.fps = i6;
        this.gopSec = f;
    }
}
