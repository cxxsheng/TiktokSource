package com.ss.bytertc.engine;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public class SubscribeConfig {
    public int framerate;
    public boolean isScreen;
    public boolean subAudio;
    public int subHeight;
    public boolean subVideo;
    public int subVideoIndex;
    public int subWidth;
    public SVCLayer svcLayer;
    public int videoIndex;

    public enum SVCLayer {
        DEFAULT(0),
        BASE(1),
        MAIN(2),
        HIGH(3);

        public int value;

        public int getValue() {
            return this.value;
        }

        public static SVCLayer convertFromInt(int i) {
            return values()[i];
        }

        SVCLayer(int i) {
            this.value = i;
        }
    }

    public SubscribeConfig() {
        this.subVideoIndex = -1;
        this.svcLayer = SVCLayer.DEFAULT;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubscribeConfig{isScreen=");
        sb.append(this.isScreen);
        sb.append(", subVideo=");
        sb.append(this.subVideo);
        sb.append(", subAudio=");
        sb.append(this.subAudio);
        sb.append(", videoIndex=");
        sb.append(this.videoIndex);
        sb.append(", svcLayer=");
        sb.append(this.svcLayer);
        sb.append(", sub_width=");
        sb.append(this.subWidth);
        sb.append(", sub_height=");
        sb.append(this.subHeight);
        sb.append(", sub_video_index=");
        sb.append(this.subVideoIndex);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public SubscribeConfig(SubscribeConfig subscribeConfig) {
        this.subVideoIndex = -1;
        this.svcLayer = SVCLayer.DEFAULT;
        if (subscribeConfig != null) {
            this.isScreen = subscribeConfig.isScreen;
            this.subVideo = subscribeConfig.subVideo;
            this.subAudio = subscribeConfig.subAudio;
            this.videoIndex = subscribeConfig.videoIndex;
            this.svcLayer = subscribeConfig.svcLayer;
            this.subWidth = subscribeConfig.subWidth;
            this.subHeight = subscribeConfig.subHeight;
            this.subVideoIndex = subscribeConfig.subVideoIndex;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SubscribeConfig subscribeConfig = (SubscribeConfig) obj;
        if (this.isScreen == subscribeConfig.isScreen && this.subVideo == subscribeConfig.subVideo && this.subAudio == subscribeConfig.subAudio && this.videoIndex == subscribeConfig.videoIndex && this.svcLayer == subscribeConfig.svcLayer && this.subWidth == subscribeConfig.subWidth && this.subHeight == subscribeConfig.subHeight) {
            return true;
        }
        return false;
    }

    public SubscribeConfig(boolean z, boolean z2, boolean z3, int i) {
        this.subVideoIndex = -1;
        SVCLayer sVCLayer = SVCLayer.DEFAULT;
        this.isScreen = z;
        this.subVideo = z2;
        this.subAudio = z3;
        this.videoIndex = i;
        this.svcLayer = sVCLayer;
        this.subVideoIndex = -1;
    }

    public SubscribeConfig(boolean z, boolean z2, boolean z3, int i, int i2) {
        this.subVideoIndex = -1;
        this.svcLayer = SVCLayer.DEFAULT;
        this.isScreen = z;
        this.subVideo = z2;
        this.subAudio = z3;
        this.videoIndex = i;
        this.svcLayer = SVCLayer.convertFromInt(i2);
        this.subWidth = 0;
        this.subHeight = 0;
        this.subVideoIndex = -1;
    }

    public static SubscribeConfig create(boolean z, boolean z2, boolean z3, int i, int i2, int i3, int i4, int i5) {
        return new SubscribeConfig(z, z2, z3, i, i2, i3, i4, i5);
    }

    public SubscribeConfig(boolean z, boolean z2, boolean z3, int i, int i2, int i3, int i4, int i5) {
        this.subVideoIndex = -1;
        this.svcLayer = SVCLayer.DEFAULT;
        this.isScreen = z;
        this.subVideo = z2;
        this.subAudio = z3;
        this.videoIndex = i;
        this.svcLayer = SVCLayer.convertFromInt(i2);
        this.subWidth = i3;
        this.subHeight = i4;
        this.subVideoIndex = i5;
    }
}
