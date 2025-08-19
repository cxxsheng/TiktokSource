package com.ss.ugc.android.cachalot.core.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes15.dex */
public final class UiInfo {

    @SerializedName("radius")
    public Integer LIZ;

    @SerializedName("radius_dp")
    public Integer LIZIZ;

    @SerializedName("top_radius")
    public boolean LIZJ = true;

    @SerializedName("bottom_radius")
    public boolean LIZLLL = true;

    @SerializedName("client_inner_marginTop")
    public Integer LJ;

    @SerializedName("client_inner_marginBottom")
    public Integer LJFF;

    @SerializedName("client_inner_marginStart")
    public Integer LJI;

    @SerializedName("client_inner_marginEnd")
    public Integer LJII;

    @SerializedName("background_color")
    public Integer LJIIIIZZ;

    @SerializedName("background")
    public String LJIIIZ;

    @SerializedName("ai_tab_need_folding")
    public Integer LJIIJ;

    @SerializedName("ai_tab_need_del")
    public Integer LJIIJJI;

    @SerializedName("insert_comment_anchor_card")
    public Integer LJIIL;

    @SerializedName("card_exposure_ratio")
    public float[] LJIILIIL;

    public final Integer LIZ() {
        return this.LJIIJJI;
    }

    public final Integer LIZIZ() {
        return this.LJIIJ;
    }

    public final String LIZJ() {
        return this.LJIIIZ;
    }

    public final Integer LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public final Integer LJFF() {
        return this.LJIIL;
    }

    public final Integer LJI() {
        return this.LJFF;
    }

    public final Integer LJII() {
        return this.LJII;
    }

    public final Integer LJIIIIZZ() {
        return this.LJI;
    }

    public final Integer LJIIIZ() {
        return this.LJ;
    }

    public final Integer LJIIJ() {
        return this.LIZ;
    }

    public final Integer LJIIJJI() {
        return this.LIZIZ;
    }

    public final boolean LJIIL() {
        return this.LIZJ;
    }

    public final float[] getCardShowHideExposureRatio() {
        return this.LJIILIIL;
    }

    public final void LJIILIIL(String str) {
        this.LJIIIZ = str;
    }

    public final void LJIILJJIL(Integer num) {
        this.LJIIIIZZ = num;
    }

    public final void LJIILL(boolean z) {
        this.LIZLLL = z;
    }

    public final void LJIILLIIL(Integer num) {
        this.LJFF = num;
    }

    public final void LJIIZILJ(Integer num) {
        this.LJII = num;
    }

    public final void LJIJ(Integer num) {
        this.LJI = num;
    }

    public final void LJIJI(Integer num) {
        this.LIZ = num;
    }

    public final void LJIJJ(Integer num) {
        this.LIZIZ = num;
    }

    public final void LJIJJLI(boolean z) {
        this.LIZJ = z;
    }
}
