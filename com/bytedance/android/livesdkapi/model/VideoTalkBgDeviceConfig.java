package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.JvmStatic;

/* loaded from: classes8.dex */
public final class VideoTalkBgDeviceConfig {
    public static final Companion Companion = new Companion();

    @SerializedName("anchor_score")
    public float LIZ;

    @SerializedName("audience_score")
    public float LIZIZ;

    public static final class Companion {
        @JvmStatic
        public final VideoTalkBgDeviceConfig defaultConfig() {
            return new VideoTalkBgDeviceConfig(8.17f, 7.95f);
        }

        @JvmStatic
        public final VideoTalkBgDeviceConfig defaultKtvConfig() {
            return new VideoTalkBgDeviceConfig(8.34f, 7.4f);
        }
    }

    public VideoTalkBgDeviceConfig(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }
}
