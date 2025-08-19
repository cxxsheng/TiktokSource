package com.ss.android.ugc.aweme.shortvideo.beauty;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes24.dex */
public class UlikeParams implements Serializable {

    @SerializedName("enable_beauty_makeup")
    public boolean enableBeautyMakeup;

    @SerializedName("enable_beauty_sharpen")
    public boolean enableBeautySharpen;

    @SerializedName("ulike_sharpen_default_value")
    public float ulikeSharpenDefaultValue = 0.05f;

    @SerializedName("ulike_smooth_default_value")
    public float ulikeSmoothDefaultValue = 0.6f;

    @SerializedName("ulike_smooth_max_value")
    public float ulikeSmoothMaxValue = 0.8f;

    @SerializedName("ulike_shape_default_value")
    public float ulikeShapeDefaultValue = 0.5f;

    @SerializedName("ulike_shape_max_value")
    public float ulikeShapeMaxValue = 0.8f;

    @SerializedName("ulike_eyes_default_value")
    public float ulikeEyesDefaultValue = 0.3f;

    @SerializedName("ulike_eyes_max_value")
    public float ulikeEyesMaxValue = 0.5f;

    @SerializedName("ulike_lip_default_value")
    public float ulikeLipDefaultValue = 0.3f;

    @SerializedName("ulike_blusher_default_value")
    public float ulikeBlusherDefaultValue = 0.3f;
}
