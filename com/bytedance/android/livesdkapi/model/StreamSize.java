package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes39.dex */
public final class StreamSize {

    @SerializedName("w")
    public double LIZ;

    @SerializedName("h")
    public double LIZIZ;

    @SerializedName("x")
    public double LIZJ;

    @SerializedName("y")
    public double LIZLLL;

    @SerializedName("game_ratio")
    public double LJ;

    public final double getGameRatio() {
        return this.LJ;
    }

    public final double getH() {
        return this.LIZIZ;
    }

    public final double getW() {
        return this.LIZ;
    }

    public final double getX() {
        return this.LIZJ;
    }

    public final double getY() {
        return this.LIZLLL;
    }

    public final void setGameRatio(double d) {
        this.LJ = d;
    }

    public final void setH(double d) {
        this.LIZIZ = d;
    }

    public final void setW(double d) {
        this.LIZ = d;
    }

    public final void setX(double d) {
        this.LIZJ = d;
    }

    public final void setY(double d) {
        this.LIZLLL = d;
    }
}
