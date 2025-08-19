package com.bytedance.bdp.serviceapi.defaults.ui.model;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomColorConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomDrawableConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomLaunchViewConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomRadiusConfig;

/* loaded from: classes30.dex */
public class BdpCustomUiConfig {
    public static BdpCustomUiConfig sConfig;
    public BdpCustomColorConfig bdpCustomColorConfig;
    public BdpCustomDrawableConfig bdpCustomDrawableConfig;
    public BdpCustomLaunchViewConfig bdpCustomLaunchViewConfig;
    public BdpCustomRadiusConfig bdpCustomRadiusConfig;
    public boolean mAppIsExcludeCapsuleBackGround;

    public static class Builder {
        public boolean appIsExcludeCapsuleBackGround;
        public BdpCustomColorConfig bdpCustomColorConfig = new BdpCustomColorConfig.Builder().build();
        public BdpCustomRadiusConfig bdpCustomRadiusConfig = new BdpCustomRadiusConfig.Builder().build();
        public BdpCustomDrawableConfig bdpCustomDrawableConfig = new BdpCustomDrawableConfig.Builder().build();
        public BdpCustomLaunchViewConfig bdpCustomLaunchViewConfig = new BdpCustomLaunchViewConfig.Builder().build();

        public BdpCustomColorConfig getBdpCustomColorConfig() {
            return this.bdpCustomColorConfig;
        }

        public BdpCustomDrawableConfig getBdpCustomDrawableConfig() {
            return this.bdpCustomDrawableConfig;
        }

        public BdpCustomLaunchViewConfig getBdpCustomLaunchViewConfig() {
            return this.bdpCustomLaunchViewConfig;
        }

        public BdpCustomRadiusConfig getBdpCustomRadiusConfig() {
            return this.bdpCustomRadiusConfig;
        }

        public BdpCustomUiConfig build() {
            return new BdpCustomUiConfig(this);
        }

        public Boolean getAppIsExcludeCapsuleBackGround() {
            return Boolean.valueOf(this.appIsExcludeCapsuleBackGround);
        }

        public Builder setBdpCustomColorConfig(BdpCustomColorConfig bdpCustomColorConfig) {
            this.bdpCustomColorConfig = bdpCustomColorConfig;
            return this;
        }

        public Builder setBdpCustomDrawableConfig(BdpCustomDrawableConfig bdpCustomDrawableConfig) {
            this.bdpCustomDrawableConfig = bdpCustomDrawableConfig;
            return this;
        }

        public Builder setBdpCustomLaunchViewConfig(BdpCustomLaunchViewConfig bdpCustomLaunchViewConfig) {
            this.bdpCustomLaunchViewConfig = bdpCustomLaunchViewConfig;
            return this;
        }

        public Builder setBdpCustomRadiusConfig(BdpCustomRadiusConfig bdpCustomRadiusConfig) {
            this.bdpCustomRadiusConfig = bdpCustomRadiusConfig;
            return this;
        }

        public Builder setAppIsExcludeCapsuleBackGround(Boolean bool) {
            this.appIsExcludeCapsuleBackGround = bool.booleanValue();
            return this;
        }
    }

    public BdpCustomColorConfig getBdpCustomColorConfig() {
        return this.bdpCustomColorConfig;
    }

    public BdpCustomDrawableConfig getBdpCustomDrawableConfig() {
        return this.bdpCustomDrawableConfig;
    }

    public BdpCustomLaunchViewConfig getBdpCustomLaunchViewConfig() {
        return this.bdpCustomLaunchViewConfig;
    }

    public BdpCustomRadiusConfig getBdpCustomRadiusConfig() {
        return this.bdpCustomRadiusConfig;
    }

    public boolean isExcludeCapsuleBackground() {
        return this.mAppIsExcludeCapsuleBackGround;
    }

    public static String getMglNegativeColor() {
        BdpCustomUiConfig customUiConfig = getCustomUiConfig();
        if (customUiConfig != null) {
            return customUiConfig.bdpCustomColorConfig.getMglNegativeColor();
        }
        return "#FFFFFFFF";
    }

    public static String getMglNegativeTextColor() {
        BdpCustomUiConfig customUiConfig = getCustomUiConfig();
        if (customUiConfig != null) {
            return customUiConfig.bdpCustomColorConfig.getMglNegativeTextColor();
        }
        return "#FFFFFFFF";
    }

    public static String getMglPositiveColor() {
        BdpCustomUiConfig customUiConfig = getCustomUiConfig();
        if (customUiConfig != null) {
            return customUiConfig.bdpCustomColorConfig.getMglPositiveColor();
        }
        return "#F85959";
    }

    public static String getMglPositiveTextColor() {
        BdpCustomUiConfig customUiConfig = getCustomUiConfig();
        if (customUiConfig != null) {
            return customUiConfig.bdpCustomColorConfig.getMglPositiveTextColor();
        }
        return "#F85959";
    }

    public static String getNegativeColor() {
        BdpCustomUiConfig customUiConfig = getCustomUiConfig();
        if (customUiConfig != null) {
            return customUiConfig.bdpCustomColorConfig.getNegativeColor();
        }
        return "#FFFFFFFF";
    }

    public static String getNegativeTextColor() {
        BdpCustomUiConfig customUiConfig = getCustomUiConfig();
        if (customUiConfig != null) {
            return customUiConfig.bdpCustomColorConfig.getNegativeTextColor();
        }
        return "#FFFFFFFF";
    }

    public static String getPositiveColor() {
        BdpCustomUiConfig customUiConfig = getCustomUiConfig();
        if (customUiConfig != null) {
            return customUiConfig.bdpCustomColorConfig.getPositiveColor();
        }
        return "#FE2C55";
    }

    public static String getPositiveItemNegativeTextColor() {
        BdpCustomUiConfig customUiConfig = getCustomUiConfig();
        if (customUiConfig != null) {
            return customUiConfig.bdpCustomColorConfig.getPositiveItemNegativeTextColor();
        }
        return "#FFFFFFFF";
    }

    public static String getPositiveTextColor() {
        BdpCustomUiConfig customUiConfig = getCustomUiConfig();
        if (customUiConfig != null) {
            return customUiConfig.bdpCustomColorConfig.getPositiveTextColor();
        }
        return "#3C88FF";
    }

    public static float getAvatarLogoCornerRadiusRatio() {
        BdpCustomUiConfig customUiConfig = getCustomUiConfig();
        if (customUiConfig != null) {
            return customUiConfig.getBdpCustomRadiusConfig().getAvatarAppLogoCornerRadiusRatio();
        }
        return 0.2f;
    }

    public static int getBtnCornerRadius() {
        BdpCustomUiConfig customUiConfig = getCustomUiConfig();
        if (customUiConfig != null) {
            return customUiConfig.getBdpCustomRadiusConfig().getBtnCornerRadius();
        }
        return 8;
    }

    public static float getMicroAppLogoCornerRadius() {
        BdpCustomUiConfig customUiConfig = getCustomUiConfig();
        if (customUiConfig != null) {
            return customUiConfig.getBdpCustomRadiusConfig().getMicroAppLogoCornerRadius();
        }
        return 4.0f;
    }

    public static float getMicroAppLogoCornerRadiusRatio() {
        BdpCustomUiConfig customUiConfig = getCustomUiConfig();
        if (customUiConfig != null) {
            return customUiConfig.getBdpCustomRadiusConfig().getMicroAppLogoCornerRadiusRatio();
        }
        return 0.2f;
    }

    public static float getMorePanelItemCornerRadiusRatio() {
        BdpCustomUiConfig customUiConfig = getCustomUiConfig();
        if (customUiConfig != null) {
            return customUiConfig.getBdpCustomRadiusConfig().getMorePanelItemCornerRadiusRatio();
        }
        return 0.2f;
    }

    public static int getMorePanelLandCornerRadius() {
        BdpCustomUiConfig customUiConfig = getCustomUiConfig();
        if (customUiConfig != null) {
            return customUiConfig.getBdpCustomRadiusConfig().getMorePanelLandScapeCornerRadius();
        }
        return 10;
    }

    public static int getMorePanelPortraitCornerRadius() {
        BdpCustomUiConfig customUiConfig = getCustomUiConfig();
        if (customUiConfig != null) {
            return customUiConfig.getBdpCustomRadiusConfig().getMorePanelPortraitCornerRadius();
        }
        return 4;
    }

    public static int getVideoProgressColor() {
        BdpCustomUiConfig customUiConfig = getCustomUiConfig();
        if (customUiConfig != null) {
            return customUiConfig.getBdpCustomColorConfig().getVideoComponentPlayedProgressColor();
        }
        return -44205;
    }

    public static int getVideoProgressColorV2() {
        BdpCustomUiConfig customUiConfig = getCustomUiConfig();
        if (customUiConfig != null) {
            return customUiConfig.getBdpCustomColorConfig().getVideoComponentPlayedProgressColorV2();
        }
        return -1;
    }

    public static BdpCustomUiConfig getCustomUiConfig() {
        BdpCustomUiConfig bdpCustomUiConfig = sConfig;
        if (bdpCustomUiConfig != null) {
            return bdpCustomUiConfig;
        }
        synchronized (BdpCustomUiConfig.class) {
            BdpCustomUiConfig bdpCustomUiConfig2 = sConfig;
            if (bdpCustomUiConfig2 != null) {
                return bdpCustomUiConfig2;
            }
            BdpCustomUiConfig hostCustomUiConfig = ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).getHostCustomUiConfig();
            if (hostCustomUiConfig == null) {
                hostCustomUiConfig = new Builder().build();
            }
            sConfig = hostCustomUiConfig;
            return hostCustomUiConfig;
        }
    }

    public BdpCustomUiConfig(Builder builder) {
        this.bdpCustomColorConfig = builder.getBdpCustomColorConfig();
        this.bdpCustomDrawableConfig = builder.getBdpCustomDrawableConfig();
        this.bdpCustomRadiusConfig = builder.getBdpCustomRadiusConfig();
        this.bdpCustomLaunchViewConfig = builder.getBdpCustomLaunchViewConfig();
        this.mAppIsExcludeCapsuleBackGround = builder.appIsExcludeCapsuleBackGround;
    }
}
