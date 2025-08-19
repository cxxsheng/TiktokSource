package com.ss.bytertc.engine.data;

/* loaded from: classes8.dex */
public enum VideoDenoiseMode {
    VIDEO_DENOISE_MODE_OFF(0),
    VIDEO_DENOISE_MODE_AUTO(1);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = this.value;
        if (i != 0) {
            if (i != 1) {
                return "";
            }
            return "kVideoDenoiseModeAuto";
        }
        return "kVideoDenoiseModeOff";
    }

    public static VideoDenoiseMode fromId(int i) {
        for (VideoDenoiseMode videoDenoiseMode : values()) {
            if (videoDenoiseMode.value() == i) {
                return videoDenoiseMode;
            }
        }
        return null;
    }

    VideoDenoiseMode(int i) {
        this.value = i;
    }
}
