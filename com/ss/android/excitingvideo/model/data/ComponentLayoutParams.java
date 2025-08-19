package com.ss.android.excitingvideo.model.data;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes40.dex */
public final class ComponentLayoutParams {

    @SerializedName("width")
    public final Integer LIZ;

    @SerializedName("height")
    public final Integer LIZIZ;

    @SerializedName("margin_top")
    public final Integer LIZJ;

    @SerializedName("margin_bottom")
    public final Integer LIZLLL;

    @SerializedName("margin_left")
    public final Integer LJ;

    @SerializedName("margin_right")
    public final Integer LJFF;

    @SerializedName("layout_gravity")
    public final String LJI;

    @SerializedName("visible")
    public final Boolean LJII;

    @SerializedName("z")
    public final Float LJIIIIZZ;

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public final Integer LIZLLL() {
        return this.LJ;
    }

    public final Integer LJ() {
        return this.LJFF;
    }

    public final Integer LJFF() {
        return this.LIZJ;
    }

    public final Boolean LJI() {
        return this.LJII;
    }

    public final Integer LJII() {
        return this.LIZ;
    }

    public final Float LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public ComponentLayoutParams() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public ComponentLayoutParams(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, String str, Boolean bool, Float f) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = num5;
        this.LJFF = num6;
        this.LJI = str;
        this.LJII = bool;
        this.LJIIIIZZ = f;
    }
}
