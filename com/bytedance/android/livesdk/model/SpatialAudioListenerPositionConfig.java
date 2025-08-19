package com.bytedance.android.livesdk.model;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class SpatialAudioListenerPositionConfig {

    @SerializedName("listener_position_config_by_layout")
    public HashMap<Integer, SpatialAudioPositionConfig> LIZ = new HashMap<>();

    @SerializedName("audio_ktv_listener_z")
    public long LIZIZ = -200;

    public final long getAudioKtvListenerZ() {
        return this.LIZIZ;
    }

    public final HashMap<Integer, SpatialAudioPositionConfig> getSpatialAudioListenerPositionConfigByLayout() {
        return this.LIZ;
    }
}
