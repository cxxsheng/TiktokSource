package com.ss.android.ugc.aweme.closefriends.api.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes19.dex */
public final class MomentDownloadPicConfigModel {

    @SerializedName("bg_url_1x1")
    public String LIZ;

    @SerializedName("bg_url_4x3")
    public String LIZIZ;

    @SerializedName("photo_top_margin")
    public float LIZJ = -1.0f;

    @SerializedName("text_config")
    public MomentDownloadPicTextConfigModel LIZLLL;

    public final String getBgUrl11() {
        return this.LIZ;
    }

    public final String getBgUrl43() {
        return this.LIZIZ;
    }

    public final float getPhotoTopMargin() {
        return this.LIZJ;
    }

    public final MomentDownloadPicTextConfigModel getTextConfigModel() {
        return this.LIZLLL;
    }
}
