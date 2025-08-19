package com.bytedance.android.livesdk.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class SpatialAudioSpeakPositionConfig {

    @SerializedName("video_dynamic_float_spatial_position_content")
    public DynamicSpatialAudioPositionContent LIZ;

    @SerializedName("video_dynamic_equal_spatial_position_content")
    public DynamicSpatialAudioPositionContent LIZIZ;

    @SerializedName("normal_spatial_position_content")
    public NormalSpatialAudioPositionContent LIZJ;

    public final NormalSpatialAudioPositionContent getNormalSpatialAudioPositionContent() {
        return this.LIZJ;
    }

    public final DynamicSpatialAudioPositionContent getVideoDynamicEqualSpatialAudioPositionContent() {
        return this.LIZIZ;
    }

    public final DynamicSpatialAudioPositionContent getVideoDynamicFloatSpatialAudioPositionContent() {
        return this.LIZ;
    }
}
