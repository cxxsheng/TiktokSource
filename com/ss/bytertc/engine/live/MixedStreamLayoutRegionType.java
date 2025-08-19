package com.ss.bytertc.engine.live;

/* loaded from: classes8.dex */
public enum MixedStreamLayoutRegionType {
    MIXED_STREAM_LAYOUT_REGION_TYPE_VIDEO_STREAM(0),
    MIXED_STREAM_LAYOUT_REGION_TYPE_IMAGE(1);

    public int regionType;

    public int getValue() {
        return this.regionType;
    }

    MixedStreamLayoutRegionType(int i) {
        this.regionType = i;
    }
}
