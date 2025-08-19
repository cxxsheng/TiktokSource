package com.bytedance.android.shopping.mall.homepage.card.live;

import O.O;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonData;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonModel$CommonColorStyle;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonModel$CusTextStyle;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonModel$LayoutStyle;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonModel$MaskStyle;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonModel$Product;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonModel$User;
import com.bytedance.android.shopping.mall.homepage.card.live.LiveCardData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LiveCardModel {
    public final CommonData.CoinData coinData;
    public final ElementStyle elementStyle;
    public final Experiment experiment;
    public final LiveCardData.FavoriteItemStyle itemStyle;
    public final Live live;
    public final CommonModel$Product product;
    public final boolean showAdTag;
    public final Boolean showJustNowUI;
    public final TTExperiment ttExperiment;
    public final CommonModel$User user;
    public final CommonData.WindVaneEventData windVane;

    public static final class ElementStyle {
        public final CommonModel$LayoutStyle arriveTimeIconLayout;
        public final CommonModel$LayoutStyle arriveTimeTextLayout;
        public final CommonModel$CusTextStyle arriveTimeTextStyle;
        public final CommonModel$LayoutStyle avatarLayout;
        public final CommonModel$LayoutStyle coinIconLayout;
        public final CommonModel$LayoutStyle coinLayout;
        public final CommonModel$CusTextStyle coinStyle;
        public final boolean darkModeEnable;
        public final Float feedCardRatio;
        public final Double height;
        public final CommonModel$CommonColorStyle hotIconStyle;
        public final CommonModel$LayoutStyle hotLayout;
        public final CommonModel$CusTextStyle hotTextStyle;
        public final CommonModel$LayoutStyle infoLayout;
        public final CommonModel$LayoutStyle logoLayout;
        public final CommonModel$LayoutStyle logoTextLayout;
        public final CommonModel$CusTextStyle logoTextStyle;
        public final CommonModel$MaskStyle maskStyle;
        public final CommonModel$LayoutStyle redPacketLayout;
        public final CommonModel$CommonColorStyle rootStyle;
        public final CommonModel$CusTextStyle userTextStyle;

        public final ElementStyle copy(CommonModel$LayoutStyle infoLayout, CommonModel$LayoutStyle avatarLayout, CommonModel$CusTextStyle userTextStyle, CommonModel$LayoutStyle logoLayout, CommonModel$LayoutStyle logoTextLayout, CommonModel$CusTextStyle logoTextStyle, CommonModel$LayoutStyle hotLayout, CommonModel$CusTextStyle hotTextStyle, CommonModel$LayoutStyle arriveTimeIconLayout, CommonModel$CusTextStyle arriveTimeTextStyle, CommonModel$LayoutStyle arriveTimeTextLayout, CommonModel$MaskStyle maskStyle, CommonModel$CommonColorStyle hotIconStyle, CommonModel$CommonColorStyle rootStyle, boolean z, Double d, Float f, CommonModel$LayoutStyle redPacketLayout, CommonModel$LayoutStyle coinLayout, CommonModel$CusTextStyle coinStyle, CommonModel$LayoutStyle coinIconLayout) {
            Intrinsics.checkNotNullParameter(infoLayout, "infoLayout");
            Intrinsics.checkNotNullParameter(avatarLayout, "avatarLayout");
            Intrinsics.checkNotNullParameter(userTextStyle, "userTextStyle");
            Intrinsics.checkNotNullParameter(logoLayout, "logoLayout");
            Intrinsics.checkNotNullParameter(logoTextLayout, "logoTextLayout");
            Intrinsics.checkNotNullParameter(logoTextStyle, "logoTextStyle");
            Intrinsics.checkNotNullParameter(hotLayout, "hotLayout");
            Intrinsics.checkNotNullParameter(hotTextStyle, "hotTextStyle");
            Intrinsics.checkNotNullParameter(arriveTimeIconLayout, "arriveTimeIconLayout");
            Intrinsics.checkNotNullParameter(arriveTimeTextStyle, "arriveTimeTextStyle");
            Intrinsics.checkNotNullParameter(arriveTimeTextLayout, "arriveTimeTextLayout");
            Intrinsics.checkNotNullParameter(maskStyle, "maskStyle");
            Intrinsics.checkNotNullParameter(hotIconStyle, "hotIconStyle");
            Intrinsics.checkNotNullParameter(rootStyle, "rootStyle");
            Intrinsics.checkNotNullParameter(redPacketLayout, "redPacketLayout");
            Intrinsics.checkNotNullParameter(coinLayout, "coinLayout");
            Intrinsics.checkNotNullParameter(coinStyle, "coinStyle");
            Intrinsics.checkNotNullParameter(coinIconLayout, "coinIconLayout");
            return new ElementStyle(infoLayout, avatarLayout, userTextStyle, logoLayout, logoTextLayout, logoTextStyle, hotLayout, hotTextStyle, arriveTimeIconLayout, arriveTimeTextStyle, arriveTimeTextLayout, maskStyle, hotIconStyle, rootStyle, z, d, f, redPacketLayout, coinLayout, coinStyle, coinIconLayout);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ElementStyle)) {
                return false;
            }
            ElementStyle elementStyle = (ElementStyle) obj;
            return Intrinsics.areEqual(this.infoLayout, elementStyle.infoLayout) && Intrinsics.areEqual(this.avatarLayout, elementStyle.avatarLayout) && Intrinsics.areEqual(this.userTextStyle, elementStyle.userTextStyle) && Intrinsics.areEqual(this.logoLayout, elementStyle.logoLayout) && Intrinsics.areEqual(this.logoTextLayout, elementStyle.logoTextLayout) && Intrinsics.areEqual(this.logoTextStyle, elementStyle.logoTextStyle) && Intrinsics.areEqual(this.hotLayout, elementStyle.hotLayout) && Intrinsics.areEqual(this.hotTextStyle, elementStyle.hotTextStyle) && Intrinsics.areEqual(this.arriveTimeIconLayout, elementStyle.arriveTimeIconLayout) && Intrinsics.areEqual(this.arriveTimeTextStyle, elementStyle.arriveTimeTextStyle) && Intrinsics.areEqual(this.arriveTimeTextLayout, elementStyle.arriveTimeTextLayout) && Intrinsics.areEqual(this.maskStyle, elementStyle.maskStyle) && Intrinsics.areEqual(this.hotIconStyle, elementStyle.hotIconStyle) && Intrinsics.areEqual(this.rootStyle, elementStyle.rootStyle) && this.darkModeEnable == elementStyle.darkModeEnable && Intrinsics.areEqual((Object) this.height, (Object) elementStyle.height) && Intrinsics.areEqual((Object) this.feedCardRatio, (Object) elementStyle.feedCardRatio) && Intrinsics.areEqual(this.redPacketLayout, elementStyle.redPacketLayout) && Intrinsics.areEqual(this.coinLayout, elementStyle.coinLayout) && Intrinsics.areEqual(this.coinStyle, elementStyle.coinStyle) && Intrinsics.areEqual(this.coinIconLayout, elementStyle.coinIconLayout);
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((((((((((((((this.infoLayout.hashCode() * 31) + this.avatarLayout.hashCode()) * 31) + this.userTextStyle.hashCode()) * 31) + this.logoLayout.hashCode()) * 31) + this.logoTextLayout.hashCode()) * 31) + this.logoTextStyle.hashCode()) * 31) + this.hotLayout.hashCode()) * 31) + this.hotTextStyle.hashCode()) * 31) + this.arriveTimeIconLayout.hashCode()) * 31) + this.arriveTimeTextStyle.hashCode()) * 31) + this.arriveTimeTextLayout.hashCode()) * 31) + this.maskStyle.hashCode()) * 31) + this.hotIconStyle.hashCode()) * 31) + this.rootStyle.hashCode()) * 31) + (this.darkModeEnable ? 1231 : 1237)) * 31;
            Double d = this.height;
            int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
            Float f = this.feedCardRatio;
            return ((((((((iHashCode2 + (f != null ? f.hashCode() : 0)) * 31) + this.redPacketLayout.hashCode()) * 31) + this.coinLayout.hashCode()) * 31) + this.coinStyle.hashCode()) * 31) + this.coinIconLayout.hashCode();
        }

        public String toString() {
            return "ElementStyle(infoLayout=" + this.infoLayout + ", avatarLayout=" + this.avatarLayout + ", userTextStyle=" + this.userTextStyle + ", logoLayout=" + this.logoLayout + ", logoTextLayout=" + this.logoTextLayout + ", logoTextStyle=" + this.logoTextStyle + ", hotLayout=" + this.hotLayout + ", hotTextStyle=" + this.hotTextStyle + ", arriveTimeIconLayout=" + this.arriveTimeIconLayout + ", arriveTimeTextStyle=" + this.arriveTimeTextStyle + ", arriveTimeTextLayout=" + this.arriveTimeTextLayout + ", maskStyle=" + this.maskStyle + ", hotIconStyle=" + this.hotIconStyle + ", rootStyle=" + this.rootStyle + ", darkModeEnable=" + this.darkModeEnable + ", height=" + this.height + ", feedCardRatio=" + this.feedCardRatio + ", redPacketLayout=" + this.redPacketLayout + ", coinLayout=" + this.coinLayout + ", coinStyle=" + this.coinStyle + ", coinIconLayout=" + this.coinIconLayout + ')';
        }

        public final CommonModel$LayoutStyle getArriveTimeIconLayout() {
            return this.arriveTimeIconLayout;
        }

        public final CommonModel$LayoutStyle getArriveTimeTextLayout() {
            return this.arriveTimeTextLayout;
        }

        public final CommonModel$CusTextStyle getArriveTimeTextStyle() {
            return this.arriveTimeTextStyle;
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

        public final CommonModel$LayoutStyle getHotLayout() {
            return this.hotLayout;
        }

        public final CommonModel$CusTextStyle getHotTextStyle() {
            return this.hotTextStyle;
        }

        public final CommonModel$LayoutStyle getInfoLayout() {
            return this.infoLayout;
        }

        public final CommonModel$LayoutStyle getLogoLayout() {
            return this.logoLayout;
        }

        public final CommonModel$LayoutStyle getLogoTextLayout() {
            return this.logoTextLayout;
        }

        public final CommonModel$CusTextStyle getLogoTextStyle() {
            return this.logoTextStyle;
        }

        public final CommonModel$MaskStyle getMaskStyle() {
            return this.maskStyle;
        }

        public final CommonModel$LayoutStyle getRedPacketLayout() {
            return this.redPacketLayout;
        }

        public final CommonModel$CommonColorStyle getRootStyle() {
            return this.rootStyle;
        }

        public final CommonModel$CusTextStyle getUserTextStyle() {
            return this.userTextStyle;
        }

        public ElementStyle(CommonModel$LayoutStyle infoLayout, CommonModel$LayoutStyle avatarLayout, CommonModel$CusTextStyle userTextStyle, CommonModel$LayoutStyle logoLayout, CommonModel$LayoutStyle logoTextLayout, CommonModel$CusTextStyle logoTextStyle, CommonModel$LayoutStyle hotLayout, CommonModel$CusTextStyle hotTextStyle, CommonModel$LayoutStyle arriveTimeIconLayout, CommonModel$CusTextStyle arriveTimeTextStyle, CommonModel$LayoutStyle arriveTimeTextLayout, CommonModel$MaskStyle maskStyle, CommonModel$CommonColorStyle hotIconStyle, CommonModel$CommonColorStyle rootStyle, boolean z, Double d, Float f, CommonModel$LayoutStyle redPacketLayout, CommonModel$LayoutStyle coinLayout, CommonModel$CusTextStyle coinStyle, CommonModel$LayoutStyle coinIconLayout) {
            Intrinsics.checkNotNullParameter(infoLayout, "infoLayout");
            Intrinsics.checkNotNullParameter(avatarLayout, "avatarLayout");
            Intrinsics.checkNotNullParameter(userTextStyle, "userTextStyle");
            Intrinsics.checkNotNullParameter(logoLayout, "logoLayout");
            Intrinsics.checkNotNullParameter(logoTextLayout, "logoTextLayout");
            Intrinsics.checkNotNullParameter(logoTextStyle, "logoTextStyle");
            Intrinsics.checkNotNullParameter(hotLayout, "hotLayout");
            Intrinsics.checkNotNullParameter(hotTextStyle, "hotTextStyle");
            Intrinsics.checkNotNullParameter(arriveTimeIconLayout, "arriveTimeIconLayout");
            Intrinsics.checkNotNullParameter(arriveTimeTextStyle, "arriveTimeTextStyle");
            Intrinsics.checkNotNullParameter(arriveTimeTextLayout, "arriveTimeTextLayout");
            Intrinsics.checkNotNullParameter(maskStyle, "maskStyle");
            Intrinsics.checkNotNullParameter(hotIconStyle, "hotIconStyle");
            Intrinsics.checkNotNullParameter(rootStyle, "rootStyle");
            Intrinsics.checkNotNullParameter(redPacketLayout, "redPacketLayout");
            Intrinsics.checkNotNullParameter(coinLayout, "coinLayout");
            Intrinsics.checkNotNullParameter(coinStyle, "coinStyle");
            Intrinsics.checkNotNullParameter(coinIconLayout, "coinIconLayout");
            this.infoLayout = infoLayout;
            this.avatarLayout = avatarLayout;
            this.userTextStyle = userTextStyle;
            this.logoLayout = logoLayout;
            this.logoTextLayout = logoTextLayout;
            this.logoTextStyle = logoTextStyle;
            this.hotLayout = hotLayout;
            this.hotTextStyle = hotTextStyle;
            this.arriveTimeIconLayout = arriveTimeIconLayout;
            this.arriveTimeTextStyle = arriveTimeTextStyle;
            this.arriveTimeTextLayout = arriveTimeTextLayout;
            this.maskStyle = maskStyle;
            this.hotIconStyle = hotIconStyle;
            this.rootStyle = rootStyle;
            this.darkModeEnable = z;
            this.height = d;
            this.feedCardRatio = f;
            this.redPacketLayout = redPacketLayout;
            this.coinLayout = coinLayout;
            this.coinStyle = coinStyle;
            this.coinIconLayout = coinIconLayout;
        }
    }

    public static final class Experiment {
        public final int coinLabelStyle;
        public final boolean highValue;
        public final boolean isNewProductUI;
        public final boolean liveCardChangeCover;
        public final boolean liveCardEnlargePlayArea;
        public final boolean newPadding;
        public final boolean noProductInfo;
        public final boolean showPeopleNewIcon;
        public final boolean uiCompact;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.noProductInfo), Boolean.valueOf(this.isNewProductUI), Boolean.valueOf(this.showPeopleNewIcon), Boolean.valueOf(this.newPadding), Boolean.valueOf(this.highValue), Boolean.valueOf(this.uiCompact), Boolean.valueOf(this.liveCardChangeCover), Boolean.valueOf(this.liveCardEnlargePlayArea), Integer.valueOf(this.coinLabelStyle)};
        }

        public final Experiment copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, int i) {
            return new Experiment(z, z2, z3, z4, z5, z6, z7, z8, i);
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
            return CheckNpe.toStringFormat("LiveCardModel$Experiment:%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final int getCoinLabelStyle() {
            return this.coinLabelStyle;
        }

        public final boolean getHighValue() {
            return this.highValue;
        }

        public final boolean getLiveCardChangeCover() {
            return this.liveCardChangeCover;
        }

        public final boolean getLiveCardEnlargePlayArea() {
            return this.liveCardEnlargePlayArea;
        }

        public final boolean getNewPadding() {
            return this.newPadding;
        }

        public final boolean getNoProductInfo() {
            return this.noProductInfo;
        }

        public final boolean getShowPeopleNewIcon() {
            return this.showPeopleNewIcon;
        }

        public final boolean getUiCompact() {
            return this.uiCompact;
        }

        public final boolean isNewProductUI() {
            return this.isNewProductUI;
        }

        public Experiment(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, int i) {
            this.noProductInfo = z;
            this.isNewProductUI = z2;
            this.showPeopleNewIcon = z3;
            this.newPadding = z4;
            this.highValue = z5;
            this.uiCompact = z6;
            this.liveCardChangeCover = z7;
            this.liveCardEnlargePlayArea = z8;
            this.coinLabelStyle = i;
        }
    }

    public static final class Live {
        public final String accessibilityLabel;
        public final int animateImageHeight;
        public final String animateImageUrl;
        public final int animateImageWidth;
        public final String content;
        public final String cover;
        public final String hotNum;
        public final String playIconUrl;
        public final String recReason;
        public final String recReasonType;
        public final String recommend;
        public final long roomId;
        public final boolean showProductImage;
        public final String streamData;
        public final String title;

        public final Live copy(long j, String streamData, String cover, String recommend, String animateImageUrl, int i, int i2, String content, String hotNum, String accessibilityLabel, String playIconUrl, String title, String str, String str2, boolean z) {
            Intrinsics.checkNotNullParameter(streamData, "streamData");
            Intrinsics.checkNotNullParameter(cover, "cover");
            Intrinsics.checkNotNullParameter(recommend, "recommend");
            Intrinsics.checkNotNullParameter(animateImageUrl, "animateImageUrl");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(hotNum, "hotNum");
            Intrinsics.checkNotNullParameter(accessibilityLabel, "accessibilityLabel");
            Intrinsics.checkNotNullParameter(playIconUrl, "playIconUrl");
            Intrinsics.checkNotNullParameter(title, "title");
            return new Live(j, streamData, cover, recommend, animateImageUrl, i, i2, content, hotNum, accessibilityLabel, playIconUrl, title, str, str2, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Live)) {
                return false;
            }
            Live live = (Live) obj;
            return this.roomId == live.roomId && Intrinsics.areEqual(this.streamData, live.streamData) && Intrinsics.areEqual(this.cover, live.cover) && Intrinsics.areEqual(this.recommend, live.recommend) && Intrinsics.areEqual(this.animateImageUrl, live.animateImageUrl) && this.animateImageWidth == live.animateImageWidth && this.animateImageHeight == live.animateImageHeight && Intrinsics.areEqual(this.content, live.content) && Intrinsics.areEqual(this.hotNum, live.hotNum) && Intrinsics.areEqual(this.accessibilityLabel, live.accessibilityLabel) && Intrinsics.areEqual(this.playIconUrl, live.playIconUrl) && Intrinsics.areEqual(this.title, live.title) && Intrinsics.areEqual(this.recReason, live.recReason) && Intrinsics.areEqual(this.recReasonType, live.recReasonType) && this.showProductImage == live.showProductImage;
        }

        public int hashCode() {
            long j = this.roomId;
            int iHashCode = ((((((((((((((((((((((((int) (j ^ (j >>> 32))) * 31) + this.streamData.hashCode()) * 31) + this.cover.hashCode()) * 31) + this.recommend.hashCode()) * 31) + this.animateImageUrl.hashCode()) * 31) + this.animateImageWidth) * 31) + this.animateImageHeight) * 31) + this.content.hashCode()) * 31) + this.hotNum.hashCode()) * 31) + this.accessibilityLabel.hashCode()) * 31) + this.playIconUrl.hashCode()) * 31) + this.title.hashCode()) * 31;
            String str = this.recReason;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.recReasonType;
            return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.showProductImage ? 1231 : 1237);
        }

        public String toString() {
            return O.C("Live(roomId=", Long.valueOf(this.roomId), ", streamData=", this.streamData, ", cover=", this.cover, ", recommend=", this.recommend, ", animateImageUrl=", this.animateImageUrl, ", animateImageWidth=", Integer.valueOf(this.animateImageWidth), ", animateImageHeight=", Integer.valueOf(this.animateImageHeight), ", content=", this.content, ", hotNum=", this.hotNum, ", accessibilityLabel=", this.accessibilityLabel, ", playIconUrl=", this.playIconUrl, ", title=", this.title, ", recReason=", this.recReason, ", recReasonType=", this.recReasonType, ", showProductImage=", Boolean.valueOf(this.showProductImage), ')');
        }

        public final String getAccessibilityLabel() {
            return this.accessibilityLabel;
        }

        public final int getAnimateImageHeight() {
            return this.animateImageHeight;
        }

        public final String getAnimateImageUrl() {
            return this.animateImageUrl;
        }

        public final int getAnimateImageWidth() {
            return this.animateImageWidth;
        }

        public final String getContent() {
            return this.content;
        }

        public final String getCover() {
            return this.cover;
        }

        public final String getHotNum() {
            return this.hotNum;
        }

        public final String getPlayIconUrl() {
            return this.playIconUrl;
        }

        public final String getRecReason() {
            return this.recReason;
        }

        public final String getRecReasonType() {
            return this.recReasonType;
        }

        public final String getRecommend() {
            return this.recommend;
        }

        public final long getRoomId() {
            return this.roomId;
        }

        public final boolean getShowProductImage() {
            return this.showProductImage;
        }

        public final String getStreamData() {
            return this.streamData;
        }

        public final String getTitle() {
            return this.title;
        }

        public Live(long j, String streamData, String cover, String recommend, String animateImageUrl, int i, int i2, String content, String hotNum, String accessibilityLabel, String playIconUrl, String title, String str, String str2, boolean z) {
            Intrinsics.checkNotNullParameter(streamData, "streamData");
            Intrinsics.checkNotNullParameter(cover, "cover");
            Intrinsics.checkNotNullParameter(recommend, "recommend");
            Intrinsics.checkNotNullParameter(animateImageUrl, "animateImageUrl");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(hotNum, "hotNum");
            Intrinsics.checkNotNullParameter(accessibilityLabel, "accessibilityLabel");
            Intrinsics.checkNotNullParameter(playIconUrl, "playIconUrl");
            Intrinsics.checkNotNullParameter(title, "title");
            this.roomId = j;
            this.streamData = streamData;
            this.cover = cover;
            this.recommend = recommend;
            this.animateImageUrl = animateImageUrl;
            this.animateImageWidth = i;
            this.animateImageHeight = i2;
            this.content = content;
            this.hotNum = hotNum;
            this.accessibilityLabel = accessibilityLabel;
            this.playIconUrl = playIconUrl;
            this.title = title;
            this.recReason = str;
            this.recReasonType = str2;
            this.showProductImage = z;
        }
    }

    public static final class TTExperiment {
        public final String taskExpGroup;
        public final String uiStyle;

        public final TTExperiment copy(String str, String str2) {
            return new TTExperiment(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TTExperiment)) {
                return false;
            }
            TTExperiment tTExperiment = (TTExperiment) obj;
            return Intrinsics.areEqual(this.uiStyle, tTExperiment.uiStyle) && Intrinsics.areEqual(this.taskExpGroup, tTExperiment.taskExpGroup);
        }

        public int hashCode() {
            String str = this.uiStyle;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.taskExpGroup;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TTExperiment(uiStyle=");
            sb.append(this.uiStyle);
            sb.append(", taskExpGroup=");
            sb.append(this.taskExpGroup);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getTaskExpGroup() {
            return this.taskExpGroup;
        }

        public final String getUiStyle() {
            return this.uiStyle;
        }

        public TTExperiment(String str, String str2) {
            this.uiStyle = str;
            this.taskExpGroup = str2;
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

    public final LiveCardData.FavoriteItemStyle getItemStyle() {
        return this.itemStyle;
    }

    public final Live getLive() {
        return this.live;
    }

    public final CommonModel$Product getProduct() {
        return this.product;
    }

    public final boolean getShowAdTag() {
        return this.showAdTag;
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

    public final CommonData.WindVaneEventData getWindVane() {
        return this.windVane;
    }

    public LiveCardModel(CommonModel$Product product, CommonModel$User user, Live live, Experiment experiment, boolean z, LiveCardData.FavoriteItemStyle favoriteItemStyle, Boolean bool, CommonData.WindVaneEventData windVaneEventData, CommonData.CoinData coinData, ElementStyle elementStyle, TTExperiment tTExperiment) {
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(live, "live");
        Intrinsics.checkNotNullParameter(experiment, "experiment");
        Intrinsics.checkNotNullParameter(elementStyle, "elementStyle");
        this.product = product;
        this.user = user;
        this.live = live;
        this.experiment = experiment;
        this.showAdTag = z;
        this.itemStyle = favoriteItemStyle;
        this.showJustNowUI = bool;
        this.windVane = windVaneEventData;
        this.coinData = coinData;
        this.elementStyle = elementStyle;
        this.ttExperiment = tTExperiment;
    }
}
