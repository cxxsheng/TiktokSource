package com.bytedance.bdp.serviceapi.defaults.ui.model;

import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes30.dex */
public class BdpCustomColorConfig {
    public static List<String> colorList;
    public int mAppCapsuleIconColor;
    public int mCapsuleIconDarkColor;
    public int mGameCapsuleIconColor;
    public String mMglNegativeColor;
    public String mMglNegativeTextColor;
    public String mMglPositiveColor;
    public String mMglPositiveTextColor;
    public String mNegativeCheckboxColor;
    public String mNegativeColor;
    public String mNegativeTextColor;
    public String mPositiveColor;
    public String mPositiveItemNegativeTextColor;
    public String mPositiveTextColor;
    public String mTabDotColor;
    public int mVideoComponentPlayedProgressColor;
    public int mVideoComponentPlayedProgressColorV2;

    public static String getDefaultPositiveColor() {
        return "#FE2C55";
    }

    public final String getRequiredPositiveColor() {
        return "#FFFFFFFF";
    }

    public static class Builder {
        public int appCapsuleIconColor;
        public int capsuleIconDarkColor;
        public int gameCapsuleIconColor;
        public String positiveColor = "#FE2C55";
        public String positiveTextColor = "#3C88FF";
        public String mglPositiveColor = "#F85959";
        public String mglPositiveTextColor = "#F85959";
        public String positiveItemNegativeColor = "#FFFFFFFF";
        public String tagDotColor = "#F85959";
        public int videoPlayerProgressColor = -44205;
        public int videoPlayerProgressColorV2 = -1;

        public int getAppCapsuleIconColor() {
            return this.appCapsuleIconColor;
        }

        public int getCapsuleIconDarkColor() {
            return this.capsuleIconDarkColor;
        }

        public int getGameCapsuleIconColor() {
            return this.gameCapsuleIconColor;
        }

        public String getMglPositiveColor() {
            return this.mglPositiveColor;
        }

        public String getMglPositiveTextColor() {
            return this.mglPositiveTextColor;
        }

        public String getPositiveColor() {
            return this.positiveColor;
        }

        public String getPositiveItemNegativeColor() {
            return this.positiveItemNegativeColor;
        }

        public String getPositiveTextColor() {
            return this.positiveTextColor;
        }

        public String getTagDotColor() {
            return this.tagDotColor;
        }

        public int getVideoPlayerProgressColor() {
            return this.videoPlayerProgressColor;
        }

        public int getVideoPlayerProgressColorV2() {
            return this.videoPlayerProgressColorV2;
        }

        public BdpCustomColorConfig build() {
            return new BdpCustomColorConfig(this);
        }

        public Builder setAppCapsuleIconColor(int i) {
            this.appCapsuleIconColor = i;
            return this;
        }

        public Builder setCapsuleIconDarkColor(int i) {
            this.capsuleIconDarkColor = i;
            return this;
        }

        public Builder setGameCapsuleIconColor(int i) {
            this.gameCapsuleIconColor = i;
            return this;
        }

        public Builder setVideoPlayerProgressColor(int i) {
            this.videoPlayerProgressColor = i;
            return this;
        }

        public Builder setVideoPlayerProgressColorV2(int i) {
            this.videoPlayerProgressColorV2 = i;
            return this;
        }

        public Builder setMglPositiveColor(String str) {
            if (BdpCustomColorConfig.checkColorValid(str)) {
                this.mglPositiveColor = str;
            }
            return this;
        }

        public Builder setMglPositiveTextColor(String str) {
            if (BdpCustomColorConfig.checkColorValid(str)) {
                this.mglPositiveTextColor = str;
            }
            return this;
        }

        public Builder setPositiveColor(String str) {
            if (BdpCustomColorConfig.checkColorValid(str)) {
                this.positiveColor = str;
            }
            return this;
        }

        public Builder setPositiveItemNegativeColor(String str) {
            if (BdpCustomColorConfig.checkColorValid(str)) {
                this.positiveItemNegativeColor = str;
            }
            return this;
        }

        public Builder setPositiveTextColor(String str) {
            if (BdpCustomColorConfig.checkColorValid(str)) {
                this.positiveTextColor = str;
            }
            return this;
        }

        public Builder setTagDotColor(String str) {
            if (BdpCustomColorConfig.checkColorValid(str)) {
                this.tagDotColor = str;
            }
            return this;
        }
    }

    public int getAppCapsuleIconColor() {
        return this.mAppCapsuleIconColor;
    }

    public int getCapsuleIconBlackColor() {
        return this.mCapsuleIconDarkColor;
    }

    public int getCapsuleIconColor() {
        return this.mAppCapsuleIconColor;
    }

    public int getGameCapsuleIconColor() {
        return this.mGameCapsuleIconColor;
    }

    public String getMglNegativeColor() {
        return this.mMglNegativeColor;
    }

    public String getMglNegativeTextColor() {
        return this.mMglNegativeTextColor;
    }

    public String getNegativeCheckboxColor() {
        return this.mNegativeCheckboxColor;
    }

    public String getNegativeColor() {
        return this.mNegativeColor;
    }

    public String getNegativeTextColor() {
        return this.mNegativeTextColor;
    }

    public String getPositiveItemNegativeTextColor() {
        return this.mPositiveItemNegativeTextColor;
    }

    public int getVideoComponentPlayedProgressColor() {
        int i = this.mVideoComponentPlayedProgressColor;
        if (i >= 0) {
            return -44205;
        }
        return i;
    }

    public int getVideoComponentPlayedProgressColorV2() {
        int i = this.mVideoComponentPlayedProgressColorV2;
        if (i >= 0) {
            return -1;
        }
        return i;
    }

    public final String getMglPositiveColor() {
        if (!checkColorValid(this.mMglPositiveColor)) {
            return "#F85959";
        }
        return this.mMglPositiveColor;
    }

    public final String getMglPositiveTextColor() {
        if (!checkColorValid(this.mMglPositiveTextColor)) {
            return "#F85959";
        }
        return this.mMglPositiveTextColor;
    }

    public final String getPositiveColor() {
        if (!checkColorValid(this.mPositiveColor)) {
            return "#FE2C55";
        }
        return this.mPositiveColor;
    }

    public final String getPositiveTextColor() {
        if (!checkColorValid(this.mPositiveTextColor)) {
            return "#3C88FF";
        }
        return this.mPositiveTextColor;
    }

    public String getTabDotColor() {
        if (!checkColorValid(this.mTabDotColor)) {
            return "#F85959";
        }
        return this.mTabDotColor;
    }

    public static void initColorList() {
        ArrayList arrayList = new ArrayList();
        colorList = arrayList;
        arrayList.add("#FF000000");
        colorList.add("#CD000000");
        colorList.add("#9A000000");
        colorList.add("#68000000");
        colorList.add("#34000000");
        colorList.add("#0c000000");
        colorList.add("#14000000");
        colorList.add("#0A000000");
        colorList.add("#FFFFFFFF");
        colorList.add("#CDFFFFFF");
        colorList.add("#9AFFFFFF");
        colorList.add("#68FFFFFF");
        colorList.add("#34FFFFFF");
    }

    public final String getMglRequiredPositiveColor() {
        String mglPositiveColor = getMglPositiveColor();
        if (mglPositiveColor.length() == 7) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(mglPositiveColor.substring(0, 1));
            sb.append("80");
            sb.append(mglPositiveColor.substring(1, 7));
            return StringBuilderCache.release(sb);
        }
        if (mglPositiveColor.length() != 9) {
            return mglPositiveColor;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(mglPositiveColor.substring(0, 1));
        sb2.append("80");
        sb2.append(mglPositiveColor.substring(3, 9));
        return StringBuilderCache.release(sb2);
    }

    public static boolean checkColorValid(String str) {
        if (!TextUtils.isEmpty(str) && UIUtils.isColor(str)) {
            return true;
        }
        return false;
    }

    public static boolean isColorLegal(String str) {
        if (colorList == null) {
            initColorList();
        }
        return colorList.contains(str);
    }

    public BdpCustomColorConfig(Builder builder) {
        this.mMglNegativeColor = "#0A000000";
        this.mMglNegativeTextColor = "#FF000000";
        this.mNegativeColor = "#0D161823";
        this.mNegativeTextColor = "#161823";
        this.mNegativeCheckboxColor = "#FFFFFFFF";
        this.mPositiveColor = builder.getPositiveColor();
        this.mPositiveTextColor = builder.getPositiveTextColor();
        this.mMglPositiveColor = builder.getMglPositiveColor();
        this.mMglPositiveTextColor = builder.getMglPositiveTextColor();
        this.mPositiveItemNegativeTextColor = builder.getPositiveItemNegativeColor();
        this.mTabDotColor = builder.getTagDotColor();
        this.mVideoComponentPlayedProgressColor = builder.getVideoPlayerProgressColor();
        this.mVideoComponentPlayedProgressColorV2 = builder.getVideoPlayerProgressColorV2();
        this.mAppCapsuleIconColor = builder.getAppCapsuleIconColor();
        this.mGameCapsuleIconColor = builder.getGameCapsuleIconColor();
        this.mCapsuleIconDarkColor = builder.getCapsuleIconDarkColor();
    }
}
