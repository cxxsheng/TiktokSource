package com.bytedance.android.livesdk.model;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;

/* loaded from: classes53.dex */
public final class NormalSpatialAudioPositionContent {

    @SerializedName("speak_position_config_by_layout")
    public HashMap<Integer, HashMap<Integer, SpatialPosition>> LIZ = new HashMap<>();

    public final HashMap<Integer, HashMap<Integer, SpatialPosition>> getSpatialAudioSpeakPositionConfigByLayout() {
        return this.LIZ;
    }
}
