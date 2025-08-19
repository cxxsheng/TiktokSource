package com.bytedance.android.shopping.mall.homepage.card.video;

import com.bytedance.android.shopping.mall.homepage.card.common.CommonData;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonModel$CommonColorStyle;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonModel$CusTextStyle;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonModel$LayoutStyle;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonModel$MaskStyle;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonModel$Product;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonModel$User;
import com.bytedance.android.shopping.mall.homepage.card.video.VideoCardData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class VideoCardModel {
    public final CommonData.CoinData coinData;
    public final ElementStyle elementStyle;
    public final Experiment experiment;
    public final VideoCardData.FavoriteItemStyle itemStyle;
    public final VideoCardData.Companion.LiveHeader liveHeader;
    public final CommonModel$Product product;
    public final Boolean showJustNowUI;
    public final TTExperiment ttExperiment;
    public final CommonModel$User user;
    public final Video video;
    public final CommonData.WindVaneEventData windVane;

    public static final class ElementStyle {
        public final CommonModel$LayoutStyle avatarLayout;
        public final CommonModel$LayoutStyle coinIconLayout;
        public final CommonModel$LayoutStyle coinLayout;
        public final CommonModel$CusTextStyle coinStyle;
        public final boolean darkModeEnable;
        public final Float feedCardRatio;
        public final Double height;
        public final CommonModel$CommonColorStyle hotIconStyle;
        public final CommonModel$LayoutStyle infoLayout;
        public final CommonModel$LayoutStyle liveHeaderEnterIconLayout;
        public final CommonModel$CusTextStyle liveHeaderStateStyle;
        public final CommonModel$LayoutStyle logoLayout;
        public final CommonModel$MaskStyle maskStyle;
        public final CommonModel$CommonColorStyle rootStyle;
        public final CommonModel$CusTextStyle userTextStyle;
        public final CommonModel$LayoutStyle videoTitleLayout;
        public final CommonModel$CusTextStyle videoTitleTextStyle;

        public final ElementStyle copy(CommonModel$LayoutStyle infoLayout, CommonModel$LayoutStyle avatarLayout, CommonModel$CusTextStyle userTextStyle, CommonModel$LayoutStyle logoLayout, CommonModel$LayoutStyle videoTitleLayout, CommonModel$CusTextStyle videoTitleTextStyle, CommonModel$MaskStyle maskStyle, CommonModel$CommonColorStyle hotIconStyle, CommonModel$CommonColorStyle rootStyle, boolean z, Double d, Float f, CommonModel$CusTextStyle liveHeaderStateStyle, CommonModel$LayoutStyle liveHeaderEnterIconLayout, CommonModel$LayoutStyle coinLayout, CommonModel$CusTextStyle coinStyle, CommonModel$LayoutStyle coinIconLayout) {
            Intrinsics.checkNotNullParameter(infoLayout, "infoLayout");
            Intrinsics.checkNotNullParameter(avatarLayout, "avatarLayout");
            Intrinsics.checkNotNullParameter(userTextStyle, "userTextStyle");
            Intrinsics.checkNotNullParameter(logoLayout, "logoLayout");
            Intrinsics.checkNotNullParameter(videoTitleLayout, "videoTitleLayout");
            Intrinsics.checkNotNullParameter(videoTitleTextStyle, "videoTitleTextStyle");
            Intrinsics.checkNotNullParameter(maskStyle, "maskStyle");
            Intrinsics.checkNotNullParameter(hotIconStyle, "hotIconStyle");
            Intrinsics.checkNotNullParameter(rootStyle, "rootStyle");
            Intrinsics.checkNotNullParameter(liveHeaderStateStyle, "liveHeaderStateStyle");
            Intrinsics.checkNotNullParameter(liveHeaderEnterIconLayout, "liveHeaderEnterIconLayout");
            Intrinsics.checkNotNullParameter(coinLayout, "coinLayout");
            Intrinsics.checkNotNullParameter(coinStyle, "coinStyle");
            Intrinsics.checkNotNullParameter(coinIconLayout, "coinIconLayout");
            return new ElementStyle(infoLayout, avatarLayout, userTextStyle, logoLayout, videoTitleLayout, videoTitleTextStyle, maskStyle, hotIconStyle, rootStyle, z, d, f, liveHeaderStateStyle, liveHeaderEnterIconLayout, coinLayout, coinStyle, coinIconLayout);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ElementStyle)) {
                return false;
            }
            ElementStyle elementStyle = (ElementStyle) obj;
            return Intrinsics.areEqual(this.infoLayout, elementStyle.infoLayout) && Intrinsics.areEqual(this.avatarLayout, elementStyle.avatarLayout) && Intrinsics.areEqual(this.userTextStyle, elementStyle.userTextStyle) && Intrinsics.areEqual(this.logoLayout, elementStyle.logoLayout) && Intrinsics.areEqual(this.videoTitleLayout, elementStyle.videoTitleLayout) && Intrinsics.areEqual(this.videoTitleTextStyle, elementStyle.videoTitleTextStyle) && Intrinsics.areEqual(this.maskStyle, elementStyle.maskStyle) && Intrinsics.areEqual(this.hotIconStyle, elementStyle.hotIconStyle) && Intrinsics.areEqual(this.rootStyle, elementStyle.rootStyle) && this.darkModeEnable == elementStyle.darkModeEnable && Intrinsics.areEqual((Object) this.height, (Object) elementStyle.height) && Intrinsics.areEqual((Object) this.feedCardRatio, (Object) elementStyle.feedCardRatio) && Intrinsics.areEqual(this.liveHeaderStateStyle, elementStyle.liveHeaderStateStyle) && Intrinsics.areEqual(this.liveHeaderEnterIconLayout, elementStyle.liveHeaderEnterIconLayout) && Intrinsics.areEqual(this.coinLayout, elementStyle.coinLayout) && Intrinsics.areEqual(this.coinStyle, elementStyle.coinStyle) && Intrinsics.areEqual(this.coinIconLayout, elementStyle.coinIconLayout);
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((((this.infoLayout.hashCode() * 31) + this.avatarLayout.hashCode()) * 31) + this.userTextStyle.hashCode()) * 31) + this.logoLayout.hashCode()) * 31) + this.videoTitleLayout.hashCode()) * 31) + this.videoTitleTextStyle.hashCode()) * 31) + this.maskStyle.hashCode()) * 31) + this.hotIconStyle.hashCode()) * 31) + this.rootStyle.hashCode()) * 31) + (this.darkModeEnable ? 1231 : 1237)) * 31;
            Double d = this.height;
            int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
            Float f = this.feedCardRatio;
            return ((((((((((iHashCode2 + (f != null ? f.hashCode() : 0)) * 31) + this.liveHeaderStateStyle.hashCode()) * 31) + this.liveHeaderEnterIconLayout.hashCode()) * 31) + this.coinLayout.hashCode()) * 31) + this.coinStyle.hashCode()) * 31) + this.coinIconLayout.hashCode();
        }

        public String toString() {
            return "ElementStyle(infoLayout=" + this.infoLayout + ", avatarLayout=" + this.avatarLayout + ", userTextStyle=" + this.userTextStyle + ", logoLayout=" + this.logoLayout + ", videoTitleLayout=" + this.videoTitleLayout + ", videoTitleTextStyle=" + this.videoTitleTextStyle + ", maskStyle=" + this.maskStyle + ", hotIconStyle=" + this.hotIconStyle + ", rootStyle=" + this.rootStyle + ", darkModeEnable=" + this.darkModeEnable + ", height=" + this.height + ", feedCardRatio=" + this.feedCardRatio + ", liveHeaderStateStyle=" + this.liveHeaderStateStyle + ", liveHeaderEnterIconLayout=" + this.liveHeaderEnterIconLayout + ", coinLayout=" + this.coinLayout + ", coinStyle=" + this.coinStyle + ", coinIconLayout=" + this.coinIconLayout + ')';
        }

        public final CommonModel$LayoutStyle getAvatarLayout() {
            return this.avatarLayout;
        }

        public final CommonModel$LayoutStyle getCoinIconLayout() {
            return this.coinIconLayout;
        }

        public final CommonModel$LayoutStyle getCoinLayout() {
            return this.coinLayout;
        }

        public final CommonModel$CusTextStyle getCoinStyle() {
            return this.coinStyle;
        }

        public final boolean getDarkModeEnable() {
            return this.darkModeEnable;
        }

        public final Float getFeedCardRatio() {
            return this.feedCardRatio;
        }

        public final Double getHeight() {
            return this.height;
        }

        public final CommonModel$CommonColorStyle getHotIconStyle() {
            return this.hotIconStyle;
        }

        public final CommonModel$LayoutStyle getInfoLayout() {
            return this.infoLayout;
        }

        public final CommonModel$LayoutStyle getLiveHeaderEnterIconLayout() {
            return this.liveHeaderEnterIconLayout;
        }

        public final CommonModel$CusTextStyle getLiveHeaderStateStyle() {
            return this.liveHeaderStateStyle;
        }

        public final CommonModel$LayoutStyle getLogoLayout() {
            return this.logoLayout;
        }

        public final CommonModel$MaskStyle getMaskStyle() {
            return this.maskStyle;
        }

        public final CommonModel$CommonColorStyle getRootStyle() {
            return this.rootStyle;
        }

        public final CommonModel$CusTextStyle getUserTextStyle() {
            return this.userTextStyle;
        }

        public final CommonModel$LayoutStyle getVideoTitleLayout() {
            return this.videoTitleLayout;
        }

        public final CommonModel$CusTextStyle getVideoTitleTextStyle() {
            return this.videoTitleTextStyle;
        }

        public ElementStyle(CommonModel$LayoutStyle infoLayout, CommonModel$LayoutStyle avatarLayout, CommonModel$CusTextStyle userTextStyle, CommonModel$LayoutStyle logoLayout, CommonModel$LayoutStyle videoTitleLayout, CommonModel$CusTextStyle videoTitleTextStyle, CommonModel$MaskStyle maskStyle, CommonModel$CommonColorStyle hotIconStyle, CommonModel$CommonColorStyle rootStyle, boolean z, Double d, Float f, CommonModel$CusTextStyle liveHeaderStateStyle, CommonModel$LayoutStyle liveHeaderEnterIconLayout, CommonModel$LayoutStyle coinLayout, CommonModel$CusTextStyle coinStyle, CommonModel$LayoutStyle coinIconLayout) {
            Intrinsics.checkNotNullParameter(infoLayout, "infoLayout");
            Intrinsics.checkNotNullParameter(avatarLayout, "avatarLayout");
            Intrinsics.checkNotNullParameter(userTextStyle, "userTextStyle");
            Intrinsics.checkNotNullParameter(logoLayout, "logoLayout");
            Intrinsics.checkNotNullParameter(videoTitleLayout, "videoTitleLayout");
            Intrinsics.checkNotNullParameter(videoTitleTextStyle, "videoTitleTextStyle");
            Intrinsics.checkNotNullParameter(maskStyle, "maskStyle");
            Intrinsics.checkNotNullParameter(hotIconStyle, "hotIconStyle");
            Intrinsics.checkNotNullParameter(rootStyle, "rootStyle");
            Intrinsics.checkNotNullParameter(liveHeaderStateStyle, "liveHeaderStateStyle");
            Intrinsics.checkNotNullParameter(liveHeaderEnterIconLayout, "liveHeaderEnterIconLayout");
            Intrinsics.checkNotNullParameter(coinLayout, "coinLayout");
            Intrinsics.checkNotNullParameter(coinStyle, "coinStyle");
            Intrinsics.checkNotNullParameter(coinIconLayout, "coinIconLayout");
            this.infoLayout = infoLayout;
            this.avatarLayout = avatarLayout;
            this.userTextStyle = userTextStyle;
            this.logoLayout = logoLayout;
            this.videoTitleLayout = videoTitleLayout;
            this.videoTitleTextStyle = videoTitleTextStyle;
            this.maskStyle = maskStyle;
            this.hotIconStyle = hotIconStyle;
            this.rootStyle = rootStyle;
            this.darkModeEnable = z;
            this.height = d;
            this.feedCardRatio = f;
            this.liveHeaderStateStyle = liveHeaderStateStyle;
            this.liveHeaderEnterIconLayout = liveHeaderEnterIconLayout;
            this.coinLayout = coinLayout;
            this.coinStyle = coinStyle;
            this.coinIconLayout = coinIconLayout;
        }
    }

    public static final class Experiment {
        public final int coinLabelStyle;
        public final boolean hideVideoDesc;
        public final boolean hideVideoTime;
        public final boolean isNewProductUI;
        public final boolean newPadding;
        public final boolean noProductInfo;
        public final boolean uiCompact;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.noProductInfo), Boolean.valueOf(this.isNewProductUI), Boolean.valueOf(this.newPadding), Boolean.valueOf(this.hideVideoTime), Boolean.valueOf(this.hideVideoDesc), Boolean.valueOf(this.uiCompact), Integer.valueOf(this.coinLabelStyle)};
        }

        public final Experiment copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i) {
            return new Experiment(z, z2, z3, z4, z5, z6, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Experiment) {
                return CheckNpe.checkEqual(((Experiment) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("VideoCardModel$Experiment:%s,%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final int getCoinLabelStyle() {
            return this.coinLabelStyle;
        }

        public final boolean getHideVideoDesc() {
            return this.hideVideoDesc;
        }

        public final boolean getHideVideoTime() {
            return this.hideVideoTime;
        }

        public final boolean getNewPadding() {
            return this.newPadding;
        }

        public final boolean getNoProductInfo() {
            return this.noProductInfo;
        }

        public final boolean getUiCompact() {
            return this.uiCompact;
        }

        public final boolean isNewProductUI() {
            return this.isNewProductUI;
        }

        public Experiment(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i) {
            this.noProductInfo = z;
            this.isNewProductUI = z2;
            this.newPadding = z3;
            this.hideVideoTime = z4;
            this.hideVideoDesc = z5;
            this.uiCompact = z6;
            this.coinLabelStyle = i;
        }
    }

    public static final class TTExperiment {
        public final String taskExpGroup;

        public final TTExperiment copy(String str) {
            return new TTExperiment(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TTExperiment) && Intrinsics.areEqual(this.taskExpGroup, ((TTExperiment) obj).taskExpGroup);
        }

        public int hashCode() {
            String str = this.taskExpGroup;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TTExperiment(taskExpGroup=");
            sb.append(this.taskExpGroup);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getTaskExpGroup() {
            return this.taskExpGroup;
        }

        public TTExperiment(String str) {
            this.taskExpGroup = str;
        }
    }

    public static final class Video {
        public final String accessibilityLabel;
        public final String addr;
        public final String addrH265;
        public final String cover;
        public final String desc;
        public final int height;
        public final String id;
        public final int seconds;
        public final int width;

        public final String getAccessibilityLabel() {
            return this.accessibilityLabel;
        }

        public final String getAddr() {
            return this.addr;
        }

        public final String getAddrH265() {
            return this.addrH265;
        }

        public final String getCover() {
            return this.cover;
        }

        public final String getDesc() {
            return this.desc;
        }

        public final int getHeight() {
            return this.height;
        }

        public final String getId() {
            return this.id;
        }

        public final int getSeconds() {
            return this.seconds;
        }

        public final int getWidth() {
            return this.width;
        }

        public Video(String id, int i, String cover, String addr, String addrH265, int i2, int i3, String accessibilityLabel, String desc) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(cover, "cover");
            Intrinsics.checkNotNullParameter(addr, "addr");
            Intrinsics.checkNotNullParameter(addrH265, "addrH265");
            Intrinsics.checkNotNullParameter(accessibilityLabel, "accessibilityLabel");
            Intrinsics.checkNotNullParameter(desc, "desc");
            this.id = id;
            this.seconds = i;
            this.cover = cover;
            this.addr = addr;
            this.addrH265 = addrH265;
            this.width = i2;
            this.height = i3;
            this.accessibilityLabel = accessibilityLabel;
            this.desc = desc;
        }
    }

    public final CommonData.CoinData getCoinData() {
        return this.coinData;
    }

    public final ElementStyle getElementStyle() {
        return this.elementStyle;
    }

    public final Experiment getExperiment() {
        return this.experiment;
    }

    public final VideoCardData.FavoriteItemStyle getItemStyle() {
        return this.itemStyle;
    }

    public final VideoCardData.Companion.LiveHeader getLiveHeader() {
        return this.liveHeader;
    }

    public final CommonModel$Product getProduct() {
        return this.product;
    }

    public final Boolean getShowJustNowUI() {
        return this.showJustNowUI;
    }

    public final TTExperiment getTtExperiment() {
        return this.ttExperiment;
    }

    public final CommonModel$User getUser() {
        return this.user;
    }

    public final Video getVideo() {
        return this.video;
    }

    public final CommonData.WindVaneEventData getWindVane() {
        return this.windVane;
    }

    public VideoCardModel(CommonModel$Product product, CommonModel$User user, Video video, VideoCardData.Companion.LiveHeader liveHeader, Experiment experiment, VideoCardData.FavoriteItemStyle favoriteItemStyle, Boolean bool, CommonData.WindVaneEventData windVaneEventData, CommonData.CoinData coinData, ElementStyle elementStyle, TTExperiment tTExperiment) {
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(video, "video");
        Intrinsics.checkNotNullParameter(experiment, "experiment");
        Intrinsics.checkNotNullParameter(elementStyle, "elementStyle");
        this.product = product;
        this.user = user;
        this.video = video;
        this.liveHeader = liveHeader;
        this.experiment = experiment;
        this.itemStyle = favoriteItemStyle;
        this.showJustNowUI = bool;
        this.windVane = windVaneEventData;
        this.coinData = coinData;
        this.elementStyle = elementStyle;
        this.ttExperiment = tTExperiment;
    }
}
