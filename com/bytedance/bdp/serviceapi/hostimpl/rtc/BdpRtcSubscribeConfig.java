package com.bytedance.bdp.serviceapi.hostimpl.rtc;

/* loaded from: classes50.dex */
public class BdpRtcSubscribeConfig {
    public boolean hasAudio;
    public boolean hasVideo;
    public boolean isScreen;
    public int subVideoHeight;
    public int subVideoWidth;
    public int svcLayer;
    public int videoIndex;

    public static class Builder {
        public boolean hasAudio;
        public boolean hasVideo;
        public boolean isScreen;
        public int subVideoHeight;
        public int subVideoWidth;
        public int svcLayer;
        public int videoIndex;

        public int getSubVideoHeight() {
            return this.subVideoHeight;
        }

        public int getSubVideoWidth() {
            return this.subVideoWidth;
        }

        public int getSvcLayer() {
            return this.svcLayer;
        }

        public int getVideoIndex() {
            return this.videoIndex;
        }

        public boolean isHasAudio() {
            return this.hasAudio;
        }

        public boolean isHasVideo() {
            return this.hasVideo;
        }

        public boolean isScreen() {
            return this.isScreen;
        }

        public BdpRtcSubscribeConfig build() {
            return new BdpRtcSubscribeConfig(this);
        }

        public Builder setHasAudio(boolean z) {
            this.hasAudio = z;
            return this;
        }

        public Builder setHasVideo(boolean z) {
            this.hasVideo = z;
            return this;
        }

        public Builder setScreen(boolean z) {
            this.isScreen = z;
            return this;
        }

        public Builder setSubVideoHeight(int i) {
            this.subVideoHeight = i;
            return this;
        }

        public Builder setSubVideoWidth(int i) {
            this.subVideoWidth = i;
            return this;
        }

        public Builder setSvcLayer(int i) {
            this.svcLayer = i;
            return this;
        }

        public Builder setVideoIndex(int i) {
            this.videoIndex = i;
            return this;
        }
    }

    public int getSubVideoHeight() {
        return this.subVideoHeight;
    }

    public int getSubVideoWidth() {
        return this.subVideoWidth;
    }

    public int getSvcLayer() {
        return this.svcLayer;
    }

    public int getVideoIndex() {
        return this.videoIndex;
    }

    public boolean isHasAudio() {
        return this.hasAudio;
    }

    public boolean isHasVideo() {
        return this.hasVideo;
    }

    public boolean isScreen() {
        return this.isScreen;
    }

    public BdpRtcSubscribeConfig(Builder builder) {
        this.isScreen = builder.isScreen();
        this.hasVideo = builder.isHasVideo();
        this.hasAudio = builder.isHasAudio();
        this.subVideoWidth = builder.getSubVideoWidth();
        this.subVideoHeight = builder.getSubVideoHeight();
        this.videoIndex = builder.getVideoIndex();
        this.svcLayer = builder.getSvcLayer();
    }
}
