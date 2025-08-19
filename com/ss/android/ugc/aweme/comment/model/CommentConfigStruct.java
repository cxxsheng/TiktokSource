package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes18.dex */
public final class CommentConfigStruct {

    @SerializedName("risk_color_type")
    public int colorType;

    @SerializedName("risk_scene_id")
    public int sceneId;

    @SerializedName("risk_text")
    public String riskText = "";

    @SerializedName("risk_display")
    public int display = -1;

    @SerializedName("risk_icon_light")
    public String iconLightUri = "";

    @SerializedName("risk_icon_dark")
    public String iconDarkUri = "";

    @SerializedName("risk_url")
    public String jumpUrl = "";

    public final int LIZ() {
        return this.colorType;
    }

    public final int LIZIZ() {
        return this.display;
    }

    public final String LIZJ() {
        return this.iconDarkUri;
    }

    public final String LIZLLL() {
        return this.iconLightUri;
    }

    public final String LJ() {
        return this.jumpUrl;
    }

    public final String LJFF() {
        return this.riskText;
    }

    public final int LJI() {
        return this.sceneId;
    }
}
