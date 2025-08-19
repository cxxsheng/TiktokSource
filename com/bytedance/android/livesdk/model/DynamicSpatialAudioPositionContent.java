package com.bytedance.android.livesdk.model;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;

/* loaded from: classes53.dex */
public final class DynamicSpatialAudioPositionContent {

    @SerializedName("speak_position_config_by_guest_number")
    public HashMap<Integer, HashMap<Integer, SpatialPosition>> LIZ = new HashMap<>();

    public final HashMap<Integer, HashMap<Integer, SpatialPosition>> getSpatialAudioSpeakPositionConfigByGuestNumber() {
        return this.LIZ;
    }
}
