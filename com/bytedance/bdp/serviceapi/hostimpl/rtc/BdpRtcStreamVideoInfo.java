package com.bytedance.bdp.serviceapi.hostimpl.rtc;

/* loaded from: classes31.dex */
public class BdpRtcStreamVideoInfo {
    public final int encoderPreference;
    public final int frameRate;
    public final int height;
    public final int maxKbps;
    public final int rotation;
    public final int scaleMode;
    public final int width;

    public int getEncoderPreference() {
        return this.encoderPreference;
    }

    public int getFrameRate() {
        return this.frameRate;
    }

    public int getHeight() {
        return this.height;
    }

    public int getMaxKbps() {
        return this.maxKbps;
    }

    public int getRotation() {
        return this.rotation;
    }

    public int getScaleMode() {
        return this.scaleMode;
    }

    public int getWidth() {
        return this.width;
    }

    public static class Builder {
        public int encoderPreference;
        public int frameRate;
        public int height;
        public int maxKbps;
        public int rotation;
        public int scaleMode;
        public int width;

        public BdpRtcStreamVideoInfo build() {
            return new BdpRtcStreamVideoInfo(this);
        }

        public Builder setEncoderPreference(int i) {
            this.encoderPreference = i;
            return this;
        }

        public Builder setFrameRate(int i) {
            this.frameRate = i;
            return this;
        }

        public Builder setHeight(int i) {
            this.height = i;
            return this;
        }

        public Builder setMaxKbps(int i) {
            this.maxKbps = i;
            return this;
        }

        public Builder setRotation(int i) {
            this.rotation = i;
            return this;
        }

        public Builder setScaleMode(int i) {
            this.scaleMode = i;
            return this;
        }

        public Builder setWidth(int i) {
            this.width = i;
            return this;
        }
    }

    public BdpRtcStreamVideoInfo(Builder builder) {
        this.width = builder.width;
        this.height = builder.height;
        this.rotation = builder.rotation;
        this.frameRate = builder.frameRate;
        this.maxKbps = builder.maxKbps;
        this.scaleMode = builder.scaleMode;
        this.encoderPreference = builder.encoderPreference;
    }
}
