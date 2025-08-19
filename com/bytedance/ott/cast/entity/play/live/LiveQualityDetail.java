package com.bytedance.ott.cast.entity.play.live;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes34.dex */
public final class LiveQualityDetail {

    @SerializedName("level")
    public int LIZJ;

    @SerializedName("name")
    public String LIZ = "";

    @SerializedName("sdk_key")
    public String LIZIZ = "";

    @SerializedName("resolution")
    public String LIZLLL = "";

    @SerializedName("v_codec")
    public String LJ = "";

    public final String LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final void LJFF(String str) {
        this.LJ = str;
    }

    public final void LJI(int i) {
        this.LIZJ = i;
    }

    public final void LJII(String str) {
        this.LIZ = str;
    }

    public final void LJIIIIZZ(String str) {
        this.LIZLLL = str;
    }

    public final void LJIIIZ(String str) {
        this.LIZIZ = str;
    }
}
