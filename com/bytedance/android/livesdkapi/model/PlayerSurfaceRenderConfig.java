package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public final class PlayerSurfaceRenderConfig {

    @SerializedName("surface_render_click")
    public boolean LIZ;

    @SerializedName("has_surface_render")
    public boolean LIZIZ;

    @SerializedName("surface_render_feed")
    public boolean LIZJ;

    @SerializedName("check_abnormal_case")
    public boolean LIZLLL;

    @SerializedName("check_abnormal_case_add")
    public boolean LJ;

    @SerializedName("surface_scroll_refactor")
    public boolean LJFF;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LJFF;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LJ;
    }

    public PlayerSurfaceRenderConfig() {
        this(false, false, false, false, false, false);
    }

    public final void LJFF(boolean z) {
        this.LIZLLL = z;
    }

    public final void LJI(boolean z) {
        this.LIZ = z;
    }

    public final void LJII(boolean z) {
        this.LIZJ = z;
    }

    public final void LJIIIIZZ(boolean z) {
        this.LIZIZ = z;
    }

    public final void LJIIIZ(boolean z) {
        this.LJFF = z;
    }

    public final void setCheckAbnormalCaseAdd(boolean z) {
        this.LJ = z;
    }

    public PlayerSurfaceRenderConfig(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
    }
}
