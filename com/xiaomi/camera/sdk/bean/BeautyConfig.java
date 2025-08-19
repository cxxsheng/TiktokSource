package com.xiaomi.camera.sdk.bean;

/* loaded from: classes30.dex */
public class BeautyConfig {
    public int faceSlimRatio;
    public int skinSmooth;

    public int getFaceSlimRatio() {
        return this.faceSlimRatio;
    }

    public int getSkinSmooth() {
        return this.skinSmooth;
    }

    public static class Builder {
        public int faceSlimRatio;
        public int skinSmooth;

        public BeautyConfig build() {
            BeautyConfig beautyConfig = new BeautyConfig();
            beautyConfig.faceSlimRatio = this.faceSlimRatio;
            beautyConfig.skinSmooth = this.skinSmooth;
            return beautyConfig;
        }

        public Builder setFaceSlimRatio(int i) {
            this.faceSlimRatio = i;
            return this;
        }

        public Builder setSkinSmooth(int i) {
            this.skinSmooth = i;
            return this;
        }
    }
}
