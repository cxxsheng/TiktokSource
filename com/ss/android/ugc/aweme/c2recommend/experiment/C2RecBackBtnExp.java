package com.ss.android.ugc.aweme.c2recommend.experiment;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes14.dex */
public final class C2RecBackBtnExp {

    @SerializedName("enable_fold")
    public final Integer btnFoldEnable;

    @SerializedName("fold_distance")
    public final Float foldDistance;

    @SerializedName("fold_forever_scene")
    public final List<String> foldForeverScene;

    @SerializedName("new_anim_enable")
    public final Integer newAnimEnable;

    @SerializedName("text")
    public final String text;

    public final Integer getBtnFoldEnable() {
        return this.btnFoldEnable;
    }

    public final Float getFoldDistance() {
        return this.foldDistance;
    }

    public final List<String> getFoldForeverScene() {
        return this.foldForeverScene;
    }

    public final Integer getNewAnimEnable() {
        return this.newAnimEnable;
    }

    public final String getText() {
        return this.text;
    }
}
