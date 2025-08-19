package com.ss.bytertc.engine.video;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class VideoCaptureConfig {
    public CapturePreference capturePreference;
    public int frameRate;
    public int height;
    public int width;

    public enum CapturePreference {
        AUTO(0),
        MANUAL(1),
        AUTO_PERFORMANCE(2);

        public int value;

        public int getValue() {
            return this.value;
        }

        public static CapturePreference convertFromInt(int i) {
            return values()[i];
        }

        CapturePreference(int i) {
            this.value = i;
        }
    }

    public VideoCaptureConfig() {
        this.capturePreference = CapturePreference.AUTO;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoCaptureConfig{capturePreference=");
        sb.append(this.capturePreference);
        sb.append("width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", frameRate=");
        sb.append(this.frameRate);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public VideoCaptureConfig(int i, int i2, int i3) {
        this.capturePreference = CapturePreference.AUTO;
        this.capturePreference = CapturePreference.MANUAL;
        this.width = i;
        this.height = i2;
        this.frameRate = i3;
    }
}
