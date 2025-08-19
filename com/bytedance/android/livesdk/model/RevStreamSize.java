package com.bytedance.android.livesdk.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes39.dex */
public final class RevStreamSize {

    @SerializedName("game_ratio")
    public double gameRatio;

    @SerializedName("h")
    public double h;

    @SerializedName("w")
    public double w;

    @SerializedName("x")
    public double x;

    @SerializedName("y")
    public double y;

    public final double getGameRatio() {
        return this.gameRatio;
    }

    public final double getH() {
        return this.h;
    }

    public final double getW() {
        return this.w;
    }

    public final double getX() {
        return this.x;
    }

    public final double getY() {
        return this.y;
    }

    public final void setGameRatio(double d) {
        this.gameRatio = d;
    }

    public final void setH(double d) {
        this.h = d;
    }

    public final void setW(double d) {
        this.w = d;
    }

    public final void setX(double d) {
        this.x = d;
    }

    public final void setY(double d) {
        this.y = d;
    }
}
