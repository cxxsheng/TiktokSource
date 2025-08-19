package com.ss.android.ugc.aweme.closefriends.api.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes30.dex */
public final class MomentDownloadPicTextConfigModel {

    @SerializedName("text_top_margin")
    public float LIZ = -1.0f;

    @SerializedName("text_right_margin")
    public float LIZIZ = -1.0f;

    @SerializedName("text_font_name")
    public String LIZJ = "";

    @SerializedName("text_font_size")
    public float LIZLLL = -1.0f;

    @SerializedName("text_color")
    public String LJ = "";

    public final String getTextColor() {
        return this.LJ;
    }

    public final String getTextFontName() {
        return this.LIZJ;
    }

    public final float getTextFontSize() {
        return this.LIZLLL;
    }

    public final float getTextRightMargin() {
        return this.LIZIZ;
    }

    public final float getTextTopMargin() {
        return this.LIZ;
    }
}
