package com.bytedance.bdp.serviceapi.defaults.ui.model;

/* loaded from: classes30.dex */
public class BdpCustomRadiusConfig {
    public float mAvatarAppLogoCornerRadiusRatio;
    public int mBtnCornerRadius;
    public float mMicroAppLogoCornerRadius;
    public float mMicroAppLogoCornerRadiusRatio;
    public float mMorePanelItemCornerRadiusRatio;
    public int mMorePanelLandScapeCornerRadius;
    public int mMorePanelPortraitCornerRadius;

    public static boolean isLegalCornerRadiusRatio(float f) {
        return f >= 0.0f && f <= 0.5f;
    }

    public static class Builder {
        public int btnCornerRadius = 8;
        public float appLogoCornerRadiusRatio = 0.2f;
        public float appLogoCornerRadius = 4.0f;
        public float avatarCornerRadiusRatio = 0.5f;
        public int morePanelLandScapeCornerRadius = 10;
        public int morePanelPortraitCornerRadius = 4;
        public float morePanelItemCornerRadiusRatio = 0.2f;

        public float getAppLogoCornerRadius() {
            return this.appLogoCornerRadius;
        }

        public float getAppLogoCornerRadiusRatio() {
            return this.appLogoCornerRadiusRatio;
        }

        public float getAvatarCornerRadiusRatio() {
            return this.avatarCornerRadiusRatio;
        }

        public int getBtnCornerRadius() {
            return this.btnCornerRadius;
        }

        public float getMorePanelItemCornerRadiusRatio() {
            return this.morePanelItemCornerRadiusRatio;
        }

        public int getMorePanelLandScapeCornerRadius() {
            return this.morePanelLandScapeCornerRadius;
        }

        public int getMorePanelPortraitCornerRadius() {
            return this.morePanelPortraitCornerRadius;
        }

        public BdpCustomRadiusConfig build() {
            return new BdpCustomRadiusConfig(this);
        }

        public Builder setAppLogoCornerRadius(float f) {
            this.appLogoCornerRadius = f;
            return this;
        }

        public Builder setAppLogoCornerRadiusRatio(float f) {
            this.appLogoCornerRadiusRatio = f;
            return this;
        }

        public Builder setAvatarCornerRadiusRatio(float f) {
            this.avatarCornerRadiusRatio = f;
            return this;
        }

        public Builder setBtnCornerRadius(int i) {
            this.btnCornerRadius = i;
            return this;
        }

        public Builder setMorePanelItemCornerRadiusRatio(float f) {
            this.morePanelItemCornerRadiusRatio = f;
            return this;
        }

        public Builder setMorePanelLandScapeCornerRadius(int i) {
            this.morePanelLandScapeCornerRadius = i;
            return this;
        }

        public Builder setMorePanelPortraitCornerRadius(int i) {
            this.morePanelPortraitCornerRadius = i;
            return this;
        }
    }

    public float getAvatarAppLogoCornerRadiusRatio() {
        return this.mAvatarAppLogoCornerRadiusRatio;
    }

    public int getBtnCornerRadius() {
        return this.mBtnCornerRadius;
    }

    public float getMicroAppLogoCornerRadius() {
        return this.mMicroAppLogoCornerRadius;
    }

    public float getMicroAppLogoCornerRadiusRatio() {
        return this.mMicroAppLogoCornerRadiusRatio;
    }

    public float getMorePanelItemCornerRadiusRatio() {
        return this.mMorePanelItemCornerRadiusRatio;
    }

    public int getMorePanelLandScapeCornerRadius() {
        return this.mMorePanelLandScapeCornerRadius;
    }

    public int getMorePanelPortraitCornerRadius() {
        return this.mMorePanelPortraitCornerRadius;
    }

    public BdpCustomRadiusConfig(Builder builder) {
        this.mBtnCornerRadius = builder.getBtnCornerRadius();
        this.mMicroAppLogoCornerRadiusRatio = builder.getAppLogoCornerRadiusRatio();
        this.mMicroAppLogoCornerRadius = builder.getAppLogoCornerRadius();
        this.mAvatarAppLogoCornerRadiusRatio = builder.getAvatarCornerRadiusRatio();
        this.mMorePanelLandScapeCornerRadius = builder.getMorePanelLandScapeCornerRadius();
        this.mMorePanelPortraitCornerRadius = builder.getMorePanelPortraitCornerRadius();
        this.mMorePanelItemCornerRadiusRatio = builder.getMorePanelItemCornerRadiusRatio();
    }
}
