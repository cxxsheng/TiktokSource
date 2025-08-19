package com.ss.bytertc.engine.video;

/* loaded from: classes49.dex */
public class RTCWatermarkConfig {
    public ByteWatermark positionInLandscapeMode;
    public ByteWatermark positionInPortraitMode;
    public boolean visibleInPreview;

    public RTCWatermarkConfig() {
        this.visibleInPreview = true;
    }

    public RTCWatermarkConfig(boolean z, ByteWatermark byteWatermark, ByteWatermark byteWatermark2) {
        this.visibleInPreview = z;
        this.positionInLandscapeMode = byteWatermark;
        this.positionInPortraitMode = byteWatermark2;
    }
}
