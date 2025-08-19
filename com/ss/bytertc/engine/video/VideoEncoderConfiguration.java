package com.ss.bytertc.engine.video;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public class VideoEncoderConfiguration {
    public VideoDimensions dimensions;
    public FrameRate frameRate;
    public int kBitrate;
    public int kMinBitrate;
    public OrientationMode orientationMode;

    public enum OrientationMode {
        ORIENTATION_MODE_ADAPTIVE(0),
        ORIENTATION_MODE_FIXED_LANDSCAPE(1),
        ORIENTATION_MODE_FIXED_PORTRAIT(2);

        public int value;

        public int getValue() {
            return this.value;
        }

        OrientationMode(int i) {
            this.value = i;
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoEncoderConfiguration{dimensions=");
        sb.append(this.dimensions);
        sb.append(", frameRate=");
        sb.append(this.frameRate);
        sb.append(", bitrate=");
        sb.append(this.kBitrate);
        sb.append(", minBitrate=");
        sb.append(this.kMinBitrate);
        sb.append(", orienttationMode=");
        sb.append(this.orientationMode);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public VideoEncoderConfiguration(VideoDimensions videoDimensions, FrameRate frameRate, int i, int i2, OrientationMode orientationMode) {
        this.dimensions = videoDimensions;
        this.frameRate = frameRate;
        this.kBitrate = i;
        this.kMinBitrate = i2;
        this.orientationMode = orientationMode;
    }
}
